package com.companion.aura

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.abs
import kotlin.math.sin

@Composable
fun AuraCompanionUI(
    thoughtText: String,
    assetFile: String,
    onDrag: (Float, Float) -> Unit
) {
    var isExpanded by remember { mutableStateOf(false) }

    val infiniteTransition = rememberInfiniteTransition(label = "AuraFlightPhysics")
    val waveOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = keyframes { durationMillis = 2400 },
            repeatMode = RepeatMode.Restart
        ), label = "FloatingTranslation"
    )

    val verticalHover = sin(waveOffset) * 12f
    val wingsFlutter = abs(sin(waveOffset * 3)) * 30f

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .padding(8.dp)
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragStart = { isExpanded = !isExpanded },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        onDrag(dragAmount.x, dragAmount.y)
                    }
                )
            }
            .offset(y = verticalHover.dp)
    ) {
        Box(
            modifier = Modifier.size(75.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val center = Offset(size.width / 2, size.height / 2)

                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFFB2EBF2), Color(0x00E0F7FA)),
                        center = center,
                        radius = size.width / 1.8f
                    ),
                    radius = size.width / 1.8f
                )

                val wingWidth = 45f + wingsFlutter
                drawOval(
                    color = if (assetFile == "1552.jpg") Color(0xFF00E5FF) else Color(0xFFE1BEE7),
                    topLeft = Offset(center.x - wingWidth - 10f, center.y - 25f),
                    size = androidx.compose.ui.geometry.Size(wingWidth, 50f)
                )
                drawOval(
                    color = if (assetFile == "1552.jpg") Color(0xFF00E5FF) else Color(0xFFE1BEE7),
                    topLeft = Offset(center.x + 10f, center.y - 25f),
                    size = androidx.compose.ui.geometry.Size(wingWidth, 50f)
                )

                drawCircle(color = Color.White, center = center, radius = 18f)
                drawCircle(
                    color = if (assetFile == "1552.jpg") Color(0xFF00B0FF) else Color(0xFFD500F9),
                    center = center,
                    radius = 12f
                )
            }
        }

        AnimatedVisibility(
            visible = isExpanded && thoughtText.isNotEmpty(),
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            Box(
                modifier = Modifier
                    .padding(start = 8.dp)
                    .background(Color(0xDD0A0E1A), RoundedCornerShape(16.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp)
                    .widthIn(max = 200.dp)
            ) {
                Text(
                    text = thoughtText,
                    color = Color(0xFFE0E6ED),
                    fontSize = 12.sp,
                    lineHeight = 16.sp
                )
            }
        }
    }
}

