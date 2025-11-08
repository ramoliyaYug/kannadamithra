package binary.souls.kannadamithra

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModelProvider
import binary.souls.kannadamithra.auth.FirebaseAuthManager
import binary.souls.kannadamithra.auth.AuthState
import binary.souls.kannadamithra.data.database.KannadaDatabase
import binary.souls.kannadamithra.network.GeminiApiClient
import binary.souls.kannadamithra.repository.GeminiRepository
import binary.souls.kannadamithra.screens.*
import binary.souls.kannadamithra.ui.theme.KannadamithraTheme
import binary.souls.kannadamithra.utils.TextToSpeechManager
import binary.souls.kannadamithra.utils.PreferencesManager
import binary.souls.kannadamithra.viewmodel.ChatViewModel
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    private lateinit var textToSpeechManager: TextToSpeechManager
    private lateinit var chatViewModel: ChatViewModel
    private lateinit var preferencesManager: PreferencesManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        textToSpeechManager = TextToSpeechManager(this)
        preferencesManager = PreferencesManager(this)

        // Initialize Firebase Auth Manager
        val firebaseAuthManager = FirebaseAuthManager()

        chatViewModel = ViewModelProvider(this).get(ChatViewModel::class.java)

        setContent {
            KannadamithraTheme {
                var appState by remember { mutableStateOf("splash") }
                var authState by remember { mutableStateOf<AuthState>(AuthState.Unauthenticated) }

                // Observe auth state
                LaunchedEffect(Unit) {
                    firebaseAuthManager.authState.collect { state ->
                        authState = state
                    }
                }

                when {
                    appState == "splash" -> {
                        SplashScreen(onComplete = {
                            appState = if (preferencesManager.isUserLoggedIn()) {
                                "main"
                            } else if (preferencesManager.isOnboardingCompleted()) {
                                "auth"
                            } else {
                                "onboarding"
                            }
                        })
                    }
                    appState == "onboarding" -> {
                        OnboardingScreen(onComplete = {
                            preferencesManager.setOnboardingCompleted(true)
                            appState = "auth"
                        })
                    }
                    appState == "auth" && authState is AuthState.Unauthenticated -> {
                        var isLoginMode by remember { mutableStateOf(true) }

                        if (isLoginMode) {
                            LoginScreen(
                                onLoginSuccess = {
                                    preferencesManager.setUserLoggedIn(true)
                                    appState = "main"
                                },
                                onNavigateToSignUp = {
                                    isLoginMode = false
                                }
                            )
                        } else {
                            SignUpScreen(
                                onSignUpSuccess = {
                                    preferencesManager.setUserLoggedIn(true)
                                    appState = "main"
                                },
                                onNavigateToLogin = {
                                    isLoginMode = true
                                }
                            )
                        }
                    }
                    else -> {
                        MainApp(
                            chatViewModel = chatViewModel,
                            onTextToSpeech = { text ->
                                textToSpeechManager.speak(text)
                            },
                            onLogout = {
                                // Clear stored login state and reset to splash
                                preferencesManager.clearLoginState()
                                preferencesManager.setOnboardingCompleted(false)
                                appState = "splash"
                            }
                        )
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        textToSpeechManager.shutdown()
        super.onDestroy()
    }
}
