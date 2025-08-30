package com.sanyam.vlogprivacy.data

import android.content.Context

/**
 * Placeholder local storage ( make it encrypted later).
 */
class LocalStore(private val context: Context) {
    fun saveTemplates(list: List<FaceTemplate>) { /* TODO */ }
    fun loadTemplates(): List<FaceTemplate> = emptyList()
}
