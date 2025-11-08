package binary.souls.kannadamithra.utils

import android.content.Context
import android.speech.tts.TextToSpeech
import android.util.Log
import java.util.Locale

class TextToSpeechManager(context: Context) : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private var isReady = false

    init {
        try {
            Log.d("TTS", "Initializing TextToSpeech...")
            tts = TextToSpeech(context, this)
        } catch (e: Exception) {
            Log.e("TTS", "Error initializing TextToSpeech: ${e.message}")
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            try {
                val result = tts?.setLanguage(Locale("kn", "IN"))
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    Log.w("TTS", "Kannada language not supported, falling back to English")
                    tts?.language = Locale.ENGLISH
                } else {
                    Log.d("TTS", "Kannada language initialized successfully")
                }
                isReady = true
            } catch (e: Exception) {
                Log.e("TTS", "Error setting language: ${e.message}")
            }
        } else {
            Log.e("TTS", "TextToSpeech initialization failed with status: $status")
        }
    }

    fun speak(text: String) {
        if (!isReady) {
            Log.w("TTS", "TextToSpeech not ready yet, skipping speak request")
            return
        }
        if (text.isBlank()) {
            Log.w("TTS", "Cannot speak empty text")
            return
        }
        try {
            Log.d("TTS", "Speaking: $text")
            tts?.stop()
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null)
        } catch (e: Exception) {
            Log.e("TTS", "Error speaking text: ${e.message}")
        }
    }

    fun stop() {
        try {
            tts?.stop()
            Log.d("TTS", "TTS stopped")
        } catch (e: Exception) {
            Log.e("TTS", "Error stopping TTS: ${e.message}")
        }
    }

    fun shutdown() {
        try {
            tts?.stop()
            tts?.shutdown()
            isReady = false
            Log.d("TTS", "TTS shutdown successfully")
        } catch (e: Exception) {
            Log.e("TTS", "Error shutting down TTS: ${e.message}")
        }
    }
}
