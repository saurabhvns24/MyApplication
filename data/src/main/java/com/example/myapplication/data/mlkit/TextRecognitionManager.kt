package com.example.myapplication.data.mlkit

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import com.example.myapplication.domain.model.*
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TextRecognitionManager @Inject constructor(
    private val context: Context
) {
    private val textRecognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
    
    fun recognizeText(imageBytes: ByteArray): Flow<RecognitionState> = callbackFlow {
        trySend(RecognitionState.Processing)
        
        try {
            val bitmap = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.size)
            if (bitmap == null) {
                trySend(RecognitionState.Error("Failed to decode image"))
                close()
                return@callbackFlow
            }
            
            val image = InputImage.fromBitmap(bitmap, 0)
            
            textRecognizer.process(image)
                .addOnSuccessListener { visionText ->
                    val result = processVisionText(visionText)
                    trySend(RecognitionState.Success(result))
                    close()
                }
                .addOnFailureListener { exception ->
                    trySend(RecognitionState.Error("Recognition failed: ${exception.message}"))
                    close()
                }
        } catch (e: Exception) {
            trySend(RecognitionState.Error("Image processing error: ${e.message}"))
            close()
        }
        
        awaitClose()
    }
    
    fun recognizeTextFromUri(imageUri: String): Flow<RecognitionState> = callbackFlow {
        trySend(RecognitionState.Processing)
        
        try {
            val uri = Uri.parse(imageUri)
            val image = InputImage.fromFilePath(context, uri)
            
            textRecognizer.process(image)
                .addOnSuccessListener { visionText ->
                    val result = processVisionText(visionText)
                    trySend(RecognitionState.Success(result))
                    close()
                }
                .addOnFailureListener { exception ->
                    trySend(RecognitionState.Error("Recognition failed: ${exception.message}"))
                    close()
                }
        } catch (e: Exception) {
            trySend(RecognitionState.Error("Image processing error: ${e.message}"))
            close()
        }
        
        awaitClose()
    }
    
    private fun processVisionText(visionText: com.google.mlkit.vision.text.Text): TextRecognitionResult {
        val recognizedText = visionText.text
        val scriptType = detectScriptType(recognizedText)
        val confidence = calculateConfidence(visionText)
        val boundingBox = extractBoundingBox(visionText)
        
        return TextRecognitionResult(
            recognizedText = recognizedText,
            confidence = confidence,
            scriptType = scriptType,
            boundingBox = boundingBox
        )
    }
    
    private fun detectScriptType(text: String): ScriptType {
        return ScriptDetector.detectScriptType(text)
    }
    
    private fun calculateConfidence(visionText: com.google.mlkit.vision.text.Text): Float {
        if (visionText.textBlocks.isEmpty()) return 0.0f
        
        var totalConfidence = 0.0f
        var totalBlocks = 0
        
        for (block in visionText.textBlocks) {
            for (line in block.lines) {
                for (element in line.elements) {
                    // ML Kit doesn't provide confidence scores directly
                    // We'll use a heuristic based on text quality
                    val confidence = calculateElementConfidence(element)
                    totalConfidence += confidence
                    totalBlocks++
                }
            }
        }
        
        return if (totalBlocks > 0) totalConfidence / totalBlocks else 0.0f
    }
    
    private fun calculateElementConfidence(element: com.google.mlkit.vision.text.Text.Element): Float {
        val text = element.text
        if (text.isEmpty()) return 0.0f
        
        var confidence = 1.0f
        
        // Reduce confidence for very short text
        if (text.length < 2) confidence *= 0.8f
        
        // Reduce confidence for text with many special characters
        val specialCharRatio = text.count { !it.isLetterOrDigit() && !it.isWhitespace() }.toFloat() / text.length
        confidence *= (1.0f - specialCharRatio * 0.5f)
        
        // Reduce confidence for text with mixed scripts
        val hasMixedScripts = ScriptDetector.hasMixedScripts(text)
        if (hasMixedScripts) confidence *= 0.7f
        
        return confidence.coerceIn(0.0f, 1.0f)
    }
    
    private fun extractBoundingBox(visionText: com.google.mlkit.vision.text.Text): BoundingBox? {
        if (visionText.textBlocks.isEmpty()) return null
        
        val firstBlock = visionText.textBlocks.first()
        val boundingBox = firstBlock.boundingBox ?: return null
        
        return BoundingBox(
            left = boundingBox.left.toFloat(),
            top = boundingBox.top.toFloat(),
            right = boundingBox.right.toFloat(),
            bottom = boundingBox.bottom.toFloat()
        )
    }
    
    fun isModelDownloaded(): Boolean {
        return true // ML Kit Latin model is bundled with the app
    }
    
    suspend fun downloadModel(): Flow<Boolean> = callbackFlow {
        try {
            // For Latin script, the model is already bundled
            // For other scripts, we would need to implement model downloading
            trySend(true)
            close()
        } catch (e: Exception) {
            trySend(false)
            close()
        }
        awaitClose()
    }
    
    fun close() {
        textRecognizer.close()
    }
}
