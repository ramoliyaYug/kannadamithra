package binary.souls.kannadamithra.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import binary.souls.kannadamithra.ui.theme.*
import binary.souls.kannadamithra.viewmodel.ChatViewModel
import android.speech.tts.TextToSpeech
import java.util.Locale

data class ChatMessage(
    val kannada: String,
    val phonetic: String,
    val english: String,
    val isUser: Boolean,
    val id: String = java.util.UUID.randomUUID().toString()
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    viewModel: ChatViewModel,
    onTextToSpeech: (String) -> Unit = {}
) {
    val messages by viewModel.chatMessages.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    var inputText by remember { mutableStateOf("") }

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

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "AI Tutor",
                        fontWeight = FontWeight.Bold,
                        color = White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = White)
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.MoreVert, contentDescription = "More", tint = White)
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
        ) {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                reverseLayout = true
            ) {
                item { Spacer(modifier = Modifier.height(12.dp)) }

                items(messages.reversed()) { message ->
                    AnimatedVisibility(
                        visible = true,
                        enter = fadeIn() + slideInVertically()
                    ) {
                        MessageBubble(
                            message = message,
                            onPlayAudio = {
                                if (message.kannada.isNotBlank() && textToSpeech != null) {
                                    textToSpeech?.speak(message.kannada, TextToSpeech.QUEUE_FLUSH, null)
                                }
                            }
                        )
                    }
                }

                if (isLoading) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = DeepBlue,
                                strokeWidth = 2.dp
                            )
                        }
                    }
                }
            }

            ChatInputBar(
                inputText = inputText,
                onInputChange = { inputText = it },
                onSendClick = {
                    if (inputText.isNotBlank()) {
                        viewModel.sendMessage(inputText)
                        inputText = ""
                    }
                },
                onMicClick = { },
                isEnabled = !isLoading
            )
        }
    }
}

@Composable
fun MessageBubble(message: ChatMessage, onPlayAudio: () -> Unit = {}) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start
    ) {
        if (message.isUser) {
            Surface(
                color = DeepBlue,
                shape = RoundedCornerShape(topStart = 20.dp, topEnd = 4.dp, bottomStart = 20.dp, bottomEnd = 20.dp),
                modifier = Modifier
                    .widthIn(max = 280.dp)
                    .clip(RoundedCornerShape(20.dp)),
                shadowElevation = 4.dp
            ) {
                Text(
                    text = message.english,
                    color = White,
                    modifier = Modifier.padding(12.dp),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        } else {
            Surface(
                color = White,
                shape = RoundedCornerShape(topStart = 4.dp, topEnd = 20.dp, bottomStart = 20.dp, bottomEnd = 20.dp),
                modifier = Modifier
                    .widthIn(max = 300.dp)
                    .clip(RoundedCornerShape(20.dp)),
                shadowElevation = 4.dp
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    if (message.kannada.isNotBlank()) {
                        Text(
                            text = message.kannada,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = OrangePrimary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                    }

                    if (message.phonetic.isNotBlank()) {
                        Text(
                            text = message.phonetic,
                            fontSize = 13.sp,
                            color = NeutralGray,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                    }

                    Text(
                        text = message.english,
                        fontSize = 12.sp,
                        color = NeutralGray
                    )

                    Row(
                        modifier = Modifier
                            .padding(top = 8.dp)
                            .align(Alignment.End),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (message.kannada.isNotBlank()) {
                            IconButton(onClick = onPlayAudio, modifier = Modifier.size(28.dp)) {
                                Text("🔊", fontSize = 16.sp)
                            }
                        }
                        IconButton(onClick = {}, modifier = Modifier.size(28.dp)) {
                            Text("⭐", fontSize = 16.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ChatInputBar(
    inputText: String,
    onInputChange: (String) -> Unit,
    onSendClick: () -> Unit,
    onMicClick: () -> Unit,
    isEnabled: Boolean = true
) {
    Column {
        Divider(color = LightNeutral)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(White)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = onInputChange,
                placeholder = { Text("Type a message...", color = NeutralGray) },
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(24.dp)),
                shape = RoundedCornerShape(24.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = DeepBlue,
                    unfocusedBorderColor = LightNeutral,
                    focusedTextColor = DarkGray,
                    unfocusedTextColor = DarkGray
                ),
                maxLines = 5,
                textStyle = LocalTextStyle.current.copy(fontSize = 14.sp),
                enabled = isEnabled
            )

            Spacer(modifier = Modifier.width(8.dp))

            val showSendButton = inputText.isNotBlank()

            Button(
                onClick = if (showSendButton) onSendClick else onMicClick,
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (showSendButton) DeepBlue else OrangePrimary,
                    disabledContainerColor = LightNeutral
                ),
                contentPadding = PaddingValues(0.dp),
                enabled = isEnabled
            ) {
                Icon(
                    imageVector = if (showSendButton) Icons.AutoMirrored.Filled.Send else Icons.Default.Mic,
                    contentDescription = if (showSendButton) "Send" else "Record",
                    tint = if (isEnabled) White else NeutralGray,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
