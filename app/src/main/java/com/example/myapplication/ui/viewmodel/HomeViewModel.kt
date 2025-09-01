package com.example.myapplication.ui.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.myapplication.domain.model.User
import com.example.myapplication.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : BaseViewModel<HomeState, HomeEvent>() {
    
    override fun createInitialState(): HomeState = HomeState()
    
    init {
        loadUser()
    }
    
    override fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.Refresh -> {
                loadUser()
            }
        }
    }
    
    private fun loadUser() {
        setState { copy(isLoading = true) }
        
        viewModelScope.launch {
            try {
                authRepository.getCurrentUser().collect { user ->
                    setState { 
                        copy(
                            isLoading = false,
                            user = user,
                            error = if (user == null) "User not found" else null
                        ) 
                    }
                }
            } catch (e: Exception) {
                setState { 
                    copy(
                        isLoading = false,
                        error = e.message ?: "Failed to load user"
                    ) 
                }
            }
        }
    }
    
    override fun handleError(error: Throwable) {
        setState { 
            copy(
                isLoading = false,
                error = error.message ?: "An error occurred"
            ) 
        }
    }
}

data class HomeState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val user: User? = null
)

sealed class HomeEvent {
    object Refresh : HomeEvent()
}
