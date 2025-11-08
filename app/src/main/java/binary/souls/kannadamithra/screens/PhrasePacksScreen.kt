package binary.souls.kannadamithra.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import binary.souls.kannadamithra.ui.theme.*
import android.speech.tts.TextToSpeech
import androidx.compose.foundation.background
import java.util.Locale

data class PhrasePack(val emoji: String, val title: String, val count: Int, val progress: Float)

data class Phrase(val kannada: String, val phonetic: String, val english: String, val usage: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhrasePacksScreen() {
    var showDetail by remember { mutableStateOf(false) }
    var selectedPack by remember { mutableStateOf<PhrasePack?>(null) }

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
                        enter = fadeIn() + slideInVertically(initialOffsetY = { it / 2 }, animationSpec = androidx.compose.animation.core.tween(300 + index * 50))
                    ) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedPack = pack
                                    showDetail = true
                                }
                                .clip(RoundedCornerShape(18.dp))
                                .shadow(elevation = 6.dp),
                            colors = CardDefaults.cardColors(containerColor = White),
                            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhraseDetailScreen(
    pack: PhrasePack,
    textToSpeech: TextToSpeech?,
    onBack: () -> Unit
) {
    var phraseIndex by remember { mutableStateOf(0) }

    val phrases = listOf(
        Phrase("ನಮಸ್ಕಾರ", "Namaskāra", "Hello", "Used when greeting someone"),
        Phrase("ಧನ್ಯವಾದ", "Dhanyavāda", "Thank you", "Expressing gratitude"),
        Phrase("ದಯವಿಟ್ಟು", "Dayavittu", "Please", "Making polite requests"),
        Phrase("ಹೌದು", "Houdu", "Yes", "Affirmative response"),
        Phrase("ಇಲ್ಲ", "Illa", "No", "Negative response")
    )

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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = PurpleAccent.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(20.dp)
                    )
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    phrases[phraseIndex].kannada,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = PurpleAccent
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .shadow(elevation = 6.dp),
                colors = CardDefaults.cardColors(containerColor = White),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text("Pronunciation", fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = PurpleAccent)
                    Text(phrases[phraseIndex].phonetic, fontSize = 18.sp, color = DarkGray, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(14.dp))
                    Text("Meaning", fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = PurpleAccent)
                    Text(phrases[phraseIndex].english, fontSize = 18.sp, color = DarkGray, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(14.dp))
                    Text("Usage", fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = PurpleAccent)
                    Text(phrases[phraseIndex].usage, fontSize = 14.sp, color = NeutralGray, fontWeight = FontWeight.Medium)
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = { if (phraseIndex > 0) phraseIndex-- },
                    enabled = phraseIndex > 0,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DeepBlue,
                        disabledContainerColor = LightNeutral
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .shadow(elevation = 4.dp)
                ) {
                    Text("◀ Previous", fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Button(
                    onClick = { if (phraseIndex < phrases.size - 1) phraseIndex++ },
                    enabled = phraseIndex < phrases.size - 1,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DeepBlue,
                        disabledContainerColor = LightNeutral
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .shadow(elevation = 4.dp)
                ) {
                    Text("Next ▶", fontWeight = FontWeight.Bold)
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = {},
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .shadow(elevation = 4.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PinkAccent
                    )
                ) {
                    Text("⭐ Save", color = White, fontWeight = FontWeight.Bold)
                }
                Button(
                    onClick = {},
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .shadow(elevation = 4.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GreenAccent
                    )
                ) {
                    Text("🎯 Practice", color = White, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Surface(
                modifier = Modifier
                    .size(70.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .shadow(elevation = 8.dp),
                color = DeepBlue
            ) {
                IconButton(
                    onClick = {
                        textToSpeech?.speak(phrases[phraseIndex].kannada, TextToSpeech.QUEUE_FLUSH, null)
                    },
                    modifier = Modifier.fillMaxSize()
                ) {
                    Text("🔊", fontSize = 36.sp)
                }
            }
        }
    }
}
