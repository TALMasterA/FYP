/**
 * Builds a full Material 3 [ColorScheme] from a [ColorPalette]'s seed colours.
 *
 * Every role (primary, containers, surfaces, outlines, error, inverse, ...) is
 * computed by the Material colour system (HCT colour space and tonal
 * palettes), so each "on" colour meets the Material contrast targets in both
 * light and dark mode. See ADR 0007.
 *
 * Tones follow Material's standard **Tonal Spot** layout (soft containers),
 * but the primary and tertiary palettes keep the seed's full colour
 * strength, so `primary` is clearly on-brand. The exact seed colour itself
 * is offered as [ExtendedColors.brandContainer] for hero cards. The
 * palette's secondary and tertiary seeds drive the secondary and tertiary
 * roles, so palettes that share a primary seed (for example Ocean and
 * Emerald) still look different.
 */
package com.translator.TalknLearn.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import com.materialkolor.dynamiccolor.DynamicColor
import com.materialkolor.dynamiccolor.MaterialDynamicColors
import com.materialkolor.hct.Hct
import com.materialkolor.palettes.TonalPalette
import com.materialkolor.scheme.DynamicScheme
import com.materialkolor.scheme.Variant
import kotlin.math.max

/** Standard contrast. Higher values (up to 1.0) give stronger contrast. */
private const val STANDARD_CONTRAST = 0.0

/** Secondary is a calmer version of its seed, as in Material's Content scheme. */
private const val SECONDARY_CHROMA_DROP = 32.0
private const val SECONDARY_CHROMA_MIN_FACTOR = 0.5

/** Neutral surfaces carry a faint tint of the primary hue. */
private const val NEUTRAL_CHROMA_DIVISOR = 8.0
private const val NEUTRAL_VARIANT_CHROMA_EXTRA = 4.0

private val dynamicColors = MaterialDynamicColors()

/** Parses an `AARRGGBB` hex string (as stored in [ColorPalette]) to an ARGB int. */
internal fun seedArgb(hex: String): Int = hexStringToColor(hex).value.shr(32).toInt()

/**
 * The Material colour-system scheme for [palette]. Exposed for tests (the
 * contrast check reads tones straight from it).
 */
internal fun dynamicSchemeFor(palette: ColorPalette, isDark: Boolean): DynamicScheme {
    val primary = Hct.fromInt(seedArgb(palette.lightPrimary))
    val secondary = Hct.fromInt(seedArgb(palette.lightSecondary))
    val tertiary = Hct.fromInt(seedArgb(palette.lightTertiary))
    return DynamicScheme(
        sourceColorHct = primary,
        variant = Variant.TONAL_SPOT,
        isDark = isDark,
        contrastLevel = STANDARD_CONTRAST,
        primaryPalette = TonalPalette.fromHueAndChroma(primary.hue, primary.chroma),
        secondaryPalette = TonalPalette.fromHueAndChroma(
            secondary.hue,
            max(secondary.chroma - SECONDARY_CHROMA_DROP, secondary.chroma * SECONDARY_CHROMA_MIN_FACTOR),
        ),
        tertiaryPalette = TonalPalette.fromHueAndChroma(tertiary.hue, tertiary.chroma),
        neutralPalette = TonalPalette.fromHueAndChroma(primary.hue, primary.chroma / NEUTRAL_CHROMA_DIVISOR),
        neutralVariantPalette = TonalPalette.fromHueAndChroma(
            primary.hue,
            primary.chroma / NEUTRAL_CHROMA_DIVISOR + NEUTRAL_VARIANT_CHROMA_EXTRA,
        ),
    )
}

/** A complete Compose [ColorScheme] for [palette] in light or dark mode. */
fun seedColorScheme(palette: ColorPalette, isDark: Boolean): ColorScheme {
    val s = dynamicSchemeFor(palette, isDark)
    val c = dynamicColors
    fun role(color: DynamicColor) = Color(color.getArgb(s))

    return ColorScheme(
        primary = role(c.primary()),
        onPrimary = role(c.onPrimary()),
        primaryContainer = role(c.primaryContainer()),
        onPrimaryContainer = role(c.onPrimaryContainer()),
        inversePrimary = role(c.inversePrimary()),
        secondary = role(c.secondary()),
        onSecondary = role(c.onSecondary()),
        secondaryContainer = role(c.secondaryContainer()),
        onSecondaryContainer = role(c.onSecondaryContainer()),
        tertiary = role(c.tertiary()),
        onTertiary = role(c.onTertiary()),
        tertiaryContainer = role(c.tertiaryContainer()),
        onTertiaryContainer = role(c.onTertiaryContainer()),
        background = role(c.background()),
        onBackground = role(c.onBackground()),
        surface = role(c.surface()),
        onSurface = role(c.onSurface()),
        surfaceVariant = role(c.surfaceVariant()),
        onSurfaceVariant = role(c.onSurfaceVariant()),
        surfaceTint = role(c.surfaceTint()),
        inverseSurface = role(c.inverseSurface()),
        inverseOnSurface = role(c.inverseOnSurface()),
        error = role(c.error()),
        onError = role(c.onError()),
        errorContainer = role(c.errorContainer()),
        onErrorContainer = role(c.onErrorContainer()),
        outline = role(c.outline()),
        outlineVariant = role(c.outlineVariant()),
        scrim = role(c.scrim()),
        surfaceBright = role(c.surfaceBright()),
        surfaceDim = role(c.surfaceDim()),
        surfaceContainer = role(c.surfaceContainer()),
        surfaceContainerHigh = role(c.surfaceContainerHigh()),
        surfaceContainerHighest = role(c.surfaceContainerHighest()),
        surfaceContainerLow = role(c.surfaceContainerLow()),
        surfaceContainerLowest = role(c.surfaceContainerLowest()),
    )
}
