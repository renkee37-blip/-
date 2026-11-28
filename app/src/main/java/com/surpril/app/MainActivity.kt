package com.surpril.app

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

private val Night = Color(0xFF101323)
private val Panel = Color(0xFF1D2338)
private val Purple = Color(0xFFAA91FF)
private val Mint = Color(0xFF8DE4CF)
private val SoftWhite = Color(0xFFF3F1FF)

private const val PREFS_NAME = "surpril_progress"
private const val KEY_OPENED = "opened"
private const val KEY_TOUCHES = "touches"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        setContent {
            MaterialTheme {
                SurprilApp(
                    initialOpened = prefs.getBoolean(KEY_OPENED, false),
                    initialTouches = prefs.getInt(KEY_TOUCHES, 0),
                    onSave = { opened, touches ->
                        prefs.edit()
                            .putBoolean(KEY_OPENED, opened)
                            .putInt(KEY_TOUCHES, touches)
                            .apply()
                    }
                )
            }
        }
    }
}

@Composable
fun SurprilApp(
    initialOpened: Boolean,
    initialTouches: Int,
    onSave: (Boolean, Int) -> Unit
) {
    var opened by remember { mutableStateOf(initialOpened) }
    var touches by remember { mutableIntStateOf(initialTouches) }

    fun updateProgress(newOpened: Boolean, newTouches: Int) {
        opened = newOpened
        touches = newTouches
        onSave(newOpened, newTouches)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF252343),
                        Night,
                        Color(0xFF111A2B)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(18.dp))

            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF39345F)),
                contentAlignment = Alignment.Center
            ) {
                Text("✦", color = Mint, fontSize = 29.sp)
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "S U R P R I L",
                color = SoftWhite,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 5.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "НЕ ВСЁ ТАК ПРОСТО, КАК КАЖЕТСЯ",
                color = Purple,
                fontSize = 10.sp,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(42.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(30.dp),
                colors = CardDefaults.cardColors(containerColor = Panel)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(25.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (opened) "✧" else "✦",
                        fontSize = 64.sp,
                        color = Mint
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = if (opened) "Первый шаг сделан" else "Что-то начинается…",
                        color = SoftWhite,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = if (opened)
                            "Ты открыла первую страницу этой истории. Но впереди ещё много неожиданного."
                        else
                            "Здесь спрятано нечто особенное. Не торопись — исследуй всё внимательно.",
                        color = Color(0xFFB9BED3),
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    Button(
                        onClick = {
                            updateProgress(!opened, touches + 1)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Purple,
                            contentColor = Night
                        )
                    ) {
                        Text(
                            text = if (opened) "ЗАКРЫТЬ СЕКРЕТ" else "ПРИКОСНУТЬСЯ",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 2.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                InfoTile(
                    modifier = Modifier.weight(1f),
                    symbol = "◈",
                    title = "ТВОЙ МИР",
                    subtitle = "Создаётся"
                )

                InfoTile(
                    modifier = Modifier.weight(1f),
                    symbol = "✧",
                    title = "СЕКРЕТЫ",
                    subtitle = "Ожидают"
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Каждое прикосновение имеет значение",
                color = Color(0xFF858BA7),
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "АКТИВНОСТЬ: $touches",
                color = Mint,
                fontSize = 10.sp,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "SURPRIL  •  VERSION 1.0",
                color = Color(0xFF646B86),
                fontSize = 10.sp,
                letterSpacing = 2.sp
            )
        }
    }
}

@Composable
fun InfoTile(
    modifier: Modifier = Modifier,
    symbol: String,
    title: String,
    subtitle: String
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Panel)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp, horizontal = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = symbol,
                color = Mint,
                fontSize = 25.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = title,
                color = SoftWhite,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = subtitle,
                color = Color(0xFF9BA2BC),
                fontSize = 11.sp
            )
        }
    }
}
