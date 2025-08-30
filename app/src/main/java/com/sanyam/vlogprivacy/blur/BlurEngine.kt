package com.sanyam.vlogprivacy.blur

import android.graphics.Bitmap
import android.graphics.Rect

/**
 * swap in OpenCV-based ROI blur later.
 */
class BlurEngine {
    fun applySelectiveBlur(source: Bitmap, regions: List<Rect>): Bitmap {
        // Return original for now
        return source
    }
}
