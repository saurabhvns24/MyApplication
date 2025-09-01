package com.example.myapplication.domain.usecase.auth

import com.example.myapplication.domain.error.AuthError
import com.example.myapplication.domain.model.User
import com.example.myapplication.domain.model.DomainResult
import com.example.myapplication.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): DomainResult<User> {
        if (email.isBlank() || password.isBlank()) {
            return DomainResult.failure(AuthError.InvalidCredentials)
        }
        
        if (!isValidEmail(email)) {
            return DomainResult.failure(AuthError.InvalidEmail)
        }
        
        return authRepository.login(email, password)
    }
    
    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}
