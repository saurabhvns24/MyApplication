package com.example.myapplication.ui.viewmodel

import android.net.Uri
import androidx.lifecycle.viewModelScope
import com.example.myapplication.domain.model.QueryCategory
import com.example.myapplication.domain.model.QueryPriority
import com.example.myapplication.domain.usecase.photo.CaptureAndUploadPhotoUseCase
import com.example.myapplication.domain.usecase.query.CreateQueryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CreateQueryViewModel @Inject constructor(
    private val createQueryUseCase: CreateQueryUseCase,
    private val captureAndUploadPhotoUseCase: CaptureAndUploadPhotoUseCase
) : BaseViewModel<CreateQueryState, CreateQueryEvent>() {
    
    override fun createInitialState(): CreateQueryState = CreateQueryState()
    
    override fun onEvent(event: CreateQueryEvent) {
        when (event) {
            is CreateQueryEvent.TitleChanged -> {
                setState { copy(title = event.title) }
            }
            is CreateQueryEvent.DescriptionChanged -> {
                setState { copy(description = event.description) }
            }
            is CreateQueryEvent.CategoryChanged -> {
                setState { copy(category = event.category) }
            }
            is CreateQueryEvent.PriorityChanged -> {
                setState { copy(priority = event.priority) }
            }
            is CreateQueryEvent.PhotoCaptured -> {
                uploadPhoto(event.imageUri)
            }
            is CreateQueryEvent.CreateQueryClicked -> {
                createQuery()
            }
            is CreateQueryEvent.ClearError -> {
                setState { copy(error = null) }
            }
        }
    }
    
    private fun uploadPhoto(imageUri: Uri) {
        setState { copy(isUploadingPhoto = true) }
        
        viewModelScope.launch {
            try {
                // Convert URI to byte array (simplified for demo)
                val imageBytes = ByteArray(1024) // Mock data
                val fileName = "query_photo_${System.currentTimeMillis()}.jpg"
                
                val result = captureAndUploadPhotoUseCase(imageBytes, fileName)
                result.fold(
                    onSuccess = { photoUrl ->
                        setState { 
                            copy(
                                isUploadingPhoto = false,
                                photoUrls = photoUrls + photoUrl
                            ) 
                        }
                    },
                    onFailure = { exception ->
                        setState { 
                            copy(
                                isUploadingPhoto = false,
                                error = exception.message ?: "Failed to upload photo"
                            ) 
                        }
                    }
                )
            } catch (e: Exception) {
                setState { 
                    copy(
                        isUploadingPhoto = false,
                        error = e.message ?: "Failed to upload photo"
                    ) 
                }
            }
        }
    }
    
    private fun createQuery() {
        val currentState = state.value
        
        if (currentState.title.isBlank() || currentState.description.isBlank()) {
            setState { copy(error = "Please fill in all required fields") }
            return
        }
        
        setState { copy(isCreating = true, error = null) }
        
        viewModelScope.launch {
            try {
                val result = createQueryUseCase(
                    userId = "current_user_id", // Get from auth repository
                    title = currentState.title,
                    description = currentState.description,
                    category = currentState.category,
                    priority = currentState.priority,
                    photoUrls = currentState.photoUrls
                )
                
                result.fold(
                    onSuccess = { query ->
                        setState { 
                            copy(
                                isCreating = false,
                                isCreated = true,
                                query = query
                            ) 
                        }
                    },
                    onFailure = { exception ->
                        setState { 
                            copy(
                                isCreating = false,
                                error = exception.message ?: "Failed to create query"
                            ) 
                        }
                    }
                )
            } catch (e: Exception) {
                setState { 
                    copy(
                        isCreating = false,
                        error = e.message ?: "Failed to create query"
                    ) 
                }
            }
        }
    }
    
    override fun handleError(error: Throwable) {
        setState { 
            copy(
                isCreating = false,
                isUploadingPhoto = false,
                error = error.message ?: "An error occurred"
            ) 
        }
    }
}

data class CreateQueryState(
    val title: String = "",
    val description: String = "",
    val category: QueryCategory = QueryCategory.GENERAL_INQUIRY,
    val priority: QueryPriority = QueryPriority.MEDIUM,
    val photoUrls: List<String> = emptyList(),
    val isLoading: Boolean = false,
    val isCreating: Boolean = false,
    val isUploadingPhoto: Boolean = false,
    val error: String? = null,
    val isCreated: Boolean = false,
    val query: com.example.myapplication.domain.model.QueryTicket? = null
)

sealed class CreateQueryEvent {
    data class TitleChanged(val title: String) : CreateQueryEvent()
    data class DescriptionChanged(val description: String) : CreateQueryEvent()
    data class CategoryChanged(val category: QueryCategory) : CreateQueryEvent()
    data class PriorityChanged(val priority: QueryPriority) : CreateQueryEvent()
    data class PhotoCaptured(val imageUri: Uri) : CreateQueryEvent()
    object CreateQueryClicked : CreateQueryEvent()
    object ClearError : CreateQueryEvent()
}
