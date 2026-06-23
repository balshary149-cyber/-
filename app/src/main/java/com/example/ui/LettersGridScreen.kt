package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ArabicAlphabet
import com.example.model.ArabicLetter
import com.example.util.SpeechHelper
import com.example.ui.theme.*

@Composable
fun LettersGridScreen(
    speechHelper: SpeechHelper,
    earnedStars: Int,
    completedLetters: Set<String>,
    onLetterSelected: (ArabicLetter) -> Unit,
    onNavigateToGames: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SleekBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            // Scrollable Content area (excluding sticky bottom navigation bar)
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(modifier = Modifier.height(34.dp))

                // App Bar: Profile & Stats (Sleek Interface style, Arabic RTL)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Profile Info (Left alignment in RTL context)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Round dynamic user avatar
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(SleekMascotBg)
                                .border(2.dp, SleekMascotBorder, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "ن",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = SleekMascotText
                            )
                        }
                        
                        // Text greeting
                        Column {
                            Text(
                                text = "مرحباً،",
                                fontSize = 12.sp,
                                color = Color(0xFF49454F),
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "نُورُ البَطَلِ 🏅",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = SleekText
                            )
                        }
                    }

                    // Stars Display Badge
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(SleekNavBar)
                            .border(1.dp, SleekDivider, RoundedCornerShape(20.dp))
                            .padding(horizontal = 14.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = String.format("%,d", earnedStars),
                            fontWeight = FontWeight.Bold,
                            color = SleekPrimary,
                            fontSize = 14.sp
                        )
                        Text(text = "⭐", fontSize = 14.sp)
                    }
                }

                // Daily Progress Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = SleekSecondary),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column {
                                Text(
                                    text = "رحلة الحروف اليومية",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SleekMascotText,
                                    lineHeight = 22.sp
                                )
                                Text(
                                    text = "أكمل ٣ مستويات للحصول على وسام",
                                    fontSize = 12.sp,
                                    color = Color(0xFF49454F),
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                            }
                            Text(text = "🎁", fontSize = 28.sp)
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Progress bar computations
                        val totalLetters = ArabicAlphabet.list.size
                        val completedCount = completedLetters.size
                        val progressFraction = if (totalLetters > 0) completedCount.toFloat() / totalLetters else 0f
                        
                        LinearProgressIndicator(
                            progress = { progressFraction },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(5.dp)),
                            color = SleekPrimary,
                            trackColor = Color.White
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "بداية",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF49454F)
                            )
                            Text(
                                text = "${(progressFraction * 100).toInt()}%",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF49454F)
                            )
                            Text(
                                text = "الهدف",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF49454F)
                            )
                        }
                    }
                }

                // Quick Activity Options Grid (2 columns: Tracing & Intelligence Games)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Quick learn drawing card
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(16.dp))
                            .background(SleekBlue)
                            .clickable {
                                // Find first non-completed letter, or pick a random one
                                val nextUncompleted = ArabicAlphabet.list.find { !completedLetters.contains(it.letter) }
                                    ?: ArabicAlphabet.list.first()
                                onLetterSelected(nextUncompleted)
                            }
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(text = "✍️", fontSize = 24.sp)
                        Text(
                            text = "تعلّم الرسم",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = SleekBlueText
                        )
                    }

                    // Games action trigger
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(16.dp))
                            .background(SleekPink)
                            .clickable(onClick = onNavigateToGames)
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(text = "🎮", fontSize = 24.sp)
                        Text(
                            text = "ألعاب الذكاء",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = SleekPinkText
                        )
                    }
                }

                Text(
                    text = "رحلتنا مع الحروف 📚",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = SleekText,
                    modifier = Modifier.padding(top = 16.dp, bottom = 10.dp)
                )

                // Grid of 28 learning letters
                LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    contentPadding = PaddingValues(bottom = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(ArabicAlphabet.list) { item ->
                        val colorHex = item.colorHex
                        val itemColor = Color(android.graphics.Color.parseColor(colorHex))
                        val isCompleted = completedLetters.contains(item.letter)

                        Card(
                            modifier = Modifier
                                .aspectRatio(1.0f)
                                .clickable {
                                    speechHelper.speak(item.name)
                                    onLetterSelected(item)
                                }
                                .border(
                                    2.dp,
                                    if (isCompleted) Color(0xFF4CAF50) else SleekDivider,
                                    RoundedCornerShape(18.dp)
                                ),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Box(modifier = Modifier.fillMaxSize()) {
                                // Completed badge upper-right
                                if (isCompleted) {
                                    Box(
                                        modifier = Modifier
                                            .size(16.dp)
                                            .align(Alignment.TopEnd)
                                            .background(Color(0xFF4CAF50), RoundedCornerShape(bottomStart = 8.dp)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(text = "✓", fontSize = 10.sp, color = Color.White, fontWeight = FontWeight.Bold)
                                    }
                                }

                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(4.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                    ) {
                                        Text(
                                            text = item.letter,
                                            fontSize = 30.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isCompleted) Color(0xFF2E7D32) else itemColor,
                                            textAlign = TextAlign.Center
                                        )
                                        Spacer(modifier = Modifier.height(1.dp))
                                        Text(
                                            text = item.name,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = Color.Gray,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                            }
                        }
                    }
                }
            }

            // Material Sleek Style Navigation Bar at the bottom
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SleekNavBar)
                    .border(1.dp, SleekDivider, RoundedCornerShape(0.dp))
                    .padding(horizontal = 24.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Navigation Active Button
                Column(
                    modifier = Modifier.clickable { },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(SleekSecondary)
                            .padding(horizontal = 20.dp, vertical = 4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "🏠", fontSize = 20.sp)
                    }
                    Text(
                        text = "الرئيسية",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = SleekText
                    )
                }

                // Library / Books
                Column(
                    modifier = Modifier
                        .alpha(0.6f)
                        .clickable {
                            speechHelper.speak("المكتبة ستتوفر قريباً!")
                        },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(text = "📚", fontSize = 18.sp)
                    Text(
                        text = "المكتبة",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF49454F)
                    )
                }

                // Achievements
                Column(
                    modifier = Modifier
                        .alpha(0.6f)
                        .clickable {
                            speechHelper.speak("الأوسمة والإنجازات ستتوفر قريباً!")
                        },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(text = "🏆", fontSize = 18.sp)
                    Text(
                        text = "الإنجازات",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF49454F)
                    )
                }

                // Settings
                Column(
                    modifier = Modifier
                        .alpha(0.6f)
                        .clickable {
                            speechHelper.speak("صفحة الإعدادات ستتوفر قريباً!")
                        },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(text = "⚙️", fontSize = 18.sp)
                    Text(
                        text = "الإعدادات",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF49454F)
                    )
                }
            }
        }
    }
}

