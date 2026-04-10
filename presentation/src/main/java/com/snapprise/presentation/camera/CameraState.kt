package com.snapprise.presentation.camera

import android.net.Uri

data class CameraState(
    val captureMode: CaptureMode = CaptureMode.SINGLE,
    val flashMode: FlashMode = FlashMode.OFF,
    val useFrontCamera: Boolean = true,
    val isCountingDown: Boolean = false,
    val countdownValue: Int = 0,
    val showShutterFlash: Boolean = false,
    val capturedPhotos: List<Uri> = emptyList(),
    val stripShotIndex: Int = 0,
    val stripTotalShots: Int = 4,
    val isPreviewMode: Boolean = false,
    val previewPhotoIndex: Int = 0,
    val isCameraReady: Boolean = false
) {
    val isStripComplete: Boolean
        get() = captureMode == CaptureMode.STRIP && stripShotIndex >= stripTotalShots

    val timerSeconds: Int
        get() = when (captureMode) {
            CaptureMode.TIMER_3 -> 3
            CaptureMode.TIMER_5 -> 5
            CaptureMode.TIMER_10 -> 10
            CaptureMode.STRIP -> 3
            else -> 0
        }

    val hasTimer: Boolean
        get() = captureMode != CaptureMode.SINGLE
}
