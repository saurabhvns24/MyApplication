package com.example.myapplication.domain.usecase.payment

import com.example.myapplication.domain.error.PaymentError
import com.example.myapplication.domain.model.PaymentResult
import com.example.myapplication.domain.model.DomainResult
import com.example.myapplication.domain.repository.PaymentRepository
import javax.inject.Inject

class VerifyPaymentUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(
        paymentId: String,
        verificationToken: String
    ): DomainResult<PaymentResult> {
        
        if (paymentId.isBlank()) {
            return DomainResult.failure(PaymentError.InvalidPaymentData)
        }
        
        if (verificationToken.isBlank()) {
            return DomainResult.failure(PaymentError.InvalidPaymentData)
        }
        
        return paymentRepository.verifyPayment(paymentId, verificationToken)
    }
    
    suspend fun invokeStatus(paymentId: String): DomainResult<PaymentResult> {
        if (paymentId.isBlank()) {
            return DomainResult.failure(PaymentError.InvalidPaymentData)
        }
        
        return paymentRepository.getPaymentStatus(paymentId)
    }
}
