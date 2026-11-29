package com.translator.TalknLearn.screens.learning

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.core.rememberHapticFeedback
import com.translator.TalknLearn.core.rememberTranslator
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.AiModelAttribution
import com.translator.TalknLearn.ui.components.ChoiceCard
import com.translator.TalknLearn.ui.theme.AppCorners
import com.translator.TalknLearn.ui.theme.AppSpacing

@Composable
fun QuizTakingScreen(
    modifier: Modifier = Modifier,
    attempt: com.translator.TalknLearn.model.QuizAttempt,
    onAnswerSelected: (String, Int) -> Unit,
    onSubmit: () -> Unit,
    isLoading: Boolean,
    appLanguageState: AppLanguageState,
    errorMessage: String? = null,
    isQuizOutdated: Boolean,
    onRegenerate: () -> Unit,
    regenEnabled: Boolean = true,
) {
    val t = rememberTranslator(appLanguageState)
    val haptic = rememberHapticFeedback()

    var currentQuestionIndex by remember { mutableStateOf(0) }

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        // Main content column
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 72.dp), // Space for bottom navigation
            verticalArrangement = Arrangement.spacedBy(AppSpacing.large)
        ) {
            if (!errorMessage.isNullOrBlank()) {
                Text(
                    errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(horizontal = AppSpacing.large)
                )
            }

            // Progress bar with animation
            if (attempt.questions.isNotEmpty()) {
                val progress = (currentQuestionIndex + 1).toFloat() / attempt.questions.size.toFloat()
                val animatedProgress by animateFloatAsState(
                    targetValue = progress,
                    animationSpec = tween(durationMillis = 300),
                    label = "progress"
                )

                Column(
                    modifier = Modifier.padding(horizontal = AppSpacing.large),
                    verticalArrangement = Arrangement.spacedBy(AppSpacing.small)
                ) {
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
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            t(UiTextKey.QuizQuestionTemplate)
                                .replace("{current}", (currentQuestionIndex + 1).toString())
                                .replace("{total}", attempt.questions.size.toString()),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            "${(progress * 100).toInt()}%",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    AiModelAttribution(model = attempt.generatedModel)
                }
            }

            // Question content with slide animation
            AnimatedContent(
                targetState = currentQuestionIndex,
                transitionSpec = {
                    if (targetState > initialState) {
                        // Sliding to next question
                        slideInHorizontally(
                            initialOffsetX = { it },
                            animationSpec = tween(300)
                        ) + fadeIn(animationSpec = tween(300)) togetherWith
                                slideOutHorizontally(
                                    targetOffsetX = { -it },
                                    animationSpec = tween(300)
                                ) + fadeOut(animationSpec = tween(300))
                    } else {
                        // Sliding to previous question
                        slideInHorizontally(
                            initialOffsetX = { -it },
                            animationSpec = tween(300)
                        ) + fadeIn(animationSpec = tween(300)) togetherWith
                                slideOutHorizontally(
                                    targetOffsetX = { it },
                                    animationSpec = tween(300)
                                ) + fadeOut(animationSpec = tween(300))
                    }
                },
                label = "question_transition",
                modifier = Modifier.weight(1f)
            ) { questionIndex ->
                val question = attempt.questions.getOrNull(questionIndex)

                if (question != null) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = AppSpacing.large)
                            // The options are one radio group for TalkBack.
                            .selectableGroup(),
                        verticalArrangement = Arrangement.spacedBy(AppSpacing.large),
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(
                            bottom = 80.dp
                        )
                    ) {
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(AppCorners.medium),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                                )
                            ) {
                                Text(
                                    question.question,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(AppSpacing.extraLarge),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        itemsIndexed(question.options, key = { index, _ -> "${question.id}_option_$index" }) { index, option ->
                            ChoiceCard(
                                text = option,
                                selected = attempt.answers.find { it.questionId == question.id }
                                    ?.selectedOptionIndex == index,
                                onClick = { onAnswerSelected(question.id, index) },
                            )
                        }
                    }
                }
            }
        }

        // Navigation buttons - anchored at bottom, just above device navigation bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .background(MaterialTheme.colorScheme.background)
                .navigationBarsPadding()
                .padding(horizontal = AppSpacing.large, vertical = AppSpacing.small),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = {
                    if (currentQuestionIndex > 0) {
                        haptic.click()
                        currentQuestionIndex--
                    }
                },
                enabled = currentQuestionIndex > 0,
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = t(UiTextKey.QuizPreviousButton),
                )
            }

            Button(
                onClick = {
                    if (currentQuestionIndex < attempt.questions.size - 1) {
                        haptic.click()
                        currentQuestionIndex++
                    } else {
                        haptic.confirm()
                        onSubmit()
                    }
                },
                enabled = !isLoading,
            ) {
                Text(
                    if (currentQuestionIndex == attempt.questions.size - 1) t(UiTextKey.QuizSubmitButton) else t(UiTextKey.QuizNextButton)
                )
            }

            IconButton(
                onClick = {
                    if (currentQuestionIndex < attempt.questions.size - 1) {
                        haptic.click()
                        currentQuestionIndex++
                    }
                },
                enabled = currentQuestionIndex < attempt.questions.size - 1,
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = t(UiTextKey.QuizNextButton),
                )
            }
        }
    }
}
