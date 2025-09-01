package com.example.myapplication.domain.usecase.auth

import com.example.myapplication.domain.error.AuthError
import com.example.myapplication.domain.model.DomainResult
import com.example.myapplication.domain.repository.AuthRepository
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(): DomainResult<Unit> {
        return authRepository.logout()
    }
}
