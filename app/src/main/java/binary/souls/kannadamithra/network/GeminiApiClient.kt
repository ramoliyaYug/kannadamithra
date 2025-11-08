package binary.souls.kannadamithra.network

import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query
import binary.souls.kannadamithra.data.models.GeminiRequest
import binary.souls.kannadamithra.data.models.GeminiResponse

interface GeminiApiClient {
    @POST("v1beta/models/gemini-1.5-flash:generateContent")
    suspend fun generateContent(
        @Body request: GeminiRequest,
        @Query("key") apiKey: String
    ): GeminiResponse
}
