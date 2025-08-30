package com.sanyam.vlogprivacy.data

/**
 * Stored template of a whitelisted face (user or trusted).
 */
data class FaceTemplate(
    val id: Int,
    val label: String,
    val embedding: FloatArray
)
