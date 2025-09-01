package com.example.myapplication.domain.model

data class MetalPrice(
    val id: String,
    val metalType: MetalType,
    val price: Double,
    val currency: String = "USD",
    val unit: String = "per_gram",
    val lastUpdated: Long = System.currentTimeMillis(),
    val source: String = "API"
)

enum class MetalType {
    GOLD,
    SILVER,
    PLATINUM,
    PALLADIUM,
    COPPER,
    BRONZE
}
