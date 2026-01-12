package com.ext.screencapturedetector.internal

import android.os.Handler
import android.os.HandlerThread

internal object ThreadUtils {

    private val handlerThread: HandlerThread by lazy {
        HandlerThread("ScreenshotDetectorThread").apply { start() }
    }

    fun backgroundHandler(): Handler {
        return Handler(handlerThread.looper)
    }
}
