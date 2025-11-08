package binary.souls.kannadamithra.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import binary.souls.kannadamithra.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(onLogout: () -> Unit = {}) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Profile",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 24.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Menu, "Menu", tint = DeepBlue)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = White,
                    titleContentColor = DarkGray
                ),
                modifier = Modifier
                    .clip(RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp))
                    .shadow(elevation = 8.dp)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(LightGray, White)
                    )
                )
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            Surface(
                shape = RoundedCornerShape(28.dp),
                modifier = Modifier
                    .size(130.dp)
                    .shadow(elevation = 12.dp),
                color = DeepBlue
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(DeepBlue, DeepBlueDark)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text("👤", fontSize = 60.sp)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                "Learner",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = DarkGray
            )
            Text(
                "learner@kannadamitra.com",
                fontSize = 14.sp,
                color = NeutralGray,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(36.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .shadow(elevation = 8.dp),
                colors = CardDefaults.cardColors(containerColor = White),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        "Learning Statistics",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(bottom = 18.dp),
                        color = DarkGray
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 18.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        StatItemProfile("123", "Words Learned", DeepBlue)
                        StatItemProfile("45", "Days Streak", OrangePrimary)
                        StatItemProfile("78%", "Progress", GreenAccent)
                    }

                    Divider(color = LightNeutral, thickness = 1.dp)

                    Spacer(modifier = Modifier.height(14.dp))

                    Column(modifier = Modifier.fillMaxWidth()) {
                        StatLineProfile("Total Words:", "123")
                        Spacer(modifier = Modifier.height(8.dp))
                        StatLineProfile("Phrases Completed:", "34")
                        Spacer(modifier = Modifier.height(8.dp))
                        StatLineProfile("Total Practice Time:", "45 hours")
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                "Settings",
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(bottom = 12.dp),
                color = DarkGray
            )

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .shadow(elevation = 4.dp),
                colors = CardDefaults.cardColors(containerColor = White),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column {
                    ListItem(
                        headlineContent = { Text("Theme", fontWeight = FontWeight.Bold) },
                        supportingContent = { Text("Light/Dark mode") },
                        trailingContent = {
                            Surface(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(8.dp)),
                                color = DeepBlue.copy(alpha = 0.1f)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text("🌙")
                                }
                            }
                        }
                    )

                    Divider(color = LightNeutral, thickness = 0.5.dp)

                    ListItem(
                        headlineContent = { Text("Notifications", fontWeight = FontWeight.Bold) },
                        supportingContent = { Text("Daily reminders") },
                        trailingContent = {
                            Surface(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(8.dp)),
                                color = GreenAccent.copy(alpha = 0.1f)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text("✓", color = GreenAccent)
                                }
                            }
                        }
                    )

                    Divider(color = LightNeutral, thickness = 0.5.dp)

                    ListItem(
                        headlineContent = { Text("Language", fontWeight = FontWeight.Bold) },
                        supportingContent = { Text("English") },
                        trailingContent = {
                            Surface(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(8.dp)),
                                color = OrangePrimary.copy(alpha = 0.1f)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text("🌐")
                                }
                            }
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = onLogout,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .shadow(elevation = 6.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE53935)
                )
            ) {
                Text("Sign Out", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = White)
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun StatItemProfile(value: String, label: String, color: androidx.compose.ui.graphics.Color) {
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .shadow(elevation = 2.dp),
        color = color.copy(alpha = 0.1f),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = color)
            Text(label, fontSize = 11.sp, color = NeutralGray, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun StatLineProfile(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, fontSize = 14.sp, color = NeutralGray, fontWeight = FontWeight.Medium)
        Text(value, fontSize = 16.sp, color = DarkGray, fontWeight = FontWeight.Bold)
    }
}
