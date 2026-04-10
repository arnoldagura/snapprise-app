package com.snapprise.domain.repository

import com.snapprise.core.common.AppResult
import com.snapprise.core.model.PrintJob
import com.snapprise.core.model.PrintJobStatus
import kotlinx.coroutines.flow.Flow

interface PrinterRepository {
    fun getPrintQueue(): Flow<List<PrintJob>>
    suspend fun enqueuePrintJob(printJob: PrintJob): AppResult<PrintJob>
    suspend fun cancelPrintJob(jobId: String): AppResult<Unit>
    suspend fun updatePrintJobStatus(jobId: String, status: PrintJobStatus): AppResult<Unit>
    suspend fun getPrintJob(jobId: String): AppResult<PrintJob>
}
