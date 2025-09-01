package com.example.myapplication.domain.model

data class Address(
    val id: String,
    val userId: String,
    val type: AddressType,
    val streetAddress: String,
    val city: String,
    val state: String,
    val postalCode: String,
    val country: String,
    val isDefault: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

enum class AddressType {
    SHIPPING,
    BILLING,
    BOTH
}
