package com.example.myapplication.ui.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.myapplication.domain.usecase.auth.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : BaseViewModel<LoginState, LoginEvent>() {
    
    override fun createInitialState(): LoginState = LoginState()
    
    override fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.EmailChanged -> {
                setState { copy(email = event.email) }
            }
            is LoginEvent.PasswordChanged -> {
                setState { copy(password = event.password) }
            }
            is LoginEvent.LoginClicked -> {
                login()
            }
        }
    }
    
    private fun login() {
        val currentState = state.value
        
        if (currentState.email.isBlank() || currentState.password.isBlank()) {
            setState { copy(error = "Please fill in all fields") }
            return
        }
        
        setState { copy(isLoading = true, error = null) }
        
        viewModelScope.launch {
            try {
                val result = loginUseCase(currentState.email, currentState.password)
                result.fold(
                    onSuccess = { user ->
                        setState { 
                            copy(
                                isLoading = false,
                                isLoggedIn = true,
                                user = user
                            ) 
                        }
                    },
                    onFailure = { exception ->
                        setState { 
                            copy(
                                isLoading = false,
                                error = exception.message ?: "Login failed"
                            ) 
                        }
                    }
                )
            } catch (e: Exception) {
                setState { 
                    copy(
                        isLoading = false,
                        error = e.message ?: "Login failed"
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

data class LoginState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val isLoggedIn: Boolean = false,
    val user: com.example.myapplication.domain.model.User? = null
)

sealed class LoginEvent {
    data class EmailChanged(val email: String) : LoginEvent()
    data class PasswordChanged(val password: String) : LoginEvent()
    object LoginClicked : LoginEvent()
}
