
package com.surpril.app

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun SurprilSettingsScreen(
    settings: SurprilSettings,
    onBack: () -> Unit,
    onResetProgress: () -> Unit,
    onAbout: () -> Unit
) {
    val state = settings.state
    var showResetDialog by remember {
        mutableStateOf(false)
    }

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

        Spacer(Modifier.height(16.dp))

        OutlinedButton(
            onClick = onAbout,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text("О ПРИЛОЖЕНИИ")
        }

        Spacer(Modifier.height(12.dp))

        OutlinedButton(
            onClick = {
                showResetDialog = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = MaterialTheme.colorScheme.error
            )
        ) {
            Text("СБРОСИТЬ ПРОГРЕСС")
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = onBack,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text("НАЗАД")
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = {
                showResetDialog = false
            },
            title = {
                Text("Начать заново?")
            },
            text = {
                Text(
                    "Весь сохранённый прогресс будет сброшен. " +
                    "Это действие нельзя отменить."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showResetDialog = false
                        onResetProgress()
                    }
                ) {
                    Text("СБРОСИТЬ")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showResetDialog = false
                    }
                ) {
                    Text("ОТМЕНА")
                }
            }
        )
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
