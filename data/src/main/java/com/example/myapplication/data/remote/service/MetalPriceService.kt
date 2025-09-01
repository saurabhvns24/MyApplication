package com.example.myapplication.data.remote.service

import com.example.myapplication.data.remote.dto.MetalPriceResponseDto
import retrofit2.http.*

interface MetalPriceService {
    
    @GET("metal-prices")
    suspend fun getMetalPrices(): MetalPriceResponseDto
    
    @GET("metal-prices/{metalType}")
    suspend fun getMetalPriceByType(@Path("metalType") metalType: String): MetalPriceResponseDto
    
    @GET("metal-prices/{metalType}/history")
    suspend fun getMetalPriceHistory(
        @Path("metalType") metalType: String,
        @Query("days") days: Int
    ): MetalPriceResponseDto
    
    @POST("metal-prices/refresh")
    suspend fun refreshMetalPrices(): MetalPriceResponseDto
}
