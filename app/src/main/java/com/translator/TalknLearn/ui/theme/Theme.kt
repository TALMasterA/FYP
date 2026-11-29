/**
 * App-wide Material 3 theme composable.
 *
 * Supports dynamic colour (Android 12+), user-selected colour palettes,
 * and dark/light mode. When a non-default palette is selected, dynamic
 * colour is disabled in favour of the custom palette colours.
 *
 * Palette colours come from [seedColorScheme], extra roles (brand, success)
 * from [extendedColorsFor], shapes from [AppShapes].
 */
package com.translator.TalknLearn.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

@Composable
fun FYPTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    colorPaletteId: String = "default",
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    typography: androidx.compose.material3.Typography = Typography,
    content: @Composable () -> Unit
) {
    val palette = getPaletteById(colorPaletteId)
    // Disable dynamic color if using a non-default palette
    val useDynamicColor = dynamicColor && colorPaletteId == "default"

    // Every role is built from the palette's seed colours (ADR 0007), so
    // "on" colours always meet the contrast targets in light and dark mode.
    val seedScheme = remember(palette.id, darkTheme) { seedColorScheme(palette, darkTheme) }

    val targetColorScheme = when {
        useDynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        else -> seedScheme
    }

    val colorScheme = rememberAnimatedScheme(targetColorScheme)

    // With wallpaper colours the brand role follows the wallpaper, not the seed.
    val paletteExtended = remember(palette.id, darkTheme) { extendedColorsFor(palette, darkTheme) }
    val extendedColors = if (targetColorScheme === seedScheme) {
        paletteExtended
    } else {
        paletteExtended.copy(brandContainer = targetColorScheme.primary, onBrandContainer = targetColorScheme.onPrimary)
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Use WindowCompat for edge-to-edge; statusBarColor is deprecated in API 35+
            WindowCompat.setDecorFitsSystemWindows(window, false)
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    CompositionLocalProvider(LocalExtendedColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = AppShapes,
            content = content
        )
    }
}

/**
 * Animates the roles that cover large areas, so a palette or dark-mode
 * change cross-fades instead of flashing. Other roles switch at once.
 */
@Composable
private fun rememberAnimatedScheme(target: ColorScheme): ColorScheme {
    val spec = tween<Color>(durationMillis = AppMotion.themeChangeMillis)

    @Composable
    fun animate(color: Color, label: String): Color = animateColorAsState(color, spec, label = label).value

    return target.copy(
        primary = animate(target.primary, "themePrimary"),
        onPrimary = animate(target.onPrimary, "themeOnPrimary"),
        secondary = animate(target.secondary, "themeSecondary"),
        tertiary = animate(target.tertiary, "themeTertiary"),
        primaryContainer = animate(target.primaryContainer, "themePrimaryContainer"),
        secondaryContainer = animate(target.secondaryContainer, "themeSecondaryContainer"),
        tertiaryContainer = animate(target.tertiaryContainer, "themeTertiaryContainer"),
        background = animate(target.background, "themeBackground"),
        onBackground = animate(target.onBackground, "themeOnBackground"),
        surface = animate(target.surface, "themeSurface"),
        onSurface = animate(target.onSurface, "themeOnSurface"),
        surfaceVariant = animate(target.surfaceVariant, "themeSurfaceVariant"),
        onSurfaceVariant = animate(target.onSurfaceVariant, "themeOnSurfaceVariant"),
        surfaceContainerLowest = animate(target.surfaceContainerLowest, "themeContainerLowest"),
        surfaceContainerLow = animate(target.surfaceContainerLow, "themeContainerLow"),
        surfaceContainer = animate(target.surfaceContainer, "themeContainer"),
        surfaceContainerHigh = animate(target.surfaceContainerHigh, "themeContainerHigh"),
        surfaceContainerHighest = animate(target.surfaceContainerHighest, "themeContainerHighest"),
        error = animate(target.error, "themeError"),
        outline = animate(target.outline, "themeOutline"),
        outlineVariant = animate(target.outlineVariant, "themeOutlineVariant"),
    )
}
