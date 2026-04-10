package com.snapprise.core.model

data class Photo(
    val id: String,
    val filePath: String,
    val sessionId: String,
    val filterType: FilterType = FilterType.NONE,
    val capturedAt: Long = System.currentTimeMillis()
)
