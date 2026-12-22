package dev.freedive

import android.os.Build
import android.view.View

internal fun View.excludeFromContentCaptureCompat(excludeDescendants: Boolean) {
    if (Build.VERSION.SDK_INT >= 30) {
        importantForContentCapture = if (excludeDescendants) {
            View.IMPORTANT_FOR_CONTENT_CAPTURE_NO_EXCLUDE_DESCENDANTS
        } else {
            View.IMPORTANT_FOR_CONTENT_CAPTURE_NO
        }
    }
}
