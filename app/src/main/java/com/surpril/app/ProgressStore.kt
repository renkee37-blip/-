package com.surpril.app

import android.content.Context

data class SurprilProgress(
    val opened: Boolean = false,
    val touches: Int = 0
)

class ProgressStore(context: Context) {

    private val preferences = context.applicationContext
        .getSharedPreferences("surpril_progress", Context.MODE_PRIVATE)

    fun load(): SurprilProgress {
        return SurprilProgress(
            opened = preferences.getBoolean("opened", false),
            touches = preferences.getInt("touches", 0)
        )
    }

    fun save(progress: SurprilProgress) {
        preferences.edit()
            .putBoolean("opened", progress.opened)
            .putInt("touches", progress.touches)
            .apply()
    }
}
