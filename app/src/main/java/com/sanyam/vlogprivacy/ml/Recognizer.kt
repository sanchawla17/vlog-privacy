package com.sanyam.vlogprivacy.ml

/**
 * Simple cosine-similarity matcher (placeholder).
 * Will refine thresholds/hysteresis later.
 */
class Recognizer(private val threshold: Float = 0.40f) {
    fun match(query: FloatArray, gallery: List<Pair<Int, FloatArray>>): Int? {
        var bestId: Int? = null
        var best = -1f
        for ((id, emb) in gallery) {
            val s = cosine(query, emb)
            if (s > best) { best = s; bestId = id }
        }
        return if (best >= threshold) bestId else null
    }

    private fun cosine(a: FloatArray, b: FloatArray): Float {
        var dot = 0f; var na = 0f; var nb = 0f
        val n = minOf(a.size, b.size)
        for (i in 0 until n) { dot += a[i]*b[i]; na += a[i]*a[i]; nb += b[i]*b[i] }
        return if (na == 0f || nb == 0f) 0f
        else (dot / (kotlin.math.sqrt((na*nb).toDouble()).toFloat()))
    }
}
