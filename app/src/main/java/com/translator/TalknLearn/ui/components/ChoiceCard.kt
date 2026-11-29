package com.translator.TalknLearn.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.ui.theme.AppMotion
import com.translator.TalknLearn.ui.theme.AppSizes
import com.translator.TalknLearn.ui.theme.AppSpacing

/**
 * One answer in a single-choice list, such as a quiz question.
 *
 * The whole card is the touch target (at least [AppSizes.minTouchTarget]
 * high) and TalkBack reads it as a radio button with its selected state.
 * Put the cards in a parent with `Modifier.selectableGroup()` so TalkBack
 * also reads "1 of 4".
 *
 * Selection is shown by the radio dot and the border as well as the colour,
 * so it never depends on colour alone.
 */
@Composable
fun ChoiceCard(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val colors = MaterialTheme.colorScheme
    val shape = MaterialTheme.shapes.medium
    val container by animateColorAsState(
        targetValue = if (selected) colors.secondaryContainer else colors.surfaceContainerLow,
        animationSpec = tween(AppMotion.shortMillis),
        label = "choice_container",
    )
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = AppSizes.minTouchTarget)
            .clip(shape)
            .selectable(
                selected = selected,
                enabled = enabled,
                role = Role.RadioButton,
                onClick = onClick,
            ),
        shape = shape,
        color = container,
        contentColor = if (selected) colors.onSecondaryContainer else colors.onSurface,
        border = if (selected) {
            BorderStroke(SELECTED_BORDER, colors.primary)
        } else {
            BorderStroke(UNSELECTED_BORDER, colors.outlineVariant)
        },
    ) {
        Row(
            modifier = Modifier.padding(horizontal = AppSpacing.large, vertical = AppSpacing.medium),
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.medium),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // onClick = null: the card handles the tap and the semantics.
            RadioButton(selected = selected, onClick = null, enabled = enabled)
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

private val SELECTED_BORDER = 2.dp
private val UNSELECTED_BORDER = 1.dp
