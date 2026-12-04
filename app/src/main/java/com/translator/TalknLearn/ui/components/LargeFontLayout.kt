package com.translator.TalknLearn.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import com.translator.TalknLearn.ui.theme.AppSpacing

/**
 * From this system font scale on, items that sit side by side are stacked
 * instead. Side by side, a long word no longer fits half the width and is cut
 * in two ("Regenerat e").
 */
internal const val STACKED_LAYOUT_FONT_SCALE = 1.3f

/** True when the phone's font size is large enough that side-by-side items must stack. */
@Composable
@ReadOnlyComposable
fun isLargeFontScale(): Boolean = LocalDensity.current.fontScale >= STACKED_LAYOUT_FONT_SCALE

/**
 * Items side by side with equal widths, or one per row at a large font size
 * ([isLargeFontScale]). [content] gets the modifier to put on each item.
 */
@Composable
fun StackOnLargeFont(
    modifier: Modifier = Modifier,
    spacing: Dp = AppSpacing.small,
    content: @Composable (itemModifier: Modifier) -> Unit,
) {
    if (isLargeFontScale()) {
        Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(spacing)) {
            content(Modifier.fillMaxWidth())
        }
    } else {
        Row(modifier = modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(spacing)) {
            content(Modifier.weight(1f))
        }
    }
}
