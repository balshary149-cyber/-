package com.example.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ColorLens
import androidx.compose.material.icons.filled.Undo
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.animation.core.*
import androidx.compose.ui.graphics.PathEffect
import com.example.ui.theme.*
import com.example.model.ArabicLetter

data class LineStroke(
    val points: List<Offset>,
    val color: Color,
    val width: Float = 24f
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LetterTracingCanvas(
    letter: ArabicLetter,
    onTracingCompleted: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val brushColors = listOf(
        Color(0xFFFF1744), // Crimson
        Color(0xFF00E676), // Neon green
        Color(0xFF2979FF), // Bright blue
        Color(0xFFFFEA00), // Sunshine yellow
        Color(0xFFD500F9), // Neon magenta
        Color(0xFFFF9100)  // Deep orange
    )

    var currentBrushColor by remember { mutableStateOf(brushColors[0]) }
    var currentPathPoints = remember { mutableStateListOf<Offset>() }
    val completedStrokes = remember { mutableStateListOf<LineStroke>() }
    
    // Track guide points hit by drawing
    val targetRadius = 45f
    val hitStatus = remember(letter) { mutableStateMapOf<Int, Boolean>() }
    
    var showVisualHelp by remember { mutableStateOf(true) }
    
    val infiniteTransition = rememberInfiniteTransition(label = "tracing_guide")
    val guideProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = if (letter.tracingPoints.size > 1) (letter.tracingPoints.size - 1).toFloat() else 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "guide_progress"
    )
    
    LaunchedEffect(letter) {
        completedStrokes.clear()
        currentPathPoints.clear()
        hitStatus.clear()
        letter.tracingPoints.forEachIndexed { index, _ ->
            hitStatus[index] = false
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Color.White)
            .border(2.dp, Color(0xFFF0F0F0), RoundedCornerShape(24.dp))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Label instruction
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "مَرْحَلَةُ كِتَابَةِ الحَرْفِ",
                    style = MaterialTheme.typography.titleMedium,
                    color = SleekPrimary
                )
                
                // Toggle visual help
                IconButton(
                    onClick = { showVisualHelp = !showVisualHelp },
                    modifier = Modifier.size(34.dp)
                ) {
                    Text(
                        text = if (showVisualHelp) "💡" else "📴",
                        fontSize = 18.sp
                    )
                }
            }
            
            // Checkmark or reward when tracing points are hit
            val hitCount = hitStatus.values.count { it }
            val totalPoints = letter.tracingPoints.size
            if (totalPoints > 0) {
                Text(
                    text = "الرَّسْم: $hitCount / $totalPoints ⭐",
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (hitCount == totalPoints) Color(0xFF4CAF50) else Color.Gray,
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (hitCount == totalPoints) Color(0xFFE8F5E9) else Color(0xFFF5F5F5))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Interative blackboard container
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFFFAF9F6)) // Warm blackboard cream
                .border(2.dp, Color(0xFFE2E8F0), RoundedCornerShape(16.dp))
        ) {
            val width = constraints.maxWidth.toFloat()
            val height = constraints.maxHeight.toFloat()
            
            // Re-calculate guide points positions in pixels based on layout scale
            val guideOffsets = remember(letter, width, height) {
                letter.tracingPoints.map { (px, py) ->
                    Offset(width * (px / 100f), height * (py / 100f))
                }
            }

            val animatedGuideOffset = remember(guideProgress, guideOffsets) {
                if (guideOffsets.size < 2) {
                    Offset.Zero
                } else {
                    val idx = guideProgress.toInt().coerceIn(0, guideOffsets.size - 2)
                    val fraction = guideProgress - idx
                    val p1 = guideOffsets[idx]
                    val p2 = guideOffsets[idx + 1]
                    Offset(
                        x = p1.x + (p2.x - p1.x) * fraction,
                        y = p1.y + (p2.y - p1.y) * fraction
                    )
                }
            }

            // Canvas drawing area
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(letter, guideOffsets) {
                        detectDragGestures(
                            onDragStart = { offset ->
                                currentPathPoints.clear()
                                currentPathPoints.add(offset)
                                
                                // See if we matched any guide point
                                guideOffsets.forEachIndexed { i, guide ->
                                    if ((offset - guide).getDistance() < targetRadius) {
                                        hitStatus[i] = true
                                    }
                                }
                            },
                            onDrag = { change, dragAmount ->
                                change.consume()
                                val newOffset = currentPathPoints.lastOrNull()?.let { it + dragAmount } ?: change.position
                                currentPathPoints.add(newOffset)
                                
                                // Match guide points
                                guideOffsets.forEachIndexed { i, guide ->
                                    if ((newOffset - guide).getDistance() < targetRadius) {
                                        if (hitStatus[i] == false) {
                                            hitStatus[i] = true
                                            if (hitStatus.values.count { it } == guideOffsets.size) {
                                                onTracingCompleted()
                                            }
                                        }
                                    }
                                }
                            },
                            onDragEnd = {
                                if (currentPathPoints.isNotEmpty()) {
                                    completedStrokes.add(
                                        LineStroke(
                                            points = currentPathPoints.toList(),
                                            color = currentBrushColor
                                        )
                                    )
                                    currentPathPoints.clear()
                                }
                            }
                        )
                    }
            ) {
                // 1. Draw huge Arabic letter silhouette template in light gray in background
                val letterTextSize = 180.dp.toPx()
                drawContext.canvas.nativeCanvas.apply {
                    val paint = android.graphics.Paint().apply {
                        textSize = letterTextSize
                        color = android.graphics.Color.parseColor("#EAEAEA")
                        textAlign = android.graphics.Paint.Align.CENTER
                        style = android.graphics.Paint.Style.FILL
                        typeface = android.graphics.Typeface.DEFAULT_BOLD
                    }
                    val x = size.width / 2
                    val y = (size.height / 2) - ((paint.descent() + paint.ascent()) / 2)
                    drawText(letter.letter, x, y, paint)
                }

                // 1.5 Draw dashed lines & arrows between successive points for visual guidance
                if (showVisualHelp && guideOffsets.size > 1) {
                    val pathEffect = PathEffect.dashPathEffect(floatArrayOf(15f, 15f), 0f)
                    for (i in 0 until guideOffsets.size - 1) {
                        val p1 = guideOffsets[i]
                        val p2 = guideOffsets[i + 1]
                        
                        // Draw dashed line
                        drawLine(
                            color = Color(0xFFB0BEC5), // Light steel gray
                            start = p1,
                            end = p2,
                            strokeWidth = 6f,
                            pathEffect = pathEffect,
                            cap = StrokeCap.Round
                        )
                        
                        // Draw arrow head pointing from p1 to p2
                        drawDirectionalArrow(p1, p2, Color(0xFF78909C))
                    }
                }

                // 1.8 Draw animated moving indicator to show tracing guide in real-time
                if (showVisualHelp && guideOffsets.size > 1 && completedStrokes.isEmpty() && currentPathPoints.isEmpty()) {
                    // Draw outer glowing pulsing circle
                    drawCircle(
                        color = SleekPrimary.copy(alpha = 0.25f),
                        radius = 28f + (kotlin.math.sin(guideProgress * kotlin.math.PI * 2f).toFloat() * 6f),
                        center = animatedGuideOffset
                    )
                    // Draw inner glowing core
                    drawCircle(
                        color = SleekPrimary,
                        radius = 10f,
                        center = animatedGuideOffset
                    )
                    // Draw cute writing fingers emoji pointing to the spot
                    drawContext.canvas.nativeCanvas.apply {
                        val paint = android.graphics.Paint().apply {
                            textSize = 38f
                            textAlign = android.graphics.Paint.Align.CENTER
                        }
                        drawText("✍️", animatedGuideOffset.x + 15f, animatedGuideOffset.y - 15f, paint)
                    }
                }

                // 2. Draw template guide points and paths
                guideOffsets.forEachIndexed { idx, offset ->
                    val hit = hitStatus[idx] ?: false
                    // Outer pulsing ring
                    drawCircle(
                        color = if (hit) Color(0xFF81C784) else Color(0xFFFFCC80),
                        radius = if (hit) 26f else 22f,
                        center = offset,
                        style = Stroke(width = 4f)
                    )
                    // Inner dot
                    drawCircle(
                        color = if (hit) Color(0xFF4CAF50) else Color(0xFFFF9800),
                        radius = 12f,
                        center = offset
                    )
                    // Draw sequence number inside dot
                    drawContext.canvas.nativeCanvas.apply {
                        val paint = android.graphics.Paint().apply {
                            textSize = 24f
                            color = android.graphics.Color.WHITE
                            textAlign = android.graphics.Paint.Align.CENTER
                            typeface = android.graphics.Typeface.DEFAULT_BOLD
                        }
                        drawText((idx + 1).toString(), offset.x, offset.y + 8f, paint)
                    }
                }

                // 3. Draw Completed strokes
                completedStrokes.forEach { stroke ->
                    if (stroke.points.size > 1) {
                        val path = Path().apply {
                            val first = stroke.points.first()
                            moveTo(first.x, first.y)
                            for (i in 1 until stroke.points.size) {
                                lineTo(stroke.points[i].x, stroke.points[i].y)
                            }
                        }
                        drawPath(
                            path = path,
                            color = stroke.color,
                            style = Stroke(
                                width = stroke.width,
                                cap = StrokeCap.Round,
                                join = StrokeJoin.Round
                            )
                        )
                    }
                }

                // 4. Draw Current action line
                if (currentPathPoints.size > 1) {
                    val path = Path().apply {
                        val first = currentPathPoints.first()
                        moveTo(first.x, first.y)
                        for (i in 1 until currentPathPoints.size) {
                            lineTo(currentPathPoints[i].x, currentPathPoints[i].y)
                        }
                    }
                    drawPath(
                        path = path,
                        color = currentBrushColor,
                        style = Stroke(
                            width = 24f,
                            cap = StrokeCap.Round,
                            join = StrokeJoin.Round
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tool area: brush colors, undo, clear
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Colors selection
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = Icons.Default.ColorLens,
                    contentDescription = "الفرشاة",
                    tint = Color.Gray,
                    modifier = Modifier.size(24.dp)
                )
                
                // Color dots list
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(horizontal = 4.dp)
                ) {
                    brushColors.forEach { col ->
                        val isSelected = currentBrushColor == col
                        Box(
                            modifier = Modifier
                                .size(if (isSelected) 32.dp else 24.dp)
                                .clip(CircleShape)
                                .background(col)
                                .border(
                                    if (isSelected) 3.dp else 1.dp,
                                    if (isSelected) Color(0xFF333333) else Color.LightGray,
                                    CircleShape
                                )
                                .pointerInput(col) {
                                    detectDragGestures(onDrag = { change, _ -> change.consume() })
                                }
                                .clip(CircleShape)
                                .background(col)
                        ) {
                            Button(
                                onClick = { currentBrushColor = col },
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                                contentPadding = PaddingValues(0.dp),
                                modifier = Modifier.fillMaxSize()
                            ) {}
                        }
                    }
                }
            }

            // Undo & Clear buttons
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    onClick = {
                        if (completedStrokes.isNotEmpty()) {
                            completedStrokes.removeAt(completedStrokes.size - 1)
                            // Recalculate hitStatus based on remaining strokes? 
                            // Easier for kids: keep or clear status
                        }
                    },
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0xFFEDE7F6))
                ) {
                    Icon(
                        imageVector = Icons.Default.Undo,
                        contentDescription = "تراجع",
                        tint = Color(0xFF673AB7)
                    )
                }

                IconButton(
                    onClick = {
                        completedStrokes.clear()
                        currentPathPoints.clear()
                        letter.tracingPoints.forEachIndexed { index, _ ->
                            hitStatus[index] = false
                        }
                    },
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0xFFFFEBEE))
                ) {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = "مسح الكانفاس",
                        tint = Color(0xFFD32F2F)
                    )
                }
            }
        }
    }
}

