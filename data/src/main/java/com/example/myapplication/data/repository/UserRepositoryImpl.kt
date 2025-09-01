package com.example.myapplication.data.repository

import com.example.myapplication.domain.model.User
import com.example.myapplication.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor() : UserRepository {
    
    override fun getUsers(): Flow<List<User>> = flow {
        // TODO: Implement actual data source
        emit(emptyList())
    }
    
    override suspend fun getUserById(id: String): User? {
        // TODO: Implement actual data source
        return null
    }
    
    override suspend fun saveUser(user: User) {
        // TODO: Implement actual data source
    }
    
    override suspend fun deleteUser(id: String) {
        // TODO: Implement actual data source
    }
}
