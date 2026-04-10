package com.snapprise.core.model

data class PrintJob(
    val id: String,
    val sessionId: String,
    val filmType: FilmType,
    val printMode: PrintMode = PrintMode.REGULAR,
    val status: PrintJobStatus = PrintJobStatus.QUEUED,
    val copies: Int = 1,
    val createdAt: Long = System.currentTimeMillis(),
    val completedAt: Long? = null
)

enum class PrintJobStatus(val displayName: String) {
    QUEUED(displayName = "Queued"),
    PRINTING(displayName = "Printing"),
    COMPLETED(displayName = "Completed"),
    FAILED(displayName = "Failed"),
    CANCELLED(displayName = "Cancelled")
}
