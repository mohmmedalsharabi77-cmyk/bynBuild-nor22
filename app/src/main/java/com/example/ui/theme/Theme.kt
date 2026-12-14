package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

enum class AppThemeMode(val key: String, val arabicLabel: String) {
    SYSTEM("system", "تلقائي حسب النظام"),
    LIGHT("light", "الوضع النهاري"),
    DARK("dark", "الوضع الليلي");

    companion object {
        fun fromKey(key: String): AppThemeMode =
            entries.firstOrNull { it.key == key } ?: SYSTEM
    }
}

enum class ReadingSurfaceMode(val key: String, val arabicLabel: String) {
    PAPER("paper", "أبيض نقي"),
    SEPIA("sepia", "رقّ عتيق"),
    NIGHT("night", "ليلي مريح");

    companion object {
        fun fromKey(key: String): ReadingSurfaceMode =
            entries.firstOrNull { it.key == key } ?: PAPER
    }
}

private val LightColorScheme = lightColorScheme(
    primary = EmeraldDeep,
    onPrimary = Color.White,
    primaryContainer = EmeraldSoftContainer,
    onPrimaryContainer = EmeraldOnContainer,
    secondary = GoldCalm,
    onSecondary = Color.White,
    secondaryContainer = GoldSoftContainer,
    onSecondaryContainer = GoldOnContainer,
    tertiary = EmeraldMedium,
    onTertiary = Color.White,
    background = IvoryBackground,
    onBackground = InkCharcoal,
    surface = IvorySurface,
    onSurface = InkCharcoal,
    surfaceVariant = IvorySurfaceVariant,
    onSurfaceVariant = InkMuted,
    outline = HairlineWarm,
    outlineVariant = HairlineWarm,
    error = ErrorCrimson,
    errorContainer = ErrorBg
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF6DD4AE),
    onPrimary = Color(0xFF04261B),
    primaryContainer = EmeraldDeep,
    onPrimaryContainer = EmeraldSoftContainer,
    secondary = GoldBright,
    onSecondary = Color(0xFF281D03),
    secondaryContainer = Color(0xFF423209),
    onSecondaryContainer = GoldSoftContainer,
    tertiary = Color(0xFF8BE0C0),
    onTertiary = Color(0xFF052A1D),
    background = NightBackground,
    onBackground = NightOnSurface,
    surface = NightSurface,
    onSurface = NightOnSurface,
    surfaceVariant = NightSurfaceVariant,
    onSurfaceVariant = NightOnSurfaceMuted,
    outline = NightHairline,
    outlineVariant = NightHairline,
    error = Color(0xFFF2B8B5),
    errorContainer = Color(0xFF8C1D18)
)

val NoorShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun NoorAlhidayahTheme(
    themeMode: AppThemeMode = AppThemeMode.SYSTEM,
    forceRtl: Boolean = true,
    content: @Composable () -> Unit
) {
    val isDark = when (themeMode) {
        AppThemeMode.SYSTEM -> isSystemInDarkTheme()
        AppThemeMode.LIGHT -> false
        AppThemeMode.DARK -> true
    }

    val colorScheme = if (isDark) DarkColorScheme else LightColorScheme
    val direction = if (forceRtl) LayoutDirection.Rtl else LayoutDirection.Ltr

    CompositionLocalProvider(LocalLayoutDirection provides direction) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = NoorTypography,
            shapes = NoorShapes,
            content = content
        )
    }
}
