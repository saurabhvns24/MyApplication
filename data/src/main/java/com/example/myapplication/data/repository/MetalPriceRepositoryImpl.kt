package com.example.myapplication.data.repository

import com.example.myapplication.data.datasource.MetalPriceDataSource
import com.example.myapplication.data.local.dao.MetalPriceDao
import com.example.myapplication.data.mapper.MetalPriceMapper
import com.example.myapplication.data.remote.service.MetalPriceService
import com.example.myapplication.domain.error.MetalPriceError
import com.example.myapplication.domain.model.DomainResult
import com.example.myapplication.domain.model.MetalPrice
import com.example.myapplication.domain.model.MetalType
import com.example.myapplication.domain.repository.MetalPriceRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MetalPriceRepositoryImpl @Inject constructor(
    private val metalPriceService: MetalPriceService,
    private val metalPriceDao: MetalPriceDao,
    private val metalPriceMapper: MetalPriceMapper,
    private val metalPriceDataSource: MetalPriceDataSource
) : MetalPriceRepository {
    
    override fun getMetalPrices(): Flow<List<MetalPrice>> {
        return metalPriceDao.getAllMetalPrices().map { entities ->
            entities.map { metalPriceMapper.mapToDomain(it) }
        }
    }
    
    override suspend fun getMetalPriceByType(metalType: MetalType): DomainResult<MetalPrice> {
        return try {
            // Try to get from local database first
            val localPrice = metalPriceDao.getLatestPriceByType(metalType.name)
            if (localPrice != null) {
                return DomainResult.success(metalPriceMapper.mapToDomain(localPrice))
            }
            
            // If not in local database, fetch from remote
            val response = metalPriceService.getMetalPriceByType(metalType.name)
            val remotePrice = response.prices.firstOrNull { it.metalType == metalType.name }
            
            if (remotePrice != null) {
                val domainPrice = metalPriceMapper.mapToDomain(remotePrice)
                val entity = metalPriceMapper.mapToEntity(domainPrice)
                metalPriceDao.insertMetalPrice(entity)
                DomainResult.success(domainPrice)
            } else {
                DomainResult.failure(MetalPriceError.PriceNotFound)
            }
        } catch (e: HttpException) {
            DomainResult.failure(MetalPriceError.ServerError)
        } catch (e: IOException) {
            DomainResult.failure(MetalPriceError.NetworkError)
        } catch (e: Exception) {
            DomainResult.failure(MetalPriceError.UnknownError)
        }
    }
    
    override suspend fun refreshMetalPrices(): DomainResult<List<MetalPrice>> {
        return try {
            // Use mock data source for now (can be replaced with IBJA later)
            val prices = metalPriceDataSource.fetchMetalPrices()
            
            // Save to local database
            val entities = prices.map { metalPriceMapper.mapToEntity(it) }
            metalPriceDao.insertMetalPrices(entities)
            
            DomainResult.success(prices)
        } catch (e: Exception) {
            DomainResult.failure(MetalPriceError.UnknownError)
        }
    }
    
    override suspend fun getMetalPriceHistory(metalType: MetalType, days: Int): DomainResult<List<MetalPrice>> {
        return try {
            if (days <= 0 || days > 365) {
                return DomainResult.failure(MetalPriceError.InvalidMetalType)
            }
            
            // Use mock data source for now
            val prices = metalPriceDataSource.fetchMetalPriceHistory(metalType, days)
            
            // Save to local database
            val entities = prices.map { metalPriceMapper.mapToEntity(it) }
            metalPriceDao.insertMetalPrices(entities)
            
            DomainResult.success(prices)
        } catch (e: Exception) {
            DomainResult.failure(MetalPriceError.UnknownError)
        }
    }
    
    override suspend fun getLatestPrices(): DomainResult<List<MetalPrice>> {
        return try {
            // Use mock data source for now
            val prices = metalPriceDataSource.fetchMetalPrices()
            
            // Save to local database
            val entities = prices.map { metalPriceMapper.mapToEntity(it) }
            metalPriceDao.insertMetalPrices(entities)
            
            DomainResult.success(prices)
        } catch (e: Exception) {
            DomainResult.failure(MetalPriceError.UnknownError)
        }
    }
}
