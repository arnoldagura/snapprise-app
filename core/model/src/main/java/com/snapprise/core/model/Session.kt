package com.snapprise.core.model

data class Session(
    val id: String,
    val filmType: FilmType,
    val layoutType: LayoutType,
    val photos: List<Photo> = emptyList(),
    val paymentMethod: PaymentMethod? = null,
    val printMode: PrintMode = PrintMode.REGULAR,
    val createdAt: Long = System.currentTimeMillis(),
    val completedAt: Long? = null
)
