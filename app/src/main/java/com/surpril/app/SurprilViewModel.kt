
package com.surpril.app

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel

class SurprilViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val progressStore = ProgressStore(application)

    private var currentProgress = progressStore.load()

    var opened by mutableStateOf(currentProgress.opened)
        private set

    var touches by mutableStateOf(currentProgress.touches)
        private set

    fun registerTouch() {
        touches += 1
        opened = !opened
        saveProgress()
    }

    private fun saveProgress() {
        currentProgress = SurprilProgress(
            opened = opened,
            touches = touches
        )

        progressStore.save(currentProgress)
    }
}
