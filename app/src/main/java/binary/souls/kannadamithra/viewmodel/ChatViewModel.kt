package binary.souls.kannadamithra.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import binary.souls.kannadamithra.screens.ChatMessage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend

class ChatViewModel : ViewModel() {

    private val model by lazy {
        Firebase.ai(backend = GenerativeBackend.googleAI())
            .generativeModel("gemini-2.5-flash")
    }

    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(
        listOf(
            ChatMessage("ನಮಸ್ಕಾರ", "Namaskāra", "Hello! I'm Kannada Mitra, your AI tutor. Ask me anything about Kannada language!", false)
        )
    )
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun sendMessage(userText: String) {
        if (userText.isBlank()) return

        val userMessage = ChatMessage("", "", userText, true)
        _chatMessages.value = _chatMessages.value + userMessage

        _isLoading.value = true
        viewModelScope.launch {
            try {
                Log.d("ChatViewModel", "Sending message: $userText")

                val response = model.generateContent(
                    """
                    You are Kannada Mitra, an expert Kannada language tutor. When responding:
                    1. Provide the Kannada script word/phrase
                    2. Provide the phonetic pronunciation (in English letters)
                    3. Provide the English translation
                    4. Give usage examples when appropriate
                    5. Format your response EXACTLY as:
                       Kannada: [kannada text]
                       Phonetic: [pronunciation]
                       English: [translation]
                       Example: [example if applicable]
                    
                    User question: $userText
                    
                    Keep responses concise and educational.
                    """.trimIndent()
                )

                val aiResponse = response.text ?: "I'm not sure how to respond to that. Maybe try asking in a different way?"
                Log.d("ChatViewModel", "Received response: $aiResponse")

                val kannada = parseField(aiResponse, "Kannada")
                val phonetic = parseField(aiResponse, "Phonetic")
                val english = parseField(aiResponse, "English")

                Log.d("ChatViewModel", "Parsed - Kannada: $kannada, Phonetic: $phonetic, English: $english")

                val aiMessage = ChatMessage(kannada, phonetic, english, false)
                _chatMessages.value = _chatMessages.value + aiMessage
            } catch (e: Exception) {
                Log.e("ChatViewModel", "Error: ${e.message}", e)
                val errorMessage = ChatMessage("", "", "Error: ${e.message}", false)
                _chatMessages.value = _chatMessages.value + errorMessage
            } finally {
                _isLoading.value = false
            }
        }
    }

    private fun parseField(response: String, fieldName: String): String {
        val regex = """$fieldName\s*:\s*(.+?)(?=\n|${'$'})""".toRegex()
        val match = regex.find(response)
        return match?.groupValues?.get(1)?.trim()?.removeSurrounding("\"") ?: ""
    }
}
