package com.translator.TalknLearn.ui.theme

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Design tokens: one place for spacing, corner, elevation, size and motion
 * values, so screens stay consistent. Use these instead of raw numbers.
 */

/**
 * Consistent spacing values across the app (a 4 dp grid).
 */
object AppSpacing {
    val extraSmall: Dp = 4.dp
    val small: Dp = 8.dp
    val medium: Dp = 12.dp
    val large: Dp = 16.dp
    val extraLarge: Dp = 20.dp
    val xxLarge: Dp = 24.dp
    val xxxLarge: Dp = 32.dp

    /** Side margin of a screen's content. */
    val screenGutter: Dp = 16.dp
}

/**
 * Consistent corner radius values. These match the [AppShapes] scale, so a
 * hand-made `RoundedCornerShape(AppCorners.large)` looks like a Material card.
 */
object AppCorners {
    val extraSmall: Dp = 4.dp
    val small: Dp = 8.dp
    val medium: Dp = 16.dp
    val large: Dp = 20.dp
    val extraLarge: Dp = 28.dp
}

/**
 * Consistent elevation values. Prefer tonal surfaces
 * (`surfaceContainer*` colours) over shadows; use these only when a
 * shadow is really needed.
 */
object AppElevation {
    val none: Dp = 0.dp
    val small: Dp = 2.dp
    val medium: Dp = 4.dp
    val large: Dp = 8.dp
}

/** Fixed sizes shared by many components. */
object AppSizes {
    /** Smallest tap area for anything interactive (Material and WCAG guidance). */
    val minTouchTarget: Dp = 48.dp
    val iconSmall: Dp = 18.dp
    val icon: Dp = 24.dp
    val avatar: Dp = 40.dp
    val fab: Dp = 56.dp
    val fabLarge: Dp = 72.dp
}

/** Animation durations in milliseconds. */
object AppMotion {
    /** Small changes: a button press, a chip toggle. */
    const val shortMillis: Int = 150

    /** Most transitions: a card expanding, content fading in. */
    const val mediumMillis: Int = 300

    /** Large changes: moving between screens. */
    const val longMillis: Int = 450

    /** Cross-fade when the palette or dark mode changes. */
    const val themeChangeMillis: Int = longMillis
}
