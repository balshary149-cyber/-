package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ui.theme.*
import kotlinx.coroutines.delay
import kotlin.random.Random

// 1. Structural Class for Dynamic Confetti Particles
data class ConfettiParticle(
    var x: Float,
    var y: Float,
    var vx: Float,
    var vy: Float,
    var color: Color,
    var size: Float,
    var angle: Float,
    var rotationSpeed: Float,
    var shapeType: Int, // 0: Circle, 1: Square, 2: Triangle, 3: Star
    var alpha: Float = 1.0f,
    var maxLifetime: Int,
    var age: Int = 0
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfettiCelebration(
    visible: Boolean,
    title: String,
    message: String,
    buttonText: String = "تَابِعِ التَّعَلُّمَ 🚀",
    onDismiss: () -> Unit
) {
    if (!visible) return

    // Screen dimensions holder for correct dynamic boundaries
    var canvasWidth by remember { mutableStateOf(800f) }
    var canvasHeight by remember { mutableStateOf(1600f) }

    // Cheerful, candy-like palette for visual richness
    val confettiColors = listOf(
        Color(0xFFFFC107), // Golden yellow
        Color(0xFFE91E63), // Cheerful pink
        Color(0xFF00BCD4), // Lively cyan
        Color(0xFF4CAF50), // Fresh green
        Color(0xFF9C27B0), // Soft purple
        Color(0xFFFF5722), // Vibrant orange
        Color(0xFF3F51B5)  // Bright indigo
    )

    // Particle state holder
    val particles = remember { mutableStateListOf<ConfettiParticle>() }

    // Initialize particles when the dialog becomes visible
    LaunchedEffect(visible) {
        if (visible) {
            particles.clear()
            // Spawn 100 particles with a mix of center-out explosion and top-falling physics
            repeat(110) {
                val isExplosion = Random.nextBoolean()
                val px = if (isExplosion) canvasWidth / 2f else Random.nextFloat() * canvasWidth
                val py = if (isExplosion) canvasHeight / 2.2f else -Random.nextFloat() * 100f
                
                val speedX = if (isExplosion) (Random.nextFloat() - 0.5f) * 16f else (Random.nextFloat() - 0.5f) * 6f
                val speedY = if (isExplosion) (Random.nextFloat() - 0.6f) * 18f else Random.nextFloat() * 10f + 5f

                particles.add(
                    ConfettiParticle(
                        x = px,
                        y = py,
                        vx = speedX,
                        vy = speedY,
                        color = confettiColors.random(),
                        size = Random.nextFloat() * 20f + 14f,
                        angle = Random.nextFloat() * 360f,
                        rotationSpeed = (Random.nextFloat() - 0.5f) * 12f,
                        shapeType = Random.nextInt(4),
                        maxLifetime = Random.nextInt(150, 300)
                    )
                )
            }
        }
    }

    // Frame Tick Update Loop (Using standard animation loop for performance and fluidity)
    LaunchedEffect(visible) {
        if (visible) {
            while (true) {
                withFrameMillis { frameTime ->
                    for (i in particles.indices) {
                        val p = particles[i]
                        p.age += 1
                        
                        // Physics: Gravity pull + simple air resistance
                        p.vy += 0.28f // Gravity acceleration
                        p.vx *= 0.985f // Drag
                        
                        // Update coordinates
                        p.x += p.vx
                        p.y += p.vy
                        p.angle += p.rotationSpeed

                        // Fade out near the end of lifetime or if falling past the screen bottom
                        if (p.age > p.maxLifetime || p.y > canvasHeight + 50f) {
                            // Reset particle to top for continuously active celebration
                            p.y = -20f
                            p.x = Random.nextFloat() * canvasWidth
                            p.vx = (Random.nextFloat() - 0.5f) * 6f
                            p.vy = Random.nextFloat() * 8f + 4f
                            p.age = 0
                        }
                    }
                }
                delay(12) // Approximately 60-80 FPS simulation tick rate
            }
        }
    }

    // Custom non-blocking visual overlay dialog
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = false,
            usePlatformDefaultWidth = false // Allows custom padding/size styling
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.52f)),
            contentAlignment = Alignment.Center
        ) {
            // Full screen Confetti Canvas drawing layer
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(
                        onClick = {},
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() }
                    )
            ) {
                // Keep dimensions synchronized dynamically
                canvasWidth = size.width
                canvasHeight = size.height

                // Draw each particle meticulously
                particles.forEach { p ->
                    rotate(p.angle, Offset(p.x, p.y)) {
                        when (p.shapeType) {
                            0 -> { // Circle
                                drawCircle(
                                    color = p.color.copy(alpha = p.alpha),
                                    radius = p.size / 2f,
                                    center = Offset(p.x, p.y)
                                )
                            }
                            1 -> { // Square
                                drawRect(
                                    color = p.color.copy(alpha = p.alpha),
                                    topLeft = Offset(p.x - p.size / 2f, p.y - p.size / 2f),
                                    size = Size(p.size, p.size)
                                )
                            }
                            2 -> { // Triangle
                                val path = Path().apply {
                                    moveTo(p.x, p.y - p.size / 1.7f)
                                    lineTo(p.x - p.size / 1.7f, p.y + p.size / 1.7f)
                                    lineTo(p.x + p.size / 1.7f, p.y + p.size / 1.7f)
                                    close()
                                }
                                drawPath(path = path, color = p.color.copy(alpha = p.alpha))
                            }
                            3 -> { // Mini Star
                                val path = Path().apply {
                                    val r1 = p.size / 2f
                                    val r2 = p.size / 5f
                                    val outerPoints = 5
                                    for (step in 0 until 10) {
                                        val angleRad = Math.toRadians((step * 36 - 90).toDouble())
                                        val r = if (step % 2 == 0) r1 else r2
                                        val px = p.x + r * kotlin.math.cos(angleRad).toFloat()
                                        val py = p.y + r * kotlin.math.sin(angleRad).toFloat()
                                        if (step == 0) moveTo(px, py) else lineTo(px, py)
                                    }
                                    close()
                                }
                                drawPath(path = path, color = p.color.copy(alpha = p.alpha))
                            }
                        }
                    }
                }
            }

            // Beautiful glassmorphic dialog card dialog
            Card(
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .widthIn(max = 420.dp)
                    .padding(16.dp),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    // Golden floating award badge
                    Box(
                        modifier = Modifier
                            .size(100.dp)
                            .clip(CircleShape)
                            .background(SleekMascotBg)
                            .border(3.dp, SleekMascotBorder, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(text = "👑", fontSize = 48.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Title
                    Text(
                        text = title,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = SleekMascotText,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Description
                    Text(
                        text = message,
                        fontSize = 15.sp,
                        color = Color(0xFF49454F),
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center,
                        lineHeight = 22.sp,
                        modifier = Modifier.padding(horizontal = 12.dp)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Sparkle icons rating
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "⭐", fontSize = 24.sp)
                        Text(text = "🏆", fontSize = 32.sp)
                        Text(text = "⭐", fontSize = 24.sp)
                    }

                    Spacer(modifier = Modifier.height(26.dp))

                    // Playful CTA Button with satisfying tactile feedback shape
                    Button(
                        onClick = onDismiss,
                        colors = ButtonDefaults.buttonColors(containerColor = SleekPrimary),
                        shape = RoundedCornerShape(24.dp),
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 3.dp,
                            pressedElevation = 0.dp
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                    ) {
                        Text(
                            text = buttonText,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}
