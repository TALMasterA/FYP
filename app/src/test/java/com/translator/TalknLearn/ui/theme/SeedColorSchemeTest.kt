package com.translator.TalknLearn.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow

/**
 * Guards the seed-built colour schemes (ADR 0007): every palette, in light
 * and dark mode, must give readable text (WCAG AA, 4.5:1) on every
 * background role, and the palettes must stay visually distinct.
 */
class SeedColorSchemeTest {

    private val modes = listOf(false to "light", true to "dark")

    /** Text-on-background pairs that must reach 4.5:1. */
    private fun textPairs(c: ColorScheme): List<Triple<String, Color, Color>> = listOf(
        Triple("onPrimary/primary", c.onPrimary, c.primary),
        Triple("onPrimaryContainer/primaryContainer", c.onPrimaryContainer, c.primaryContainer),
        Triple("onSecondary/secondary", c.onSecondary, c.secondary),
        Triple("onSecondaryContainer/secondaryContainer", c.onSecondaryContainer, c.secondaryContainer),
        Triple("onTertiary/tertiary", c.onTertiary, c.tertiary),
        Triple("onTertiaryContainer/tertiaryContainer", c.onTertiaryContainer, c.tertiaryContainer),
        Triple("onError/error", c.onError, c.error),
        Triple("onErrorContainer/errorContainer", c.onErrorContainer, c.errorContainer),
        Triple("onBackground/background", c.onBackground, c.background),
        Triple("onSurface/surface", c.onSurface, c.surface),
        Triple("onSurface/surfaceContainerLowest", c.onSurface, c.surfaceContainerLowest),
        Triple("onSurface/surfaceContainerLow", c.onSurface, c.surfaceContainerLow),
        Triple("onSurface/surfaceContainer", c.onSurface, c.surfaceContainer),
        Triple("onSurface/surfaceContainerHigh", c.onSurface, c.surfaceContainerHigh),
        Triple("onSurface/surfaceContainerHighest", c.onSurface, c.surfaceContainerHighest),
        Triple("onSurfaceVariant/surface", c.onSurfaceVariant, c.surface),
        Triple("onSurfaceVariant/surfaceVariant", c.onSurfaceVariant, c.surfaceVariant),
        Triple("onSurfaceVariant/surfaceContainerHighest", c.onSurfaceVariant, c.surfaceContainerHighest),
        Triple("inverseOnSurface/inverseSurface", c.inverseOnSurface, c.inverseSurface),
        // Text buttons and links draw primary-coloured text on the page.
        Triple("primary/surface", c.primary, c.surface),
        Triple("primary/surfaceContainer", c.primary, c.surfaceContainer),
        Triple("error/surface", c.error, c.surface),
        Triple("error/errorContainer", c.error, c.errorContainer),
    )

    @Test
    fun `every palette has readable text in light and dark mode`() {
        assertAllReadable { palette, dark -> textPairs(seedColorScheme(palette, dark)) }
    }

    @Test
    fun `outline is visible against the surface (3 to 1 for UI parts)`() {
        for (palette in ALL_PALETTES) {
            for ((dark, mode) in modes) {
                val scheme = seedColorScheme(palette, dark)
                val ratio = contrast(scheme.outline, scheme.surface)
                assertTrue("${palette.id} $mode outline/surface = $ratio", ratio >= UI_PART)
            }
        }
    }

    @Test
    fun `brand container keeps the palette seed colour`() {
        for (palette in ALL_PALETTES) {
            val seed = hexStringToColor(palette.lightPrimary)
            for ((dark, mode) in modes) {
                val brand = extendedColorsFor(palette, dark).brandContainer
                assertTrue(
                    "${palette.id} $mode: brandContainer $brand should match seed $seed",
                    channelDistance(seed, brand) <= SEED_TOLERANCE,
                )
            }
        }
    }

