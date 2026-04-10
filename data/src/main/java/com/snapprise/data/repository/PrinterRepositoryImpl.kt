package com.snapprise.data.repository

import com.snapprise.core.common.AppError
import com.snapprise.core.common.AppResult
import com.snapprise.core.model.PrintJob
import com.snapprise.core.model.PrintJobStatus
import com.snapprise.data.db.dao.PrintJobDao
import com.snapprise.data.db.entity.PrintJobEntity
import com.snapprise.domain.repository.PrinterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PrinterRepositoryImpl @Inject constructor(
    private val printJobDao: PrintJobDao
) : PrinterRepository {

    override fun getPrintQueue(): Flow<List<PrintJob>> =
        printJobDao.getAllPrintJobs().map { entities ->
            entities.map { it.toDomain() }
        }

    override suspend fun enqueuePrintJob(printJob: PrintJob): AppResult<PrintJob> =
        try {
            printJobDao.insertPrintJob(PrintJobEntity.fromDomain(printJob))
            AppResult.Success(printJob)
        } catch (e: Exception) {
            AppResult.Failure(AppError.DatabaseError("Failed to enqueue print job: ${e.message}"))
        }

    override suspend fun cancelPrintJob(jobId: String): AppResult<Unit> =
        try {
            val entity = printJobDao.getPrintJobById(jobId)
            if (entity != null) {
                printJobDao.updatePrintJob(entity.copy(status = PrintJobStatus.CANCELLED.name))
                AppResult.Success(Unit)
            } else {
                AppResult.Failure(AppError.DatabaseError("Print job not found: $jobId"))
            }
        } catch (e: Exception) {
            AppResult.Failure(AppError.DatabaseError("Failed to cancel print job: ${e.message}"))
        }

    override suspend fun updatePrintJobStatus(
        jobId: String,
        status: PrintJobStatus
    ): AppResult<Unit> =
        try {
            val entity = printJobDao.getPrintJobById(jobId)
            if (entity != null) {
                val completedAt = if (status == PrintJobStatus.COMPLETED) {
                    System.currentTimeMillis()
                } else {
                    entity.completedAt
                }
                printJobDao.updatePrintJob(
                    entity.copy(status = status.name, completedAt = completedAt)
                )
                AppResult.Success(Unit)
            } else {
                AppResult.Failure(AppError.DatabaseError("Print job not found: $jobId"))
            }
        } catch (e: Exception) {
            AppResult.Failure(AppError.DatabaseError("Failed to update print job: ${e.message}"))
        }

    override suspend fun getPrintJob(jobId: String): AppResult<PrintJob> =
        try {
            val entity = printJobDao.getPrintJobById(jobId)
            if (entity != null) {
                AppResult.Success(entity.toDomain())
            } else {
                AppResult.Failure(AppError.DatabaseError("Print job not found: $jobId"))
            }
        } catch (e: Exception) {
            AppResult.Failure(AppError.DatabaseError("Failed to get print job: ${e.message}"))
        }
}
