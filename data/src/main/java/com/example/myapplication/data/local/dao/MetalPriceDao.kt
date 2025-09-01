package com.example.myapplication.data.local.dao

import androidx.room.*
import com.example.myapplication.data.local.entity.MetalPriceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MetalPriceDao {
    @Query("SELECT * FROM metal_prices")
    fun getAllMetalPrices(): Flow<List<MetalPriceEntity>>
    
    @Query("SELECT * FROM metal_prices WHERE metalType = :metalType ORDER BY lastUpdated DESC LIMIT 1")
    suspend fun getLatestPriceByType(metalType: String): MetalPriceEntity?
    
    @Query("SELECT * FROM metal_prices WHERE metalType = :metalType ORDER BY lastUpdated DESC LIMIT :limit")
    suspend fun getPriceHistoryByType(metalType: String, limit: Int): List<MetalPriceEntity>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMetalPrice(metalPrice: MetalPriceEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMetalPrices(metalPrices: List<MetalPriceEntity>)
    
    @Query("DELETE FROM metal_prices WHERE metalType = :metalType")
    suspend fun deletePricesByType(metalType: String)
    
    @Query("DELETE FROM metal_prices")
    suspend fun deleteAllPrices()
}
