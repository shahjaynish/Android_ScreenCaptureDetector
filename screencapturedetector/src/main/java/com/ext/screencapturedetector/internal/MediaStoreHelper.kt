package com.ext.screencapturedetector.internal

import java.util.Locale

internal object MediaStoreHelper {

    private val KEYWORDS = listOf(
        "screenshot",
        "screen_shot",
        "screen-shot",
        "screen shot",
        "screencapture",
        "screen_capture"
    )

    fun isScreenshot(path: String?): Boolean {
        if (path.isNullOrEmpty()) return false
        val lower = path.lowercase(Locale.getDefault())
        return KEYWORDS.any { lower.contains(it) }
    }
}
