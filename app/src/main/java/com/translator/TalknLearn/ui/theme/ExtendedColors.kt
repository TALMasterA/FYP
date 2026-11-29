package com.translator.TalknLearn.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import com.materialkolor.contrast.Contrast
import com.materialkolor.hct.Hct
import com.materialkolor.palettes.TonalPalette

/**
 * Colour roles Material 3 does not have, built the same way as the main
 * scheme (ADR 0007). Read them with `MaterialTheme.extendedColors`.
 *
 * - **brandContainer**: the palette's exact seed colour, for one hero card
 *   per screen (for example Home's "Continue" card). Always pair it with
 *   **onBrandContainer** for text and icons.
 * - **success** roles: right answers and completed goals, so "correct" is
 *   never shown with the primary colour (which can be any hue).
 */
@Immutable
data class ExtendedColors(
    val brandContainer: Color,
    val onBrandContainer: Color,
    val success: Color,
    val onSuccess: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
)

/** Text on a container must reach WCAG AA (4.5:1). */
private const val TEXT_CONTRAST = 4.5

/** Below this tone the seed counts as "dark", so its text is light. */
private const val MID_TONE = 50.0
private const val BLACK_TONE = 0.0
private const val WHITE_TONE = 100.0

/** Success uses a fixed green (Material green 800), the same for every palette. */
private const val SUCCESS_SEED = 0xFF2E7D32.toInt()

/** Calmer than the seed, like Material's own accent palettes, so tints are not neon. */
private const val SUCCESS_MAX_CHROMA = 36.0

private val successPalette = Hct.fromInt(SUCCESS_SEED).let { seed ->
    TonalPalette.fromHueAndChroma(seed.hue, minOf(seed.chroma, SUCCESS_MAX_CHROMA))
}

/** Standard Material tones for a colour family, light then dark. */
private object Tones {
    const val ACCENT_LIGHT = 40
    const val ACCENT_DARK = 80
    const val ON_ACCENT_LIGHT = 100
    const val ON_ACCENT_DARK = 20
    const val CONTAINER_LIGHT = 90
    const val CONTAINER_DARK = 30
    const val ON_CONTAINER_LIGHT = 10
    const val ON_CONTAINER_DARK = 90
}

/** Extended colours for [palette]; the brand colour is the same in both modes. */
fun extendedColorsFor(palette: ColorPalette, isDark: Boolean): ExtendedColors {
    val seed = Hct.fromInt(seedArgb(palette.lightPrimary))
    val onSeedTone = if (seed.tone >= MID_TONE) {
        Contrast.darker(seed.tone, TEXT_CONTRAST).takeIf { it >= 0 } ?: BLACK_TONE
    } else {
        Contrast.lighter(seed.tone, TEXT_CONTRAST).takeIf { it >= 0 } ?: WHITE_TONE
    }
    fun success(light: Int, dark: Int) = Color(successPalette.tone(if (isDark) dark else light))
    return ExtendedColors(
        brandContainer = Color(seed.toInt()),
        onBrandContainer = Color(Hct.from(seed.hue, seed.chroma, onSeedTone).toInt()),
        success = success(Tones.ACCENT_LIGHT, Tones.ACCENT_DARK),
        onSuccess = success(Tones.ON_ACCENT_LIGHT, Tones.ON_ACCENT_DARK),
        successContainer = success(Tones.CONTAINER_LIGHT, Tones.CONTAINER_DARK),
        onSuccessContainer = success(Tones.ON_CONTAINER_LIGHT, Tones.ON_CONTAINER_DARK),
    )
}

/** Provided by `FYPTheme`; the default only matters in previews without it. */
val LocalExtendedColors = staticCompositionLocalOf { extendedColorsFor(DEFAULT_PALETTE, isDark = false) }

/** The app's extra colour roles, next to `MaterialTheme.colorScheme`. */
val MaterialTheme.extendedColors: ExtendedColors
    @Composable
    @ReadOnlyComposable
    get() = LocalExtendedColors.current
