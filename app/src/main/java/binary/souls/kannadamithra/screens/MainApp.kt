package binary.souls.kannadamithra.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import binary.souls.kannadamithra.ui.theme.DeepBlue
import binary.souls.kannadamithra.ui.theme.OrangePrimary
import binary.souls.kannadamithra.ui.theme.GreenAccent
import binary.souls.kannadamithra.ui.theme.White
import binary.souls.kannadamithra.ui.theme.DarkGray
import binary.souls.kannadamithra.viewmodel.ChatViewModel

@Composable
fun MainApp(
    onTextToSpeech: (String) -> Unit = {},
    chatViewModel: ChatViewModel? = null,
    onLogout: () -> Unit = {}
) {
    var currentScreen by remember { mutableStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = White,
                tonalElevation = 8.dp

            ) {
                NavigationBarItem(
                    icon = { Text("💬", fontSize = 20.sp) },
                    label = { Text("Chat", fontSize = 11.sp) },
                    selected = currentScreen == 0,
                    onClick = { currentScreen = 0 },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = DeepBlue,
                        selectedTextColor = DeepBlue,
                        unselectedIconColor = DarkGray,
                        unselectedTextColor = DarkGray,
                        indicatorColor = DeepBlue.copy(alpha = 0.1f)
                    )
                )
                NavigationBarItem(
                    icon = { Text("📚", fontSize = 20.sp) },
                    label = { Text("Packs", fontSize = 11.sp) },
                    selected = currentScreen == 1,
                    onClick = { currentScreen = 1 },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = OrangePrimary,
                        selectedTextColor = OrangePrimary,
                        unselectedIconColor = DarkGray,
                        unselectedTextColor = DarkGray,
                        indicatorColor = OrangePrimary.copy(alpha = 0.1f)
                    )
                )
                NavigationBarItem(
                    icon = { Text("⭐", fontSize = 20.sp) },
                    label = { Text("Words", fontSize = 11.sp) },
                    selected = currentScreen == 2,
                    onClick = { currentScreen = 2 },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = GreenAccent,
                        selectedTextColor = GreenAccent,
                        unselectedIconColor = DarkGray,
                        unselectedTextColor = DarkGray,
                        indicatorColor = GreenAccent.copy(alpha = 0.1f)
                    )
                )
                NavigationBarItem(
                    icon = { Text("👤", fontSize = 20.sp) },
                    label = { Text("Profile", fontSize = 11.sp) },
                    selected = currentScreen == 3,
                    onClick = { currentScreen = 3 },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = DeepBlue,
                        selectedTextColor = DeepBlue,
                        unselectedIconColor = DarkGray,
                        unselectedTextColor = DarkGray,
                        indicatorColor = DeepBlue.copy(alpha = 0.1f)
                    )
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                0 -> if (chatViewModel != null) {
                    ChatScreen(
                        viewModel = chatViewModel,
                        onTextToSpeech = onTextToSpeech
                    )
                } else {
                    HomeScreen()
                }
                1 -> PhrasePacksScreen()
                2 -> MyWordsScreen(onTextToSpeech = onTextToSpeech)
                3 -> ProfileScreen(onLogout = onLogout)
            }
        }
    }
}
