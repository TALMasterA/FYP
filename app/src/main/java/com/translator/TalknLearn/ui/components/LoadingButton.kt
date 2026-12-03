package com.translator.TalknLearn.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.ui.theme.AppSizes

/**
 * A filled button that shows a small spinner in place of its label while
 * [loading]. It is disabled while loading, so a second tap does nothing.
 *
 * The label stays in the layout (invisible), so the button keeps its width
 * and the screen does not jump. TalkBack still reads the label, plus
 * [loadingDescription] (for example "Loading") as the button's state.
 */
@Composable
fun LoadingButton(
    text: String,
    loading: Boolean,
    onClick: () -> Unit,
    loadingDescription: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Button(
        onClick = onClick,
        enabled = enabled && !loading,
        modifier = modifier
            .heightIn(min = AppSizes.minTouchTarget)
            .semantics { if (loading) stateDescription = loadingDescription },
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(text = text, modifier = Modifier.alpha(if (loading) 0f else 1f))
            if (loading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(AppSizes.iconSmall),
                    strokeWidth = 2.dp,
                    color = LocalContentColor.current,
                )
            }
        }
    }
}
