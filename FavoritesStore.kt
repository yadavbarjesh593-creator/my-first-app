package com.pixprompt.free.data

import android.content.Context

/** Saves favourite prompt ids locally with SharedPreferences. No account needed. */
class FavoritesStore(context: Context) {

    private val prefs = context.applicationContext
        .getSharedPreferences("pixprompt_favorites", Context.MODE_PRIVATE)

    fun load(): Set<String> = prefs.getStringSet(KEY, emptySet())?.toSet() ?: emptySet()

    fun save(ids: Set<String>) {
        prefs.edit().putStringSet(KEY, ids).apply()
    }

    private companion object {
        const val KEY = "favorite_ids"
    }
}
