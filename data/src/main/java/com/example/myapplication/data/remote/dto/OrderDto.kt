package com.example.myapplication.data.remote.dto

import com.google.gson.annotations.SerializedName

data class OrderDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("user_id")
    val userId: String,
    @SerializedName("items")
    val items: List<OrderItemDto>,
    @SerializedName("total_amount")
    val totalAmount: Double,
    @SerializedName("currency")
    val currency: String,
    @SerializedName("status")
    val status: String,
    @SerializedName("shipping_address")
    val shippingAddress: AddressDto,
    @SerializedName("billing_address")
    val billingAddress: AddressDto,
    @SerializedName("payment_method")
    val paymentMethod: String,
    @SerializedName("tracking_number")
    val trackingNumber: String?,
    @SerializedName("estimated_delivery")
    val estimatedDelivery: Long?,
    @SerializedName("created_at")
    val createdAt: Long,
    @SerializedName("updated_at")
    val updatedAt: Long
)

data class OrderItemDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("product_id")
    val productId: String,
    @SerializedName("product_name")
    val productName: String,
    @SerializedName("quantity")
    val quantity: Int,
    @SerializedName("unit_price")
    val unitPrice: Double,
    @SerializedName("total_price")
    val totalPrice: Double,
    @SerializedName("metal_type")
    val metalType: String?,
    @SerializedName("weight")
    val weight: Double?
)

data class AddressDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("user_id")
    val userId: String,
    @SerializedName("type")
    val type: String,
    @SerializedName("street_address")
    val streetAddress: String,
    @SerializedName("city")
    val city: String,
    @SerializedName("state")
    val state: String,
    @SerializedName("postal_code")
    val postalCode: String,
    @SerializedName("country")
    val country: String,
    @SerializedName("is_default")
    val isDefault: Boolean,
    @SerializedName("created_at")
    val createdAt: Long
)

data class CreateOrderRequestDto(
    @SerializedName("items")
    val items: List<OrderItemDto>,
    @SerializedName("shipping_address")
    val shippingAddress: AddressDto,
    @SerializedName("billing_address")
    val billingAddress: AddressDto,
    @SerializedName("payment_method")
    val paymentMethod: String
)
