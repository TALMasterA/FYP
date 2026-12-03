package com.translator.TalknLearn.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.domain.learning.LearningSummary
import com.translator.TalknLearn.model.TranslationRecord
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.ui.components.ListGroup
import com.translator.TalknLearn.ui.components.ListRow
import com.translator.TalknLearn.ui.components.ProgressRing
import com.translator.TalknLearn.ui.components.SectionHeader
import com.translator.TalknLearn.ui.theme.AppSizes
import com.translator.TalknLearn.ui.theme.AppSpacing

private val QuickActionIconSize = 32.dp
private val TodayRingSize = 72.dp

/** From this system font scale up, the Home shortcuts are stacked, one per row. */
private const val STACKED_TILES_FONT_SCALE = 1.3f

/** Where each Home action goes. Grouped so the screen has one callback parameter. */
data class HomeActions(
    val onStartSpeech: () -> Unit = {},
    val onStartContinuous: () -> Unit = {},
    val onOpenLearning: () -> Unit = {},
    val onOpenHistory: () -> Unit = {},
    val onOpenHelp: () -> Unit = {},
    val onOpenLogin: () -> Unit = {},
    val onOpenStats: () -> Unit = {},
)

/**
 * The Home dashboard: a greeting, today's goal and streak, quick actions
 * and the latest translations.
 * Guests see a sign-in card instead of the greeting. The app language is
 * changed in Settings, not here.
 *
 * [currentUsername] comes from the activity-wide AppViewModel, so this
 * screen does not create a second AppViewModel (and a second profile read).
 */
@Composable
fun HomeScreen(
    appLanguageState: AppLanguageState,
    currentUsername: String?,
    actions: HomeActions,
) {
    val homeViewModel: HomeViewModel = hiltViewModel()
    val state by homeViewModel.uiState.collectAsStateWithLifecycle()

    val (uiText, _) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }

    val displayName = homeDisplayName(currentUsername, (state.authState as? AuthState.LoggedIn)?.user?.email)

    StandardScreenScaffold(
        title = t(UiTextKey.HomeTitle),
        onBack = null,
        hasBottomNav = true,
        actions = {
            when (state.authState) {
                is AuthState.LoggedIn -> {
                    TextButton(onClick = actions.onOpenHistory) { Text(t(UiTextKey.NavHistory)) }
                }
                AuthState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                }
                AuthState.LoggedOut -> {
                    TextButton(onClick = actions.onOpenLogin) { Text(t(UiTextKey.NavLogin)) }
                }
            }
            IconButton(onClick = actions.onOpenHelp) {
                Icon(imageVector = Icons.Filled.Info, contentDescription = t(UiTextKey.HelpTitle))
            }
        },
    ) { innerPadding ->
        HomeContent(
            state = state,
            displayName = displayName,
            t = t,
            actions = actions,
            modifier = Modifier.padding(innerPadding),
        )
    }
}

/** The dashboard body, without view models, so it can be shown in screenshot tests. */
@Composable
internal fun HomeContent(
    state: HomeUiState,
    displayName: String?,
    t: (UiTextKey) -> String,
    actions: HomeActions,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(AppSpacing.large),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.extraLarge),
    ) {
        when {
            state.authState == AuthState.LoggedOut -> GuestCard(t = t, onSignIn = actions.onOpenLogin)
            state.isLoggedIn && !displayName.isNullOrBlank() -> Text(
                text = t(UiTextKey.HomeWelcomeBack).replace("{name}", displayName),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }

        state.summary?.let { summary ->
            if (state.isLoggedIn) TodayCard(summary = summary, t = t, onOpen = actions.onOpenStats)
        }

        QuickActions(t = t, actions = actions)

        if (state.isLoggedIn) {
            RecentTranslations(
                records = state.recentTranslations,
                t = t,
                onOpenHistory = actions.onOpenHistory,
            )
        }
    }
}

@Composable
private fun GuestCard(t: (UiTextKey) -> String, onSignIn: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
    ) {
        Column(
            modifier = Modifier.padding(AppSpacing.extraLarge),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.small),
        ) {
            Text(t(UiTextKey.HomeGuestTitle), style = MaterialTheme.typography.titleMedium)
            Text(t(UiTextKey.DisableText), style = MaterialTheme.typography.bodyMedium)
            Button(onClick = onSignIn, modifier = Modifier.padding(top = AppSpacing.small)) {
                Text(t(UiTextKey.NavSignInAction))
            }
        }
    }
}

