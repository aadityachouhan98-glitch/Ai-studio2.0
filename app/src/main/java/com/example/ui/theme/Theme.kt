package com.example.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val StudioDarkColorScheme = darkColorScheme(
    primary = StudioCyan,
    onPrimary = StudioOnCyanDark,
    primaryContainer = StudioCyanContainerDark,
    onPrimaryContainer = StudioOnCyanContainerDark,
    secondary = StudioCoral,
    onSecondary = StudioOnCoralDark,
    secondaryContainer = StudioCoralContainerDark,
    onSecondaryContainer = StudioOnCoralContainerDark,
    tertiary = StudioAmber,
    onTertiary = Color(0xFF3E2600),
    tertiaryContainer = StudioAmberContainerDark,
    onTertiaryContainer = Color(0xFFFFE1AD),
    background = ObsidianBackground,
    onBackground = StudioTextPrimaryDark,
    surface = ObsidianSurface,
    onSurface = StudioTextPrimaryDark,
    surfaceVariant = CharcoalSurfaceContainer,
    onSurfaceVariant = StudioTextSecondaryDark,
    surfaceContainerLowest = ObsidianBackground,
    surfaceContainerLow = CharcoalSurfaceLow,
    surfaceContainer = CharcoalSurfaceContainer,
    surfaceContainerHigh = CharcoalSurfaceHigh,
    surfaceContainerHighest = CharcoalSurfaceHighest,
    outline = StudioOutlineDark,
    outlineVariant = StudioOutlineVariantDark,
    error = StudioErrorDark,
    onError = StudioOnErrorDark,
    errorContainer = StudioErrorContainerDark,
    onErrorContainer = Color(0xFFFFDAD6),
)

private val StudioLightColorScheme = lightColorScheme(
    primary = LightPrimary,
    onPrimary = Color.White,
    primaryContainer = LightPrimaryContainer,
    onPrimaryContainer = LightOnPrimaryContainer,
    secondary = LightSecondary,
    onSecondary = Color.White,
    secondaryContainer = LightSecondaryContainer,
    onSecondaryContainer = LightOnSecondaryContainer,
    tertiary = Color(0xFF9A6700),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFFE6B8),
    onTertiaryContainer = Color(0xFF2D1C00),
    background = LightBackground,
    onBackground = LightTextPrimary,
    surface = LightSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = LightSurfaceContainer,
    onSurfaceVariant = LightTextSecondary,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = LightSurfaceLow,
    surfaceContainer = LightSurfaceContainer,
    surfaceContainerHigh = LightSurfaceHigh,
    surfaceContainerHighest = Color(0xFFD0D9E6),
    outline = LightOutline,
    outlineVariant = LightOutlineVariant,
)

@Composable
fun StudioTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) StudioDarkColorScheme else StudioLightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            val insetsController = WindowCompat.getInsetsController(window, view)
            insetsController.isAppearanceLightStatusBars = !darkTheme
            insetsController.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = StudioTypography,
        shapes = StudioShapes,
        content = content,
    )
}
