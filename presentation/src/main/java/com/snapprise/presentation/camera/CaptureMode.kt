package com.snapprise.presentation.camera

enum class CaptureMode(val displayName: String) {
    SINGLE("Single Shot"),
    TIMER_3("Timer 3s"),
    TIMER_5("Timer 5s"),
    TIMER_10("Timer 10s"),
    STRIP("Photo Strip")
}

enum class FlashMode(val displayName: String) {
    OFF("Off"),
    ON("On"),
    AUTO("Auto")
}
