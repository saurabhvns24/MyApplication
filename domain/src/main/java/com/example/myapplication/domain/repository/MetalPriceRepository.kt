package com.example.myapplication.domain.repository

import com.example.myapplication.domain.error.MetalPriceError
import com.example.myapplication.domain.model.MetalPrice
import com.example.myapplication.domain.model.MetalType
import com.example.myapplication.domain.model.DomainResult
import kotlinx.coroutines.flow.Flow

interface MetalPriceRepository {
    fun getMetalPrices(): Flow<List<MetalPrice>>
    suspend fun getMetalPriceByType(metalType: MetalType): DomainResult<MetalPrice>
    suspend fun refreshMetalPrices(): DomainResult<List<MetalPrice>>
    suspend fun getMetalPriceHistory(metalType: MetalType, days: Int): DomainResult<List<MetalPrice>>
    suspend fun getLatestPrices(): DomainResult<List<MetalPrice>>
}