fun androidx.compose.ui.graphics.drawscope.DrawScope.drawDirectionalArrow(
    p1: Offset,
    p2: Offset,
    color: Color
) {
    val dx = p2.x - p1.x
    val dy = p2.y - p1.y
    val distance = kotlin.math.sqrt(dx * dx + dy * dy)
    if (distance < 24f) return

    val midX = p1.x + dx * 0.5f
    val midY = p1.y + dy * 0.5f

    val angle = kotlin.math.atan2(dy, dx)
    val angleLeft = angle + kotlin.math.PI.toFloat() - (kotlin.math.PI.toFloat() / 6f)
    val angleRight = angle + kotlin.math.PI.toFloat() + (kotlin.math.PI.toFloat() / 6f)

    val arrowLength = 18f

    val ax = midX + arrowLength * kotlin.math.cos(angleLeft.toDouble()).toFloat()
    val ay = midY + arrowLength * kotlin.math.sin(angleLeft.toDouble()).toFloat()

    val bx = midX + arrowLength * kotlin.math.cos(angleRight.toDouble()).toFloat()
    val by = midY + arrowLength * kotlin.math.sin(angleRight.toDouble()).toFloat()

    drawLine(
        color = color,
        start = Offset(midX, midY),
        end = Offset(ax, ay),
        strokeWidth = 5f,
        cap = StrokeCap.Round
    )
    drawLine(
        color = color,
        start = Offset(midX, midY),
        end = Offset(bx, by),
        strokeWidth = 5f,
        cap = StrokeCap.Round
    )
}
