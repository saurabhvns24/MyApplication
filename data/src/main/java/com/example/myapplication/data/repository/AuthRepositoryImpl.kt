package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.UserDao
import com.example.myapplication.data.mapper.UserMapper
import com.example.myapplication.data.remote.service.AuthService
import com.example.myapplication.data.remote.dto.*
import com.example.myapplication.domain.error.AuthError
import com.example.myapplication.domain.model.DomainResult
import com.example.myapplication.domain.model.User
import com.example.myapplication.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val authService: AuthService,
    private val userDao: UserDao,
    private val userMapper: UserMapper
) : AuthRepository {
    
    override fun getCurrentUser(): Flow<User?> {
        return userDao.getCurrentUser().map { entity ->
            entity?.let { userMapper.mapToDomain(it) }
        }
    }
    
    override suspend fun login(email: String, password: String): DomainResult<User> {
        return try {
            val request = LoginRequestDto(email, password)
            val response = authService.login(request)
            
            // Save user to local database
            val user = userMapper.mapToDomain(response.user)
            val userEntity = userMapper.mapToEntity(user)
            userDao.insertUser(userEntity)
            
            DomainResult.success(user)
        } catch (e: HttpException) {
            when (e.code()) {
                401 -> DomainResult.failure(AuthError.InvalidCredentials)
                404 -> DomainResult.failure(AuthError.UserNotFound)
                else -> DomainResult.failure(AuthError.ServerError)
            }
        } catch (e: IOException) {
            DomainResult.failure(AuthError.NetworkError)
        } catch (e: Exception) {
            DomainResult.failure(AuthError.UnknownError)
        }
    }
    
    override suspend fun register(email: String, password: String, name: String): DomainResult<User> {
        return try {
            val request = RegisterRequestDto(email, password, name)
            val response = authService.register(request)
            
            // Save user to local database
            val user = userMapper.mapToDomain(response.user)
            val userEntity = userMapper.mapToEntity(user)
            userDao.insertUser(userEntity)
            
            DomainResult.success(user)
        } catch (e: HttpException) {
            when (e.code()) {
                409 -> DomainResult.failure(AuthError.EmailAlreadyExists)
                400 -> DomainResult.failure(AuthError.WeakPassword)
                else -> DomainResult.failure(AuthError.ServerError)
            }
        } catch (e: IOException) {
            DomainResult.failure(AuthError.NetworkError)
        } catch (e: Exception) {
            DomainResult.failure(AuthError.UnknownError)
        }
    }
    
    override suspend fun logout(): DomainResult<Unit> {
        return try {
            authService.logout()
            // Clear local user data
            userDao.deleteAllUsers()
            DomainResult.success(Unit)
        } catch (e: HttpException) {
            DomainResult.failure(AuthError.ServerError)
        } catch (e: IOException) {
            DomainResult.failure(AuthError.NetworkError)
        } catch (e: Exception) {
            DomainResult.failure(AuthError.UnknownError)
        }
    }
    
    override suspend fun isLoggedIn(): Boolean {
        return userDao.getCurrentUser().map { it != null }.first()
    }
    
    override suspend fun refreshToken(): DomainResult<Unit> {
        return try {
            // TODO: Implement refresh token logic
            DomainResult.success(Unit)
        } catch (e: HttpException) {
            DomainResult.failure(AuthError.ServerError)
        } catch (e: IOException) {
            DomainResult.failure(AuthError.NetworkError)
        } catch (e: Exception) {
            DomainResult.failure(AuthError.UnknownError)
        }
    }
    
    override suspend fun forgotPassword(email: String): DomainResult<Unit> {
        return try {
            val request = ForgotPasswordRequestDto(email)
            authService.forgotPassword(request)
            DomainResult.success(Unit)
        } catch (e: HttpException) {
            when (e.code()) {
                404 -> DomainResult.failure(AuthError.UserNotFound)
                else -> DomainResult.failure(AuthError.ServerError)
            }
        } catch (e: IOException) {
            DomainResult.failure(AuthError.NetworkError)
        } catch (e: Exception) {
            DomainResult.failure(AuthError.UnknownError)
        }
    }
    
    override suspend fun resetPassword(token: String, newPassword: String): DomainResult<Unit> {
        return try {
            val request = ResetPasswordRequestDto(token, newPassword)
            authService.resetPassword(request)
            DomainResult.success(Unit)
        } catch (e: HttpException) {
            when (e.code()) {
                400 -> DomainResult.failure(AuthError.WeakPassword)
                401 -> DomainResult.failure(AuthError.InvalidCredentials)
                else -> DomainResult.failure(AuthError.ServerError)
            }
        } catch (e: IOException) {
            DomainResult.failure(AuthError.NetworkError)
        } catch (e: Exception) {
            DomainResult.failure(AuthError.UnknownError)
        }
    }
}
