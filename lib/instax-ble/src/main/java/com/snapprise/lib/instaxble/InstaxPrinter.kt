package com.snapprise.lib.instaxble

/**
 * Standalone Instax BLE protocol handler.
 * Manages Bluetooth Low Energy communication with Fujifilm Instax printers.
 *
 * This module is designed to be self-contained with no dependencies on the
 * rest of the application, enabling reuse across projects.
 */
class InstaxPrinter {

    enum class ConnectionState {
        DISCONNECTED,
        SCANNING,
        CONNECTING,
        CONNECTED,
        READY
    }

    enum class PrinterModel(val displayName: String) {
        MINI_LINK_2(displayName = "Instax Mini Link 2"),
        MINI_LINK_3(displayName = "Instax Mini Link 3"),
        SQUARE_LINK(displayName = "Instax Square Link"),
        WIDE_LINK(displayName = "Instax Wide Link")
    }

    var connectionState: ConnectionState = ConnectionState.DISCONNECTED
        private set

    var printerModel: PrinterModel? = null
        private set

    var batteryLevel: Int = -1
        private set

    var remainingFilm: Int = -1
        private set

    // TODO: Implement BLE scanning, connection, and print protocol
}
