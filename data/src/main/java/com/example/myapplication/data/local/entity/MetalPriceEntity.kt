package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "metal_prices")
data class MetalPriceEntity(
    @PrimaryKey
    val id: String,
    val metalType: String, // MetalType enum as string
    val price: Double,
    val currency: String,
    val unit: String,
    val lastUpdated: Long,
    val source: String
)
