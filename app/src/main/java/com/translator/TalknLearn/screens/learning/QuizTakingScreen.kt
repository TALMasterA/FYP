package com.translator.TalknLearn.screens.learning

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.core.rememberHapticFeedback
import com.translator.TalknLearn.core.rememberTranslator
import com.translator.TalknLearn.model.QuizAnswer
import com.translator.TalknLearn.model.QuizAttempt
import com.translator.TalknLearn.model.QuizQuestion
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.AiModelAttribution
import com.translator.TalknLearn.ui.components.ChoiceCard
import com.translator.TalknLearn.ui.components.ChoiceFeedback
import com.translator.TalknLearn.ui.theme.AppCorners
import com.translator.TalknLearn.ui.theme.AppSpacing
import com.translator.TalknLearn.ui.theme.extendedColors

/**
 * One question at a time. The first tap on an option locks the question and
 * shows right or wrong with the explanation (see [optionFeedback]). Submit
 * asks first when some questions have no answer.
 */
@Composable
fun QuizTakingScreen(
    attempt: QuizAttempt,
    onAnswerSelected: (String, Int) -> Unit,
    onSubmit: () -> Unit,
    isLoading: Boolean,
    appLanguageState: AppLanguageState,
    modifier: Modifier = Modifier,
    isPractice: Boolean = false,
) {
    val haptic = rememberHapticFeedback()
    val lastIndex = attempt.questions.lastIndex

    // Saved across rotation; a new set of questions starts again at the first one.
    var currentIndex by rememberSaveable(attempt.questions) { mutableIntStateOf(0) }
    var showUnanswered by rememberSaveable { mutableStateOf(false) }
    val index = currentIndex.coerceIn(0, lastIndex.coerceAtLeast(0))

    QuizUnansweredDialog(
        isVisible = showUnanswered,
        unansweredCount = attempt.unansweredCount(),
        onSubmitAnyway = {
            showUnanswered = false
            haptic.confirm()
            onSubmit()
        },
        onGoToUnanswered = {
            showUnanswered = false
            attempt.firstUnansweredIndex()?.let { currentIndex = it }
        },
        appLanguageState = appLanguageState,
    )

    Column(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(top = AppSpacing.large),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.large),
        ) {
            if (attempt.questions.isNotEmpty()) {
                QuizProgressHeader(
                    index = index,
                    total = attempt.questions.size,
                    model = attempt.generatedModel,
                    isPractice = isPractice,
                    appLanguageState = appLanguageState,
                )
            }
            QuestionPager(
                attempt = attempt,
                index = index,
                onSelect = { question, optionIndex ->
                    if (optionIndex == question.correctOptionIndex) haptic.confirm() else haptic.reject()
                    onAnswerSelected(question.id, optionIndex)
                },
                appLanguageState = appLanguageState,
                modifier = Modifier.weight(1f),
            )
        }
        QuizNavBar(
            index = index,
            lastIndex = lastIndex,
            isLoading = isLoading,
            onPrevious = {
                haptic.click()
                currentIndex = index - 1
            },
            onNext = {
                haptic.click()
                currentIndex = index + 1
            },
            onSubmit = {
                if (attempt.unansweredCount() > 0) {
                    showUnanswered = true
                } else {
                    haptic.confirm()
                    onSubmit()
                }
            },
            appLanguageState = appLanguageState,
        )
    }
}

private const val SLIDE_MILLIS = 300

/** The current question, sliding left or right when the index changes. */
@Composable
private fun QuestionPager(
    attempt: QuizAttempt,
    index: Int,
    onSelect: (QuizQuestion, Int) -> Unit,
    appLanguageState: AppLanguageState,
    modifier: Modifier = Modifier,
) {
    AnimatedContent(
        targetState = index,
        transitionSpec = { questionSlide() },
        label = "question_transition",
        modifier = modifier,
    ) { questionIndex ->
        attempt.questions.getOrNull(questionIndex)?.let { question ->
            QuestionPage(
                question = question,
                answer = attempt.answerFor(question),
                onSelect = { optionIndex -> onSelect(question, optionIndex) },
                appLanguageState = appLanguageState,
            )
        }
    }
}

private fun AnimatedContentTransitionScope<Int>.questionSlide(): ContentTransform {
    // Forward slides in from the end, back slides in from the start.
    val direction = if (targetState > initialState) 1 else -1
    return slideInHorizontally(tween(SLIDE_MILLIS)) { it * direction } + fadeIn(tween(SLIDE_MILLIS)) togetherWith
        slideOutHorizontally(tween(SLIDE_MILLIS)) { -it * direction } + fadeOut(tween(SLIDE_MILLIS))
}

