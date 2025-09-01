package com.example.myapplication.domain.usecase.metalprice

import com.example.myapplication.domain.error.MetalPriceError
import com.example.myapplication.domain.model.MetalPrice
import com.example.myapplication.domain.model.MetalType
import com.example.myapplication.domain.model.DomainResult
import com.example.myapplication.domain.repository.MetalPriceRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FetchMetalPricesUseCase @Inject constructor(
    private val metalPriceRepository: MetalPriceRepository
) {
    operator fun invoke(): Flow<List<MetalPrice>> {
        return metalPriceRepository.getMetalPrices()
    }
    
    suspend fun invokeByType(metalType: MetalType): DomainResult<MetalPrice> {
        return metalPriceRepository.getMetalPriceByType(metalType)
    }
    
    suspend fun invokeRefresh(): DomainResult<List<MetalPrice>> {
        return metalPriceRepository.refreshMetalPrices()
    }
    
    suspend fun invokeLatest(): DomainResult<List<MetalPrice>> {
        return metalPriceRepository.getLatestPrices()
    }
    
    suspend fun invokeHistory(metalType: MetalType, days: Int): DomainResult<List<MetalPrice>> {
        if (days <= 0 || days > 365) {
            return DomainResult.failure(MetalPriceError.InvalidMetalType)
        }
        return metalPriceRepository.getMetalPriceHistory(metalType, days)
    }
}
