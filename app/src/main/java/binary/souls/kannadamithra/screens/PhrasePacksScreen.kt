package binary.souls.kannadamithra.screens

import android.speech.tts.TextToSpeech
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import binary.souls.kannadamithra.ui.theme.*
import kotlinx.coroutines.delay
import java.util.*

data class PhrasePack(val emoji: String, val title: String, val count: Int, val progress: Float)

data class Phrase(val kannada: String, val phonetic: String, val english: String, val usage: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhrasePacksScreen() {
    var showDetail by remember { mutableStateOf(false) }
    var selectedPack by remember { mutableStateOf<PhrasePack?>(null) }

    val context = LocalContext.current

    // FIX: Properly manage the TextToSpeech lifecycle
    val textToSpeech = remember(context) {
        lateinit var tts: TextToSpeech
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts.language = Locale("kn", "IN")
                tts.setPitch(1.0f)
                tts.setSpeechRate(0.9f)
            }
        }
        tts
    }

    DisposableEffect(textToSpeech) {
        onDispose {
            textToSpeech.shutdown()
        }
    }

    val packs = listOf(
        PhrasePack("👋", "Greetings", 8, 0.8f),
        PhrasePack("💼", "Workplace", 12, 0.3f),
        PhrasePack("✈️", "Travel", 15, 0f),
        PhrasePack("🛒", "Market", 10, 0f),
        PhrasePack("🍽️", "Restaurant", 14, 0f),
        PhrasePack("🆘", "Emergency", 6, 0f),
        PhrasePack("👨‍👩‍👧‍👦", "Family", 9, 0f),
        PhrasePack("⚽", "Sports", 11, 0f)
    )

    if (showDetail && selectedPack != null) {
        PhraseDetailScreen(
            pack = selectedPack!!,
            textToSpeech = textToSpeech,
            onBack = {
                showDetail = false
                selectedPack = null
            }
        )
    } else {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Phrase Packs", fontWeight = FontWeight.ExtraBold, color = White, fontSize = 24.sp) },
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
                        containerColor = PurpleAccent
                    ),
                    modifier = Modifier
                        .clip(RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp))
                        .shadow(elevation = 8.dp)
                )
            },
            containerColor = LightGray
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        "Popular Packs",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(bottom = 8.dp),
                        color = DarkGray
                    )
                }
                items(packs.withIndex().toList()) { (index, pack) ->
                    AnimatedVisibility(
                        visible = true,
                        enter = fadeIn() + slideInVertically(initialOffsetY = { it / 2 }, animationSpec = tween(300 + index * 50))
                    ) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedPack = pack
                                    showDetail = true
                                },
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                        ) {
                            Column(modifier = Modifier.padding(18.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        pack.emoji,
                                        fontSize = 32.sp,
                                        modifier = Modifier.padding(end = 12.dp)
                                    )
                                    Text(
                                        pack.title,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 20.sp,
                                        color = DarkGray
                                    )
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Text("${pack.count} phrases", fontSize = 13.sp, color = NeutralGray, fontWeight = FontWeight.Medium)
                                Spacer(modifier = Modifier.height(14.dp))
                                LinearProgressIndicator(
                                    // FIX: Changed from lambda to direct value
                                    progress = { pack.progress },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(10.dp)
                                        .clip(RoundedCornerShape(6.dp)),
                                    color = if (pack.progress > 0.5f) GreenAccent else OrangePrimary,
                                    trackColor = LightGray
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    "Progress: ${(pack.progress * 100).toInt()}%",
                                    fontSize = 12.sp,
                                    color = NeutralGray,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// FIX: Moved getPhrasesByPack to be a top-level function
fun getPhrasesByPack(packTitle: String): List<Phrase> {
    return when (packTitle) {
        "Greetings" -> listOf(
            Phrase("ನಮಸ್ಕಾರ", "Namaskāra", "Hello", "Formal greeting, used during the day"),
            Phrase("ಸುಪ್ರಭಾತ", "Suprabhāta", "Good Morning", "Greeting in the morning"),
            Phrase("ಸುಸಂಜೆ", "Susanje", "Good Evening", "Greeting in the evening"),
            Phrase("ಶುಭರಾತ್ರಿ", "Shubharātri", "Good Night", "Greeting before sleep"),
            Phrase("ಹಿ!", "Hi!", "Hi", "Casual greeting"),
            Phrase("ಹೇಗಿದ್ದೀರಿ?", "Hēgiddīri?", "How are you?", "Polite inquiry about well-being"),
            Phrase("ಠೀಕ್ ಆಗಿದೆ", "Ṭhīk āgide", "I'm fine", "Response to how are you"),
            Phrase("ಮತ್ತೆ ಬರ್ತಿನಿ", "Matte bartnini", "See you later", "Casual goodbye")
        )
        "Workplace" -> listOf(
            Phrase("ಗುಡ್ ಮಾರ್ನಿಂಗ್", "Good Morning", "Good Morning", "Office greeting"),
            Phrase("ಮಿಟಿಂಗ್ ಕರ್ತಿನಿ", "Meeting karthini", "Let's have a meeting", "Suggestion for meeting"),
            Phrase("ಕೆಲಸ ಆಗಿದೆ?", "Kelasa āgide?", "Is the work done?", "Inquiry about work status"),
            Phrase("ರಿಪೋರ್ಟ್ ತಯಾರು", "Report tayāru", "Report is ready", "Notification about report"),
            Phrase("ಎರೆಂಡ್ಟಾಸ್ಕ್ ಮಾಡು", "Urgent task", "Urgent task", "Priority work notification"),
            Phrase("ಸಿಡ್ಯೂಲ್ ಎಂದು?", "Schedule endu?", "When is schedule?", "Time inquiry"),
            Phrase("ಕಾನಫರೆನ್ಸ್ ಕಾಲು", "Conference call", "Conference call", "Virtual meeting"),
            Phrase("ಡೆಲಿವರಿ ಕರ್ತಿನಿ", "Delivery karthini", "Please deliver", "Request for delivery"),
            Phrase("ಪ್ರೊಜೆಕ್ಟ್ ಸಂಪೂರ್ಣ", "Project sampurn", "Project complete", "Project completion update"),
            Phrase("ಕ್ವಾರ್ಟರ್ ಮಿಲಿಂಗ್", "Quarterly meeting", "Quarterly meeting", "Business meeting"),
            Phrase("ಸ್ಟಾಸ್ ರಿಪೋರ್ಟ್", "Status report", "Status report", "Progress update"),
            Phrase("ಫೀಡ್ಬ್ಯಾಕ್ ಕರ್ತಿನಿ", "Feedback karthini", "Give feedback", "Request for opinions")
        )
        "Travel" -> listOf(
            Phrase("ಟಿಕೆಟ್ ಕತ್ತೆ", "Ticket katte", "Ticket counter", "Where to buy ticket"),
            Phrase("ಟ್ರೈನ್ ಎಲ್ಲಿ?", "Train elli?", "Where is the train?", "Train inquiry"),
            Phrase("ಬಿಳ್ಳಿ ಮಾರುವು", "Billi maruvu", "Ticket available", "Ticket availability"),
            Phrase("ಹೋಟೆಲ್ ಬುಕ್ ಮಾಡು", "Hotel book madu", "Book hotel", "Accommodation request"),
            Phrase("ಪಾಸ್ಪೋರ್ಟ್ ಬೇಕು", "Passport beku", "Need passport", "Document requirement"),
            Phrase("ವಿಸಾ ಅರ್ಜಿ", "Visa arji", "Visa application", "Immigration process"),
            Phrase("ಮ್ಯಾಪ್ ತೋರು", "Map toru", "Show map", "Navigation request"),
            Phrase("ಎಷ್ಟು ದೂರ?", "Eshtu dur?", "How far?", "Distance inquiry"),
            Phrase("ಬಿಸ್ ಸ್ಟೇಷನ್", "Bus station", "Bus station", "Public transport location"),
            Phrase("ವಿಮಾನ ಸ್ಟೇಷನ್", "Viman station", "Airport", "Air travel facility"),
            Phrase("ಮಂಜೂರು ರಿಲಿ", "Manjuru rili", "Delayed train", "Train delay notice"),
            Phrase("ಸೆರ್ಬೆ ಹಾಗೆ ಸರಿ", "Serve hage sari", "It's all the same", "Casual response"),
            Phrase("ಪಿಕ ಅಪ್ ಮಾಡು", "Pick up madu", "Pick me up", "Transport request"),
            Phrase("ಪರಿಷ್ಟ ಕಾನೆ", "Parisht kane", "Tour package", "Travel package inquiry"),
            Phrase("ವೆಲ್ಕಮ್ ಗೈಡ್", "Welcome guide", "Tour guide", "Guide request")
        )
        "Market" -> listOf(
            Phrase("ಬೆಲೆ ಎಂದು?", "Bele endu?", "What is the price?", "Price inquiry"),
            Phrase("ಇತರೆ ಸುಲಭ", "Itare sulabh", "Other affordable", "Price comparison"),
            Phrase("ಶುದ್ಧ ಸರಿ", "Shudh sari", "Pure and correct", "Quality assurance"),
            Phrase("ತುಂಬಾ ದೂರ?", "Tumba dur?", "How far?", "Distance inquiry"),
            Phrase("ಚಾಡಿ ಸುಲಭ ಕೊ", "Chadi sulabh ko", "Discount please", "Bargaining request"),
            Phrase("ತಾಜಾ ಸರಿ", "Taja sari", "Fresh goods", "Quality inquiry"),
            Phrase("ಒಂದು ಕೊ", "Onda ko", "Give me one", "Purchase request"),
            Phrase("ಎರೆ ಸರಿ?", "Ere sari?", "Is this right?", "Verification inquiry"),
            Phrase("ಕ್ಯಾರಿ ಬ್ಯಾಗ್ ಬೇಕು", "Carry bag beku", "Need bag", "Packing request"),
            Phrase("ಕ್ರೆಡಿಟ್ ಕಾರ್ಡ್", "Credit card", "Credit card", "Payment method")
        )
        // ... other cases ...
        else -> emptyList()
    }
}

// FIX: Moved PhraseDetailScreen to be a top-level composable function
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhraseDetailScreen(
    pack: PhrasePack,
    textToSpeech: TextToSpeech?,
    onBack: () -> Unit
) {
    var phraseIndex by remember { mutableStateOf(0) }
    var isSpeaking by remember { mutableStateOf(false) }
    var speakingIndex by remember { mutableStateOf(-1) }

    val phrases = getPhrasesByPack(pack.title)

    LaunchedEffect(speakingIndex) {
        // This effect runs when you click the speak button
        if (speakingIndex != -1) {
            delay(1500)
            isSpeaking = false
            speakingIndex = -1 // Reset after delay
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(pack.title, fontWeight = FontWeight.ExtraBold, color = White, fontSize = 24.sp) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PurpleAccent
                ),
                modifier = Modifier
                    .clip(RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp))
                    .shadow(elevation = 8.dp)
            )
        },
        containerColor = LightGray
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Spacer(modifier = Modifier.height(20.dp))
            }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = PurpleAccent.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(20.dp)
                        )
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        phrases[phraseIndex].kannada,
                        fontSize = 44.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PurpleAccent,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    Surface(
                        onClick = {
                            isSpeaking = true
                            speakingIndex = phraseIndex
                            textToSpeech?.speak(phrases[phraseIndex].kannada, TextToSpeech.QUEUE_FLUSH, null, null)
                        },
                        modifier = Modifier
                            .size(60.dp)
                            .clip(RoundedCornerShape(14.dp)),
                        shape = RoundedCornerShape(14.dp),
                        color = if (isSpeaking && speakingIndex == phraseIndex) PinkAccent else DeepBlue,
                        shadowElevation = 6.dp
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                            Text("🔊", fontSize = 32.sp)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text("Pronunciation", fontWeight = FontWeight.ExtraBold, fontSize = 13.sp, color = PurpleAccent)
                        Text(phrases[phraseIndex].phonetic, fontSize = 16.sp, color = DarkGray, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(bottom = 12.dp))

                        Text("Meaning", fontWeight = FontWeight.ExtraBold, fontSize = 13.sp, color = PurpleAccent)
                        Text(phrases[phraseIndex].english, fontSize = 16.sp, color = DarkGray, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(bottom = 12.dp))

                        Text("Usage", fontWeight = FontWeight.ExtraBold, fontSize = 13.sp, color = PurpleAccent)
                        Text(phrases[phraseIndex].usage, fontSize = 13.sp, color = NeutralGray, fontWeight = FontWeight.Medium)
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { if (phraseIndex > 0) phraseIndex-- },
                        enabled = phraseIndex > 0,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DeepBlue,
                            disabledContainerColor = LightNeutral
                        ),
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
                        contentPadding = PaddingValues(vertical = 10.dp)
                    ) {
                        Text("◀ Previous", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                    Button(
                        onClick = { if (phraseIndex < phrases.size - 1) phraseIndex++ },
                        enabled = phraseIndex < phrases.size - 1,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DeepBlue,
                            disabledContainerColor = LightNeutral
                        ),
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
                        contentPadding = PaddingValues(vertical = 10.dp)
                    ) {
                        Text("Next ▶", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}
