package binary.souls.kannadamithra.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = OrangePrimary,
    onPrimary = White,
    primaryContainer = OrangePrimaryLight,
    onPrimaryContainer = OrangePrimaryDark,
    secondary = DeepBlue,
    onSecondary = White,
    secondaryContainer = DeepBlueLight,
    onSecondaryContainer = DeepBlueDark,
    tertiary = GreenAccent,
    onTertiary = White,
    tertiaryContainer = GreenAccentLight,
    onTertiaryContainer = GreenAccentDark,
    background = White,
    onBackground = DarkGray,
    surface = LightGray,
    onSurface = DarkGray,
    surfaceVariant = SurfaceVariant,
    onSurfaceVariant = NeutralGray,
    outline = LightNeutral,
    error = Color(0xFFB3261E),
    onError = White
)

private val DarkColorScheme = darkColorScheme(
    primary = OrangePrimaryLight,
    onPrimary = DarkGray,
    primaryContainer = OrangePrimaryDark,
    onPrimaryContainer = OrangePrimaryLight,
    secondary = DeepBlueLight,
    onSecondary = DarkGray,
    secondaryContainer = DeepBlueDark,
    onSecondaryContainer = DeepBlueLight,
    tertiary = GreenAccentLight,
    onTertiary = DarkGray,
    tertiaryContainer = GreenAccentDark,
    onTertiaryContainer = GreenAccentLight,
    background = Color(0xFF121212),
    onBackground = White,
    surface = Color(0xFF1E1E1E),
    onSurface = White,
    surfaceVariant = Color(0xFF49454E),
    onSurfaceVariant = LightNeutral,
    outline = LightNeutral,
    error = Color(0xFFF2B8B5),
    onError = Color(0xFF601410)
)

@Composable
fun KannadamithraTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
