package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.PersonalityTrait
import com.example.ui.AiInsightState
import com.example.ui.theme.AiThemeColors
import com.example.ui.theme.CyanBright
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.VioletBright
import com.example.ui.theme.VioletPrimary
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun CosmicBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val bgColor = MaterialTheme.colorScheme.background
    val aiColors = AiThemeColors
    val isDark = aiColors.isDark

    val infiniteTransition = rememberInfiniteTransition(label = "auroraDrift")
    val drift by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 12000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "driftAngle"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(bgColor)
            .drawBehind {
                val dx1 = cos(drift) * size.width * 0.04f
                val dy1 = sin(drift) * size.height * 0.025f
                val dx2 = sin(drift) * size.width * 0.04f
                val dy2 = cos(drift) * size.height * 0.03f

                // Drifting Electric Blue aurora sphere
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            ElectricBlue.copy(alpha = if (isDark) 0.24f else 0.14f),
                            Color.Transparent
                        ),
                        center = Offset(size.width * 0.88f + dx1, size.height * 0.07f + dy1),
                        radius = size.width * 0.88f
                    )
                )
                // Drifting Violet nebula sphere
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            VioletPrimary.copy(alpha = if (isDark) 0.20f else 0.12f),
                            Color.Transparent
                        ),
                        center = Offset(size.width * 0.08f + dx2, size.height * 0.34f + dy2),
                        radius = size.width * 0.78f
                    )
                )
                // Lower-right soft Cyan radiance
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            CyanBright.copy(alpha = if (isDark) 0.12f else 0.10f),
                            Color.Transparent
                        ),
                        center = Offset(size.width * 0.84f - dx1, size.height * 0.80f - dy2),
                        radius = size.width * 0.72f
                    )
                )

                // Subtle 3D spatial grid dots
                val step = 36.dp.toPx()
                val dotColor = if (isDark) Color.White.copy(alpha = 0.03f) else ElectricBlue.copy(alpha = 0.06f)
                var y = step
                while (y < size.height) {
                    var x = step * 0.6f
                    while (x < size.width) {
                        drawCircle(
                            color = dotColor,
                            radius = 1.1.dp.toPx(),
                            center = Offset(x, y)
                        )
                        x += step
                    }
                    y += step
                }
            }
    ) {
        content()
    }
}

