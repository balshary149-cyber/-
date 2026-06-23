package com.example.util

import android.content.Context
import android.speech.tts.TextToSpeech
import android.util.Log
import java.util.Locale

class SpeechHelper(context: Context) {
    private var tts: TextToSpeech? = null
    private var isInitialized = false

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                // Set language to Arabic
                val locale = Locale("ar")
                val result = tts?.setLanguage(locale)
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    Log.e("SpeechHelper", "Arabic language is not supported or missing data on this system.")
                } else {
                    isInitialized = true
                    tts?.setPitch(1.1f) // Kid-friendly slightly higher pitch
                    tts?.setSpeechRate(0.85f) // Slightly slower rate for clarity
                }
            } else {
                Log.e("SpeechHelper", "Initialization of TextToSpeech failed.")
            }
        }
    }

    fun speak(text: String) {
        if (isInitialized) {
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "ArabicTTS")
        } else {
            Log.w("SpeechHelper", "TTS not initialized yet. Cannot speak: $text")
        }
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
