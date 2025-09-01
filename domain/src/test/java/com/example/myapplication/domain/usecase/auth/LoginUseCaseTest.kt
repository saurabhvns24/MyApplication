package com.example.myapplication.domain.usecase.auth

import com.example.myapplication.domain.error.AuthError
import com.example.myapplication.domain.model.User
import com.example.myapplication.domain.repository.AuthRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class LoginUseCaseTest {
    
    private lateinit var authRepository: AuthRepository
    private lateinit var loginUseCase: LoginUseCase
    
    @Before
    fun setUp() {
        authRepository = mockk()
        loginUseCase = LoginUseCase(authRepository)
    }
    
    @Test
    fun `login with valid credentials returns success`() = runTest {
        // Given
        val email = "test@example.com"
        val password = "password123"
        val user = User(
            id = "1",
            email = email,
            name = "Test User"
        )
        coEvery { authRepository.login(email, password) } returns Result.success(user)
        
        // When
        val result = loginUseCase(email, password)
        
        // Then
        assertTrue(result.isSuccess)
        assertEquals(user, result.getOrNull())
    }
    
    @Test
    fun `login with blank email returns failure`() = runTest {
        // Given
        val email = ""
        val password = "password123"
        
        // When
        val result = loginUseCase(email, password)
        
        // Then
        assertTrue(result.isFailure)
        assertEquals(AuthError.InvalidCredentials, result.exceptionOrNull())
    }
    
    @Test
    fun `login with blank password returns failure`() = runTest {
        // Given
        val email = "test@example.com"
        val password = ""
        
        // When
        val result = loginUseCase(email, password)
        
        // Then
        assertTrue(result.isFailure)
        assertEquals(AuthError.InvalidCredentials, result.exceptionOrNull())
    }
    
    @Test
    fun `login with invalid email format returns failure`() = runTest {
        // Given
        val email = "invalid-email"
        val password = "password123"
        
        // When
        val result = loginUseCase(email, password)
        
        // Then
        assertTrue(result.isFailure)
        assertEquals(AuthError.InvalidEmail, result.exceptionOrNull())
    }
    
    @Test
    fun `login with repository failure returns failure`() = runTest {
        // Given
        val email = "test@example.com"
        val password = "password123"
        coEvery { authRepository.login(email, password) } returns Result.failure(AuthError.InvalidCredentials)
        
        // When
        val result = loginUseCase(email, password)
        
        // Then
        assertTrue(result.isFailure)
        assertEquals(AuthError.InvalidCredentials, result.exceptionOrNull())
    }
}
