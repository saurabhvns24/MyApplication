package com.example.myapplication.data.remote.service

import com.example.myapplication.data.remote.dto.*
import okhttp3.MultipartBody
import retrofit2.http.*

interface QueryService {
    
    @GET("queries")
    suspend fun getUserQueries(): List<QueryTicketDto>
    
    @GET("queries/{queryId}")
    suspend fun getQueryById(@Path("queryId") queryId: String): QueryTicketDto
    
    @POST("queries")
    suspend fun createQuery(@Body request: CreateQueryRequestDto): QueryTicketDto
    
    @PUT("queries/{queryId}")
    suspend fun updateQuery(
        @Path("queryId") queryId: String,
        @Body request: CreateQueryRequestDto
    ): QueryTicketDto
    
    @DELETE("queries/{queryId}")
    suspend fun deleteQuery(@Path("queryId") queryId: String): Unit
    
    @GET("queries")
    suspend fun getQueriesByStatus(@Query("status") status: String): List<QueryTicketDto>
    
    @Multipart
    @POST("queries/upload-photo")
    suspend fun uploadPhoto(@Part photo: MultipartBody.Part): PhotoUploadResponseDto
}
