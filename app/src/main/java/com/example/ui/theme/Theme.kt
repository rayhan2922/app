package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = SagePrimary,
    onPrimary = Color.White,
    primaryContainer = SageContainer,
    onPrimaryContainer = SageDeep,
    secondary = GoldAccent,
    onSecondary = Color.White,
    secondaryContainer = GoldContainer,
    onSecondaryContainer = GoldOnContainer,
    tertiary = SageLight,
    onTertiary = Color.White,
    tertiaryContainer = SageSoft,
    onTertiaryContainer = SageDark,
    background = CreamBackground,
    onBackground = InkPrimary,
    surface = CreamCard,
    onSurface = InkPrimary,
    surfaceVariant = CreamSurface,
    onSurfaceVariant = InkSecondary,
    outline = CreamOutline,
    outlineVariant = CreamOutlineVariant,
    error = Terracotta,
    onError = Color.White,
    errorContainer = TerracottaSoft,
    onErrorContainer = Terracotta,
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkSagePrimary,
    onPrimary = SageDeep,
    primaryContainer = DarkSageContainer,
    onPrimaryContainer = DarkInk,
    secondary = DarkGoldAccent,
    onSecondary = GoldOnContainer,
    secondaryContainer = Color(0xFF4A3A18),
    onSecondaryContainer = GoldContainer,
    background = DarkBackground,
    onBackground = DarkInk,
    surface = DarkSurface,
    onSurface = DarkInk,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkInkSecondary,
    outline = Color(0xFF3E4E40),
    outlineVariant = Color(0xFF2D392E),
    error = Color(0xFFE58C7D),
    onError = Color(0xFF3E140E),
    errorContainer = Color(0xFF56231C),
    onErrorContainer = TerracottaSoft,
)

@Composable
fun CeriaIslamiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = CeriaShapes,
        content = content,
    )
}
