package com.pixprompt.free.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val PurpleBg = Color(0xFF0B0320)
val PurpleSurface = Color(0xFF1A0B36)
val PurpleCard = Color(0xFF231040)
val NeonPink = Color(0xFFFF4FD8)
val NeonViolet = Color(0xFF8B5CF6)
val NeonCyan = Color(0xFF35E0FF)
val TextMuted = Color(0xFFC9B8E8)

private val PixPromptColors = darkColorScheme(
    primary = NeonPink,
    onPrimary = Color.White,
    secondary = NeonCyan,
    onSecondary = Color(0xFF04121A),
    background = PurpleBg,
    onBackground = Color.White,
    surface = PurpleSurface,
    onSurface = Color.White,
    surfaceVariant = PurpleCard,
    onSurfaceVariant = TextMuted
)

@Composable
fun PixPromptTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = PixPromptColors, content = content)
}
