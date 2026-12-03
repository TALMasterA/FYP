package com.translator.TalknLearn.screens.stats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.domain.learning.LearningProgress
import com.translator.TalknLearn.domain.learning.LearningStreak
import com.translator.TalknLearn.domain.learning.LearningSummary
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.ui.components.SectionHeader
import com.translator.TalknLearn.ui.components.StatTile
import com.translator.TalknLearn.ui.theme.AppSpacing
import java.time.LocalDate

/**
 * The Stats screen: streaks, today's goal, the last 7 days, a 12-week
 * calendar, quiz scores and translations by language. The daily goal is
 * picked here until the Settings regroup (Phase 6).
 */
@Composable
fun StatsScreen(
    appLanguageState: AppLanguageState,
    onBack: () -> Unit,
) {
    val viewModel: StatsViewModel = hiltViewModel()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val (uiText, uiLanguageNameFor) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }

    StandardScreenScaffold(
        title = t(UiTextKey.StatsTitle),
        onBack = onBack,
        backContentDescription = t(UiTextKey.NavBack),
    ) { innerPadding ->
        StatsContent(
            state = state,
            t = t,
            nameFor = uiLanguageNameFor,
            onSelectGoal = viewModel::setDailyGoal,
            modifier = Modifier.padding(innerPadding),
        )
    }
}

/** The screen body, without the view model, so screenshot tests can show it. */
@Composable
internal fun StatsContent(
    state: StatsUiState,
    t: (UiTextKey) -> String,
    nameFor: (String) -> String,
    onSelectGoal: (Int) -> Unit,
    modifier: Modifier = Modifier,
    today: Long = LocalDate.now().toEpochDay(),
) {
    val summary = state.summary
    if (summary == null) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.large),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.xxLarge),
    ) {
        StreakTiles(summary = summary, t = t)
        GoalPicker(goal = summary.dailyGoal, t = t, onSelectGoal = onSelectGoal)
        ChartSection(title = t(UiTextKey.StatsWeekTitle)) {
            WeekBarChart(
                values = summary.lastWeek,
                goal = summary.dailyGoal,
                dayLabels = weekDayLabels(today),
                summary = t(UiTextKey.StatsWeekSummaryTemplate).replace("{count}", summary.lastWeek.sum().toString()),
            )
        }
        ChartSection(title = t(UiTextKey.StatsCalendarTitle)) {
            ActivityCalendar(
                values = summary.calendar,
                goal = summary.dailyGoal,
                summary = t(UiTextKey.StatsCalendarSummaryTemplate)
                    .replace("{count}", summary.calendar.count { it > 0 }.toString()),
                lessLabel = t(UiTextKey.StatsCalendarLess),
                moreLabel = t(UiTextKey.StatsCalendarMore),
            )
        }
        QuizSection(scores = state.quizScores, t = t)
        ChartSection(title = t(UiTextKey.StatsLanguagesTitle)) {
            if (state.languages.isEmpty()) {
                EmptyChartText(t(UiTextKey.StatsLanguagesEmpty))
            } else {
                LanguageBars(languages = state.languages, nameFor = nameFor)
            }
        }
    }
}

@Composable
private fun StreakTiles(summary: LearningSummary, t: (UiTextKey) -> String) {
    // Same height for all tiles, even when one label needs two lines.
    Row(
        modifier = Modifier.height(IntrinsicSize.Min),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.medium),
    ) {
        val tileModifier = Modifier
            .weight(1f)
            .fillMaxHeight()
        StatTile(
            label = t(UiTextKey.StatsCurrentStreak),
            value = summary.currentStreak.toString(),
            unit = t(UiTextKey.StatsDaysUnit),
            icon = Icons.Filled.LocalFireDepartment,
            modifier = tileModifier,
        )
        StatTile(
            label = t(UiTextKey.StatsBestStreak),
            value = summary.bestStreak.toString(),
            unit = t(UiTextKey.StatsDaysUnit),
            icon = Icons.Filled.EmojiEvents,
            modifier = tileModifier,
        )
        StatTile(
            label = t(UiTextKey.StatsToday),
            value = "${summary.todayCount}/${summary.dailyGoal}",
            icon = Icons.Filled.CheckCircle,
            modifier = tileModifier,
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GoalPicker(goal: Int, t: (UiTextKey) -> String, onSelectGoal: (Int) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
        SectionHeader(title = t(UiTextKey.StatsDailyGoalTitle), description = t(UiTextKey.StatsDailyGoalHint))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
            LearningProgress.GOAL_OPTIONS.forEach { option ->
                FilterChip(
                    selected = option == goal,
                    onClick = { onSelectGoal(option) },
                    label = { Text(option.toString()) },
                )
            }
        }
    }
}

@Composable
private fun QuizSection(scores: List<Int>, t: (UiTextKey) -> String) {
    ChartSection(title = t(UiTextKey.StatsQuizTitle)) {
        if (scores.isEmpty()) {
            EmptyChartText(t(UiTextKey.StatsQuizEmpty))
        } else {
            val line = t(UiTextKey.StatsQuizSummaryTemplate)
                .replace("{latest}", scores.last().toString())
                .replace("{average}", scores.average().toInt().toString())
            QuizTrendChart(scores = scores, summary = line)
            Text(
                text = line,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/** A titled card that holds one chart. */
@Composable
private fun ChartSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
        SectionHeader(title = title)
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surfaceContainerLow,
        ) {
            Column(
                modifier = Modifier.padding(AppSpacing.large),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.medium),
                content = content,
            )
        }
    }
}

@Composable
private fun EmptyChartText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

/** The day of the month for each of the last 7 days, oldest first. Numbers need no translation. */
internal fun weekDayLabels(today: Long): List<String> =
    (LearningStreak.WEEK_DAYS - 1 downTo 0).map { LocalDate.ofEpochDay(today - it).dayOfMonth.toString() }
