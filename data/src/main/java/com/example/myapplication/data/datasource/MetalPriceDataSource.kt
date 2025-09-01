package com.example.myapplication.data.datasource

import com.example.myapplication.domain.model.MetalPrice
import com.example.myapplication.domain.model.MetalType
import kotlinx.coroutines.delay
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MetalPriceDataSource @Inject constructor() {
    
    private val mockPrices = mapOf(
        MetalType.GOLD to 65.50,
        MetalType.SILVER to 0.85,
        MetalType.PLATINUM to 28.75,
        MetalType.PALLADIUM to 45.20,
        MetalType.COPPER to 0.0085,
        MetalType.BRONZE to 0.0065
    )
    
    suspend fun fetchMetalPrices(): List<MetalPrice> {
        // Simulate network delay
        delay(500)
        
        return mockPrices.map { (metalType, price) ->
            MetalPrice(
                id = UUID.randomUUID().toString(),
                metalType = metalType,
                price = price,
                currency = "USD",
                unit = "per_gram",
                lastUpdated = System.currentTimeMillis(),
                source = "MOCK_API"
            )
        }
    }
    
    suspend fun fetchMetalPriceByType(metalType: MetalType): MetalPrice {
        delay(300)
        
        val price = mockPrices[metalType] ?: 0.0
        return MetalPrice(
            id = UUID.randomUUID().toString(),
            metalType = metalType,
            price = price,
            currency = "USD",
            unit = "per_gram",
            lastUpdated = System.currentTimeMillis(),
            source = "MOCK_API"
        )
    }
    
    suspend fun fetchMetalPriceHistory(metalType: MetalType, days: Int): List<MetalPrice> {
        delay(400)
        
        val basePrice = mockPrices[metalType] ?: 0.0
        val prices = mutableListOf<MetalPrice>()
        
        for (i in days downTo 0) {
            val timestamp = System.currentTimeMillis() - (i * 24 * 60 * 60 * 1000L)
            val priceVariation = (Math.random() - 0.5) * 0.1 // ±5% variation
            val price = basePrice * (1 + priceVariation)
            
            prices.add(
                MetalPrice(
                    id = UUID.randomUUID().toString(),
                    metalType = metalType,
                    price = price,
                    currency = "USD",
                    unit = "per_gram",
                    lastUpdated = timestamp,
                    source = "MOCK_API"
                )
            )
        }
        
        return prices
    }
}

// TODO: Implement IBJA integration
// This interface provides a clear seam for integrating with IBJA API
interface IBJAMetalPriceService {
    suspend fun fetchLivePrices(): List<MetalPrice>
    suspend fun fetchHistoricalPrices(metalType: MetalType, days: Int): List<MetalPrice>
    suspend fun fetchPriceByType(metalType: MetalType): MetalPrice
}

// Example IBJA implementation (to be implemented later)
class IBJAMetalPriceDataSource @Inject constructor() : IBJAMetalPriceService {
    
    override suspend fun fetchLivePrices(): List<MetalPrice> {
        // TODO: Implement IBJA API integration
        // This would make actual HTTP calls to IBJA API
        throw NotImplementedError("IBJA integration not yet implemented")
    }
    
    override suspend fun fetchHistoricalPrices(metalType: MetalType, days: Int): List<MetalPrice> {
        // TODO: Implement IBJA historical data API
        throw NotImplementedError("IBJA historical data not yet implemented")
    }
    
    override suspend fun fetchPriceByType(metalType: MetalType): MetalPrice {
        // TODO: Implement IBJA single price API
        throw NotImplementedError("IBJA single price not yet implemented")
    }
}
