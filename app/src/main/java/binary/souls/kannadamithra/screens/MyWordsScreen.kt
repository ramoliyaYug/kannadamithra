package binary.souls.kannadamithra.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import binary.souls.kannadamithra.ui.theme.*
import android.speech.tts.TextToSpeech
import androidx.compose.foundation.shape.RoundedCornerShape
import java.util.Locale

data class SavedWord(
    val kannada: String,
    val phonetic: String,
    val english: String,
    val category: String,
    val savedDate: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyWordsScreen(onTextToSpeech: (String) -> Unit = {}) {
    var searchText by remember { mutableStateOf("") }
    var sortBy by remember { mutableStateOf("recent") }

    val context = LocalContext.current
    var textToSpeech: TextToSpeech? by remember { mutableStateOf(null) }

    LaunchedEffect(Unit) {
        textToSpeech = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                textToSpeech?.language = Locale("kn", "IN")
                textToSpeech?.setPitch(1.0f)
                textToSpeech?.setSpeechRate(0.9f)
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            textToSpeech?.shutdown()
        }
    }

    val savedWords = listOf(
        SavedWord("ನಮಸ್ಕಾರ", "Namaskāra", "Hello", "Greetings", "Today"),
        SavedWord("ಧನ್ಯವಾದ", "Dhanyavāda", "Thank you", "Politeness", "Yesterday"),
        SavedWord("ದಯವಿಟ್ಟು", "Dayavittu", "Please", "Politeness", "2 days ago"),
        SavedWord("ಪ್ರೇಮ", "Prema", "Love", "Emotions", "3 days ago"),
        SavedWord("ಸಾಹಸ", "Sahasa", "Courage", "Emotions", "4 days ago")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Words", fontWeight = FontWeight.Bold, color = White) },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Menu, "Menu", tint = White)
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Search, "Search", tint = White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DeepBlue
                ),
                modifier = Modifier.clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp))
            )
        },
        containerColor = LightGray
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    placeholder = { Text("Search words...", color = NeutralGray) },
                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(12.dp)),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = DeepBlue,
                        unfocusedBorderColor = LightNeutral
                    )
                )
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GreenAccent
                    ),
                    modifier = Modifier.clip(RoundedCornerShape(12.dp))
                ) {
                    Text("Filter", color = White)
                }
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(savedWords) { word ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp)),
                        colors = CardDefaults.cardColors(containerColor = White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        word.kannada,
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = OrangePrimary
                                    )
                                    Text(
                                        word.phonetic,
                                        fontSize = 12.sp,
                                        color = NeutralGray
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        textToSpeech?.speak(word.kannada, TextToSpeech.QUEUE_FLUSH, null)
                                    }
                                ) {
                                    Text("🔊", fontSize = 20.sp)
                                }
                            }
                            Text(
                                word.english,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(bottom = 4.dp),
                                color = DarkGray
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = DeepBlue.copy(alpha = 0.2f),
                                    modifier = Modifier.padding(end = 8.dp),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        word.category,
                                        fontSize = 11.sp,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        color = DeepBlue,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    word.savedDate,
                                    fontSize = 11.sp,
                                    color = NeutralGray
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
