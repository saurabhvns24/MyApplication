package com.example.myapplication.data.repository

import com.example.myapplication.data.mlkit.TextRecognitionManager
import com.example.myapplication.domain.model.RecognitionState
import com.example.myapplication.domain.repository.TextRecognitionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TextRecognitionRepositoryImpl @Inject constructor(
    private val textRecognitionManager: TextRecognitionManager
) : TextRecognitionRepository {
    
    override fun recognizeText(imageBytes: ByteArray): Flow<RecognitionState> {
        return textRecognitionManager.recognizeText(imageBytes)
    }
    
    override fun recognizeTextFromUri(imageUri: String): Flow<RecognitionState> {
        return textRecognitionManager.recognizeTextFromUri(imageUri)
    }
    
    override fun isModelDownloaded(): Boolean {
        return textRecognitionManager.isModelDownloaded()
    }
    
    override suspend fun downloadModel(): Flow<Boolean> {
        return textRecognitionManager.downloadModel()
    }
}
