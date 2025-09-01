package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.QueryTicketDao
import com.example.myapplication.data.remote.service.QueryService
import com.example.myapplication.data.remote.dto.*
import com.example.myapplication.domain.error.QueryError
import com.example.myapplication.domain.error.PhotoUploadError
import com.example.myapplication.domain.model.DomainResult
import com.example.myapplication.domain.model.QueryTicket
import com.example.myapplication.domain.model.QueryCategory
import com.example.myapplication.domain.model.QueryPriority
import com.example.myapplication.domain.model.QueryStatus
import com.example.myapplication.domain.repository.QueryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import okhttp3.MultipartBody
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QueryRepositoryImpl @Inject constructor(
    private val queryService: QueryService,
    private val queryTicketDao: QueryTicketDao
) : QueryRepository {
    
    override fun getUserQueries(userId: String): Flow<List<QueryTicket>> {
        return queryTicketDao.getQueriesByUserId(userId).map { entities ->
            entities.map { entity ->
                QueryTicket(
                    id = entity.id,
                    userId = entity.userId,
                    title = entity.title,
                    description = entity.description,
                    category = QueryCategory.valueOf(entity.category),
                    priority = QueryPriority.valueOf(entity.priority),
                    status = QueryStatus.valueOf(entity.status),
                    photoUrls = parsePhotoUrls(entity.photoUrls),
                    assignedTo = entity.assignedTo,
                    createdAt = entity.createdAt,
                    updatedAt = entity.updatedAt,
                    resolvedAt = entity.resolvedAt
                )
            }
        }
    }
    
    override suspend fun getQueryById(queryId: String): DomainResult<QueryTicket> {
        return try {
            val dto = queryService.getQueryById(queryId)
            val query = mapDtoToDomain(dto)
            DomainResult.success(query)
        } catch (e: HttpException) {
            when (e.code()) {
                404 -> DomainResult.failure(QueryError.QueryNotFound)
                401 -> DomainResult.failure(QueryError.UnauthorizedAccess)
                else -> DomainResult.failure(QueryError.ServerError)
            }
        } catch (e: IOException) {
            DomainResult.failure(QueryError.NetworkError)
        } catch (e: Exception) {
            DomainResult.failure(QueryError.UnknownError)
        }
    }
    
    override suspend fun createQuery(query: QueryTicket): DomainResult<QueryTicket> {
        return try {
            val request = CreateQueryRequestDto(
                title = query.title,
                description = query.description,
                category = query.category.name,
                priority = query.priority.name,
                photoUrls = query.photoUrls
            )
            
            val dto = queryService.createQuery(request)
            val createdQuery = mapDtoToDomain(dto)
            
            // Save to local database
            val entity = mapDomainToEntity(createdQuery)
            queryTicketDao.insertQuery(entity)
            
            DomainResult.success(createdQuery)
        } catch (e: HttpException) {
            when (e.code()) {
                400 -> DomainResult.failure(QueryError.InvalidQueryData)
                else -> DomainResult.failure(QueryError.ServerError)
            }
        } catch (e: IOException) {
            DomainResult.failure(QueryError.NetworkError)
        } catch (e: Exception) {
            DomainResult.failure(QueryError.UnknownError)
        }
    }
    
    override suspend fun updateQuery(query: QueryTicket): DomainResult<QueryTicket> {
        return try {
            val request = CreateQueryRequestDto(
                title = query.title,
                description = query.description,
                category = query.category.name,
                priority = query.priority.name,
                photoUrls = query.photoUrls
            )
            
            val dto = queryService.updateQuery(query.id, request)
            val updatedQuery = mapDtoToDomain(dto)
            
            // Update local database
            val entity = mapDomainToEntity(updatedQuery)
            queryTicketDao.updateQuery(entity)
            
            Result.success(updatedQuery)
        } catch (e: HttpException) {
            when (e.code()) {
                404 -> Result.failure(QueryError.QueryNotFound)
                400 -> Result.failure(QueryError.InvalidQueryData)
                else -> Result.failure(QueryError.ServerError)
            }
        } catch (e: IOException) {
            Result.failure(QueryError.NetworkError)
        } catch (e: Exception) {
            Result.failure(QueryError.UnknownError)
        }
    }
    
    override suspend fun deleteQuery(queryId: String): DomainResult<Unit> {
        return try {
            queryService.deleteQuery(queryId)
            // TODO: Remove from local database if needed
            DomainResult.success(Unit)
        } catch (e: HttpException) {
            when (e.code()) {
                404 -> DomainResult.failure(QueryError.QueryNotFound)
                else -> DomainResult.failure(QueryError.ServerError)
            }
        } catch (e: IOException) {
            DomainResult.failure(QueryError.NetworkError)
        } catch (e: Exception) {
            DomainResult.failure(QueryError.UnknownError)
        }
    }
    
    override suspend fun uploadPhoto(imageBytes: ByteArray, fileName: String): DomainResult<String> {
        return try {
            val requestBody = MultipartBody.Part.createFormData(
                "photo",
                fileName,
                okhttp3.RequestBody.create(
                    "image/*".toMediaType(),
                    imageBytes
                )
            )
            
            val response = queryService.uploadPhoto(requestBody)
            DomainResult.success(response.url)
        } catch (e: HttpException) {
            when (e.code()) {
                400 -> DomainResult.failure(PhotoUploadError.InvalidImage)
                413 -> DomainResult.failure(PhotoUploadError.FileTooLarge)
                else -> DomainResult.failure(PhotoUploadError.ServerError)
            }
        } catch (e: IOException) {
            DomainResult.failure(PhotoUploadError.NetworkError)
        } catch (e: Exception) {
            DomainResult.failure(PhotoUploadError.UnknownError)
        }
    }
    
    override suspend fun getQueriesByStatus(status: String): Flow<List<QueryTicket>> {
        return queryTicketDao.getQueriesByStatus(status).map { entities ->
            entities.map { entity ->
                QueryTicket(
                    id = entity.id,
                    userId = entity.userId,
                    title = entity.title,
                    description = entity.description,
                    category = QueryCategory.valueOf(entity.category),
                    priority = QueryPriority.valueOf(entity.priority),
                    status = QueryStatus.valueOf(entity.status),
                    photoUrls = parsePhotoUrls(entity.photoUrls),
                    assignedTo = entity.assignedTo,
                    createdAt = entity.createdAt,
                    updatedAt = entity.updatedAt,
                    resolvedAt = entity.resolvedAt
                )
            }
        }
    }
    
    private fun mapDtoToDomain(dto: QueryTicketDto): QueryTicket {
        return QueryTicket(
            id = dto.id,
            userId = dto.userId,
            title = dto.title,
            description = dto.description,
            category = QueryCategory.valueOf(dto.category),
            priority = QueryPriority.valueOf(dto.priority),
            status = QueryStatus.valueOf(dto.status),
            photoUrls = dto.photoUrls,
            assignedTo = dto.assignedTo,
            createdAt = dto.createdAt,
            updatedAt = dto.updatedAt,
            resolvedAt = dto.resolvedAt
        )
    }
    
    private fun mapDomainToEntity(domain: QueryTicket): com.example.myapplication.data.local.entity.QueryTicketEntity {
        return com.example.myapplication.data.local.entity.QueryTicketEntity(
            id = domain.id,
            userId = domain.userId,
            title = domain.title,
            description = domain.description,
            category = domain.category.name,
            priority = domain.priority.name,
            status = domain.status.name,
            photoUrls = domain.photoUrls.joinToString(","),
            assignedTo = domain.assignedTo,
            createdAt = domain.createdAt,
            updatedAt = domain.updatedAt,
            resolvedAt = domain.resolvedAt
        )
    }
    
    private fun parsePhotoUrls(photoUrlsString: String): List<String> {
        return if (photoUrlsString.isNotEmpty()) {
            photoUrlsString.split(",")
        } else {
            emptyList()
        }
    }
}
