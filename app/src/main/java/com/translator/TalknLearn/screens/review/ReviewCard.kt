package com.translator.TalknLearn.screens.review

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.domain.learning.ReviewGrade
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.theme.AppCorners
import com.translator.TalknLearn.ui.theme.AppSpacing

private const val FLIP_MS = 400
private const val HALF_TURN = 180f
private const val QUARTER_TURN = 90f
private const val CAMERA_DISTANCE = 12f

/**
 * The flashcard. Tapping it turns it over (a 3D turn on the Y axis) to show
 * the meaning. The back is turned again so its text is not mirrored.
 */
@Composable
internal fun ReviewFlashcard(
    state: ReviewUiState,
    t: (UiTextKey) -> String,
    onFlip: () -> Unit,
    onSpeak: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val item = state.current ?: return
    // A new card (or the same word again after Again) gets a fresh animation
    // state that starts face down. Without this the turn back from the old
    // card's back side ran with the new card's text, so its answer showed
    // for a moment before the question.
    key(state.shownCount) {
        FlashcardFace(state = state, item = item, t = t, onFlip = onFlip, onSpeak = onSpeak, modifier = modifier)
    }
}

@Composable
private fun FlashcardFace(
    state: ReviewUiState,
    item: ReviewItem,
    t: (UiTextKey) -> String,
    onFlip: () -> Unit,
    onSpeak: () -> Unit,
    modifier: Modifier,
) {
    val rotation by animateFloatAsState(
        targetValue = if (state.isFlipped) HALF_TURN else 0f,
        animationSpec = tween(FLIP_MS),
        label = "flashcardFlip",
    )
    val density = LocalDensity.current.density
    ElevatedCard(
        modifier = modifier.graphicsLayer {
            rotationY = rotation
            cameraDistance = CAMERA_DISTANCE * density
        },
        shape = RoundedCornerShape(AppCorners.extraLarge),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clickable(
                    enabled = !state.isFlipped,
                    onClickLabel = t(UiTextKey.ReviewShowAnswer),
                    role = Role.Button,
                    onClick = onFlip,
                )
                .graphicsLayer { if (rotation > QUARTER_TURN) rotationY = HALF_TURN }
                .padding(AppSpacing.extraLarge),
            contentAlignment = Alignment.Center,
        ) {
            if (rotation <= QUARTER_TURN) {
                CardFront(item = item, isNew = state.isNew, t = t)
            } else {
                CardBack(item = item, t = t)
            }
            IconButton(
                onClick = onSpeak,
                enabled = !state.isSpeaking,
                modifier = Modifier.align(Alignment.TopEnd),
            ) {
                Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = t(UiTextKey.ReviewListen))
            }
        }
    }
}

@Composable
private fun CardFront(item: ReviewItem, isNew: Boolean, t: (UiTextKey) -> String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        if (isNew) {
            Surface(
                color = MaterialTheme.colorScheme.tertiaryContainer,
                contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                shape = RoundedCornerShape(AppCorners.small),
            ) {
                Text(
                    t(UiTextKey.ReviewNewBadge),
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.padding(horizontal = AppSpacing.small, vertical = AppSpacing.extraSmall),
                )
            }
        }
        Text(
            item.front,
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .padding(vertical = AppSpacing.large)
                .semantics { heading() },
        )
        Text(
            t(UiTextKey.ReviewTapToFlip),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun CardBack(item: ReviewItem, t: (UiTextKey) -> String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
    ) {
        Text(item.front, style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center)
        if (item.pronunciation.isNotEmpty()) {
            Text(
                item.pronunciation,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
        HorizontalDivider(modifier = Modifier.padding(vertical = AppSpacing.small))
        Text(
            t(UiTextKey.ReviewAnswerLabel),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            item.back,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center,
        )
        if (item.example.isNotEmpty()) {
            Text(
                item.example,
                style = MaterialTheme.typography.bodyMedium,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = AppSpacing.small),
            )
        }
    }
}

/** End of a session: how many cards were done and how each grade was used. */
@Composable
internal fun ReviewSummary(state: ReviewUiState, t: (UiTextKey) -> String, onDone: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(AppSpacing.extraLarge),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(AppSpacing.large),
    ) {
        Icon(
            Icons.Default.CheckCircle,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(72.dp),
        )
        Text(
            t(UiTextKey.ReviewFinishedTitle),
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.semantics { heading() },
        )
        Text(
            t(UiTextKey.ReviewFinishedTemplate).replace("{count}", state.done.toString()),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
            ReviewGrade.entries.forEach { grade ->
                GradeCountTile(
                    label = t(gradeLabelKey(grade)),
                    count = state.gradeCounts[grade] ?: 0,
                    modifier = Modifier.weight(1f),
                )
            }
        }
        Button(onClick = onDone, modifier = Modifier.fillMaxWidth()) {
            Text(t(UiTextKey.ReviewDoneButton))
        }
    }
}

@Composable
private fun GradeCountTile(label: String, count: Int, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        shape = RoundedCornerShape(AppCorners.medium),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = AppSpacing.medium),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(count.toString(), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
            Text(label, style = MaterialTheme.typography.labelMedium, maxLines = 1)
        }
    }
}
