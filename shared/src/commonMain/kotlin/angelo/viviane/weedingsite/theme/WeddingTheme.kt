package angelo.viviane.weedingsite.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/** Lavender-pink wedding palette. Composables should use these or [MaterialTheme.colorScheme], never raw colors. */
object WeddingColors {
    val Lavender = Color(0xFF8E6BBF)
    val Lilac = Color(0xFFC3A8E3)
    val LavenderLight = Color(0xFFE8DDF7)
    val LavenderMist = Color(0xFFFBF7FD)
    val Rose = Color(0xFFC76B98)
    val Blush = Color(0xFFF9DCEA)
    val Plum = Color(0xFF3B2A4D)
    val Paper = Color(0xFFFFFDFE)

    val EnvelopeBack = Color(0xFFD9C3EC)
    val EnvelopePocket = Color(0xFFEAD9F5)
    val EnvelopeFlap = Color(0xFFE2CDF2)
    val EnvelopeFlapInside = Color(0xFFCDB2E3)
    val EnvelopeFold = Color(0x338E6BBF)
}

private val WeddingColorScheme = lightColorScheme(
    primary = WeddingColors.Lavender,
    onPrimary = Color.White,
    primaryContainer = WeddingColors.LavenderLight,
    onPrimaryContainer = Color(0xFF2E1A47),
    secondary = WeddingColors.Rose,
    onSecondary = Color.White,
    secondaryContainer = WeddingColors.Blush,
    onSecondaryContainer = Color(0xFF3E1028),
    tertiary = Color(0xFFA57FB0),
    onTertiary = Color.White,
    background = WeddingColors.LavenderMist,
    onBackground = WeddingColors.Plum,
    surface = Color.White,
    onSurface = WeddingColors.Plum,
    surfaceVariant = Color(0xFFF1E8F6),
    onSurfaceVariant = Color(0xFF5D5066),
    outline = Color(0xFFCDBFD8),
    outlineVariant = Color(0xFFE6DCEC),
)

private val WeddingTypography = Typography().let { base ->
    base.copy(
        displaySmall = base.displaySmall.copy(fontWeight = FontWeight.Light, letterSpacing = 1.sp),
        headlineSmall = base.headlineSmall.copy(fontWeight = FontWeight.Light, letterSpacing = 3.sp),
        labelLarge = base.labelLarge.copy(letterSpacing = 1.sp),
    )
}

@Composable
fun WeddingTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = WeddingColorScheme,
        typography = WeddingTypography,
        content = content,
    )
}
