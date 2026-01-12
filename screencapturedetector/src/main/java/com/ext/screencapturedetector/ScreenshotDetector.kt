package com.ext.screencapturedetector

import android.content.Context
import android.database.ContentObserver
import android.provider.MediaStore
import android.util.Log
import com.ext.screencapturedetector.internal.ThreadUtils

class ScreenshotDetector(
    context: Context,
    private val callback: ScreenshotCallback
) {

    private val appContext: Context = context.applicationContext
    private var observer: ContentObserver? = null

    fun start() {
        if (observer != null) return

        observer = ScreenshotObserver(
            ThreadUtils.backgroundHandler(),
            appContext,
            callback
        )

        appContext.contentResolver.registerContentObserver(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            true,
            observer!!
        )

        Log.d("ScreenshotDetector", "Observer registered")
    }


    fun stop() {
        observer?.let {
            appContext.contentResolver.unregisterContentObserver(it)
        }
        observer = null
    }
}
