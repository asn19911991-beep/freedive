package dev.freedive

import android.os.Build
import android.view.View

/** Applies content-capture exclusions only on Android versions that support them. */
internal fun View.excludeFromContentCaptureCompat(excludeDescendants: Boolean) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        importantForContentCapture = if (excludeDescendants) {
            View.IMPORTANT_FOR_CONTENT_CAPTURE_NO_EXCLUDE_DESCENDANTS
        } else {
            View.IMPORTANT_FOR_CONTENT_CAPTURE_NO
        }
    }
}
