package com.example.myapplication.domain.model

data class PaymentResult(
    val id: String,
    val orderId: String,
    val userId: String,
    val amount: Double,
    val currency: String,
    val status: PaymentStatus,
    val paymentMethod: PaymentMethod,
    val transactionId: String? = null,
    val gatewayResponse: String? = null,
    val errorMessage: String? = null,
    val processedAt: Long = System.currentTimeMillis()
)

enum class PaymentStatus {
    PENDING,
    PROCESSING,
    SUCCESS,
    FAILED,
    CANCELLED,
    REFUNDED
}
