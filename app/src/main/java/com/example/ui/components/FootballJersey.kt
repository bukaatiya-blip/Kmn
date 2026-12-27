package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.JerseyPattern
import com.example.ui.theme.CairoFontFamily

@Composable
fun FootballJerseyBadge(
    primaryHex: Long,
    secondaryHex: Long,
    accentHex: Long,
    pattern: JerseyPattern,
    numberText: String,
    modifier: Modifier = Modifier,
    size: Dp = 128.dp,
    isMystery: Boolean = false
) {
    val primaryColor = Color(primaryHex)
    val secondaryColor = Color(secondaryHex)
    val accentColor = Color(accentHex)
    val numberColor = if (isMystery) {
        Color(0xFFF2C94C)
    } else if (primaryColor.luminance() > 0.55f && pattern == JerseyPattern.SOLID) {
        Color(0xFF0F172A)
    } else {
        Color.White
    }

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height

            // Soft spotlight radial halo behind jersey
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        (if (isMystery) Color(0xFFF2C94C) else primaryColor).copy(alpha = 0.28f),
                        Color.Transparent
                    ),
                    center = Offset(w * 0.5f, h * 0.52f),
                    radius = w * 0.56f
                ),
                radius = w * 0.56f,
                center = Offset(w * 0.5f, h * 0.52f)
            )

            // Jersey silhouette path (proportional 100x100 space)
            val jerseyPath = Path().apply {
                // Start left collar
                moveTo(w * 0.36f, h * 0.14f)
                // Collar curve dip
                quadraticTo(w * 0.50f, h * 0.24f, w * 0.64f, h * 0.14f)
                // Right shoulder
                lineTo(w * 0.78f, h * 0.20f)
                // Right sleeve outer
                lineTo(w * 0.94f, h * 0.38f)
                // Right sleeve cuff
                lineTo(w * 0.80f, h * 0.49f)
                // Right armpit
                lineTo(w * 0.72f, h * 0.41f)
                // Right torso side
                lineTo(w * 0.73f, h * 0.88f)
                // Bottom hem slight curve
                quadraticTo(w * 0.50f, h * 0.93f, w * 0.27f, h * 0.88f)
                // Left torso side
                lineTo(w * 0.28f, h * 0.41f)
                // Left armpit
                lineTo(w * 0.20f, h * 0.49f)
                // Left sleeve cuff
                lineTo(w * 0.06f, h * 0.38f)
                // Left sleeve outer
                lineTo(w * 0.22f, h * 0.20f)
                close()
            }

            // Fill pattern inside clipped jersey shape
            clipPath(jerseyPath) {
                if (isMystery) {
                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0xFF1A4A38), Color(0xFF0A241B))
                        )
                    )
                    // Subtle diagonal mystery stripes
                    val stripeCount = 6
                    for (i in 0..stripeCount) {
                        val xStart = w * (-0.3f + i * 0.25f)
                        drawLine(
                            color = Color(0xFFF2C94C).copy(alpha = 0.08f),
                            start = Offset(xStart, 0f),
                            end = Offset(xStart + w * 0.45f, h),
                            strokeWidth = w * 0.05f
                        )
                    }
                } else {
                    drawRect(color = primaryColor)

                    when (pattern) {
                        JerseyPattern.VERTICAL_STRIPES -> {
                            val stripeW = w * 0.11f
                            for (i in 0..4) {
                                val x = w * 0.24f + i * stripeW * 1.15f
                                if (i % 2 == 1) {
                                    drawRect(
                                        color = secondaryColor,
                                        topLeft = Offset(x, 0f),
                                        size = Size(stripeW, h)
                                    )
                                }
                            }
                        }
                        JerseyPattern.HORIZONTAL_BAND -> {
                            drawRect(
                                color = secondaryColor,
                                topLeft = Offset(0f, h * 0.44f),
                                size = Size(w, h * 0.16f)
                            )
                        }
                        JerseyPattern.HALF_SPLIT -> {
                            drawRect(
                                color = secondaryColor,
                                topLeft = Offset(w * 0.50f, 0f),
                                size = Size(w * 0.50f, h)
                            )
                        }
                        JerseyPattern.DIAGONAL_SASH -> {
                            val sash = Path().apply {
                                moveTo(w * 0.18f, h * 0.10f)
                                lineTo(w * 0.38f, h * 0.10f)
                                lineTo(w * 0.86f, h * 0.92f)
                                lineTo(w * 0.66f, h * 0.92f)
                                close()
                            }
                            drawPath(path = sash, color = secondaryColor)
                        }
                        JerseyPattern.SOLID -> Unit
                    }

                    // Sleeve cuffs accent
                    drawLine(
                        color = accentColor.copy(alpha = 0.85f),
                        start = Offset(w * 0.07f, h * 0.38f),
                        end = Offset(w * 0.20f, h * 0.49f),
                        strokeWidth = w * 0.032f
                    )
                    drawLine(
                        color = accentColor.copy(alpha = 0.85f),
                        start = Offset(w * 0.93f, h * 0.38f),
                        end = Offset(w * 0.80f, h * 0.49f),
                        strokeWidth = w * 0.032f
                    )
                }

                // Athletic lighting sheen
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.20f),
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.25f)
                        ),
                        start = Offset(0f, 0f),
                        end = Offset(w, h)
                    )
                )
            }

            // Inner dark collar backing
            val collarPath = Path().apply {
                moveTo(w * 0.35f, h * 0.135f)
                quadraticTo(w * 0.50f, h * 0.24f, w * 0.65f, h * 0.135f)
            }
            drawPath(
                path = collarPath,
                color = if (isMystery) Color(0xFFF2C94C) else accentColor,
                style = Stroke(width = w * 0.035f, cap = StrokeCap.Round)
            )

            // Crisp outer jersey contour
            drawPath(
                path = jerseyPath,
                color = if (isMystery) Color(0xFFF2C94C).copy(alpha = 0.72f) else Color.White.copy(alpha = 0.45f),
                style = Stroke(
                    width = w * 0.022f,
                    join = StrokeJoin.Round,
                    cap = StrokeCap.Round
                )
            )
        }

        // Animated number / question mark centered on chest
        AnimatedContent(
            targetState = numberText,
            transitionSpec = {
                (fadeIn() + scaleIn(spring(stiffness = Spring.StiffnessMedium)))
                    .togetherWith(fadeOut())
            },
            label = "jersey_number"
        ) { text ->
            Text(
                text = text,
                style = androidx.compose.ui.text.TextStyle(
                    fontFamily = CairoFontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = (size.value * 0.31f).sp,
                    color = numberColor,
                    shadow = androidx.compose.ui.graphics.Shadow(
                        color = if (numberColor == Color.White) {
                            Color.Black.copy(alpha = 0.72f)
                        } else {
                            Color.White.copy(alpha = 0.35f)
                        },
                        offset = Offset(0f, 3f),
                        blurRadius = 8f
                    )
                ),
                modifier = Modifier.offset(y = size * 0.07f)
            )
        }
    }
}