    @Test
    fun `extended colours have readable text`() {
        assertAllReadable { palette, dark ->
            val x = extendedColorsFor(palette, dark)
            val surface = seedColorScheme(palette, dark).surface
            listOf(
                Triple("onBrandContainer/brandContainer", x.onBrandContainer, x.brandContainer),
                Triple("onSuccess/success", x.onSuccess, x.success),
                Triple("onSuccessContainer/successContainer", x.onSuccessContainer, x.successContainer),
                Triple("success/surface", x.success, surface),
                Triple("success/successContainer", x.success, x.successContainer),
            )
        }
    }

    @Test
    fun `light containers are soft tints`() {
        for (palette in ALL_PALETTES) {
            val c = seedColorScheme(palette, isDark = false)
            for ((name, color) in listOf(
                "primaryContainer" to c.primaryContainer,
                "secondaryContainer" to c.secondaryContainer,
                "tertiaryContainer" to c.tertiaryContainer,
            )) {
                assertTrue("${palette.id} $name should be light", luminance(color) > SOFT_CONTAINER_LUMINANCE)
            }
        }
    }

    @Test
    fun `all palettes give different schemes`() {
        for ((dark, mode) in modes) {
            val keys = ALL_PALETTES.map { p ->
                val s = seedColorScheme(p, dark)
                Triple(s.primary, s.secondaryContainer, s.tertiary)
            }
            assertEquals("$mode schemes should all differ", ALL_PALETTES.size, keys.toSet().size)
        }
    }

    @Test
    fun `dark scheme differs from light scheme`() {
        for (palette in ALL_PALETTES) {
            val light = seedColorScheme(palette, isDark = false)
            val dark = seedColorScheme(palette, isDark = true)
            assertNotEquals(palette.id, light.surface, dark.surface)
            assertTrue("${palette.id} dark surface should be dark", luminance(dark.surface) < luminance(light.surface))
        }
    }

    @Test
    fun `seedArgb reads AARRGGBB strings`() {
        assertEquals(0xFF2196F3.toInt(), seedArgb("FF2196F3"))
        assertEquals(0xFF000000.toInt(), seedArgb("FF000000"))
    }

    /** Fails with every pair under 4.5:1, for all palettes in both modes. */
    private fun assertAllReadable(pairsFor: (ColorPalette, Boolean) -> List<Triple<String, Color, Color>>) {
        val failures = ALL_PALETTES.flatMap { palette ->
            modes.flatMap { (dark, mode) ->
                pairsFor(palette, dark)
                    .map { (name, fg, bg) -> name to contrast(fg, bg) }
                    .filter { (_, ratio) -> ratio < AA_TEXT }
                    .map { (name, ratio) -> "${palette.id} $mode $name = ${"%.2f".format(ratio)}" }
            }
        }
        assertTrue("Pairs under 4.5:1:\n" + failures.joinToString("\n"), failures.isEmpty())
    }

    // ── WCAG 2.x contrast helpers ───────────────────────────────────

    private fun channel(v: Float): Double =
        if (v <= 0.04045f) v / 12.92 else ((v + 0.055) / 1.055).pow(2.4)

    private fun luminance(c: Color): Double =
        0.2126 * channel(c.red) + 0.7152 * channel(c.green) + 0.0722 * channel(c.blue)

    private fun contrast(a: Color, b: Color): Double {
        val la = luminance(a)
        val lb = luminance(b)
        return (max(la, lb) + 0.05) / (min(la, lb) + 0.05)
    }

    private fun channelDistance(a: Color, b: Color): Int = maxOf(
        abs((a.red * 255).toInt() - (b.red * 255).toInt()),
        abs((a.green * 255).toInt() - (b.green * 255).toInt()),
        abs((a.blue * 255).toInt() - (b.blue * 255).toInt()),
    )

    private companion object {
        const val AA_TEXT = 4.5
        const val UI_PART = 3.0
        const val SEED_TOLERANCE = 3

        /** Roughly Material tone 80+: dark text reads well on it. */
        const val SOFT_CONTAINER_LUMINANCE = 0.45
    }
}
