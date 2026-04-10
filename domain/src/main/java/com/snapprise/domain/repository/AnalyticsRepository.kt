package com.snapprise.domain.repository

import com.snapprise.core.common.AppResult

interface AnalyticsRepository {
    suspend fun trackSessionStarted(sessionId: String): AppResult<Unit>
    suspend fun trackSessionCompleted(sessionId: String): AppResult<Unit>
    suspend fun trackPrintCompleted(printJobId: String): AppResult<Unit>
    suspend fun trackPaymentProcessed(sessionId: String, amount: Double): AppResult<Unit>
    suspend fun getSessionCount(fromTimestamp: Long, toTimestamp: Long): AppResult<Int>
    suspend fun getPrintCount(fromTimestamp: Long, toTimestamp: Long): AppResult<Int>
}
