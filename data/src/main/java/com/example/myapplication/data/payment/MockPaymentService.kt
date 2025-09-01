package com.example.myapplication.data.payment

import com.example.myapplication.domain.model.PaymentMethod
import com.example.myapplication.domain.model.PaymentResult
import com.example.myapplication.domain.model.PaymentStatus
import kotlinx.coroutines.delay
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockPaymentService @Inject constructor() {
    
    suspend fun startPayment(
        orderId: String,
        amount: Double,
        currency: String,
        paymentMethod: PaymentMethod,
        paymentDetails: Map<String, String>
    ): PaymentResult {
        // Simulate network delay
        delay(1000)
        
        val paymentId = UUID.randomUUID().toString()
        val transactionId = UUID.randomUUID().toString()
        
        // Simulate payment processing
        val isSuccess = when (paymentMethod) {
            PaymentMethod.CREDIT_CARD, PaymentMethod.DEBIT_CARD -> {
                val cardNumber = paymentDetails["cardNumber"] ?: ""
                val cvv = paymentDetails["cvv"] ?: ""
                // Simulate card validation
                cardNumber.length == 16 && cvv.length == 3
            }
            PaymentMethod.BANK_TRANSFER -> {
                val accountNumber = paymentDetails["accountNumber"] ?: ""
                val routingNumber = paymentDetails["routingNumber"] ?: ""
                accountNumber.isNotEmpty() && routingNumber.isNotEmpty()
            }
            PaymentMethod.DIGITAL_WALLET -> {
                val walletId = paymentDetails["walletId"] ?: ""
                walletId.isNotEmpty()
            }
            PaymentMethod.CASH_ON_DELIVERY -> true
        }
        
        return PaymentResult(
            id = paymentId,
            orderId = orderId,
            userId = "", // Will be set by repository
            amount = amount,
            currency = currency,
            status = if (isSuccess) PaymentStatus.SUCCESS else PaymentStatus.FAILED,
            paymentMethod = paymentMethod,
            transactionId = if (isSuccess) transactionId else null,
            gatewayResponse = if (isSuccess) "Payment processed successfully" else "Payment failed",
            errorMessage = if (!isSuccess) "Invalid payment details" else null,
            processedAt = System.currentTimeMillis()
        )
    }
    
    suspend fun verifyPayment(
        paymentId: String,
        verificationToken: String
    ): PaymentResult {
        delay(500)
        
        // Simulate verification
        val isValid = verificationToken.length >= 10
        
        return PaymentResult(
            id = paymentId,
            orderId = "", // Will be set by repository
            userId = "", // Will be set by repository
            amount = 0.0, // Will be set by repository
            currency = "", // Will be set by repository
            status = if (isValid) PaymentStatus.SUCCESS else PaymentStatus.FAILED,
            paymentMethod = PaymentMethod.CREDIT_CARD, // Will be set by repository
            transactionId = if (isValid) UUID.randomUUID().toString() else null,
            gatewayResponse = if (isValid) "Payment verified successfully" else "Verification failed",
            errorMessage = if (!isValid) "Invalid verification token" else null,
            processedAt = System.currentTimeMillis()
        )
    }
    
    suspend fun getPaymentStatus(paymentId: String): PaymentResult {
        delay(300)
        
        // Simulate status check
        return PaymentResult(
            id = paymentId,
            orderId = "", // Will be set by repository
            userId = "", // Will be set by repository
            amount = 0.0, // Will be set by repository
            currency = "", // Will be set by repository
            status = PaymentStatus.SUCCESS,
            paymentMethod = PaymentMethod.CREDIT_CARD, // Will be set by repository
            transactionId = UUID.randomUUID().toString(),
            gatewayResponse = "Payment status retrieved",
            errorMessage = null,
            processedAt = System.currentTimeMillis()
        )
    }
    
    suspend fun refundPayment(paymentId: String, amount: Double): PaymentResult {
        delay(800)
        
        return PaymentResult(
            id = paymentId,
            orderId = "", // Will be set by repository
            userId = "", // Will be set by repository
            amount = amount,
            currency = "", // Will be set by repository
            status = PaymentStatus.REFUNDED,
            paymentMethod = PaymentMethod.CREDIT_CARD, // Will be set by repository
            transactionId = UUID.randomUUID().toString(),
            gatewayResponse = "Refund processed successfully",
            errorMessage = null,
            processedAt = System.currentTimeMillis()
        )
    }
}
