package com.example.myapplication.domain.repository

import com.example.myapplication.domain.error.PaymentError
import com.example.myapplication.domain.model.PaymentResult
import com.example.myapplication.domain.model.PaymentMethod
import com.example.myapplication.domain.model.DomainResult

interface PaymentRepository {
    suspend fun startPayment(
        orderId: String,
        amount: Double,
        currency: String,
        paymentMethod: PaymentMethod,
        paymentDetails: Map<String, String>
    ): DomainResult<PaymentResult>
    
    suspend fun verifyPayment(
        paymentId: String,
        verificationToken: String
    ): DomainResult<PaymentResult>
    
    suspend fun getPaymentStatus(paymentId: String): DomainResult<PaymentResult>
    suspend fun refundPayment(paymentId: String, amount: Double): DomainResult<PaymentResult>
    suspend fun getPaymentHistory(userId: String): DomainResult<List<PaymentResult>>
}
