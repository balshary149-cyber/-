package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ArabicLetter
import com.example.util.SpeechHelper
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LetterDetailsScreen(
    letter: ArabicLetter,
    speechHelper: SpeechHelper,
    isMastered: Boolean,
    onMarkMastered: () -> Unit,
    onBack: () -> Unit
) {
    val themeColor = Color(android.graphics.Color.parseColor(letter.colorHex))
    val scrollState = rememberScrollState()
    var showMasteredCelebration by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "تَفَاصِيلُ الحَرْفِ: ${letter.name}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = SleekText
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "رجوع",
                            tint = SleekText
                        )
                    }
                },
                actions = {
                    if (isMastered) {
                        Row(
                            modifier = Modifier
                                .padding(end = 12.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFFE8F5E9))
                                .padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(text = "👑", fontSize = 14.sp)
                            Text(
                                text = "مُكْتَمَل",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF2E7D32)
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = SleekNavBar)
            )
        },
        containerColor = SleekBg
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(scrollState)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            
            // 1. Interactive Letter Vowel Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, themeColor.copy(alpha = 0.3f), RoundedCornerShape(24.dp)),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Giant letter display
                    Box(
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(112.dp)
                                .clip(CircleShape)
                                .background(themeColor.copy(alpha = 0.12f))
                                .border(2.dp, themeColor.copy(alpha = 0.4f), CircleShape)
                                .clickable {
                                    speechHelper.speak(letter.name)
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = letter.letter,
                                fontSize = 68.sp,
                                fontWeight = FontWeight.Bold,
                                color = themeColor,
                                textAlign = TextAlign.Center
                            )
                        }

                        // Little floating sound speaker badge
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .align(Alignment.BottomEnd)
                                .clip(CircleShape)
                                .background(SleekPrimary)
                                .border(1.5.dp, Color.White, CircleShape)
                                .clickable {
                                    speechHelper.speak(letter.name)
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.VolumeUp,
                                contentDescription = "استمع للحرف",
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "اسْمُ الحَرْف: ${letter.name}",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = SleekText
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "اضْغَطْ عَلَى الحَرْفِ لِتَسْمَعَ نُطْقَهُ 🎵",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = SleekPrimary
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Pronunciation of short vowels block
                    Text(
                        text = "نُطْقُ الحَرَكَاتِ الثَّلَاثَةِ (الحَرَكَاتُ القَصِيرَةُ)",
                        fontSize = 13.sp,
                        color = Color.Gray,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Vowel cards
                        VowelItemCard(
                            vowelSymbol = letter.withFatha,
                            vowelName = "الفَتْحَة (ـَ)",
                            soundExample = letter.soundFatha,
                            cardColor = Color(0xFFFFEBEE),
                            textColor = Color(0xFFC62828),
                            buttonWidthFraction = 0.33f,
                            onClick = {
                                speechHelper.speak(letter.soundFatha)
                            },
                            modifier = Modifier.weight(1f)
                        )

                        VowelItemCard(
                            vowelSymbol = letter.withDamma,
                            vowelName = "الضَّمَّة (ـُ)",
                            soundExample = letter.soundDamma,
                            cardColor = Color(0xFFE8F5E9),
                            textColor = Color(0xFF2E7D32),
                            buttonWidthFraction = 0.33f,
                            onClick = {
                                speechHelper.speak(letter.soundDamma)
                            },
                            modifier = Modifier.weight(1f)
                        )

                        VowelItemCard(
                            vowelSymbol = letter.withKasra,
                            vowelName = "الكَسْرَة (ـِ)",
                            soundExample = letter.soundKasra,
                            cardColor = Color(0xFFE3F2FD),
                            textColor = Color(0xFF1565C0),
                            buttonWidthFraction = 0.33f,
                            onClick = {
                                speechHelper.speak(letter.soundKasra)
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // 2. Word Example Illustration Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, Color(0xFFE2E8F0), RoundedCornerShape(24.dp)),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { speechHelper.speak("${letter.word}") }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(70.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0xFFFFF9C4)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = letter.emoji, fontSize = 42.sp)
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "مِّثَالٌ عَلَى الحَرْفِ",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = letter.word,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF334155)
                        )
                    }

                    IconButton(
                        onClick = { speechHelper.speak("${letter.word}") },
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0xFFEDE7F6))
                    ) {
                        Icon(
                            imageVector = Icons.Default.VolumeUp,
                            contentDescription = "استماع الكلمة",
                            tint = Color(0xFF673AB7)
                        )
                    }
                }
            }

            // 3. Shapes & Forms positions Card (Beginning, Middle, End)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, Color(0xFFE2E8F0), RoundedCornerShape(24.dp)),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "أَشْكَالُ الحَرْفِ وفِي الكَلِمَةِ",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        LetterFormItem(formTitle = "مُنْفَرِد", shapeText = letter.isolated, modifier = Modifier.weight(1f))
                        LetterFormItem(formTitle = "أَوَّل الكَلِمَة", shapeText = letter.initial, modifier = Modifier.weight(1f))
                        LetterFormItem(formTitle = "وَسَط الكَلِمَة", shapeText = letter.medial, modifier = Modifier.weight(1f))
                        LetterFormItem(formTitle = "آخِر الكَلِمَة", shapeText = letter.final, modifier = Modifier.weight(1f))
                    }
                }
            }

            // 4. Letter Writing Tracing Board Wrapper
            LetterTracingCanvas(
                letter = letter,
                onTracingCompleted = {
                    onMarkMastered()
                    showMasteredCelebration = true
                    speechHelper.speak("أَحْسَنْتَ رَسْمَ الحَرْفِ يَا بَطَلْ!")
                },
                modifier = Modifier.fillMaxWidth()
            )

            ConfettiCelebration(
                visible = showMasteredCelebration,
                title = "أَحْسَنْتَ رَسْمَ الحَرْفِ! ⭐",
                message = "لَقَدْ قُمْتَ بِكِتَابَةِ حَرْفِ (${letter.letter}) بِشَكْلٍ صَحِيحٍ وبَارِعٍ. أَنْتَ رَائِعٌ جِدّاً!",
                buttonText = "المَزِيدُ مِنَ الحُرُوفِ 🌟",
                onDismiss = {
                    showMasteredCelebration = false
                }
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun VowelItemCard(
    vowelSymbol: String,
    vowelName: String,
    soundExample: String,
    cardColor: Color,
    textColor: Color,
    buttonWidthFraction: Float,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(cardColor)
            .border(1.dp, textColor.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = vowelSymbol,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = textColor,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = vowelName,
                fontSize = 11.sp,
                color = textColor.copy(alpha = 0.8f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun LetterFormItem(
    formTitle: String,
    shapeText: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = formTitle,
            fontSize = 11.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .width(55.dp)
                .height(45.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFF1F5F9)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = shapeText,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF334155),
                textAlign = TextAlign.Center
            )
        }
    }
}
