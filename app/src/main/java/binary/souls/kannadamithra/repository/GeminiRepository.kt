package binary.souls.kannadamithra.repository

import android.util.Log
import binary.souls.kannadamithra.config.ApiConfig
import binary.souls.kannadamithra.data.models.*
import binary.souls.kannadamithra.network.GeminiApiClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class GeminiRepository(private val apiKey: String = ApiConfig.GEMINI_API_KEY) {
    private val retrofit = Retrofit.Builder()
        .baseUrl(ApiConfig.GEMINI_BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val apiClient = retrofit.create(GeminiApiClient::class.java)

    suspend fun getKannadaTutorResponse(userMessage: String): String {
        return try {
            if (apiKey == "YOUR_GEMINI_API_KEY_HERE") {
                Log.e("GeminiRepository", "API key not configured. Set GEMINI_API_KEY in ApiConfig.kt")
                return "Error: API key not configured. Please add your Gemini API key in ApiConfig.kt"
            }

            val systemPrompt = """
                You are Kannada Mitra, an expert Kannada language tutor. When responding:
                1. Provide the Kannada script word/phrase
                2. Provide the phonetic pronunciation (in English letters)
                3. Provide the English translation
                4. Give usage examples when appropriate
                5. Format your response as:
                   Kannada: [kannada text]
                   Phonetic: [pronunciation]
                   English: [translation]
                   Example: [example if applicable]
                Keep responses concise and educational.
            """.trimIndent()

            val request = GeminiRequest(
                contents = listOf(
                    Content(
                        parts = listOf(
                            Part(text = systemPrompt),
                            Part(text = userMessage)
                        )
                    )
                )
            )

            Log.d("GeminiRepository", "Sending request to Gemini API with key: ${apiKey.take(10)}...")
            val response = apiClient.generateContent(request, apiKey)
            val result = response.candidates.firstOrNull()?.content?.parts?.firstOrNull()?.text ?: "Unable to get response"
            Log.d("GeminiRepository", "Received response: ${result.take(100)}...")
            result
        } catch (e: Exception) {
            Log.e("GeminiRepository", "Error calling Gemini API: ${e.message}", e)
            "Error: ${e.message}"
        }
    }
}
