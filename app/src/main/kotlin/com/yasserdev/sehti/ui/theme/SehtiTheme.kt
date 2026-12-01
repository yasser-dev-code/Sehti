package com.yasserdev.sehti.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.isUnspecified
import androidx.compose.ui.unit.sp
import com.yasserdev.sehti.domain.model.ThemeMode

private val Emerald = Color(0xFF087F5B)
private val EmeraldDark = Color(0xFF045D43)
private val Mint = Color(0xFFDDF7EC)
private val MintDark = Color(0xFF12352B)
private val Teal = Color(0xFF0B7285)

private val LightColors = lightColorScheme(
    primary = Emerald,
    onPrimary = Color.White,
    primaryContainer = Mint,
    onPrimaryContainer = EmeraldDark,
    secondary = Teal,
    background = Color(0xFFF7FAF9),
    surface = Color.White,
    surfaceVariant = Color(0xFFE9F1EE),
    error = Color(0xFFB3261E),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF77DBB3),
    onPrimary = Color(0xFF003829),
    primaryContainer = MintDark,
    onPrimaryContainer = Color(0xFF9AF5CD),
    secondary = Color(0xFF66D4E5),
    background = Color(0xFF0C1512),
    surface = Color(0xFF121D19),
    surfaceVariant = Color(0xFF24312C),
    error = Color(0xFFFFB4AB),
)

@Composable
fun SehtiTheme(
    themeMode: ThemeMode,
    fontScale: Float,
    content: @Composable () -> Unit,
) {
    val useDarkTheme = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    val base = MaterialTheme.typography
    val typography = base.copy(
        displayLarge = base.displayLarge.scaled(fontScale),
        displayMedium = base.displayMedium.scaled(fontScale),
        displaySmall = base.displaySmall.scaled(fontScale),
        headlineLarge = base.headlineLarge.scaled(fontScale),
        headlineMedium = base.headlineMedium.scaled(fontScale),
        headlineSmall = base.headlineSmall.scaled(fontScale),
        titleLarge = base.titleLarge.scaled(fontScale),
        titleMedium = base.titleMedium.scaled(fontScale),
        titleSmall = base.titleSmall.scaled(fontScale),
        bodyLarge = base.bodyLarge.scaled(fontScale),
        bodyMedium = base.bodyMedium.scaled(fontScale),
        bodySmall = base.bodySmall.scaled(fontScale),
        labelLarge = base.labelLarge.scaled(fontScale),
        labelMedium = base.labelMedium.scaled(fontScale),
        labelSmall = base.labelSmall.scaled(fontScale),
    )

    MaterialTheme(
        colorScheme = if (useDarkTheme) DarkColors else LightColors,
        typography = typography,
        content = content,
    )
}

private fun TextStyle.scaled(multiplier: Float): TextStyle = copy(
    fontSize = if (fontSize.isUnspecified) fontSize else (fontSize.value * multiplier).sp,
    lineHeight = if (lineHeight.isUnspecified) lineHeight else (lineHeight.value * multiplier).sp,
)
