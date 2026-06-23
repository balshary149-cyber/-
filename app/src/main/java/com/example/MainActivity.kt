package com.example

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.model.ArabicLetter
import com.example.ui.GamesScreen
import com.example.ui.LetterDetailsScreen
import com.example.ui.LettersGridScreen
import com.example.ui.WelcomeScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.util.SpeechHelper

enum class AppScreen {
    WELCOME,
    LETTER_GRID,
    LETTER_DETAIL,
    GAMES
}

class MainActivity : ComponentActivity() {
    private lateinit var speechHelper: SpeechHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize Arabic-focused TextToSpeech Helper
        speechHelper = SpeechHelper(this)
        
        enableEdgeToEdge()

        // Persistent data settings
        val sharedPrefs = getSharedPreferences("noor_letters_prefs", Context.MODE_PRIVATE)

        setContent {
            MyApplicationTheme {
                // Read from memory and store states reactive
                var currentScreen by remember { mutableStateOf(AppScreen.WELCOME) }
                var selectedLetter by remember { mutableStateOf<ArabicLetter?>(null) }
                
                var earnedStars by remember { 
                    mutableStateOf(sharedPrefs.getInt("noor_stars_count", 0)) 
                }
                
                // Track letters the child completed
                val completedLetters = remember { 
                    val set = sharedPrefs.getStringSet("noor_completed_letters", emptySet()) ?: emptySet()
                    mutableStateListOf<String>().apply { addAll(set) }
                }

                fun saveProgress(stars: Int, letters: List<String>) {
                    sharedPrefs.edit().apply {
                        putInt("noor_stars_count", stars)
                        putStringSet("noor_completed_letters", letters.toSet())
                        apply()
                    }
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        when (currentScreen) {
                            AppScreen.WELCOME -> {
                                WelcomeScreen(
                                    speechHelper = speechHelper,
                                    onStartLearning = {
                                        currentScreen = AppScreen.LETTER_GRID
                                    }
                                )
                            }
                            AppScreen.LETTER_GRID -> {
                                LettersGridScreen(
                                    speechHelper = speechHelper,
                                    earnedStars = earnedStars,
                                    completedLetters = completedLetters.toSet(),
                                    onLetterSelected = { letter ->
                                        selectedLetter = letter
                                        currentScreen = AppScreen.LETTER_DETAIL
                                    },
                                    onNavigateToGames = {
                                        currentScreen = AppScreen.GAMES
                                    }
                                )
                            }
                            AppScreen.LETTER_DETAIL -> {
                                selectedLetter?.let { letter ->
                                    val isMastered = completedLetters.contains(letter.letter)
                                    LetterDetailsScreen(
                                        letter = letter,
                                        speechHelper = speechHelper,
                                        isMastered = isMastered,
                                        onMarkMastered = {
                                            if (!completedLetters.contains(letter.letter)) {
                                                completedLetters.add(letter.letter)
                                                earnedStars += 15 // Bonus stars for drawing!
                                                saveProgress(earnedStars, completedLetters.toList())
                                            }
                                        },
                                        onBack = {
                                            currentScreen = AppScreen.LETTER_GRID
                                        }
                                    )
                                }
                            }
                            AppScreen.GAMES -> {
                                GamesScreen(
                                    speechHelper = speechHelper,
                                    earnedStars = earnedStars,
                                    onAddStars = { starsGained ->
                                        earnedStars += starsGained
                                        saveProgress(earnedStars, completedLetters.toList())
                                    },
                                    onBack = {
                                        currentScreen = AppScreen.LETTER_GRID
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        speechHelper.shutdown()
        super.onDestroy()
    }
}
