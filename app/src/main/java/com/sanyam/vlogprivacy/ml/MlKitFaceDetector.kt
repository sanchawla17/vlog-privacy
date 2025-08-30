package com.sanyam.vlogprivacy.ml

import android.graphics.Rect
import androidx.camera.core.ImageProxy


class MlKitFaceDetector {
    data class FaceBox(val rect: Rect, val trackingId: Int?)
    fun process(imageProxy: ImageProxy, onResult: (List<FaceBox>) -> Unit) {
        imageProxy.close()
        onResult(emptyList())
    }
}
