package ru.practice.compose6

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val LightColors = lightColorScheme(
    primary = Color(0xFF385C37),
    onPrimary = Color.White,
    secondary = Color(0xFF774123),
    tertiary = Color(0xFF63511A),
    background = Color(0xFFF1F5EC),
    onBackground = Color(0xFF20271E),
    surface = Color(0xFFFCFEF8),
    onSurface = Color(0xFF20271E),
    surfaceVariant = Color(0xFFDFEBDD),
    onSurfaceVariant = Color(0xFF434F40),
    outline = Color(0xFF687563),
    outlineVariant = Color(0xFFBACAB6),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFADD7A2),
    onPrimary = Color(0xFF153717),
    secondary = Color(0xFFF4B792),
    tertiary = Color(0xFFE5CD82),
    background = Color(0xFF151D15),
    onBackground = Color(0xFFE3EFDF),
    surface = Color(0xFF212C21),
    onSurface = Color(0xFFE3EFDF),
    surfaceVariant = Color(0xFF344534),
    onSurfaceVariant = Color(0xFFC5D5C1),
    outline = Color(0xFF98AD95),
    outlineVariant = Color(0xFF4D624A),
)

private val PracticeTypography = Typography(
    headlineSmall = TextStyle(
        fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.ExtraBold,
        fontSize = 27.sp, lineHeight = 33.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.ExtraBold,
        fontSize = 20.sp, lineHeight = 26.sp,
    ),
    displaySmall = TextStyle(
        fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold,
        fontSize = 42.sp, lineHeight = 48.sp,
    ),
    bodyLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontSize = 16.sp, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontSize = 15.sp, lineHeight = 22.sp),
)

@Composable
internal fun PracticeTheme(darkTheme: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = PracticeTypography,
        content = content,
    )
}
