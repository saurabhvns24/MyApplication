package com.example.myapplication.data.local.dao

import androidx.room.*
import com.example.myapplication.data.local.entity.QueryTicketEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface QueryTicketDao {
    @Query("SELECT * FROM query_tickets WHERE userId = :userId ORDER BY createdAt DESC")
    fun getQueriesByUserId(userId: String): Flow<List<QueryTicketEntity>>
    
    @Query("SELECT * FROM query_tickets WHERE id = :queryId")
    suspend fun getQueryById(queryId: String): QueryTicketEntity?
    
    @Query("SELECT * FROM query_tickets WHERE status = :status ORDER BY createdAt DESC")
    fun getQueriesByStatus(status: String): Flow<List<QueryTicketEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuery(query: QueryTicketEntity)
    
    @Update
    suspend fun updateQuery(query: QueryTicketEntity)
    
    @Delete
    suspend fun deleteQuery(query: QueryTicketEntity)
    
    @Query("DELETE FROM query_tickets WHERE userId = :userId")
    suspend fun deleteQueriesByUserId(userId: String)
}
