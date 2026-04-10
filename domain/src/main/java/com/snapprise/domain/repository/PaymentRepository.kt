package com.snapprise.domain.repository

import com.snapprise.core.common.AppResult
import com.snapprise.core.model.PaymentMethod

interface PaymentRepository {
    suspend fun processPayment(
        sessionId: String,
        amount: Double,
        method: PaymentMethod
    ): AppResult<String>

    suspend fun getPaymentStatus(transactionId: String): AppResult<Boolean>
    suspend fun refundPayment(transactionId: String): AppResult<Unit>
}
