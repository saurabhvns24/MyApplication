package com.example.myapplication.domain.repository

import com.example.myapplication.domain.error.QueryError
import com.example.myapplication.domain.error.PhotoUploadError
import com.example.myapplication.domain.model.QueryTicket
import com.example.myapplication.domain.model.DomainResult
import kotlinx.coroutines.flow.Flow

interface QueryRepository {
    fun getUserQueries(userId: String): Flow<List<QueryTicket>>
    suspend fun getQueryById(queryId: String): DomainResult<QueryTicket>
    suspend fun createQuery(query: QueryTicket): DomainResult<QueryTicket>
    suspend fun updateQuery(query: QueryTicket): DomainResult<QueryTicket>
    suspend fun deleteQuery(queryId: String): DomainResult<Unit>
    suspend fun uploadPhoto(imageBytes: ByteArray, fileName: String): DomainResult<String>
    suspend fun getQueriesByStatus(status: String): Flow<List<QueryTicket>>
}
