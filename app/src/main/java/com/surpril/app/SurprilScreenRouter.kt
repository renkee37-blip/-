
package com.surpril.app

import androidx.compose.runtime.Composable

@Composable
fun SurprilScreenRouter(
    navigation: SurprilNavigation,
    home: @Composable () -> Unit,
    secrets: @Composable () -> Unit,
    achievements: @Composable () -> Unit,
    journal: @Composable () -> Unit,
    settings: @Composable () -> Unit,
    about: @Composable () -> Unit
) {
    when (navigation.currentScreen) {
        SurprilScreen.HOME -> home()
        SurprilScreen.SECRETS -> secrets()
        SurprilScreen.ACHIEVEMENTS -> achievements()
        SurprilScreen.JOURNAL -> journal()
        SurprilScreen.SETTINGS -> settings()
        SurprilScreen.ABOUT -> about()
    }
}
