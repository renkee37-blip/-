
package com.surpril.app

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun SurprilSettingsScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current

    val settings = remember {
        SurprilSettings(context)
    }

    val state = settings.state

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "НАСТРОЙКИ",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(24.dp))

        SettingSwitch(
            title = "Звуки",
            description = "Звуковое сопровождение",
            checked = state.soundEnabled,
            onCheckedChange = settings::setSound
        )

        SettingSwitch(
            title = "Вибрация",
            description = "Отклик при взаимодействии",
            checked = state.vibrationEnabled,
            onCheckedChange = settings::setVibration
        )

        SettingSwitch(
            title = "Анимации",
            description = "Движение и эффекты интерфейса",
            checked = state.animationsEnabled,
            onCheckedChange = settings::setAnimations
        )

        SettingSwitch(
            title = "Тёмное оформление",
            description = "Тёмная цветовая тема",
            checked = state.darkModeEnabled,
            onCheckedChange = settings::setDarkMode
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = onBack,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text("НАЗАД")
        }
    }
}

@Composable
private fun SettingSwitch(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange
            )
        }
    }
}