@Composable
fun AiGlowCard(
    modifier: Modifier = Modifier,
    highlightBorder: Boolean = false,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(24.dp)
    val aiColors = AiThemeColors
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()

    val pressScale by animateFloatAsState(
        targetValue = if (pressed && onClick != null) 0.975f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "card3dPressScale"
    )
    val tiltX by animateFloatAsState(
        targetValue = if (pressed && onClick != null) 2.5f else 0f,
        animationSpec = spring(stiffness = Spring.StiffnessMedium),
        label = "card3dTilt"
    )

    val borderShimmer = if (highlightBorder) {
        val shimmerTransition = rememberInfiniteTransition(label = "borderShimmer")
        val phase by shimmerTransition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(3600, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "shimmerPhase"
        )
        Brush.linearGradient(
            colors = listOf(
                aiColors.accentCyan.copy(alpha = 0.85f),
                aiColors.accentBlue,
                aiColors.accentViolet.copy(alpha = 0.9f),
                aiColors.accentCyan.copy(alpha = 0.75f)
            ),
            start = Offset(phase * 300f, 0f),
            end = Offset(600f + phase * 300f, 400f)
        )
    } else {
        Brush.verticalGradient(
            listOf(
                aiColors.specularRim,
                aiColors.cardBorder.copy(alpha = if (aiColors.isDark) 0.55f else 0.9f)
            )
        )
    }

    val containerBrush = if (highlightBorder) {
        Brush.linearGradient(
            listOf(aiColors.cardHighlightTop, aiColors.cardHighlightBottom)
        )
    } else {
        Brush.verticalGradient(
            listOf(aiColors.cardTop, aiColors.cardBottom)
        )
    }

    val elevation = if (highlightBorder) 14.dp else 7.dp
    val clickableMod = if (onClick != null) {
        Modifier
            .clip(shape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
    } else {
        Modifier.clip(shape)
    }

    Column(
        modifier = modifier
            .graphicsLayer {
                scaleX = pressScale
                scaleY = pressScale
                rotationX = tiltX
                cameraDistance = 12f * density
            }
            .shadow(
                elevation = elevation,
                shape = shape,
                ambientColor = aiColors.shadowTint.copy(alpha = if (aiColors.isDark) 0.55f else 0.20f),
                spotColor = aiColors.shadowTint.copy(alpha = if (aiColors.isDark) 0.65f else 0.24f)
            )
            .then(clickableMod)
            .background(containerBrush, shape)
            .border(width = if (highlightBorder) 1.5.dp else 1.dp, brush = borderShimmer, shape = shape)
            .padding(18.dp),
        content = content
    )
}

@Composable
fun WellnessArcGauge(
    scorePercent: Int,
    label: String = "Wellness",
    size: Dp = 108.dp,
    modifier: Modifier = Modifier
) {
    val aiColors = AiThemeColors
    val animatedSweep by animateFloatAsState(
        targetValue = (scorePercent.coerceIn(0, 100) / 100f) * 260f,
        animationSpec = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
        label = "gaugeSweep"
    )
    val pulseTransition = rememberInfiniteTransition(label = "gaugeGlow")
    val glowAlpha by pulseTransition.animateFloat(
        initialValue = 0.22f,
        targetValue = 0.48f,
        animationSpec = infiniteRepeatable(
            animation = tween(1900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowAlpha"
    )

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = 10.dp.toPx()
            val inset = stroke / 2f
            val arcSize = Size(this.size.width - stroke, this.size.height - stroke)
            val centerPt = Offset(this.size.width / 2f, this.size.height / 2f)

            // 3D inner spherical glass fill
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        aiColors.accentCyan.copy(alpha = glowAlpha * 0.5f),
                        aiColors.accentBlue.copy(alpha = 0.08f),
                        Color.Transparent
                    ),
                    center = Offset(centerPt.x * 0.85f, centerPt.y * 0.8f),
                    radius = this.size.minDimension * 0.42f
                )
            )

            // Track arc
            drawArc(
                color = aiColors.cardBorder.copy(alpha = 0.55f),
                startAngle = 140f,
                sweepAngle = 260f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round)
            )
            // 3D Glowing progress arc
            drawArc(
                brush = Brush.sweepGradient(
                    listOf(aiColors.accentBlue, aiColors.accentCyan, aiColors.accentEmerald, aiColors.accentViolet)
                ),
                startAngle = 140f,
                sweepAngle = animatedSweep,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round)
            )
            // Orbiting luminous bead at tip of progress arc
            val tipRad = ((140f + animatedSweep) * PI / 180.0)
            val rx = arcSize.width / 2f
            val tipOffset = Offset(
                centerPt.x + (rx * cos(tipRad)).toFloat(),
                centerPt.y + (rx * sin(tipRad)).toFloat()
            )
            drawCircle(
                color = aiColors.accentCyan.copy(alpha = 0.35f),
                radius = 7.dp.toPx(),
                center = tipOffset
            )
            drawCircle(
                color = Color.White,
                radius = 3.2.dp.toPx(),
                center = tipOffset
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "$scorePercent%",
                style = MaterialTheme.typography.headlineMedium,
                color = aiColors.accentCyan,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun NeuralVoiceWave(
    modifier: Modifier = Modifier,
    barCount: Int = 14
) {
    val aiColors = AiThemeColors
    val transition = rememberInfiniteTransition(label = "neuralWave")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(1600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wavePhase"
    )
    Canvas(modifier = modifier.height(22.dp)) {
        val barWidth = 3.dp.toPx()
        val gap = (size.width - barCount * barWidth) / (barCount - 1).coerceAtLeast(1)
        for (i in 0 until barCount) {
            val amp = 0.32f + 0.68f * ((sin(phase + i * 0.58f) + 1f) / 2f)
            val h = size.height * amp
            val x = i * (barWidth + gap)
            val y = (size.height - h) / 2f
            drawRoundRect(
                brush = Brush.verticalGradient(listOf(aiColors.accentCyan, aiColors.accentViolet)),
                topLeft = Offset(x, y),
                size = Size(barWidth, h),
                cornerRadius = CornerRadius(barWidth, barWidth)
            )
        }
    }
}

@Composable
fun MiniSparkline(
    values: List<Float>,
    color: Color = ElectricBlue,
    modifier: Modifier = Modifier
) {
    if (values.size < 2) return
    val maxV = values.maxOrNull()?.coerceAtLeast(1f) ?: 1f
    val minV = values.minOrNull() ?: 0f
    val span = (maxV - minV).coerceAtLeast(0.1f)
    Canvas(modifier = modifier) {
        val stepX = size.width / (values.size - 1)
        val path = Path()
        values.forEachIndexed { idx, v ->
            val norm = (v - minV) / span
            val x = idx * stepX
            val y = size.height - norm * (size.height - 6f) - 3f
            if (idx == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        drawPath(
            path = path,
            color = color,
            style = Stroke(width = 2.4.dp.toPx(), cap = StrokeCap.Round)
        )
    }
}

@Composable
fun SubScreenTopBar(
    title: String,
    subtitle: String? = null,
    onBack: () -> Unit,
    trailingAction: @Composable (() -> Unit)? = null
) {
    val aiColors = AiThemeColors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier
                .size(48.dp)
                .shadow(4.dp, CircleShape, ambientColor = aiColors.shadowTint.copy(alpha = 0.2f))
                .clip(CircleShape)
                .background(aiColors.cardTop)
                .border(1.dp, aiColors.cardBorder, CircleShape)
                .testTag("back_button")
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                contentDescription = "Back",
                tint = MaterialTheme.colorScheme.onBackground
            )
        }
        Column(modifier = Modifier.weight(1f).padding(horizontal = 12.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = aiColors.accentCyan,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        if (trailingAction != null) {
            trailingAction()
        }
    }
}

@Composable
fun PulsingOrbRing(
    modifier: Modifier = Modifier,
    size: Dp = 148.dp,
    content: @Composable () -> Unit
) {
    val aiColors = AiThemeColors
    val infiniteTransition = rememberInfiniteTransition(label = "orb3dPulse")
    val orbitAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(9000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "orbitAngle"
    )
    val floatPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(3400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "floatPhase"
    )
    val pulse by infiniteTransition.animateFloat(
        initialValue = 0.90f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )

    val floatOffsetY = sin(floatPhase) * 4f

    Box(
        modifier = modifier
            .size(size)
            .graphicsLayer { translationY = floatOffsetY },
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val radius = (this.size.minDimension / 2f) * pulse
            val center = Offset(this.size.width / 2f, this.size.height / 2f)

            // Volumetric 3D aura bloom
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        aiColors.accentBlue.copy(alpha = 0.36f),
                        aiColors.accentViolet.copy(alpha = 0.22f),
                        Color.Transparent
                    )
                ),
                radius = radius
            )

            // 3D Gyroscopic Ring 1 (tilted ellipse rotating clockwise)
            withTransform({
                rotate(degrees = orbitAngle, pivot = center)
                scale(scaleX = 1f, scaleY = 0.42f, pivot = center)
            }) {
                drawCircle(
                    brush = Brush.sweepGradient(
                        listOf(aiColors.accentCyan, aiColors.accentBlue, aiColors.accentViolet, aiColors.accentCyan)
                    ),
                    radius = this.size.minDimension * 0.46f,
                    center = center,
                    style = Stroke(width = 2.4.dp.toPx())
                )
            }

            // 3D Gyroscopic Ring 2 (counter-tilted ellipse rotating counter-clockwise)
            withTransform({
                rotate(degrees = -orbitAngle * 0.7f + 58f, pivot = center)
                scale(scaleX = 0.44f, scaleY = 1f, pivot = center)
            }) {
                drawCircle(
                    brush = Brush.sweepGradient(
                        listOf(aiColors.accentViolet, aiColors.accentCyan, aiColors.accentBlue, aiColors.accentViolet)
                    ),
                    radius = this.size.minDimension * 0.45f,
                    center = center,
                    style = Stroke(width = 2.dp.toPx())
                )
            }

            // Orbiting glowing satellite node
            val satRad = (orbitAngle * PI / 180.0)
            val satPos = Offset(
                center.x + (this.size.minDimension * 0.44f * cos(satRad)).toFloat(),
                center.y + (this.size.minDimension * 0.20f * sin(satRad)).toFloat()
            )
            drawCircle(color = aiColors.accentCyan.copy(alpha = 0.4f), radius = 6.dp.toPx(), center = satPos)
            drawCircle(color = Color.White, radius = 2.6.dp.toPx(), center = satPos)
        }
        content()
    }
}

