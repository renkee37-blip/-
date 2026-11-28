
package com.surpril.app

import android.content.Context
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

enum class SurprilScreen {
    HOME,
    SECRETS,
    ACHIEVEMENTS,
    JOURNAL,
    SETTINGS,
    ABOUT
}

data class SurprilSettingsState(
    val soundEnabled: Boolean = true,
    val vibrationEnabled: Boolean = true,
    val animationsEnabled: Boolean = true,
    val darkModeEnabled: Boolean = true
)

class SurprilSettings(context: Context) {

    private val preferences = context.applicationContext
        .getSharedPreferences("surpril_settings", Context.MODE_PRIVATE)

    var state by mutableStateOf(loadSettings())
        private set

    private fun loadSettings(): SurprilSettingsState {
        return SurprilSettingsState(
            soundEnabled = preferences.getBoolean("sound", true),
            vibrationEnabled = preferences.getBoolean("vibration", true),
            animationsEnabled = preferences.getBoolean("animations", true),
            darkModeEnabled = preferences.getBoolean("dark_mode", true)
        )
    }

    private fun saveSettings() {
        preferences.edit()
            .putBoolean("sound", state.soundEnabled)
            .putBoolean("vibration", state.vibrationEnabled)
            .putBoolean("animations", state.animationsEnabled)
            .putBoolean("dark_mode", state.darkModeEnabled)
            .apply()
    }

    fun setSound(enabled: Boolean) {
        state = state.copy(soundEnabled = enabled)
        saveSettings()
    }

    fun setVibration(enabled: Boolean) {
        state = state.copy(vibrationEnabled = enabled)
        saveSettings()
    }

    fun setAnimations(enabled: Boolean) {
        state = state.copy(animationsEnabled = enabled)
        saveSettings()
    }

    fun setDarkMode(enabled: Boolean) {
        state = state.copy(darkModeEnabled = enabled)
        saveSettings()
    }

    fun toggleSound() = setSound(!state.soundEnabled)
    fun toggleVibration() = setVibration(!state.vibrationEnabled)
    fun toggleAnimations() = setAnimations(!state.animationsEnabled)
    fun toggleDarkMode() = setDarkMode(!state.darkModeEnabled)
}

data class SurprilSecret(
    val id: String,
    val title: String,
    val description: String,
    val requiredTouches: Int
)

object SurprilSecrets {

    val all = listOf(
        SurprilSecret(
            "whisper",
            "Первый шёпот",
            "Иногда самое интересное начинается с тишины.",
            3
        ),
        SurprilSecret(
            "hidden_door",
            "Потайная дверь",
            "Ты заметила то, что раньше было скрыто.",
            10
        ),
        SurprilSecret(
            "starlight",
            "Звёздный след",
            "Некоторые открытия оставляют свет.",
            20
        ),
        SurprilSecret(
            "final_whisper",
            "Последний шёпот",
            "Но действительно ли это конец?",
            40
        )
    )

    fun discovered(touches: Int): List<SurprilSecret> {
        return all.filter { touches >= it.requiredTouches }
    }
}

object SurprilColors {
    val Background = Color(0xFF101323)
    val BackgroundLight = Color(0xFF252343)
    val Surface = Color(0xFF1D2338)
    val SurfaceElevated = Color(0xFF292F49)

    val Purple = Color(0xFFAA91FF)
    val Mint = Color(0xFF8DE4CF)
    val Gold = Color(0xFFFFD98A)
    val Pink = Color(0xFFFFA9CB)

    val TextPrimary = Color(0xFFF3F1FF)
    val TextSecondary = Color(0xFFB9BED3)
    val TextMuted = Color(0xFF858BA7)
}

val SurprilColorScheme = darkColorScheme(
    primary = SurprilColors.Purple,
    secondary = SurprilColors.Mint,
    tertiary = SurprilColors.Gold,
    background = SurprilColors.Background,
    surface = SurprilColors.Surface,
    onPrimary = SurprilColors.Background,
    onSecondary = SurprilColors.Background,
    onBackground = SurprilColors.TextPrimary,
    onSurface = SurprilColors.TextPrimary
)

val SurprilTypography = Typography(
    displayLarge = TextStyle(
        fontSize = 38.sp,
        lineHeight = 44.sp,
        fontWeight = FontWeight.ExtraBold,
        letterSpacing = (-1.2).sp
    ),
    headlineLarge = TextStyle(
        fontSize = 30.sp,
        lineHeight = 36.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = (-0.5).sp
    ),
    headlineMedium = TextStyle(
        fontSize = 24.sp,
        lineHeight = 30.sp,
        fontWeight = FontWeight.Bold
    ),
    titleLarge = TextStyle(
        fontSize = 20.sp,
        lineHeight = 26.sp,
        fontWeight = FontWeight.SemiBold
    ),
    titleMedium = TextStyle(
        fontSize = 16.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.SemiBold
    ),
    bodyLarge = TextStyle(
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),
    bodyMedium = TextStyle(
        fontSize = 14.sp,
        lineHeight = 21.sp
    ),
    labelSmall = TextStyle(
        fontSize = 11.sp,
        lineHeight = 15.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 1.2.sp
    )
)

@Composable
fun SurprilAppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = SurprilColorScheme,
        typography = SurprilTypography,
        content = content
    )
}
