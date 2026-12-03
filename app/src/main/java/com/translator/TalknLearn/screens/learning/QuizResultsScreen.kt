package com.translator.TalknLearn.screens.learning

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.core.rememberTranslator
import com.translator.TalknLearn.model.QuizAttempt
import com.translator.TalknLearn.model.QuizQuestion
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.AiModelAttribution
import com.translator.TalknLearn.ui.theme.AppCorners
import com.translator.TalknLearn.ui.theme.AppSpacing
import com.translator.TalknLearn.ui.theme.extendedColors

/**
 * The score, a short message for the score band, every answer marked right
 * or wrong (with an icon, not colour alone), and the next steps. "Practice
 * wrong answers" only shows when something was missed.
 */
@Composable
fun QuizResultsScreen(
    attempt: QuizAttempt,
    onRetake: () -> Unit,
    onPractice: () -> Unit,
    onBack: () -> Unit,
    appLanguageState: AppLanguageState,
    modifier: Modifier = Modifier,
    isPractice: Boolean = false,
) {
    val t = rememberTranslator(appLanguageState)
    val canPractice = remember(attempt) { practiceAttemptFrom(attempt) != null }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.large),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(AppSpacing.extraLarge),
    ) {
        Text(
            t(UiTextKey.QuizCompletedTitle),
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.semantics { heading() },
        )
        AiModelAttribution(model = attempt.generatedModel)
        ScoreCard(attempt = attempt, isPractice = isPractice, appLanguageState = appLanguageState)

        Text(
            t(UiTextKey.QuizAnswerReviewTitle),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .semantics { heading() },
            color = MaterialTheme.colorScheme.primary,
        )
        attempt.questions.forEach { question ->
            AnswerReviewCard(question = question, attempt = attempt, appLanguageState = appLanguageState)
        }

        if (canPractice) {
            OutlinedButton(onClick = onPractice, modifier = Modifier.fillMaxWidth()) {
                Text(t(UiTextKey.QuizPracticeWrong))
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.small),
        ) {
            TextButton(onClick = onBack, modifier = Modifier.weight(1f)) {
                Text(t(UiTextKey.QuizBackButton))
            }
            Button(onClick = onRetake, modifier = Modifier.weight(1f)) {
                Text(t(UiTextKey.QuizRetakeButton))
            }
        }
    }
}

private const val SCORE_START_SCALE = 0.6f

@Composable
private fun ScoreCard(attempt: QuizAttempt, isPractice: Boolean, appLanguageState: AppLanguageState) {
    val t = rememberTranslator(appLanguageState)
    val band = quizScoreBand(attempt.percentage)
    // A small celebration: the score springs in once.
    val scale = remember(attempt.completedAt) { Animatable(SCORE_START_SCALE) }
    LaunchedEffect(scale) {
        scale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
    }
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(AppCorners.large),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.extendedColors.brandContainer,
            contentColor = MaterialTheme.extendedColors.onBrandContainer,
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.xxLarge),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
        ) {
            Icon(
                imageVector = band.icon(),
                contentDescription = null,
                modifier = Modifier
                    .size(BAND_ICON)
                    .graphicsLayer {
                        scaleX = scale.value
                        scaleY = scale.value
                    },
            )
            Text(t(band.messageKey()), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(
                "${attempt.totalScore}/${attempt.maxScore}",
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.graphicsLayer {
                    scaleX = scale.value
                    scaleY = scale.value
                },
            )
            Text("%.1f%%".format(attempt.percentage), style = MaterialTheme.typography.headlineSmall)
            if (isPractice) {
                Text(t(UiTextKey.QuizPracticeNoCoins), style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

private val BAND_ICON = 48.dp

private fun QuizScoreBand.icon(): ImageVector = when (this) {
    QuizScoreBand.Excellent -> Icons.Filled.EmojiEvents
    QuizScoreBand.Good -> Icons.Filled.ThumbUp
    QuizScoreBand.KeepPractising -> Icons.AutoMirrored.Filled.TrendingUp
}

private fun QuizScoreBand.messageKey(): UiTextKey = when (this) {
    QuizScoreBand.Excellent -> UiTextKey.QuizResultExcellent
    QuizScoreBand.Good -> UiTextKey.QuizResultGood
    QuizScoreBand.KeepPractising -> UiTextKey.QuizResultKeepPractising
}

@Composable
private fun AnswerReviewCard(question: QuizQuestion, attempt: QuizAttempt, appLanguageState: AppLanguageState) {
    val t = rememberTranslator(appLanguageState)
    val answer = attempt.answerFor(question)
    val isCorrect = answer?.isCorrect == true
    val stateKey = if (isCorrect) UiTextKey.QuizStateCorrectAnswer else UiTextKey.QuizStateWrongAnswer
    val extended = MaterialTheme.extendedColors
    val colors = MaterialTheme.colorScheme
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(AppCorners.medium),
        // Green (success) or red (error) plus a tick or cross icon, so the
        // meaning never depends on colour alone (ADR 0007).
        colors = CardDefaults.elevatedCardColors(
            containerColor = if (isCorrect) extended.successContainer else colors.errorContainer,
            contentColor = if (isCorrect) extended.onSuccessContainer else colors.onErrorContainer,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AppSpacing.large),
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.medium),
        ) {
            Icon(
                imageVector = if (isCorrect) Icons.Filled.CheckCircle else Icons.Filled.Cancel,
                contentDescription = t(stateKey),
                tint = if (isCorrect) extended.success else colors.error,
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
            ) {
                Text(question.question, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                question.options.getOrNull(answer?.selectedOptionIndex ?: -1)?.let { picked ->
                    Text(
                        t(UiTextKey.QuizYourAnswerTemplate).replace("{Answer}", picked),
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
                val rightOption = question.options.getOrNull(question.correctOptionIndex)
                if (!isCorrect && rightOption != null) {
                    Text(
                        t(UiTextKey.QuizCorrectAnswerTemplate).replace("{Answer}", rightOption),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
                if (question.explanation.isNotBlank()) {
                    Text(question.explanation, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}
