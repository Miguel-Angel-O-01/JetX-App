package com.example.jetx.presentation.components.concierge

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlightTakeoff
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.changedToUp
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun JetXDraggableConciergeBubble(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val configuration = LocalConfiguration.current
    val density = LocalDensity.current

    val screenWidthPx = with(density) { configuration.screenWidthDp.dp.toPx() }
    val screenHeightPx = with(density) { configuration.screenHeightDp.dp.toPx() }

    val bubbleSizeDp = 58.dp
    val bubbleSizePx = with(density) { bubbleSizeDp.toPx() }
    val marginPx = with(density) { 16.dp.toPx() }

    val offsetX = remember { Animatable(screenWidthPx - bubbleSizePx - marginPx) }
    val offsetY = remember { Animatable(screenHeightPx * 0.70f) }

    val coroutineScope = rememberCoroutineScope()
    var isDragging by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .offset { IntOffset(offsetX.value.roundToInt(), offsetY.value.roundToInt()) }
            .size(bubbleSizeDp)
            .shadow(16.dp, CircleShape, ambientColor = Color.Black, spotColor = Color.Black)
            .clip(CircleShape)
            // Anillo sutil plata/grafito VIP en lugar del degradado multicolor
            .background(
                Brush.sweepGradient(
                    listOf(
                        Color(0xFFE2E8F0).copy(alpha = 0.6f),
                        Color(0xFF475569).copy(alpha = 0.3f),
                        Color(0xFFFFFFFF).copy(alpha = 0.8f),
                        Color(0xFF1E293B).copy(alpha = 0.4f),
                        Color(0xFFE2E8F0).copy(alpha = 0.6f)
                    )
                )
            )
            .padding(2.5.dp)
            .clip(CircleShape)
            .background(Color(0xFF0A0D14))
            .border(1.dp, Color.White.copy(alpha = 0.15f), CircleShape)
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragStart = { isDragging = true },
                    onDragEnd = {
                        isDragging = false
                        coroutineScope.launch {
                            val targetX = if (offsetX.value + bubbleSizePx / 2 < screenWidthPx / 2) {
                                marginPx
                            } else {
                                screenWidthPx - bubbleSizePx - marginPx
                            }
                            offsetX.animateTo(
                                targetValue = targetX,
                                animationSpec = spring(
                                    dampingRatio = Spring.DampingRatioMediumBouncy,
                                    stiffness = Spring.StiffnessLow
                                )
                            )
                        }
                    },
                    onDragCancel = { isDragging = false },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        coroutineScope.launch {
                            val newX = (offsetX.value + dragAmount.x).coerceIn(marginPx, screenWidthPx - bubbleSizePx - marginPx)
                            val newY = (offsetY.value + dragAmount.y).coerceIn(marginPx + 80f, screenHeightPx - bubbleSizePx - 180f)
                            offsetX.snapTo(newX)
                            offsetY.snapTo(newY)
                        }
                    }
                )
            }
            .pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) {
                        val event = awaitPointerEvent()
                        if (event.changes.all { !it.isConsumed && it.changedToUp() } && !isDragging) {
                            onClick()
                        }
                    }
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Default.FlightTakeoff,
            contentDescription = "Jet X Concierge",
            tint = Color.White,
            modifier = Modifier.size(24.dp)
        )
    }
}