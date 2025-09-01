package com.example.myapplication.domain.model

data class TextRecognitionResult(
    val recognizedText: String,
    val confidence: Float,
    val scriptType: ScriptType,
    val boundingBox: BoundingBox? = null,
    val recognizedAt: Long = System.currentTimeMillis()
)

data class BoundingBox(
    val left: Float,
    val top: Float,
    val right: Float,
    val bottom: Float
)

enum class ScriptType {
    ENGLISH,
    HINDI,
    URDU,
    UNKNOWN
}

sealed class RecognitionState {
    object Idle : RecognitionState()
    object Processing : RecognitionState()
    data class Success(val result: TextRecognitionResult) : RecognitionState()
    data class Error(val message: String, val scriptType: ScriptType? = null) : RecognitionState()
}
