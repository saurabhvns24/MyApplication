package com.example.myapplication.data.remote.dto

import com.google.gson.annotations.SerializedName

data class MetalPriceDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("metal_type")
    val metalType: String,
    @SerializedName("price")
    val price: Double,
    @SerializedName("currency")
    val currency: String,
    @SerializedName("unit")
    val unit: String,
    @SerializedName("last_updated")
    val lastUpdated: Long,
    @SerializedName("source")
    val source: String
)

data class MetalPriceResponseDto(
    @SerializedName("prices")
    val prices: List<MetalPriceDto>,
    @SerializedName("timestamp")
    val timestamp: Long
)
