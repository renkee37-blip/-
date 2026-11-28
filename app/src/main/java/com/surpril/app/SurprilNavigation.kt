
package com.surpril.app

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class SurprilNavigation {

    var currentScreen by mutableStateOf(
        SurprilScreen.HOME
    )
        private set

    private val history = mutableListOf<SurprilScreen>()

    val canGoBack: Boolean
        get() = history.isNotEmpty()

    val historySize: Int
        get() = history.size

    fun navigateTo(screen: SurprilScreen) {
        if (screen == currentScreen) return

        history.add(currentScreen)
        currentScreen = screen
    }

    fun goBack(): Boolean {
        if (history.isEmpty()) {
            return false
        }

        currentScreen = history.removeAt(
            history.lastIndex
        )

        return true
    }

    fun returnHome() {
        history.clear()
        currentScreen = SurprilScreen.HOME
    }

    fun clearHistory() {
        history.clear()
    }

    fun reset() {
        history.clear()
        currentScreen = SurprilScreen.HOME
    }
}
