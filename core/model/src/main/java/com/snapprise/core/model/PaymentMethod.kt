package com.snapprise.core.model

enum class PaymentMethod(val displayName: String) {
    CASH(displayName = "Cash"),
    CARD(displayName = "Card"),
    QR_CODE(displayName = "QR Code"),
    FREE(displayName = "Free")
}
