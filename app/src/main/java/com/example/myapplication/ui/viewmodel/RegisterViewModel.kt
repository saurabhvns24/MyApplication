package com.example.myapplication.ui.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.myapplication.domain.usecase.auth.RegisterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase
) : BaseViewModel<RegisterState, RegisterEvent>() {
    
    override fun createInitialState(): RegisterState = RegisterState()
    
    override fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.NameChanged -> {
                setState { copy(name = event.name) }
            }
            is RegisterEvent.EmailChanged -> {
                setState { copy(email = event.email) }
            }
            is RegisterEvent.PasswordChanged -> {
                setState { copy(password = event.password) }
            }
            is RegisterEvent.ConfirmPasswordChanged -> {
                setState { copy(confirmPassword = event.confirmPassword) }
            }
            is RegisterEvent.RegisterClicked -> {
                register()
            }
        }
    }
    
    private fun register() {
        val currentState = state.value
        
        if (currentState.name.isBlank() || currentState.email.isBlank() || 
            currentState.password.isBlank() || currentState.confirmPassword.isBlank()) {
            setState { copy(error = "Please fill in all fields") }
            return
        }
        
        if (currentState.password != currentState.confirmPassword) {
            setState { copy(error = "Passwords do not match") }
            return
        }
        
        if (currentState.password.length < 8) {
            setState { copy(error = "Password must be at least 8 characters") }
            return
        }
        
        setState { copy(isLoading = true, error = null) }
        
        viewModelScope.launch {
            try {
                val result = registerUseCase(
                    currentState.email, 
                    currentState.password, 
                    currentState.name
                )
                result.fold(
                    onSuccess = { user ->
                        setState { 
                            copy(
                                isLoading = false,
                                isRegistered = true,
                                user = user
                            ) 
                        }
                    },
                    onFailure = { exception ->
                        setState { 
                            copy(
                                isLoading = false,
                                error = exception.message ?: "Registration failed"
                            ) 
                        }
                    }
                )
            } catch (e: Exception) {
                setState { 
                    copy(
                        isLoading = false,
                        error = e.message ?: "Registration failed"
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

data class RegisterState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val isRegistered: Boolean = false,
    val user: com.example.myapplication.domain.model.User? = null
)

sealed class RegisterEvent {
    data class NameChanged(val name: String) : RegisterEvent()
    data class EmailChanged(val email: String) : RegisterEvent()
    data class PasswordChanged(val password: String) : RegisterEvent()
    data class ConfirmPasswordChanged(val confirmPassword: String) : RegisterEvent()
    object RegisterClicked : RegisterEvent()
}
