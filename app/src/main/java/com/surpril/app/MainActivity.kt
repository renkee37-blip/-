
package com.surpril.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private object AppColors {
    val Background = Color(0xFF101323)
    val BackgroundLight = Color(0xFF252343)
    val Surface = Color(0xFF1D2338)
    val SurfaceLight = Color(0xFF292F49)
    val Purple = Color(0xFFAA91FF)
    val Mint = Color(0xFF8DE4CF)
    val Gold = Color(0xFFFFD98A)
    val White = Color(0xFFF3F1FF)
    val Muted = Color(0xFFB9BED3)
    val Dim = Color(0xFF858BA7)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val progressStore = ProgressStore(this)
        val progress = progressStore.load()

        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = AppColors.Purple,
                    secondary = AppColors.Mint,
                    tertiary = AppColors.Gold,
                    background = AppColors.Background,
                    surface = AppColors.Surface
                )
            ) {
                SurprilApp(
                    initialOpened = progress.opened,
                    initialTouches = progress.touches,
                    onSave = { opened, touches ->
                        progressStore.save(
                            SurprilProgress(
                                opened = opened,
                                touches = touches
                            )
                        )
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
    var opened by remember {
        mutableStateOf(initialOpened)
    }

    var touches by remember {
        mutableIntStateOf(initialTouches)
    }

    fun updateProgress(newOpened: Boolean) {
        opened = newOpened
        touches += 1
        onSave(opened, touches)
    }

    SurprilBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 22.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .size(62.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.linearGradient(
                            listOf(
                                AppColors.Purple,
                                AppColors.Mint
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "✦",
                    color = AppColors.Background,
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(18.dp))

            Text(
                text = "S U R P R I L",
                color = AppColors.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 5.sp
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "НЕ ВСЁ ТАК ПРОСТО, КАК КАЖЕТСЯ",
                color = AppColors.Purple,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.8.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(34.dp))

            SurprilMainCard(
                opened = opened,
                onAction = {
                    updateProgress(!opened)
                }
            )

            Spacer(Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SurprilInfoTile(
                    modifier = Modifier.weight(1f),
                    symbol = "◈",
                    title = "ТВОЙ МИР",
                    subtitle = "Создаётся",
                    accent = AppColors.Mint
                )

                SurprilInfoTile(
                    modifier = Modifier.weight(1f),
                    symbol = "✧",
                    title = "СЕКРЕТЫ",
                    subtitle = "Ожидают",
                    accent = AppColors.Purple
                )
            }

            Spacer(Modifier.height(24.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(AppColors.Surface)
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "✦",
                    color = AppColors.Gold,
                    fontSize = 22.sp
                )

                Spacer(Modifier.width(12.dp))

                Column {
                    Text(
                        "ТВОЯ ИСТОРИЯ",
                        color = AppColors.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        "Прикосновения: $touches",
                        color = AppColors.Muted,
                        fontSize = 12.sp
                    )
                }

                Spacer(Modifier.weight(1f))

                Text(
                    "LVL 1",
                    color = AppColors.Mint,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(28.dp))

            Text(
                "Каждое прикосновение имеет значение",
                color = AppColors.Dim,
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(10.dp))

            Text(
                "SURPRIL  •  VERSION 1.0",
                color = AppColors.Dim,
                fontSize = 10.sp,
                letterSpacing = 2.sp
            )

            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
private fun SurprilBackground(
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        AppColors.BackgroundLight,
                        AppColors.Background,
                        Color(0xFF111A2B)
                    )
                )
            ),
        content = content
    )
}

@Composable
private fun SurprilMainCard(
    opened: Boolean,
    onAction: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(30.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppColors.Surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AnimatedVisibility(
                visible = true,
                enter = fadeIn() + scaleIn()
            ) {
                Text(
                    text = if (opened) "✧" else "✦",
                    color = AppColors.Mint,
                    fontSize = 76.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(14.dp))

            Text(
                text = if (opened)
                    "Первый шаг сделан"
                else
                    "Что-то начинается…",
                color = AppColors.White,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = if (opened)
                    "Ты открыла первую страницу этой истории. Но впереди ещё много неожиданного."
                else
                    "Здесь спрятано нечто особенное. Не торопись — исследуй всё внимательно.",
                color = AppColors.Muted,
                fontSize = 14.sp,
                lineHeight = 22.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(28.dp))

            SurprilActionButton(
                title = if (opened)
                    "ЗАКРЫТЬ СЕКРЕТ"
                else
                    "ПРИКОСНУТЬСЯ",
                onClick = onAction
            )
        }
    }
}

@Composable
private fun SurprilActionButton(
    title: String,
    onClick: () -> Unit
) {
    val interaction = remember {
        MutableInteractionSource()
    }

    val pressed by interaction.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.96f else 1f,
        animationSpec = spring(),
        label = "button_scale"
    )

    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
        interactionSource = interaction,
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = AppColors.Purple,
            contentColor = AppColors.Background
        )
    ) {
        Text(
            text = title,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.8.sp
        )
    }
}

@Composable
private fun SurprilInfoTile(
    modifier: Modifier = Modifier,
    symbol: String,
    title: String,
    subtitle: String,
    accent: Color
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppColors.SurfaceLight
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = symbol,
                color = accent,
                fontSize = 28.sp
            )

            Spacer(Modifier.height(10.dp))

            Text(
                text = title,
                color = AppColors.White,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )

            Spacer(Modifier.height(5.dp))

            Text(
                text = subtitle,
                color = AppColors.Muted,
                fontSize = 11.sp
            )
        }
    }
}
