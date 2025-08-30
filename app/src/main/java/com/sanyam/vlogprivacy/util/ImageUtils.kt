package com.sanyam.vlogprivacy.util

import android.graphics.Bitmap
import android.graphics.Rect

object ImageUtils {
    /** Crop safely within bounds. */
    fun safeCrop(src: Bitmap, rect: Rect): Bitmap {
        val r = Rect(
            rect.left.coerceIn(0, src.width),
            rect.top.coerceIn(0, src.height),
            rect.right.coerceIn(0, src.width),
            rect.bottom.coerceIn(0, src.height)
        )
        return Bitmap.createBitmap(src, r.left, r.top, r.width(), r.height())
    }
}
