package com.snapprise.core.model

enum class FilterType(val displayName: String) {
    NONE(displayName = "Original"),
    VINTAGE(displayName = "Vintage"),
    BLACK_AND_WHITE(displayName = "B&W"),
    SEPIA(displayName = "Sepia"),
    WARM(displayName = "Warm"),
    COOL(displayName = "Cool"),
    VIVID(displayName = "Vivid"),
    SOFT(displayName = "Soft")
}