/** Today's goal as a ring, with the streak. Tapping it opens the Stats screen. */
@Composable
private fun TodayCard(summary: LearningSummary, t: (UiTextKey) -> String, onOpen: () -> Unit) {
    Surface(
        onClick = onOpen,
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
    ) {
        Row(
            modifier = Modifier.padding(AppSpacing.large),
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.large),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // The count inside grows with the system font size, so the ring grows too (half as fast).
            val ringScale = 1f + (LocalDensity.current.fontScale - 1f).coerceAtLeast(0f) / 2
            ProgressRing(progress = summary.goalProgress, size = TodayRingSize * ringScale) {
                Text(
                    text = "${summary.todayCount}/${summary.dailyGoal}",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.extraSmall),
            ) {
                Text(t(UiTextKey.HomeTodayTitle), style = MaterialTheme.typography.titleMedium)
                Text(
                    text = if (summary.goalReached) {
                        t(UiTextKey.HomeGoalReached)
                    } else {
                        t(UiTextKey.HomeGoalTemplate)
                            .replace("{done}", summary.todayCount.toString())
                            .replace("{goal}", summary.dailyGoal.toString())
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(AppSpacing.extraSmall),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Filled.LocalFireDepartment,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(AppSizes.iconSmall),
                    )
                    Text(
                        text = t(UiTextKey.HomeStreakTemplate).replace("{days}", summary.currentStreak.toString()),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                Text(
                    text = t(UiTextKey.HomeSeeProgress),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        }
    }
}

/** One Home shortcut: a tonal tile with an icon and a label. */
private class QuickAction(
    val label: String,
    val icon: ImageVector,
    val containerColor: Color,
    val contentColor: Color,
    val onClick: () -> Unit,
)

@Composable
private fun QuickActions(t: (UiTextKey) -> String, actions: HomeActions) {
    val tiles = listOf(
        QuickAction(
            label = t(UiTextKey.HomeStartButton),
            icon = Icons.Filled.Mic,
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            onClick = actions.onStartSpeech,
        ),
        QuickAction(
            label = t(UiTextKey.ContinuousStartScreenButton),
            icon = Icons.Filled.RecordVoiceOver,
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
            onClick = actions.onStartContinuous,
        ),
        QuickAction(
            label = t(UiTextKey.LearningTitle),
            icon = Icons.Filled.School,
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
            onClick = actions.onOpenLearning,
        ),
    )
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.medium)) {
        SectionHeader(
            title = t(UiTextKey.HomeQuickActionsTitle),
            description = t(UiTextKey.HomeInstructions),
        )
        if (LocalDensity.current.fontScale >= STACKED_TILES_FONT_SCALE) {
            // Large system font: three tiles side by side would cut words in half, so stack them.
            Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
                tiles.forEach { QuickActionTile(it, stacked = true, modifier = Modifier.fillMaxWidth()) }
            }
        } else {
            // Same height for all tiles, even when one label needs two lines.
            Row(
                modifier = Modifier.height(IntrinsicSize.Min),
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.medium),
            ) {
                tiles.forEach {
                    QuickActionTile(it, stacked = false, modifier = Modifier.weight(1f).fillMaxHeight())
                }
            }
        }
    }
}

/**
 * A tonal button: an icon over a label, or beside it when [stacked] (one
 * tile per row). Guests can tap it too; the login-only screens send them to sign in.
 */
@Composable
private fun QuickActionTile(action: QuickAction, stacked: Boolean, modifier: Modifier = Modifier) {
    Surface(
        onClick = action.onClick,
        modifier = modifier.heightIn(min = if (stacked) AppSizes.minTouchTarget else AppSizes.minTouchTarget * 2),
        shape = MaterialTheme.shapes.large,
        color = action.containerColor,
        contentColor = action.contentColor,
    ) {
        if (stacked) {
            Row(
                modifier = Modifier.padding(AppSpacing.medium),
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.medium),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(action.icon, contentDescription = null, modifier = Modifier.size(QuickActionIconSize))
                Text(text = action.label, style = MaterialTheme.typography.labelLarge)
            }
        } else {
            Column(
                modifier = Modifier.padding(AppSpacing.medium),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(AppSpacing.small, Alignment.CenterVertically),
            ) {
                Icon(action.icon, contentDescription = null, modifier = Modifier.size(QuickActionIconSize))
                Text(
                    text = action.label,
                    style = MaterialTheme.typography.labelLarge,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
private fun RecentTranslations(
    records: List<TranslationRecord>,
    t: (UiTextKey) -> String,
    onOpenHistory: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            SectionHeader(title = t(UiTextKey.HomeRecentTitle), modifier = Modifier.weight(1f))
            if (records.isNotEmpty()) {
                TextButton(onClick = onOpenHistory) { Text(t(UiTextKey.HomeSeeAll)) }
            }
        }
        ListGroup {
            if (records.isEmpty()) {
                Text(
                    text = t(UiTextKey.HomeRecentEmpty),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(AppSpacing.large),
                )
            } else {
                records.forEach { record ->
                    ListRow(
                        headline = homePreview(record.sourceText),
                        supporting = homePreview(record.targetText),
                        onClick = onOpenHistory,
                    )
                }
            }
        }
    }
}
