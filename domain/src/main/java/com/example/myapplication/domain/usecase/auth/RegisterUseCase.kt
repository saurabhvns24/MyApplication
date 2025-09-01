package com.example.myapplication.domain.usecase.auth

import com.example.myapplication.domain.error.AuthError
import com.example.myapplication.domain.model.User
import com.example.myapplication.domain.model.DomainResult
import com.example.myapplication.domain.repository.AuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String, name: String): DomainResult<User> {
        if (email.isBlank() || password.isBlank() || name.isBlank()) {
            return DomainResult.failure(AuthError.InvalidCredentials)
        }
        
        if (!isValidEmail(email)) {
            return DomainResult.failure(AuthError.InvalidEmail)
        }
        
        if (!isValidPassword(password)) {
            return DomainResult.failure(AuthError.WeakPassword)
        }
        
        if (!isValidName(name)) {
            return DomainResult.failure(AuthError.InvalidCredentials)
        }
        
        return authRepository.register(email, password, name)
    }
    
    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
    
    private fun isValidPassword(password: String): Boolean {
        return password.length >= 8 && 
               password.any { it.isUpperCase() } &&
               password.any { it.isLowerCase() } &&
               password.any { it.isDigit() }
    }
    
    private fun isValidName(name: String): Boolean {
        return name.length >= 2 && name.all { it.isLetterOrDigit() || it.isWhitespace() }
    }
}
