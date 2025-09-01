package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey
    val id: String,
    val userId: String,
    val items: String, // JSON array as string
    val totalAmount: Double,
    val currency: String,
    val status: String, // OrderStatus enum as string
    val shippingAddressId: String,
    val billingAddressId: String,
    val paymentMethod: String, // PaymentMethod enum as string
    val trackingNumber: String?,
    val estimatedDelivery: Long?,
    val createdAt: Long,
    val updatedAt: Long
)
