package binary.souls.kannadamithra.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import binary.souls.kannadamithra.ui.theme.*

@Composable
fun OnboardingScreen(onComplete: () -> Unit) {
    var currentPage by remember { mutableStateOf(0) }
    val pages = listOf(
        OnboardingPage(
            emoji = "🎓",
            title = "Learn Kannada with AI",
            description = "Chat with your personal AI Kannada tutor and learn naturally at your own pace",
            color = DeepBlue
        ),
        OnboardingPage(
            emoji = "💬",
            title = "Practice Conversations",
            description = "Engage in meaningful conversations and improve pronunciation with real-time feedback",
            color = OrangePrimary
        ),
        OnboardingPage(
            emoji = "🎯",
            title = "Track Progress",
            description = "Monitor your learning journey and save your favorite words for quick reference",
            color = GreenAccent
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(LightGray, White)
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            AnimatedVisibility(
                visible = true,
                enter = fadeIn(animationSpec = tween(500)) + slideInHorizontally(
                    initialOffsetX = { -it / 2 },
                    animationSpec = tween(500)
                ),
                exit = fadeOut() + slideOutHorizontally()
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(140.dp)
                            .background(
                                color = pages[currentPage].color.copy(alpha = 0.15f),
                                shape = RoundedCornerShape(40.dp)
                            )
                            .scale(
                                animateFloatAsState(
                                    targetValue = 1f,
                                    animationSpec = tween(500, easing = EaseOutCubic)
                                ).value
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            pages[currentPage].emoji,
                            fontSize = 80.sp,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    Text(
                        pages[currentPage].title,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = DarkGray,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    Text(
                        pages[currentPage].description,
                        fontSize = 16.sp,
                        color = NeutralGray,
                        modifier = Modifier.padding(horizontal = 8.dp),
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .padding(bottom = 32.dp)
                    .height(16.dp)
            ) {
                repeat(pages.size) { index ->
                    val scale by animateFloatAsState(
                        targetValue = if (index == currentPage) 1.2f else 0.8f,
                        animationSpec = tween(300)
                    )
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .scale(scale)
                            .background(
                                color = if (index == currentPage) pages[currentPage].color
                                else LightNeutral,
                                shape = RoundedCornerShape(50)
                            )
                            .padding(4.dp)
                    )
                    if (index < pages.size - 1) {
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                }
            }

            Button(
                onClick = {
                    if (currentPage < pages.size - 1) {
                        currentPage++
                    } else {
                        onComplete()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .shadow(elevation = 8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = pages[currentPage].color
                )
            ) {
                Text(
                    if (currentPage == pages.size - 1) "Get Started" else "Next",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = White
                )
            }
        }
    }
}

data class OnboardingPage(
    val emoji: String,
    val title: String,
    val description: String,
    val color: androidx.compose.ui.graphics.Color
)