@Composable
private fun QuizProgressHeader(
    index: Int,
    total: Int,
    model: String?,
    isPractice: Boolean,
    appLanguageState: AppLanguageState,
) {
    val t = rememberTranslator(appLanguageState)
    val progress = (index + 1).toFloat() / total.toFloat()
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(SLIDE_MILLIS),
        label = "progress",
    )
    Column(
        modifier = Modifier.padding(horizontal = AppSpacing.large),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
    ) {
        if (isPractice) {
            Text(
                t(UiTextKey.QuizPracticeNoCoins),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        LinearProgressIndicator(
            progress = { animatedProgress },
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(AppCorners.small)),
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
            color = MaterialTheme.colorScheme.primary,
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                t(UiTextKey.QuizQuestionTemplate)
                    .replace("{current}", (index + 1).toString())
                    .replace("{total}", total.toString()),
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(
                "${(progress * 100).toInt()}%",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
            )
        }
        AiModelAttribution(model = model)
    }
}

@Composable
private fun QuestionPage(
    question: QuizQuestion,
    answer: QuizAnswer?,
    onSelect: (Int) -> Unit,
    appLanguageState: AppLanguageState,
) {
    val t = rememberTranslator(appLanguageState)
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppSpacing.large)
            // The options are one radio group for TalkBack.
            .selectableGroup(),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.medium),
        contentPadding = PaddingValues(bottom = AppSpacing.large),
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(AppCorners.medium),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
            ) {
                Text(
                    question.question,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(AppSpacing.extraLarge),
                )
            }
        }
        itemsIndexed(question.options, key = { index, _ -> "${question.id}_option_$index" }) { index, option ->
            val feedback = optionFeedback(question, answer, index)
            ChoiceCard(
                text = option,
                selected = answer?.selectedOptionIndex == index,
                onClick = { onSelect(index) },
                enabled = answer == null,
                feedback = feedback,
                feedbackDescription = when (feedback) {
                    ChoiceFeedback.Correct -> t(UiTextKey.QuizStateCorrectAnswer)
                    ChoiceFeedback.Wrong -> t(UiTextKey.QuizStateWrongAnswer)
                    ChoiceFeedback.None -> null
                },
            )
        }
        if (answer != null) {
            item(key = "${question.id}_feedback") {
                AnswerFeedbackCard(question, answer, appLanguageState)
            }
        }
    }
}

/** Right or wrong in words and with an icon, plus the AI's explanation. */
@Composable
private fun AnswerFeedbackCard(question: QuizQuestion, answer: QuizAnswer, appLanguageState: AppLanguageState) {
    val t = rememberTranslator(appLanguageState)
    val extended = MaterialTheme.extendedColors
    val colors = MaterialTheme.colorScheme
    val correct = answer.isCorrect
    Card(
        // Announced by TalkBack as soon as it appears.
        modifier = Modifier
            .fillMaxWidth()
            .semantics { liveRegion = LiveRegionMode.Polite },
        shape = RoundedCornerShape(AppCorners.medium),
        colors = CardDefaults.cardColors(
            containerColor = if (correct) extended.successContainer else colors.errorContainer,
            contentColor = if (correct) extended.onSuccessContainer else colors.onErrorContainer,
        ),
    ) {
        Column(
            modifier = Modifier.padding(AppSpacing.large),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.small),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = if (correct) Icons.Filled.CheckCircle else Icons.Filled.Cancel,
                    contentDescription = null,
                    tint = if (correct) extended.success else colors.error,
                    modifier = Modifier.size(FEEDBACK_ICON),
                )
                Text(
                    t(if (correct) UiTextKey.QuizFeedbackCorrect else UiTextKey.QuizFeedbackWrong),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                )
            }
            val rightOption = question.options.getOrNull(question.correctOptionIndex)
            if (!correct && rightOption != null) {
                Text(
                    t(UiTextKey.QuizCorrectAnswerTemplate).replace("{Answer}", rightOption),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                )
            }
            if (question.explanation.isNotBlank()) {
                Text(question.explanation, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

private val FEEDBACK_ICON = 24.dp

@Composable
private fun QuizNavBar(
    index: Int,
    lastIndex: Int,
    isLoading: Boolean,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onSubmit: () -> Unit,
    appLanguageState: AppLanguageState,
) {
    val t = rememberTranslator(appLanguageState)
    val isLast = index >= lastIndex
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .navigationBarsPadding()
            .padding(horizontal = AppSpacing.large, vertical = AppSpacing.small),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onPrevious, enabled = index > 0) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = t(UiTextKey.QuizPreviousButton),
            )
        }
        Button(onClick = if (isLast) onSubmit else onNext, enabled = !isLoading) {
            Text(t(if (isLast) UiTextKey.QuizSubmitButton else UiTextKey.QuizNextButton))
        }
        IconButton(onClick = onNext, enabled = !isLast) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = t(UiTextKey.QuizNextButton),
            )
        }
    }
}
