package com.example.myapplication.domain.usecase.payment

import com.example.myapplication.domain.error.PaymentError
import com.example.myapplication.domain.model.PaymentResult
import com.example.myapplication.domain.model.PaymentMethod
import com.example.myapplication.domain.model.DomainResult
import com.example.myapplication.domain.repository.PaymentRepository
import javax.inject.Inject

class StartPaymentUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(
        orderId: String,
        amount: Double,
        currency: String,
        paymentMethod: PaymentMethod,
        paymentDetails: Map<String, String>
    ): DomainResult<PaymentResult> {
        
        if (orderId.isBlank()) {
            return DomainResult.failure(PaymentError.InvalidPaymentData)
        }
        
        if (amount <= 0) {
            return DomainResult.failure(PaymentError.InvalidPaymentData)
        }
        
        if (currency.isBlank()) {
            return DomainResult.failure(PaymentError.InvalidPaymentData)
        }
        
        if (!isValidPaymentDetails(paymentMethod, paymentDetails)) {
            return DomainResult.failure(PaymentError.InvalidPaymentData)
        }
        
        return paymentRepository.startPayment(
            orderId = orderId,
            amount = amount,
            currency = currency,
            paymentMethod = paymentMethod,
            paymentDetails = paymentDetails
        )
    }
    
    private fun isValidPaymentDetails(
        paymentMethod: PaymentMethod,
        paymentDetails: Map<String, String>
    ): Boolean {
        return when (paymentMethod) {
            PaymentMethod.CREDIT_CARD, PaymentMethod.DEBIT_CARD -> {
                paymentDetails.containsKey("cardNumber") &&
                paymentDetails.containsKey("expiryDate") &&
                paymentDetails.containsKey("cvv")
            }
            PaymentMethod.BANK_TRANSFER -> {
                paymentDetails.containsKey("accountNumber") &&
                paymentDetails.containsKey("routingNumber")
            }
            PaymentMethod.DIGITAL_WALLET -> {
                paymentDetails.containsKey("walletId")
            }
            PaymentMethod.CASH_ON_DELIVERY -> {
                true // No additional details required
            }
        }
    }
}
