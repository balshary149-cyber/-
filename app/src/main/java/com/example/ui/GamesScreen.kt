package com.example.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.*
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ArabicAlphabet
import com.example.model.ArabicLetter
import com.example.util.SpeechHelper
import com.example.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

enum class GameType {
    FIND_LETTER,   // Where is the letter
    MATCH_IMAGE,   // Match letter with picture
    SPELL_WORD     // Scrambled spelling
}

@OptIn(ExperimentalAnimationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun GamesScreen(
    speechHelper: SpeechHelper,
    earnedStars: Int,
    onAddStars: (Int) -> Unit,
    onBack: () -> Unit
) {
    var selectedGameType by remember { mutableStateOf<GameType?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "أَلْعَابُ حُرُوفِ النُّورِ  🎮",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = SleekPrimary
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {
                        if (selectedGameType != null) {
                            selectedGameType = null
                        } else {
                            onBack()
                        }
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "رجوع",
                            tint = SleekPrimary
                        )
                    }
                },
                actions = {
                    Row(
                        modifier = Modifier
                            .padding(end = 12.dp)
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
        ) {
            if (selectedGameType == null) {
                // Game selection list
                GameSelectionMenu(onSelectGame = { type ->
                    val desc = when (type) {
                        GameType.FIND_LETTER -> "لِنَلْعَب أَيْن الحَرْف"
                        GameType.MATCH_IMAGE -> "لِنَلْعَب طَابِق الصُّورَة"
                        GameType.SPELL_WORD -> "لِنَلْعَب تَرْكِيب الكَلِمَات"
                    }
                    speechHelper.speak(desc)
                    selectedGameType = type
                })
            } else {
                // Play active game
                ActiveGameBoard(
                    gameType = selectedGameType!!,
                    speechHelper = speechHelper,
                    onAddStars = onAddStars,
                    onNavigateBack = { selectedGameType = null }
                )
            }
        }
    }
}

