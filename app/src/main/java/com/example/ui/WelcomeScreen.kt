package com.example.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.util.SpeechHelper
import com.example.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun WelcomeScreen(
    speechHelper: SpeechHelper,
    onStartLearning: () -> Unit
) {
    // Play greeting narration when screen mounts
    LaunchedEffect(Unit) {
        delay(400)
        speechHelper.speak("مَرْحَبًا بِكَ فِي بَرْنَامَج حُرُوف النُّور لِنَتَعَلَّم العَرَبِيَّة مَعاً")
    }

    // Gentle infinite breathing animation for the mascot
    val infiniteTransition = rememberInfiniteTransition(label = "mascot")
    
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    val softRotation by infiniteTransition.animateFloat(
        initialValue = -3f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(2500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "rotation"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        SleekBg, 
                        SleekSecondary.copy(alpha = 0.4f),
                        SleekNavBar
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            
            Spacer(modifier = Modifier.height(20.dp))

            // App title area
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "🌟 حُرُوفُ النُّورِ 🌟",
                    fontSize = 38.sp,
                    fontWeight = FontWeight.Bold,
                    color = SleekPrimary,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "رِحْلَتِي التَّفَاعُلِيَّةُ لِتَعَلُّمِ لُغَةِ الضَّادِ الجميلة",
                    fontSize = 15.sp,
                    color = SleekText,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Medium
                )
            }

            // Central mascot container with our generated app icon image
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(190.dp)
                        .scale(pulseScale)
                        .rotate(softRotation)
                        .clip(RoundedCornerShape(40.dp))
                        .background(Color.White)
                        .border(3.dp, SleekMascotBorder, RoundedCornerShape(40.dp))
                        .padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_app_icon_1782175741325),
                        contentDescription = "تميمة حروف النور",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(32.dp))
                    )
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Cute star badges representing high-fidelity game elements
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "⭐", fontSize = 24.sp)
                    Text(text = "👑", fontSize = 32.sp)
                    Text(text = "⭐", fontSize = 24.sp)
                }
            }

            // Bottom CTA actions
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Button(
                    onClick = {
                        speechHelper.speak("أَحْسَنْت! هَيَّا بِنَا نَبْدَأ")
                        onStartLearning()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SleekPrimary),
                    shape = RoundedCornerShape(24.dp),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                ) {
                    Text(
                        text = "هَيَّا بِنَا نَبْدَأُ التَّعَلُّمَ! 🚀",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "تطبيق سهل وممتع - خالي من الإعلانات ١٠٠٪",
                    fontSize = 11.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}
