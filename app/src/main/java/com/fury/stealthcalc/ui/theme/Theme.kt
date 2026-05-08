package com.fury.stealthcalc.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.compose.runtime.compositionLocalOf

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryOrange,
    secondary = SecondaryGray,
    tertiary = AccentGray,
    background = DarkBackground,
    surface = SurfaceDark,
    onPrimary = TextWhite,
    onBackground = TextWhite,
    onSurface = TextWhite
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryOrange,
    secondary = SecondaryGray,
    tertiary = AccentGray,
    background = Color.White, // Fallback for light mode
    surface = Color.White,
    onPrimary = TextWhite,
    onBackground = TextBlack,
    onSurface = TextBlack
)


val LocalGradientTheme = compositionLocalOf<List<Color>?> { null }
val LocalIsDarkMode = compositionLocalOf<Boolean> { true }

@Composable
fun StealthCalcTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    primaryColor: Color = PrimaryOrange,
    isGradient: Boolean = false,
    gradientColors: List<Color> = emptyList(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme.copy(primary = if (isGradient && gradientColors.isNotEmpty()) gradientColors[0] else primaryColor)
        else -> LightColorScheme.copy(primary = if (isGradient && gradientColors.isNotEmpty()) gradientColors[0] else primaryColor)
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window

            // Set status bar to Transparent so content draws behind it
            window.statusBarColor = Color.Transparent.toArgb()
            window.navigationBarColor = Color.Transparent.toArgb() // Also fix bottom bar

            // This controls if the Time/Battery icons are White or Black
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
            WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !darkTheme
        }
    }

    androidx.compose.runtime.CompositionLocalProvider(
        LocalGradientTheme provides if (isGradient) gradientColors else null,
        LocalIsDarkMode provides darkTheme
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}