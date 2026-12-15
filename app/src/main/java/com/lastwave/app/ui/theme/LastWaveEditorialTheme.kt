package com.lastwave.app.ui.theme

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LastWaveLightScheme = lightColorScheme(
    primary = Color(0xFFFA2D48),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFE1E5),
    onPrimaryContainer = Color(0xFF941326),
    secondary = Color(0xFF68686D),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFECECF0),
    onSecondaryContainer = Color(0xFF29292D),
    tertiary = Color(0xFF725D5F),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFF7E0E2),
    onTertiaryContainer = Color(0xFF2B1719),
    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFF1C1C1E),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1C1C1E),
    surfaceVariant = Color(0xFFF2F2F7),
    onSurfaceVariant = Color(0xFF636366),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFFAFAFC),
    surfaceContainer = Color(0xFFF2F2F7),
    surfaceContainerHigh = Color(0xFFEAEAEE),
    surfaceContainerHighest = Color(0xFFE1E1E6),
    outline = Color(0xFF8E8E93),
    outlineVariant = Color(0xFFD1D1D6),
    error = Color(0xFFB42336),
    errorContainer = Color(0xFFFFDADF),
    onError = Color.White,
    onErrorContainer = Color(0xFF41000A),
    inverseSurface = Color(0xFF2C2C2E),
    inverseOnSurface = Color(0xFFF2F2F7),
    inversePrimary = Color(0xFFFFB2BC),
)

private val LastWaveDarkScheme = darkColorScheme(
    primary = Color(0xFFFF375F),
    onPrimary = Color(0xFF3E0010),
    primaryContainer = Color(0xFF641B2A),
    onPrimaryContainer = Color(0xFFFFD9DF),
    secondary = Color(0xFFC7C7CC),
    onSecondary = Color(0xFF2C2C2E),
    secondaryContainer = Color(0xFF343438),
    onSecondaryContainer = Color(0xFFF2F2F7),
    tertiary = Color(0xFFE0BFC2),
    onTertiary = Color(0xFF39292B),
    tertiaryContainer = Color(0xFF514043),
    onTertiaryContainer = Color(0xFFF7E0E2),
    background = Color(0xFF000000),
    onBackground = Color(0xFFF5F5F7),
    surface = Color(0xFF000000),
    onSurface = Color(0xFFF5F5F7),
    surfaceVariant = Color(0xFF1C1C1E),
    onSurfaceVariant = Color(0xFFAEAEB2),
    surfaceContainerLowest = Color(0xFF000000),
    surfaceContainerLow = Color(0xFF111113),
    surfaceContainer = Color(0xFF1C1C1E),
    surfaceContainerHigh = Color(0xFF2C2C2E),
    surfaceContainerHighest = Color(0xFF3A3A3C),
    outline = Color(0xFF8E8E93),
    outlineVariant = Color(0xFF48484A),
    error = Color(0xFFFF8A99),
    errorContainer = Color(0xFF641B2A),
    onError = Color(0xFF41000A),
    onErrorContainer = Color(0xFFFFDADF),
    inverseSurface = Color(0xFFF2F2F7),
    inverseOnSurface = Color(0xFF1C1C1E),
    inversePrimary = Color(0xFFB3233D),
)

private val LastWaveEditorialShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

/** A calm editorial palette for LastWave's listening surfaces. */
@Composable
fun LastWaveEditorialTheme(content: @Composable () -> Unit) {
    val scheme = if (LocalIsDarkTheme.current) LastWaveDarkScheme else LastWaveLightScheme
    MaterialTheme(
        colorScheme = scheme,
        shapes = LastWaveEditorialShapes,
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = scheme.background,
            content = content,
        )
    }
}
