package com.example.myapplication.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PaymentResultDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("order_id")
    val orderId: String,
    @SerializedName("user_id")
    val userId: String,
    @SerializedName("amount")
    val amount: Double,
    @SerializedName("currency")
    val currency: String,
    @SerializedName("status")
    val status: String,
    @SerializedName("payment_method")
    val paymentMethod: String,
    @SerializedName("transaction_id")
    val transactionId: String?,
    @SerializedName("gateway_response")
    val gatewayResponse: String?,
    @SerializedName("error_message")
    val errorMessage: String?,
    @SerializedName("processed_at")
    val processedAt: Long
)

data class StartPaymentRequestDto(
    @SerializedName("order_id")
    val orderId: String,
    @SerializedName("amount")
    val amount: Double,
    @SerializedName("currency")
    val currency: String,
    @SerializedName("payment_method")
    val paymentMethod: String,
    @SerializedName("payment_details")
    val paymentDetails: Map<String, String>
)

data class VerifyPaymentRequestDto(
    @SerializedName("payment_id")
    val paymentId: String,
    @SerializedName("verification_token")
    val verificationToken: String
)

data class RefundPaymentRequestDto(
    @SerializedName("payment_id")
    val paymentId: String,
    @SerializedName("amount")
    val amount: Double
)
