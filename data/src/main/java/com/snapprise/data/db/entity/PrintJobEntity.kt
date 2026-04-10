package com.snapprise.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.snapprise.core.model.FilmType
import com.snapprise.core.model.PrintJob
import com.snapprise.core.model.PrintJobStatus
import com.snapprise.core.model.PrintMode

@Entity(tableName = "print_jobs")
data class PrintJobEntity(
    @PrimaryKey val id: String,
    val sessionId: String,
    val filmType: String,
    val printMode: String,
    val status: String,
    val copies: Int,
    val createdAt: Long,
    val completedAt: Long?
) {
    fun toDomain(): PrintJob = PrintJob(
        id = id,
        sessionId = sessionId,
        filmType = FilmType.valueOf(filmType),
        printMode = PrintMode.valueOf(printMode),
        status = PrintJobStatus.valueOf(status),
        copies = copies,
        createdAt = createdAt,
        completedAt = completedAt
    )

    companion object {
        fun fromDomain(printJob: PrintJob): PrintJobEntity = PrintJobEntity(
            id = printJob.id,
            sessionId = printJob.sessionId,
            filmType = printJob.filmType.name,
            printMode = printJob.printMode.name,
            status = printJob.status.name,
            copies = printJob.copies,
            createdAt = printJob.createdAt,
            completedAt = printJob.completedAt
        )
    }
}
