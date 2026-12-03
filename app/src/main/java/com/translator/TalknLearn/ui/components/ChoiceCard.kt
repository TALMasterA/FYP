package com.translator.TalknLearn.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.ui.theme.AppMotion
import com.translator.TalknLearn.ui.theme.AppSizes
import com.translator.TalknLearn.ui.theme.AppSpacing
import com.translator.TalknLearn.ui.theme.extendedColors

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
 *
 * After an answer is checked, [feedback] marks the card right or wrong: the
 * radio dot becomes a tick or a cross, the colours switch to the success or
 * error roles, and [feedbackDescription] (for example "Correct answer") is
 * read by TalkBack as the card's state.
 */
@Composable
fun ChoiceCard(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    feedback: ChoiceFeedback = ChoiceFeedback.None,
    feedbackDescription: String? = null,
) {
    val look = choiceLook(selected, feedback)
    val container by animateColorAsState(
        targetValue = look.container,
        animationSpec = tween(AppMotion.shortMillis),
        label = "choice_container",
    )
    val shape = MaterialTheme.shapes.medium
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
            )
            .then(
                if (feedbackDescription != null) {
                    Modifier.semantics { stateDescription = feedbackDescription }
                } else {
                    Modifier
                }
            ),
        shape = shape,
        color = container,
        contentColor = look.content,
        border = BorderStroke(if (look.strongBorder) SELECTED_BORDER else UNSELECTED_BORDER, look.border),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = AppSpacing.large, vertical = AppSpacing.medium),
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.medium),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ChoiceMarker(selected = selected, enabled = enabled, feedback = feedback)
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = if (selected || feedback != ChoiceFeedback.None) FontWeight.SemiBold else FontWeight.Normal,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

/** Whether a checked answer is the right one, the wrong one the user picked, or neither. */
enum class ChoiceFeedback { None, Correct, Wrong }

private data class ChoiceLook(val container: Color, val content: Color, val border: Color, val strongBorder: Boolean)

@Composable
private fun choiceLook(selected: Boolean, feedback: ChoiceFeedback): ChoiceLook {
    val colors = MaterialTheme.colorScheme
    val extended = MaterialTheme.extendedColors
    return when {
        feedback == ChoiceFeedback.Correct ->
            ChoiceLook(extended.successContainer, extended.onSuccessContainer, extended.success, strongBorder = true)
        feedback == ChoiceFeedback.Wrong ->
            ChoiceLook(colors.errorContainer, colors.onErrorContainer, colors.error, strongBorder = true)
        selected ->
            ChoiceLook(colors.secondaryContainer, colors.onSecondaryContainer, colors.primary, strongBorder = true)
        else -> ChoiceLook(colors.surfaceContainerLow, colors.onSurface, colors.outlineVariant, strongBorder = false)
    }
}

/** The radio dot, or a tick or cross once the answer is checked. */
@Composable
private fun ChoiceMarker(selected: Boolean, enabled: Boolean, feedback: ChoiceFeedback) {
    when (feedback) {
        // The icons are decorative: the card's state description says the same in words.
        ChoiceFeedback.Correct -> Icon(
            imageVector = Icons.Filled.CheckCircle,
            contentDescription = null,
            tint = MaterialTheme.extendedColors.success,
            modifier = Modifier.size(MARKER_SIZE),
        )
        ChoiceFeedback.Wrong -> Icon(
            imageVector = Icons.Filled.Cancel,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.error,
            modifier = Modifier.size(MARKER_SIZE),
        )
        // onClick = null: the card handles the tap and the semantics.
        ChoiceFeedback.None -> RadioButton(selected = selected, onClick = null, enabled = enabled)
    }
}

private val MARKER_SIZE = 24.dp
private val SELECTED_BORDER = 2.dp
private val UNSELECTED_BORDER = 1.dp
