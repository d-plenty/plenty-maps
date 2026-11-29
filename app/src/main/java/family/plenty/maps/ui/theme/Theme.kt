package family.plenty.maps.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import family.plenty.maps.R

/** Accent colours the user can pick in Settings › Map display. Plenty green is the default. */
enum class Accent(val label: String, val light: Color, val dark: Color, val container: Color, val darkContainer: Color) {
    Plenty("Plenty green", Color(0xFF37653F), Color(0xFF8FD19A), Color(0xFFDCEBDD), Color(0xFF2F4A35)),
    Ocean("Ocean", Color(0xFF1F6E8C), Color(0xFF8CCDE6), Color(0xFFD6EAF2), Color(0xFF1D4252)),
    Teal("Teal", Color(0xFF1E7B74), Color(0xFF86D4CC), Color(0xFFD3ECE9), Color(0xFF1C4643)),
    Coral("Coral", Color(0xFFC2553A), Color(0xFFF2A890), Color(0xFFF8DDD5), Color(0xFF5A2C20)),
    Violet("Violet", Color(0xFF6B4FA0), Color(0xFFC6B3EE), Color(0xFFE6DEF5), Color(0xFF3D2F5C)),
    Graphite("Graphite", Color(0xFF4A5059), Color(0xFFC3C8D0), Color(0xFFE2E5E9), Color(0xFF33373D)),
}

/** Extra colours the design uses that Material doesn't name. */
@Immutable
data class PlentyColors(
    val sub: Color,
    val line: Color,
    val ground: Color,
    val tint: Color,
    val good: Color,
    val warn: Color,
    val danger: Color,
    val dangerContainer: Color,
    val info: Color,
)

val LocalPlentyColors = staticCompositionLocalOf {
    PlentyColors(Color(0xFF545B66), Color(0xFFE3E5E1), Color(0xFFF6F7F4), Color(0xFFEEF5EE), Color(0xFF1E7A3A),
        Color(0xFFB45309), Color(0xFFB3261E), Color(0xFFF7E1DF), Color(0xFF2B6CB0))
}

val Inter = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_semibold, FontWeight.SemiBold),
    Font(R.font.inter_bold, FontWeight.Bold),
)

private fun t(size: Int, weight: FontWeight, line: Int) =
    TextStyle(fontFamily = Inter, fontWeight = weight, fontSize = size.sp, lineHeight = line.sp)

val PlentyType = Typography(
    displaySmall = t(30, FontWeight.Bold, 36),
    headlineMedium = t(24, FontWeight.Bold, 30),
    headlineSmall = t(22, FontWeight.SemiBold, 28),
    titleLarge = t(20, FontWeight.SemiBold, 26),
    titleMedium = t(16, FontWeight.SemiBold, 22),
    titleSmall = t(15, FontWeight.SemiBold, 20),
    bodyLarge = t(16, FontWeight.Normal, 23),
    bodyMedium = t(14, FontWeight.Normal, 20),
    bodySmall = t(13, FontWeight.Normal, 18),
    labelLarge = t(15, FontWeight.SemiBold, 20),
    labelMedium = t(13, FontWeight.Medium, 18),
    labelSmall = t(12, FontWeight.Medium, 16),
)

val PlentyShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun PlentyTheme(accent: Accent = Accent.Plenty, dark: Boolean = isSystemInDarkTheme(), trueBlack: Boolean = false,
                content: @Composable () -> Unit) {
    val scheme = if (dark && trueBlack) darkColorScheme(
        primary = accent.dark, onPrimary = Color(0xFF10261A), primaryContainer = accent.darkContainer,
        onPrimaryContainer = Color(0xFFDDEFE0), surface = Color.Black, onSurface = Color(0xFFECEEF0),
        surfaceContainer = Color(0xFF101214), surfaceContainerHigh = Color(0xFF16191C), surfaceContainerLow = Color(0xFF0A0B0C),
        surfaceContainerHighest = Color(0xFF1C2024), surfaceVariant = Color(0xFF1C2024), background = Color.Black,
        onBackground = Color(0xFFECEEF0), onSurfaceVariant = Color(0xFFB4BAC2), outline = Color(0xFF5E666F),
        outlineVariant = Color(0xFF2A2F35), inverseSurface = Color(0xFFE8EAED), inverseOnSurface = Color(0xFF16191C),
    ) else if (dark) darkColorScheme(
        primary = accent.dark, onPrimary = Color(0xFF10261A), primaryContainer = accent.darkContainer,
        onPrimaryContainer = Color(0xFFDDEFE0), surface = Color(0xFF1E2226), onSurface = Color(0xFFE8EAED),
        surfaceContainer = Color(0xFF2A2F35), surfaceContainerHigh = Color(0xFF30363C), surfaceContainerLow = Color(0xFF1A1E21),
        surfaceContainerHighest = Color(0xFF353B42), surfaceVariant = Color(0xFF30363C), background = Color(0xFF16191C),
        onBackground = Color(0xFFE8EAED), onSurfaceVariant = Color(0xFFB4BAC2), outline = Color(0xFF6B737C),
        outlineVariant = Color(0xFF3A4048), inverseSurface = Color(0xFFE8EAED), inverseOnSurface = Color(0xFF16191C),
    ) else lightColorScheme(
        primary = accent.light, onPrimary = Color.White, primaryContainer = accent.container,
        onPrimaryContainer = Color(0xFF1E4426), surface = Color.White, onSurface = Color(0xFF16181D),
        surfaceContainer = Color(0xFFF6F7F4), surfaceContainerHigh = Color(0xFFF0F2EE), background = Color(0xFFF6F7F4),
        onSurfaceVariant = Color(0xFF545B66), outline = Color(0xFF8A9089), outlineVariant = Color(0xFFE3E5E1),
        onBackground = Color(0xFF16181D), surfaceVariant = Color(0xFFF0F2EE), surfaceContainerLow = Color(0xFFFAFBF9),
        surfaceContainerHighest = Color(0xFFE9ECE7),
    )
    val extra = if (dark && trueBlack) PlentyColors(Color(0xFFB4BAC2), Color(0xFF22262A), Color.Black, Color(0xFF14201A),
        Color(0xFF7FD08F), Color(0xFFF0B45E), Color(0xFFF2B8B5), Color(0xFF4A1C1A), Color(0xFF7FB2F0))
    else if (dark) PlentyColors(Color(0xFFB4BAC2), Color(0xFF2E3338), Color(0xFF16191C), Color(0xFF243329),
        Color(0xFF7FD08F), Color(0xFFF0B45E), Color(0xFFF2B8B5), Color(0xFF5A2320), Color(0xFF7FB2F0))
    else LocalPlentyColors.current
    MaterialTheme(colorScheme = scheme, typography = PlentyType, shapes = PlentyShapes) {
        // Text and icons that aren't inside a Surface would otherwise default to black, which is
        // what made some text unreadable in dark mode.
        androidx.compose.runtime.CompositionLocalProvider(
            LocalPlentyColors provides extra,
            androidx.compose.material3.LocalContentColor provides scheme.onSurface,
            content = content,
        )
    }
}
