package com.snapprise.core.model

enum class LayoutType(val displayName: String, val photoCount: Int) {
    SINGLE(displayName = "Single", photoCount = 1),
    STACKED_DUO(displayName = "Stacked Duo", photoCount = 2),
    STRIP(displayName = "Strip", photoCount = 4),
    GRID(displayName = "Grid", photoCount = 4),
    SIDE_BY_SIDE(displayName = "Side by Side", photoCount = 2)
}