@Composable
fun GameSelectionMenu(onSelectGame: (GameType) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "اخْتَرْ لُعْبَةً يَا بَطَل! 🎮",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = SleekPrimary,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        GameCard(
            title = "أَيْن الحَرْف؟ 🤔",
            description = "اسْمَعْ صَوْتَ الحَرْفِ وَابْحَثْ عَنْهُ بَيْنَ الاخْتِيَارَاتِ",
            emoji = "🔍",
            backgroundColor = Color(0xFFFFEBEE),
            borderColor = Color(0xFFEF9A9A),
            onClick = { onSelectGame(GameType.FIND_LETTER) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        GameCard(
            title = "طَابِق الصُّورَة 🦊",
            description = "ابْحَثْ عَنِ الصُّورَةِ الَّتِي تَبْدَأُ بِالحَرْفِ الصَّحِيحِ",
            emoji = "🎨",
            backgroundColor = Color(0xFFE8F5E9),
            borderColor = Color(0xFFA5D6A7),
            onClick = { onSelectGame(GameType.MATCH_IMAGE) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        GameCard(
            title = "حَدِيقَةُ الكَلِمَاتِ 🧩",
            description = "رَتِّبِ الحُرُوفَ المَبْعَثَرَةَ لِتُشَكِّلَ كَلِمَةً صَحِيحَةً",
            emoji = "🍎",
            backgroundColor = Color(0xFFE3F2FD),
            borderColor = Color(0xFF90CAF9),
            onClick = { onSelectGame(GameType.SPELL_WORD) }
        )
    }
}

@Composable
fun GameCard(
    title: String,
    description: String,
    emoji: String,
    backgroundColor: Color,
    borderColor: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .border(3.dp, borderColor, RoundedCornerShape(20.dp)),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .border(1.dp, borderColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = emoji, fontSize = 32.sp)
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.DarkGray
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    fontSize = 14.sp,
                    color = Color.Gray,
                    lineHeight = 18.sp
                )
            }
        }
    }
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun ActiveGameBoard(
    gameType: GameType,
    speechHelper: SpeechHelper,
    onAddStars: (Int) -> Unit,
    onNavigateBack: () -> Unit
) {
    val coroutineScope = rememberCoroutineScope()
    var currentQuestionNo by remember { mutableStateOf(1) }
    val totalQuestions = 5

    // Question State variables
    var activeLetter by remember { mutableStateOf(ArabicAlphabet.list.random()) }
    var optionLetters by remember { mutableStateOf<List<ArabicLetter>>(emptyList()) }
    var scrambleList by remember { mutableStateOf<List<Char>>(emptyList()) }
    val currentWordSpellResult = remember { mutableStateListOf<Char>() }

    // Visual feedback
    var selectedOption by remember { mutableStateOf<Any?>(null) }
    var showCorrectIndicator by remember { mutableStateOf(false) }
    var showWrongIndicator by remember { mutableStateOf(false) }
    var scoreCurrentRound by remember { mutableStateOf(0) }
    var isRoundComplete by remember { mutableStateOf(false) }

    fun generateNewQuestion() {
        showCorrectIndicator = false
        showWrongIndicator = false
        selectedOption = null

        val alphabet = ArabicAlphabet.list
        activeLetter = alphabet.random()

        when (gameType) {
            GameType.FIND_LETTER -> {
                val incorrect = alphabet.filter { it.letter != activeLetter.letter }.shuffled().take(2)
                optionLetters = (incorrect + activeLetter).shuffled()
                
                // Speak question
                coroutineScope.launch {
                    delay(300)
                    speechHelper.speak("أَيْنَ حَرْف: ${activeLetter.name}")
                }
            }
            GameType.MATCH_IMAGE -> {
                val incorrect = alphabet.filter { it.letter != activeLetter.letter }.shuffled().take(2)
                optionLetters = (incorrect + activeLetter).shuffled()
                
                // Speak question
                coroutineScope.launch {
                    delay(300)
                    speechHelper.speak("أَيُّ كَلِمَة تَبْدَأُ بِحَرْف: ${activeLetter.name}")
                }
            }
            GameType.SPELL_WORD -> {
                // Word spelling
                val wordText = activeLetter.word.replace("َّ", " ").replace("َ", "").replace("ُ", "").replace("ِ", "").replace("ّ", "").replace(" ", "")
                val chars = wordText.toList()
                scrambleList = chars.shuffled()
                currentWordSpellResult.clear()
                
                coroutineScope.launch {
                    delay(300)
                    speechHelper.speak("لِنُهَجِّي كَلِمَة: ${activeLetter.word}")
                }
            }
        }
    }

    LaunchedEffect(gameType, currentQuestionNo) {
        generateNewQuestion()
    }

    // Animated scale for option choice selection
    val animatedCorrectScale by animateFloatAsState(
        targetValue = if (showCorrectIndicator) 1.15f else 1.0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)
    )

    var showRoundConfetti by remember { mutableStateOf(false) }

    LaunchedEffect(isRoundComplete) {
        if (isRoundComplete) {
            showRoundConfetti = true
            speechHelper.speak("مُمْتَازٌ جِدًّا يَا بَطَلْ! لَقَدْ أَنْهَيْتَ كَافَّةَ التَّحَدِّيَاتِ بِنَجَاحْ! أَنْتَ رَائِعْ!")
        }
    }

    if (isRoundComplete) {
        // Round completion celebration screen
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "🎉🏆🏅", fontSize = 72.sp, modifier = Modifier.padding(bottom = 16.dp))
            Text(
                text = "مُمْتَازٌ جِدًّا يَا بَطَل!",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4CAF50),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "أَنْهَيْتَ جَمِيعَ التَّحَدِّيَاتِ بِنَجَاحٍ",
                fontSize = 18.sp,
                color = Color.DarkGray,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Reward card
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFDE7)),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, Color(0xFFFFF176), RoundedCornerShape(24.dp))
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "الأَوْسِمَةُ المَكْسُوبَة", fontSize = 16.sp, color = Color.Gray)
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = "⭐", fontSize = 48.sp)
                            Text(text = "+$scoreCurrentRound نَجْمَة", fontWeight = FontWeight.Bold, color = Color(0xFFF57F17))
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = "👑", fontSize = 48.sp)
                            Text(text = "رُتْبَةُ طَالِبِ النُّورِ", fontWeight = FontWeight.Bold, color = Color(0xFF5E35B1))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    onNavigateBack()
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5C6BC0)),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text(text = "الرُّجُوعُ لِقَائِمَةِ الأَلْعَابِ 🎮", fontSize = 18.sp, color = Color.White)
            }
        }

        ConfettiCelebration(
            visible = showRoundConfetti,
            title = "أَنْتَ بَطَلٌ حَقِيقِيٌّ! 🏆",
            message = "لَقَدْ كَسَبْتَ جَمِيعَ نُجُومِ هَذِهِ الجَوْلَةِ وتَخَطَّيْتَ جَمِيعَ المَرَاحِلِ يَا ذَكِيّ!",
            buttonText = "المَزِيدُ مِنَ التَّحَدِّيَاتِ 🚀",
            onDismiss = {
                showRoundConfetti = false
            }
        )
    } else {
        // Game Playing UI
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header progress indicators
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "السُّؤَال: $currentQuestionNo / $totalQuestions",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray
                )

                // Simple progress bar
                LinearProgressIndicator(
                    progress = { currentQuestionNo.toFloat() / totalQuestions },
                    modifier = Modifier
                        .width(150.dp)
                        .height(10.dp)
                        .clip(RoundedCornerShape(5.dp)),
                    color = Color(0xFF4CAF50),
                    trackColor = Color(0xFFCFD8DC)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Core Question Billboard
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.White)
                    .border(2.dp, Color(0xFFE2E8F0), RoundedCornerShape(24.dp))
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    when (gameType) {
                        GameType.FIND_LETTER -> {
                            // Instruction & Speaker helper logo
                            Text(text = "ابْحَثْ عَنْ حَرْفِ", fontSize = 18.sp, color = Color.Gray)
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = activeLetter.letter,
                                fontSize = 80.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(android.graphics.Color.parseColor(activeLetter.colorHex))
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(
                                onClick = { speechHelper.speak(activeLetter.letter) },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEDE7F6)),
                                elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                            ) {
                                Icon(Icons.Default.VolumeUp, contentDescription = "استماع", tint = Color(0xFF673AB7))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = "اسْتَمِعْ لِلصَّوْتِ", color = Color(0xFF673AB7))
                            }
                        }
                        GameType.MATCH_IMAGE -> {
                            // Shows a letters, and user needs to match starting illustration
                            Text(
                                text = "أَيُّ صُورَة تَبْدَأُ بِحَرْفِ ( ${activeLetter.letter} ) ؟",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = SleekText,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(18.dp))
                            Box(
                                modifier = Modifier
                                    .size(110.dp)
                                    .clip(CircleShape)
                                    .background(Color(android.graphics.Color.parseColor(activeLetter.colorHex)).copy(alpha = 0.15f))
                                    .border(2.dp, Color(android.graphics.Color.parseColor(activeLetter.colorHex)).copy(alpha = 0.4f), CircleShape)
                                    .clickable {
                                        speechHelper.speak("حرف ${activeLetter.name}")
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = activeLetter.letter,
                                    fontSize = 58.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(android.graphics.Color.parseColor(activeLetter.colorHex))
                                )
                                
                                // Small volume up badge
                                Icon(
                                    imageVector = Icons.Default.VolumeUp,
                                    contentDescription = "استماع للحرف",
                                    tint = Color(android.graphics.Color.parseColor(activeLetter.colorHex)),
                                    modifier = Modifier
                                        .size(24.dp)
                                        .align(Alignment.BottomEnd)
                                        .offset(x = (-4).dp, y = (-4).dp)
                                )
                            }
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "اضْغَطْ عَلَى الحَرْفِ أوِ الصَّوَرِ لِمَطَابَقَتِهَا 🎵",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = SleekPrimary,
                                textAlign = TextAlign.Center
                            )
                        }
                        GameType.SPELL_WORD -> {
                            Text(text = "رَتِّبِ حُرُوفَ هَذِهِ الصُّورَةِ", fontSize = 16.sp, color = Color.Gray)
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(text = activeLetter.emoji, fontSize = 72.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = activeLetter.word,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF37474F)
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            // Output slots
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                val expectedWord = activeLetter.word.replace("َّ", " ").replace("َ", "").replace("ُ", "").replace("ِ", "").replace("ّ", "").replace(" ", "")
                                expectedWord.forEachIndexed { idx, _ ->
                                    val filledChar = currentWordSpellResult.getOrNull(idx)
                                    Box(
                                        modifier = Modifier
                                            .size(50.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(if (filledChar != null) Color(0xFFE3F2FD) else Color(0xFFECEFF1))
                                            .border(
                                                2.dp,
                                                if (filledChar != null) Color(0xFF2196F3) else Color.LightGray,
                                                RoundedCornerShape(8.dp)
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (filledChar != null) {
                                            Text(text = filledChar.toString(), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Play Feedback messages (Confetti / Success dialogs)
            AnimatedVisibility(
                visible = showCorrectIndicator,
                enter = scaleIn() + fadeIn(),
                exit = scaleOut() + fadeOut()
            ) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFE8F5E9))
                        .padding(horizontal = 24.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(text = "💪✨", fontSize = 22.sp)
                    Text(
                        text = "صَحِيحٌ! رَائِعٌ جِدًّا يَا بَطَل!",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2E7D32),
                        fontSize = 16.sp
                    )
                }
            }

            AnimatedVisibility(
                visible = showWrongIndicator,
                enter = scaleIn() + fadeIn(),
                exit = scaleOut() + fadeOut()
            ) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFFFEBEE))
                        .padding(horizontal = 24.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(text = "❌", fontSize = 22.sp)
                    Text(
                        text = "لَيْسَ تَمَاماً.. حَاوِلْ مَرَّةً أُخْرَى!",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFC62828),
                        fontSize = 16.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Interactive Answers/Options input field layouts
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                when (gameType) {
                    GameType.FIND_LETTER -> {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            optionLetters.forEach { letter ->
                                val isCorrect = letter.letter == activeLetter.letter
                                val isSelected = selectedOption == letter.letter
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(85.dp)
                                        .scale(if (isSelected && isCorrect) animatedCorrectScale else 1.0f)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(
                                            when {
                                                isSelected && isCorrect -> Color(0xFFE8F5E9)
                                                isSelected && !isCorrect -> Color(0xFFFFEBEE)
                                                else -> Color.White
                                            }
                                        )
                                        .border(
                                            3.dp,
                                            when {
                                                isSelected && isCorrect -> Color(0xFF4CAF50)
                                                isSelected && !isCorrect -> Color(0xFFE57373)
                                                else -> Color(0xFF5C6BC0).copy(alpha = 0.5f)
                                            },
                                            RoundedCornerShape(16.dp)
                                        )
                                        .clickable {
                                            selectedOption = letter.letter
                                            if (isCorrect) {
                                                showCorrectIndicator = true
                                                showWrongIndicator = false
                                                scoreCurrentRound += 5
                                                onAddStars(5)
                                                speechHelper.speak("أَحْسَنْتَ صَحِيحْ! هَذَا هُوَ حَرْفُ ${activeLetter.name}")
                                                coroutineScope.launch {
                                                    delay(1800)
                                                    if (currentQuestionNo < totalQuestions) {
                                                        currentQuestionNo += 1
                                                    } else {
                                                        isRoundComplete = true
                                                    }
                                                }
                                            } else {
                                                showWrongIndicator = true
                                                showCorrectIndicator = false
                                                speechHelper.speak("لَا يَا بَطَلْ، حَاوِلْ مَرَّةً أُخْرَى لِتَجِدَ حَرْفَ ${activeLetter.name}")
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = letter.letter,
                                        fontSize = 38.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.DarkGray
                                    )
                                }
                            }
                        }
                    }
                    GameType.MATCH_IMAGE -> {
                        // Options are images / words matching the Active Letter
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            optionLetters.forEach { itemLetter ->
                                val isCorrect = itemLetter.letter == activeLetter.letter
                                val isSelected = selectedOption == itemLetter.letter
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(130.dp)
                                        .scale(if (isSelected && isCorrect) animatedCorrectScale else 1.0f)
                                        .clip(RoundedCornerShape(20.dp))
                                        .background(
                                            when {
                                                isSelected && isCorrect -> Color(0xFFE8F5E9)
                                                isSelected && !isCorrect -> Color(0xFFFFEBEE)
                                                else -> Color.White
                                            }
                                        )
                                        .border(
                                            3.dp,
                                            when {
                                                isSelected && isCorrect -> Color(0xFF4CAF50)
                                                isSelected && !isCorrect -> Color(0xFFE57373)
                                                else -> Color.LightGray
                                            },
                                            RoundedCornerShape(20.dp)
                                        )
                                        .clickable {
                                            selectedOption = itemLetter.letter
                                            if (isCorrect) {
                                                showCorrectIndicator = true
                                                showWrongIndicator = false
                                                scoreCurrentRound += 5
                                                onAddStars(5)
                                                // High fidelity audio feedback: letter name and word name association
                                                speechHelper.speak("أَحْسَنْتَ يَا بَطَلْ! حَرْفُ ${activeLetter.name}، ${activeLetter.word}")
                                                coroutineScope.launch {
                                                    delay(2500)
                                                    if (currentQuestionNo < totalQuestions) {
                                                        currentQuestionNo += 1
                                                    } else {
                                                        isRoundComplete = true
                                                    }
                                                }
                                            } else {
                                                showWrongIndicator = true
                                                showCorrectIndicator = false
                                                // Explanatory audio feedback: explains what word they clicked and what letter it starts with
                                                speechHelper.speak("لَا يَا بَطَلْ، هَذِهِ صُورَةُ ${itemLetter.word}، تَبْدَأُ بِحَرْفِ ${itemLetter.name}")
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center,
                                        modifier = Modifier.padding(8.dp)
                                    ) {
                                        Text(text = itemLetter.emoji, fontSize = 38.sp)
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = itemLetter.word,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.DarkGray,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }
                        }
                    }
                    GameType.SPELL_WORD -> {
                        // Letters choice scrambled
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(text = "انْقُرْ عَلَى الحُرُوفِ بِالتَّرْتِيبِ", fontSize = 14.sp, color = Color.Gray)
                            
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                scrambleList.forEachIndexed { sIdx, char ->
                                    Box(
                                        modifier = Modifier
                                            .size(54.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(Color(0xFFEDE7F6))
                                            .border(2.dp, Color(0xFFD1C4E9), RoundedCornerShape(12.dp))
                                            .clickable {
                                                val expectedWord = activeLetter.word.replace("َّ", " ").replace("َ", "").replace("ُ", "").replace("ِ", "").replace("ّ", "").replace(" ", "")
                                                val expectedNextChar = expectedWord.getOrNull(currentWordSpellResult.count())
                                                
                                                if (expectedNextChar == char) {
                                                    currentWordSpellResult.add(char)
                                                    speechHelper.speak(char.toString())
                                                    
                                                    // Scrambled letters complete checker
                                                    if (currentWordSpellResult.count() == expectedWord.length) {
                                                        showCorrectIndicator = true
                                                        scoreCurrentRound += 10
                                                        onAddStars(10)
                                                        speechHelper.speak("أَحْسَنْتَ وبَارَكَ اللهُ فِيكْ! كَتَبْتَ كَلِمَةَ: ${activeLetter.word} بِشَكْلٍ مُمْتَازْ!")
                                                        coroutineScope.launch {
                                                            delay(2000)
                                                            if (currentQuestionNo < totalQuestions) {
                                                                currentQuestionNo += 1
                                                            } else {
                                                                isRoundComplete = true
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    // Trigger temporary wrong indicator
                                                    coroutineScope.launch {
                                                        showWrongIndicator = true
                                                        speechHelper.speak("لَا يَا بَطَلْ، هَذَا الحَرْفُ لَيْسَ فِي تَرْتِيبِ كَلِمَةِ ${activeLetter.word}")
                                                        delay(1200)
                                                        showWrongIndicator = false
                                                    }
                                                }
                                            },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = char.toString(),
                                            fontSize = 22.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF4527A0)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
