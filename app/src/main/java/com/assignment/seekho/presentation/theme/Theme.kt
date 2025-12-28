package com.assignment.seekho.presentation.theme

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

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40


)

@Composable
fun SeekhoTheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {

    val neonDarkColorScheme = darkColorScheme(
        primary = Color(0xFF7C7CFF),
        secondary = Color(0xFF00E5FF),
        tertiary = Color(0xFFFF4D8D),

        background = Color(0xFF0B0F1A),
        surface = Color(0xFF141826),
        surfaceVariant = Color(0xFF1C2233),

        onPrimary = Color.Black,
        onSecondary = Color.Black,
        onTertiary = Color.Black,

        onBackground = Color(0xFFE6E8EF),
        onSurface = Color(0xFFE6E8EF)
    )

    val neonLightColorScheme = lightColorScheme(
        primary = Color(0xFF5B5BFF),
        secondary = Color(0xFF00B8D4),
        tertiary = Color(0xFFE91E63),

        background = Color(0xFFF7F8FC),
        surface = Color.White,

        onPrimary = Color.White,
        onSecondary = Color.Black,
        onBackground = Color.Black,
        onSurface = Color.Black
    )

    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) {
                dynamicDarkColorScheme(context)
            } else {
                dynamicLightColorScheme(context)
            }
        }

        darkTheme -> neonDarkColorScheme
        else -> neonLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

