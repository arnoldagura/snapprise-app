package com.snapprise.presentation.camera

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CameraViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(CameraState())
    val state: StateFlow<CameraState> = _state.asStateFlow()

    private var countdownJob: Job? = null

    fun setCaptureMode(mode: CaptureMode) {
        _state.update { it.copy(captureMode = mode) }
    }

    fun toggleCamera() {
        _state.update { it.copy(useFrontCamera = !it.useFrontCamera) }
    }

    fun cycleFlash() {
        _state.update { current ->
            val nextFlash = when (current.flashMode) {
                FlashMode.OFF -> FlashMode.ON
                FlashMode.ON -> FlashMode.AUTO
                FlashMode.AUTO -> FlashMode.OFF
            }
            current.copy(flashMode = nextFlash)
        }
    }

    fun onCameraReady() {
        _state.update { it.copy(isCameraReady = true) }
    }

    fun startCapture(onTriggerShutter: () -> Unit) {
        val currentState = _state.value

        if (currentState.hasTimer) {
            startCountdown(currentState.timerSeconds, onTriggerShutter)
        } else {
            triggerShutter(onTriggerShutter)
        }
    }

    private fun startCountdown(seconds: Int, onTriggerShutter: () -> Unit) {
        countdownJob?.cancel()
        countdownJob = viewModelScope.launch {
            _state.update { it.copy(isCountingDown = true, countdownValue = seconds) }

            for (i in seconds downTo 1) {
                _state.update { it.copy(countdownValue = i) }
                delay(1000L)
            }

            _state.update { it.copy(countdownValue = 0) }
            delay(300L)
            _state.update { it.copy(isCountingDown = false) }

            triggerShutter(onTriggerShutter)
        }
    }

    private fun triggerShutter(onTriggerShutter: () -> Unit) {
        viewModelScope.launch {
            _state.update { it.copy(showShutterFlash = true) }
            onTriggerShutter()
            delay(150L)
            _state.update { it.copy(showShutterFlash = false) }
        }
    }

    fun onPhotoCaptured(uri: Uri) {
        _state.update { current ->
            val updatedPhotos = current.capturedPhotos + uri
            val newStripIndex = current.stripShotIndex + 1

            if (current.captureMode == CaptureMode.STRIP && newStripIndex < current.stripTotalShots) {
                current.copy(
                    capturedPhotos = updatedPhotos,
                    stripShotIndex = newStripIndex
                )
            } else {
                current.copy(
                    capturedPhotos = updatedPhotos,
                    stripShotIndex = newStripIndex,
                    isPreviewMode = true,
                    previewPhotoIndex = 0
                )
            }
        }

        val state = _state.value
        if (state.captureMode == CaptureMode.STRIP && !state.isStripComplete) {
            viewModelScope.launch {
                delay(1500L)
                startCountdown(3) {}
            }
        }
    }

    fun showPreviewPhoto(index: Int) {
        _state.update { it.copy(previewPhotoIndex = index) }
    }

    fun retakePhoto(index: Int) {
        _state.update { current ->
            val updatedPhotos = current.capturedPhotos.toMutableList().apply {
                removeAt(index)
            }
            if (current.captureMode == CaptureMode.STRIP) {
                current.copy(
                    capturedPhotos = updatedPhotos,
                    stripShotIndex = updatedPhotos.size,
                    isPreviewMode = false
                )
            } else {
                current.copy(
                    capturedPhotos = updatedPhotos,
                    isPreviewMode = false
                )
            }
        }
    }

    fun retakeAll() {
        _state.update {
            it.copy(
                capturedPhotos = emptyList(),
                stripShotIndex = 0,
                isPreviewMode = false,
                previewPhotoIndex = 0
            )
        }
    }

    fun cancelCountdown() {
        countdownJob?.cancel()
        _state.update { it.copy(isCountingDown = false, countdownValue = 0) }
    }

    override fun onCleared() {
        super.onCleared()
        countdownJob?.cancel()
    }
}
