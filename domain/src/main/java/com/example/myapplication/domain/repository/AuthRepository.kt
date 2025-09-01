package com.example.myapplication.domain.repository

import com.example.myapplication.domain.error.AuthError
import com.example.myapplication.domain.model.User
import com.example.myapplication.domain.model.DomainResult
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun getCurrentUser(): Flow<User?>
    suspend fun login(email: String, password: String): DomainResult<User>
    suspend fun register(email: String, password: String, name: String): DomainResult<User>
    suspend fun logout(): DomainResult<Unit>
    suspend fun isLoggedIn(): Boolean
    suspend fun refreshToken(): DomainResult<Unit>
    suspend fun forgotPassword(email: String): DomainResult<Unit>
    suspend fun resetPassword(token: String, newPassword: String): DomainResult<Unit>
}