@Composable
fun DisclaimerBanner(
    text: String,
    modifier: Modifier = Modifier
) {
    val aiColors = AiThemeColors
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = aiColors.accentViolet.copy(alpha = if (aiColors.isDark) 0.14f else 0.09f),
        border = BorderStroke(1.dp, aiColors.accentViolet.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Rounded.Info,
                contentDescription = "Estimate notice",
                tint = aiColors.accentViolet,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun ExpandableAiCard(
    title: String,
    badge: String,
    summary: String,
    details: String,
    testTag: String
) {
    val aiColors = AiThemeColors
    var expanded by remember { mutableStateOf(false) }
    AiGlowCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag),
        onClick = { expanded = !expanded }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = badge.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = aiColors.accentCyan
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(aiColors.accentBlue.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = aiColors.accentBlue,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = summary,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        AnimatedVisibility(visible = expanded) {
            Column {
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = aiColors.chipSurface,
                    border = BorderStroke(1.dp, aiColors.accentBlue.copy(alpha = 0.25f))
                ) {
                    Text(
                        text = details,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun AiInsightOutputCard(
    title: String,
    state: AiInsightState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    val aiColors = AiThemeColors
    when (state) {
        AiInsightState.Idle -> Unit
        AiInsightState.Loading -> {
            AiGlowCard(modifier = modifier.fillMaxWidth(), highlightBorder = true) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp,
                        color = aiColors.accentCyan
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Personal AI is analyzing your context...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = aiColors.accentBlue
                    )
                }
            }
        }
        is AiInsightState.Ready -> {
            AiGlowCard(modifier = modifier.fillMaxWidth(), highlightBorder = true) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = aiColors.accentCyan,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        color = aiColors.accentCyan
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = state.content,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
        is AiInsightState.Error -> {
            AiGlowCard(modifier = modifier.fillMaxWidth()) {
                Text(
                    text = state.message,
                    style = MaterialTheme.typography.bodySmall,
                    color = aiColors.accentRose
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Tap to retry",
                    style = MaterialTheme.typography.labelLarge,
                    color = aiColors.accentBlue,
                    modifier = Modifier.clickable(onClick = onRetry)
                )
            }
        }
    }
}

@Composable
fun PersonalityRadarChart(
    traits: List<PersonalityTrait>,
    modifier: Modifier = Modifier
) {
    if (traits.size < 3) return
    val aiColors = AiThemeColors
    Column(modifier = modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(230.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.size(210.dp)) {
                val center = Offset(size.width / 2f, size.height / 2f)
                val maxRadius = size.minDimension * 0.43f
                val count = traits.size
                val stepAngle = (2.0 * PI) / count

                for (ring in 1..4) {
                    val r = maxRadius * (ring / 4f)
                    val path = Path()
                    for (i in 0 until count) {
                        val angle = -PI / 2.0 + i * stepAngle
                        val x = center.x + (r * cos(angle)).toFloat()
                        val y = center.y + (r * sin(angle)).toFloat()
                        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                    }
                    path.close()
                    drawPath(
                        path = path,
                        color = aiColors.cardBorder.copy(alpha = 0.8f),
                        style = Stroke(width = 1.dp.toPx())
                    )
                }

                for (i in 0 until count) {
                    val angle = -PI / 2.0 + i * stepAngle
                    val end = Offset(
                        center.x + (maxRadius * cos(angle)).toFloat(),
                        center.y + (maxRadius * sin(angle)).toFloat()
                    )
                    drawLine(
                        color = aiColors.cardBorder.copy(alpha = 0.7f),
                        start = center,
                        end = end,
                        strokeWidth = 1.dp.toPx()
                    )
                }

                val dataPath = Path()
                val points = mutableListOf<Offset>()
                traits.forEachIndexed { idx, trait ->
                    val angle = -PI / 2.0 + idx * stepAngle
                    val r = maxRadius * trait.score.coerceIn(0.1f, 1f)
                    val pt = Offset(
                        center.x + (r * cos(angle)).toFloat(),
                        center.y + (r * sin(angle)).toFloat()
                    )
                    points.add(pt)
                    if (idx == 0) dataPath.moveTo(pt.x, pt.y) else dataPath.lineTo(pt.x, pt.y)
                }
                dataPath.close()

                drawPath(
                    path = dataPath,
                    brush = Brush.linearGradient(
                        listOf(aiColors.accentBlue.copy(alpha = 0.35f), aiColors.accentViolet.copy(alpha = 0.35f))
                    )
                )
                drawPath(
                    path = dataPath,
                    brush = Brush.linearGradient(listOf(aiColors.accentCyan, aiColors.accentViolet)),
                    style = Stroke(width = 2.6.dp.toPx())
                )
                points.forEach { pt ->
                    drawCircle(color = aiColors.accentCyan, radius = 4.5.dp.toPx(), center = pt)
                }
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            traits.forEach { t ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${(t.score * 100).toInt()}%",
                        style = MaterialTheme.typography.labelMedium,
                        color = aiColors.accentCyan
                    )
                    Text(
                        text = t.label.take(6),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun TrendLineChart(
    points: List<Pair<String, Float>>,
    maxVal: Float,
    lineColor: Color = ElectricBlue,
    fillColor: Color = VioletPrimary,
    modifier: Modifier = Modifier
) {
    if (points.isEmpty()) return
    val aiColors = AiThemeColors
    val dotOuter = MaterialTheme.colorScheme.surface
    Column(modifier = modifier.fillMaxWidth()) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(145.dp)
                .padding(horizontal = 8.dp, vertical = 6.dp)
        ) {
            val stepX = if (points.size > 1) size.width / (points.size - 1) else size.width
            val coords = points.mapIndexed { idx, (_, value) ->
                val norm = (value / maxVal).coerceIn(0f, 1f)
                Offset(
                    x = idx * stepX,
                    y = size.height - (norm * (size.height - 16f)) - 8f
                )
            }
            for (i in 0..2) {
                val y = size.height * (i / 2f)
                drawLine(
                    color = aiColors.cardBorder.copy(alpha = 0.6f),
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = 1.dp.toPx()
                )
            }

            val linePath = Path()
            val areaPath = Path()
            coords.forEachIndexed { idx, pt ->
                if (idx == 0) {
                    linePath.moveTo(pt.x, pt.y)
                    areaPath.moveTo(pt.x, size.height)
                    areaPath.lineTo(pt.x, pt.y)
                } else {
                    val prev = coords[idx - 1]
                    val midX = (prev.x + pt.x) / 2f
                    linePath.cubicTo(midX, prev.y, midX, pt.y, pt.x, pt.y)
                    areaPath.cubicTo(midX, prev.y, midX, pt.y, pt.x, pt.y)
                }
            }
            areaPath.lineTo(coords.last().x, size.height)
            areaPath.close()

            drawPath(
                path = areaPath,
                brush = Brush.verticalGradient(
                    listOf(fillColor.copy(alpha = 0.34f), Color.Transparent)
                )
            )
            drawPath(
                path = linePath,
                brush = Brush.horizontalGradient(listOf(lineColor, VioletBright)),
                style = Stroke(width = 3.2.dp.toPx(), cap = StrokeCap.Round)
            )
            coords.forEach { pt ->
                drawCircle(color = dotOuter, radius = 5.5.dp.toPx(), center = pt)
                drawCircle(color = aiColors.accentCyan, radius = 3.5.dp.toPx(), center = pt)
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            points.forEach { (label, _) ->
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun WeeklyBarChart(
    bars: List<Pair<String, Float>>,
    maxVal: Float,
    modifier: Modifier = Modifier
) {
    if (bars.isEmpty()) return
    val aiColors = AiThemeColors
    Column(modifier = modifier.fillMaxWidth()) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(135.dp)
                .padding(horizontal = 6.dp, vertical = 4.dp)
        ) {
            val slotW = size.width / bars.size
            val barW = slotW * 0.48f
            bars.forEachIndexed { idx, (_, value) ->
                val norm = (value / maxVal).coerceIn(0.08f, 1f)
                val barH = norm * (size.height - 10f)
                val x = idx * slotW + (slotW - barW) / 2f
                val y = size.height - barH
                drawRoundRect(
                    color = aiColors.cardBorder.copy(alpha = 0.45f),
                    topLeft = Offset(x, 0f),
                    size = Size(barW, size.height),
                    cornerRadius = CornerRadius(14f, 14f)
                )
                drawRoundRect(
                    brush = Brush.verticalGradient(listOf(aiColors.accentCyan, aiColors.accentBlue, aiColors.accentViolet)),
                    topLeft = Offset(x, y),
                    size = Size(barW, barH),
                    cornerRadius = CornerRadius(14f, 14f)
                )
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            bars.forEach { (label, value) ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${value.toInt()}",
                        style = MaterialTheme.typography.labelSmall,
                        color = aiColors.accentBlue,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun MetricPill(
    label: String,
    value: String,
    accent: Color = ElectricBlue,
    modifier: Modifier = Modifier
) {
    val aiColors = AiThemeColors
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = accent.copy(alpha = if (aiColors.isDark) 0.14f else 0.10f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = accent,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun StatusDot(
    online: Boolean = true,
    label: String
) {
    val aiColors = AiThemeColors
    val dotColor = if (online) aiColors.accentEmerald else aiColors.accentRose
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(dotColor)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = dotColor,
            fontWeight = FontWeight.SemiBold
        )
    }
}
