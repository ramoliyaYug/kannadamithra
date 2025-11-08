package binary.souls.kannadamithra.data.models

data class GeminiRequest(
    val contents: List<Content>
)

data class Content(
    val parts: List<Part>
)

data class Part(
    val text: String
)

data class GeminiResponse(
    val candidates: List<Candidate>
)

data class Candidate(
    val content: CandidateContent
)

data class CandidateContent(
    val parts: List<ResponsePart>
)

data class ResponsePart(
    val text: String
)
