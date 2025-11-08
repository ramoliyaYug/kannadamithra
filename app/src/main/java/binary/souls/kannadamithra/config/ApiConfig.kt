package binary.souls.kannadamithra.config

object ApiConfig {
    const val GEMINI_API_KEY = "AIzaSyCBJ4pjSlgLxFZKRr2VSNJ33_NES7G0vmc"
    const val GEMINI_BASE_URL = "https://generativelanguage.googleapis.com/"
    const val GEMINI_MODEL = "gemini-1.5-flash"
    const val GEMINI_API_VERSION = "v1beta"

    // Request timeout in seconds
    const val CONNECT_TIMEOUT = 30L
    const val READ_TIMEOUT = 30L
    const val WRITE_TIMEOUT = 30L
}
