package com.ext.screencapturedetector

import android.content.Context
import android.database.ContentObserver
import android.os.Build
import android.os.Handler
import android.provider.MediaStore
import android.os.SystemClock
import android.util.Log
import com.ext.screencapturedetector.internal.MediaStoreHelper

internal class ScreenshotObserver(
    handler: Handler,
    private val context: Context,
    private val callback: ScreenshotCallback
) : ContentObserver(handler) {

    private var lastHandledPath: String? = null
    private var lastHandledTime = 0L

    override fun onChange(selfChange: Boolean) {
        super.onChange(selfChange)

        val now = SystemClock.elapsedRealtime()
        if (now - lastHandledTime < 800) return
        lastHandledTime = now

        val screenshotPath = queryLatestImage()

        Log.d("ScreenshotObserver", "Latest image: $screenshotPath")

        if (screenshotPath != null &&
            screenshotPath != lastHandledPath &&
            MediaStoreHelper.isScreenshot(screenshotPath)
        ) {
            lastHandledPath = screenshotPath
            callback.onScreenshotDetected(screenshotPath)
        }
    }

    private fun queryLatestImage(): String? {
        val projection = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arrayOf(
                MediaStore.Images.Media.DISPLAY_NAME,
                MediaStore.Images.Media.RELATIVE_PATH,
                MediaStore.Images.Media.DATE_ADDED
            )
        } else {
            arrayOf(
                MediaStore.Images.Media.DATA,
                MediaStore.Images.Media.DATE_ADDED
            )
        }

        context.contentResolver.query(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            projection,
            null,
            null,
            MediaStore.Images.Media.DATE_ADDED + " DESC"
        )?.use { cursor ->
            if (!cursor.moveToFirst()) return null

            return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                val name =
                    cursor.getString(cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DISPLAY_NAME))
                val relativePath =
                    cursor.getString(cursor.getColumnIndexOrThrow(MediaStore.Images.Media.RELATIVE_PATH))
                "$relativePath$name"
            } else {
                cursor.getString(cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA))
            }
        }

        return null
    }
}
