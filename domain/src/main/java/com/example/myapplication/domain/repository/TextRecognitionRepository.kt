package com.example.myapplication.domain.repository

import com.example.myapplication.domain.model.RecognitionState
import kotlinx.coroutines.flow.Flow

interface TextRecognitionRepository {
    fun recognizeText(imageBytes: ByteArray): Flow<RecognitionState>
    fun recognizeTextFromUri(imageUri: String): Flow<RecognitionState>
    fun isModelDownloaded(): Boolean
    suspend fun downloadModel(): Flow<Boolean>
}
