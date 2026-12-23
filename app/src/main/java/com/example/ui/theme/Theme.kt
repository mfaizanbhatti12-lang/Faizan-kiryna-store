package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val DarkColorScheme =
    darkColorScheme(
        primary = KaryanaGreenPrimaryDark,
        onPrimary = Color(0xFF003914),
        primaryContainer = KaryanaGreenContainerDark,
        onPrimaryContainer = Color(0xFFB5F5C8),
        secondary = KaryanaGold,
        onSecondary = Color(0xFF221A00),
        secondaryContainer = Color(0xFF524000),
        onSecondaryContainer = Color(0xFFFFE57F),
        tertiary = KaryanaEmerald,
        onTertiary = Color(0xFF003919),
        background = DarkBackground,
        onBackground = DarkTextPrimary,
        surface = DarkSurface,
        onSurface = DarkTextPrimary,
        surfaceVariant = DarkSurfaceVariant,
        onSurfaceVariant = DarkTextMuted,
        outlineVariant = OutlineDark,
        error = Color(0xFFFFB4AB)
    )

private val LightColorScheme =
    lightColorScheme(
        primary = KaryanaGreenPrimary,
        onPrimary = Color.White,
        primaryContainer = GreenSurfaceVariant,
        onPrimaryContainer = KaryanaGreenDark,
        secondary = KaryanaGold,
        onSecondary = Color(0xFF1F1700),
        secondaryContainer = KaryanaGoldLight,
        onSecondaryContainer = KaryanaGoldDark,
        tertiary = KaryanaGreenLight,
        onTertiary = Color.White,
        background = GreenSurface,
        onBackground = TextDark,
        surface = Color.White,
        onSurface = TextDark,
        surfaceVariant = GreenSurfaceVariant,
        onSurfaceVariant = TextMuted,
        outlineVariant = OutlineLight,
        error = KaryanaDealRed
    )

private val FaizanShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp)
)

@Composable
fun FaizanKaryanaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme =
        when {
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
        shapes = FaizanShapes,
        content = content
    )
}
