package com.example.myapplication.domain.usecase.photo

import com.example.myapplication.domain.error.PhotoUploadError
import com.example.myapplication.domain.model.DomainResult
import com.example.myapplication.domain.repository.QueryRepository
import javax.inject.Inject

class CaptureAndUploadPhotoUseCase @Inject constructor(
    private val queryRepository: QueryRepository
) {
    suspend operator fun invoke(imageBytes: ByteArray, fileName: String): DomainResult<String> {
        if (imageBytes.isEmpty()) {
            return DomainResult.failure(PhotoUploadError.InvalidImage)
        }
        
        if (imageBytes.size > MAX_FILE_SIZE) {
            return DomainResult.failure(PhotoUploadError.FileTooLarge)
        }
        
        if (!isValidImageFormat(fileName)) {
            return DomainResult.failure(PhotoUploadError.InvalidImage)
        }
        
        return queryRepository.uploadPhoto(imageBytes, fileName)
    }
    
    private fun isValidImageFormat(fileName: String): Boolean {
        val validExtensions = listOf(".jpg", ".jpeg", ".png", ".webp")
        return validExtensions.any { fileName.lowercase().endsWith(it) }
    }
    
    companion object {
        private const val MAX_FILE_SIZE = 10 * 1024 * 1024 // 10MB
    }
}
