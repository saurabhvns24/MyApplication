package com.example.myapplication.domain.usecase.textrecognition

import com.example.myapplication.domain.model.RecognitionState
import com.example.myapplication.domain.repository.TextRecognitionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RecognizeTextUseCase @Inject constructor(
    private val textRecognitionRepository: TextRecognitionRepository
) {
    operator fun invoke(imageBytes: ByteArray): Flow<RecognitionState> {
        return textRecognitionRepository.recognizeText(imageBytes)
    }
    
    fun invokeFromUri(imageUri: String): Flow<RecognitionState> {
        return textRecognitionRepository.recognizeTextFromUri(imageUri)
    }
    
    fun isModelDownloaded(): Boolean {
        return textRecognitionRepository.isModelDownloaded()
    }
    
    suspend fun downloadModel(): Flow<Boolean> {
        return textRecognitionRepository.downloadModel()
    }
}
