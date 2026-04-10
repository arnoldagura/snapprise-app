package com.snapprise.core.model

enum class FilmType(
    val widthMm: Int,
    val heightMm: Int,
    val displayName: String
) {
    MINI(widthMm = 54, heightMm = 86, displayName = "Mini"),
    SQUARE(widthMm = 62, heightMm = 62, displayName = "Square"),
    WIDE(widthMm = 86, heightMm = 108, displayName = "Wide")
}
