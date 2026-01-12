package com.ext.screencapturedetector

fun interface ScreenshotCallback {
    fun onScreenshotDetected(path: String?)
}
