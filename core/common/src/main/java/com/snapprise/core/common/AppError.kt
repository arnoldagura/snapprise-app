package com.snapprise.core.common

sealed interface AppError {
    val message: String

    data class PrinterError(override val message: String) : AppError
    data class CameraError(override val message: String) : AppError
    data class BluetoothError(override val message: String) : AppError
    data class StorageError(override val message: String) : AppError
    data class PaymentError(override val message: String) : AppError
    data class NetworkError(override val message: String) : AppError
    data class DatabaseError(override val message: String) : AppError
    data class UnknownError(override val message: String) : AppError
}
