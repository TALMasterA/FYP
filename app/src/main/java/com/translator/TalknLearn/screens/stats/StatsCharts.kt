package com.translator.TalknLearn.screens.stats

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.domain.learning.LearningStreak
import com.translator.TalknLearn.ui.theme.AppSpacing

// All charts are drawn with Canvas (no chart library). Each one replaces its
// semantics with a one-line text summary, so TalkBack reads the meaning
// instead of a list of shapes.

private val BarChartHeight = 120.dp
private val TrendChartHeight = 120.dp
private val CalendarCellGap = 3.dp
private val CalendarLegendCell = 12.dp
private val LanguageBarHeight = 8.dp
private const val QUIZ_MAX_PERCENT = 100f
private const val BAR_WIDTH_SHARE = 0.6f
private const val GOAL_DASH = 8f

/** How strongly a calendar day is coloured: none, some activity, or the goal reached. */
internal enum class CalendarLevel { None, Some, Goal }

internal fun calendarLevel(count: Int, goal: Int): CalendarLevel = when {
    count <= 0 -> CalendarLevel.None
    count >= goal -> CalendarLevel.Goal
    else -> CalendarLevel.Some
}

/**
 * Bars for the last 7 days, oldest first, with a dashed line at [goal].
 * [dayLabels] are short labels under each bar (the day of the month).
 */
@Composable
internal fun WeekBarChart(
    values: List<Int>,
    goal: Int,
    dayLabels: List<String>,
    summary: String,
    modifier: Modifier = Modifier,
) {
    val barColor = MaterialTheme.colorScheme.primary
    val goalBarColor = MaterialTheme.colorScheme.tertiary
    val lineColor = MaterialTheme.colorScheme.outline
    val maxValue = maxOf(goal, values.maxOrNull() ?: 0, 1).toFloat()
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clearAndSetSemantics { contentDescription = summary },
        verticalArrangement = Arrangement.spacedBy(AppSpacing.extraSmall),
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(BarChartHeight),
        ) {
            val slot = size.width / values.size.coerceAtLeast(1)
            val barWidth = slot * BAR_WIDTH_SHARE
            val radius = CornerRadius(barWidth / 4, barWidth / 4)
            values.forEachIndexed { index, value ->
                val barHeight = size.height * (value / maxValue)
                drawRoundRect(
                    color = if (value >= goal) goalBarColor else barColor,
                    topLeft = Offset(slot * index + (slot - barWidth) / 2, size.height - barHeight),
                    size = Size(barWidth, barHeight),
                    cornerRadius = radius,
                )
            }
            val goalY = size.height * (1 - goal / maxValue)
            drawLine(
                color = lineColor,
                start = Offset(0f, goalY),
                end = Offset(size.width, goalY),
                strokeWidth = 2.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(GOAL_DASH, GOAL_DASH)),
            )
        }
        Row(modifier = Modifier.fillMaxWidth()) {
            dayLabels.forEach { label ->
                Text(
                    text = label,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

/**
 * The last 12 weeks as a grid: one column per week, oldest on the left,
 * today in the bottom-right cell. A legend under it explains the colours,
 * and the level is never shown by colour alone in the summary text.
 */
@Composable
internal fun ActivityCalendar(
    values: List<Int>,
    goal: Int,
    summary: String,
    lessLabel: String,
    moreLabel: String,
    modifier: Modifier = Modifier,
) {
    val colors = calendarColors()
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clearAndSetSemantics { contentDescription = summary },
        verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(LearningStreak.CALENDAR_WEEKS / LearningStreak.WEEK_DAYS.toFloat()),
        ) {
            val gap = CalendarCellGap.toPx()
            val cell = (size.width - gap * (LearningStreak.CALENDAR_WEEKS - 1)) / LearningStreak.CALENDAR_WEEKS
            val radius = CornerRadius(cell / 4, cell / 4)
            values.forEachIndexed { index, value ->
                val week = index / LearningStreak.WEEK_DAYS
                val day = index % LearningStreak.WEEK_DAYS
                drawRoundRect(
                    color = colors.getValue(calendarLevel(value, goal)),
                    topLeft = Offset(week * (cell + gap), day * (cell + gap)),
                    size = Size(cell, cell),
                    cornerRadius = radius,
                )
            }
        }
        Row(
            modifier = Modifier.align(Alignment.End),
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.extraSmall),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            LegendText(lessLabel)
            CalendarLevel.entries.forEach { level ->
                Box(
                    modifier = Modifier
                        .size(CalendarLegendCell)
                        .clip(RoundedCornerShape(CalendarCellGap))
                        .background(colors.getValue(level)),
                )
            }
            LegendText(moreLabel)
        }
    }
}

@Composable
private fun calendarColors(): Map<CalendarLevel, Color> = mapOf(
    CalendarLevel.None to MaterialTheme.colorScheme.surfaceContainerHighest,
    CalendarLevel.Some to MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
    CalendarLevel.Goal to MaterialTheme.colorScheme.primary,
)

@Composable
private fun LegendText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

/** A line of quiz scores from 0 to 100 %, oldest on the left, with a dot per attempt. */
@Composable
internal fun QuizTrendChart(
    scores: List<Int>,
    summary: String,
    modifier: Modifier = Modifier,
) {
    val lineColor = MaterialTheme.colorScheme.secondary
    val gridColor = MaterialTheme.colorScheme.outlineVariant
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(TrendChartHeight)
            .clearAndSetSemantics { contentDescription = summary },
    ) {
        val dot = 4.dp.toPx()
        val top = dot
        val chartHeight = size.height - dot * 2
        listOf(0f, 0.5f, 1f).forEach { share ->
            val y = top + chartHeight * share
            drawLine(gridColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 1.dp.toPx())
        }
        if (scores.isEmpty()) return@Canvas
        val step = if (scores.size > 1) (size.width - dot * 2) / (scores.size - 1) else 0f
        val points = scores.mapIndexed { index, score ->
            val x = if (scores.size > 1) dot + step * index else size.width / 2
            Offset(x, top + chartHeight * (1 - score / QUIZ_MAX_PERCENT))
        }
        val path = Path().apply {
            moveTo(points.first().x, points.first().y)
            points.drop(1).forEach { lineTo(it.x, it.y) }
        }
        drawPath(path, lineColor, style = Stroke(width = 3.dp.toPx()))
        points.forEach { drawCircle(lineColor, radius = dot, center = it) }
    }
}

/** One labelled bar per language; the longest bar is the language with the most translations. */
@Composable
internal fun LanguageBars(
    languages: List<Pair<String, Int>>,
    nameFor: (String) -> String,
    modifier: Modifier = Modifier,
) {
    val max = languages.maxOfOrNull { it.second }?.coerceAtLeast(1) ?: 1
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(AppSpacing.medium)) {
        languages.forEach { (code, count) ->
            val name = nameFor(code)
            Column(
                modifier = Modifier.clearAndSetSemantics { contentDescription = "$name $count" },
                verticalArrangement = Arrangement.spacedBy(AppSpacing.extraSmall),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(name, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                    Text(
                        text = count.toString(),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                LinearProgressIndicator(
                    progress = { count.toFloat() / max },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(LanguageBarHeight),
                    drawStopIndicator = {},
                    gapSize = 0.dp,
                )
            }
        }
    }
}
