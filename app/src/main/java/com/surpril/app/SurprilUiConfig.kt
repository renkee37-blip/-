
package com.surpril.app

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class SurprilUiConfig(
    val accent: Color = SurprilColors.Purple,
    val secondary: Color = SurprilColors.Mint,
    val background: Color = SurprilColors.Background,
    val card: Color = SurprilColors.Surface,
    val cornerRadius: Int = 26,
    val animationEnabled: Boolean = true,
    val soundEnabled: Boolean = true
)

object SurprilUiDefaults {
    val config = SurprilUiConfig()

    const val APP_NAME = "SURPRIL"
    const val VERSION = "1.0"
    const val ANIMATION_DURATION = 450
}
