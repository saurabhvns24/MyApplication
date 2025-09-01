package com.example.myapplication.domain.usecase

import com.example.myapplication.domain.model.User
import com.example.myapplication.domain.repository.UserRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class GetUsersUseCaseTest {
    
    private lateinit var userRepository: UserRepository
    private lateinit var getUsersUseCase: GetUsersUseCase
    
    @Before
    fun setUp() {
        userRepository = mockk()
        getUsersUseCase = GetUsersUseCase(userRepository)
    }
    
    @Test
    fun `invoke returns users from repository`() = runTest {
        // Given
        val users = listOf(
            User("1", "John Doe", "john@example.com"),
            User("2", "Jane Smith", "jane@example.com")
        )
        coEvery { userRepository.getUsers() } returns flowOf(users)
        
        // When
        val result = getUsersUseCase()
        
        // Then
        result.collect { userList ->
            assertEquals(users, userList)
        }
    }
}
