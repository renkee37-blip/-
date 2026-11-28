
package com.surpril.app

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope

@Composable
fun SurprilParticles(
    modifier: Modifier = Modifier,
    color: Color = Color(0xFFAA91FF)
) {
    val transition = rememberInfiniteTransition(
        label = "surpril_particles"
    )

    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 2400,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "particle_progress"
    )

    Canvas(
        modifier = modifier.fillMaxSize()
    ) {
        val positions = listOf(
            Offset(0.18f, 0.25f),
            Offset(0.78f, 0.20f),
            Offset(0.35f, 0.72f),
            Offset(0.83f, 0.78f),
            Offset(0.55f, 0.42f),
            Offset(0.12f, 0.58f)
        )

        positions.forEachIndexed { index, position ->
            val phase = (progress + index * 0.16f) % 1f
            val radius = 2.5f + 2f * phase

            drawCircle(
                color = color.copy(
                    alpha = (1f - phase) * 0.7f
                ),
                radius = radius,
                center = Offset(
                    x = size.width * position.x,
                    y = size.height * position.y
                )
            )
        }
    }
}
