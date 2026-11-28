
package com.surpril.app

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class SurprilAppController(
    context: Context,
    initialProgress: SurprilProgress
) {
    private val progressStore = ProgressStore(context)

    val navigation = SurprilNavigation()

    val settings = SurprilSettings(context)

    var progress by mutableStateOf(initialProgress)
        private set

    fun navigateTo(screen: SurprilScreen) {
        navigation.navigateTo(screen)
    }

    fun goBack(): Boolean {
        return navigation.goBack()
    }

    fun returnHome() {
        navigation.returnHome()
    }

    fun registerTouch() {
        updateProgress(
            opened = progress.opened,
            touches = progress.touches + 1
        )
    }

    fun toggleSecret() {
        updateProgress(
            opened = !progress.opened,
            touches = progress.touches + 1
        )
    }

    fun resetProgress() {
        updateProgress(
            opened = false,
            touches = 0
        )
        navigation.reset()
    }

    private fun updateProgress(
        opened: Boolean,
        touches: Int
    ) {
        progress = SurprilProgress(
            opened = opened,
            touches = touches
        )

        progressStore.save(progress)
    }
}
