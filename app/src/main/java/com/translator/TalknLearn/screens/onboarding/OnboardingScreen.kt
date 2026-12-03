package com.translator.TalknLearn.screens.onboarding

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.BuildConfig
import com.translator.TalknLearn.core.nativeLanguageName
import com.translator.TalknLearn.core.rememberAppLanguageSwitcher
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.observability.ObservabilityEntryPoint
import com.translator.TalknLearn.ui.theme.AppSizes
import com.translator.TalknLearn.ui.theme.AppSpacing
import dagger.hilt.android.EntryPointAccessors
import kotlinx.coroutines.launch

private const val ONBOARDING_PREFS = "onboarding_prefs"
private const val KEY_ONBOARDING_COMPLETE = "onboarding_complete"
private const val KEY_ONBOARDING_VERSION = "onboarding_version"

/**
 * Returns true when the user has completed onboarding for the current major
 * app version. Returns false (triggering the onboarding screen) on:
 * - First launch on a device (no prefs stored)
 * - A major update (for example 2.x to 3.0). Minor updates do not show it again.
 */
fun isOnboardingComplete(context: Context): Boolean {
    val prefs = context.getSharedPreferences(ONBOARDING_PREFS, Context.MODE_PRIVATE)
    return isOnboardingCurrent(
        completed = prefs.getBoolean(KEY_ONBOARDING_COMPLETE, false),
        savedVersion = prefs.getString(KEY_ONBOARDING_VERSION, null),
        currentVersion = BuildConfig.VERSION_NAME,
    )
}

/**
 * Pure rule behind [isOnboardingComplete]: onboarding is current when it was
 * completed and the saved version has the same major number ("2" in "2.3.0")
 * as the running app. A missing saved version (old installs) counts as not
 * current.
 */
internal fun isOnboardingCurrent(completed: Boolean, savedVersion: String?, currentVersion: String): Boolean {
    if (!completed || savedVersion == null) return false
    return majorVersion(savedVersion) == majorVersion(currentVersion)
}

private fun majorVersion(versionName: String): String =
    versionName.trim().substringBefore('.').substringBefore('-')

private fun markOnboardingComplete(context: Context) {
    context.getSharedPreferences(ONBOARDING_PREFS, Context.MODE_PRIVATE)
        .edit()
        .putBoolean(KEY_ONBOARDING_COMPLETE, true)
        .putString(KEY_ONBOARDING_VERSION, BuildConfig.VERSION_NAME)
        .apply()
    // Item 51 (Observability): emit the onboarding_complete funnel event
    // exactly once per install via FunnelAnalyticsTracker, resolved here from
    // the application Hilt component since this is a top-level helper, not a
    // ViewModel.
    runCatching {
        val entryPoint = EntryPointAccessors.fromApplication(
            context.applicationContext,
            ObservabilityEntryPoint::class.java,
        )
        entryPoint.funnelAnalyticsTracker().logOnboardingComplete()
    }
}

private data class OnboardingPage(
    val icon: ImageVector,
    val titleKey: UiTextKey,
    val descKey: UiTextKey,
)

/** The pages after the language page. */
private val infoPages = listOf(
    OnboardingPage(Icons.Filled.Mic, UiTextKey.OnboardingPage1Title, UiTextKey.OnboardingPage1Desc),
    OnboardingPage(Icons.Filled.School, UiTextKey.OnboardingPage2Title, UiTextKey.OnboardingPage2Desc),
    OnboardingPage(Icons.Filled.People, UiTextKey.OnboardingPage3Title, UiTextKey.OnboardingPage3Desc),
)

/** The language page, then one page per entry in [infoPages]. */
internal val ONBOARDING_PAGE_COUNT = 1 + infoPages.size

/** True on the last page, where the main button says "Get started". */
internal fun isLastOnboardingPage(page: Int): Boolean = page >= ONBOARDING_PAGE_COUNT - 1

/** "Page 2 of 4" for TalkBack, from a template with {current} and {total}. [page] starts at 0. */
internal fun onboardingPageLabel(template: String, page: Int, pageCount: Int = ONBOARDING_PAGE_COUNT): String =
    template.replace("{current}", (page + 1).toString()).replace("{total}", pageCount.toString())

/** The UI languages offered on the first page, and what happens when one is picked. */
internal data class OnboardingLanguages(
    val codes: List<String>,
    val selected: String,
    /** The language's name in the current UI language, shown under its own name. */
    val localNameFor: (String) -> String,
    val onPick: (String) -> Unit,
)

/**
 * First-run screen: pick the app language, then three pages about speaking,
 * learning and friends. Permissions are not asked here; each feature explains
 * its own permission when the user first uses it.
 */
@Composable
fun OnboardingScreen(
    appLanguageState: AppLanguageState,
    uiLanguages: List<Pair<String, String>>,
    onUpdateAppLanguage: (String, Map<UiTextKey, String>) -> Unit,
    onComplete: () -> Unit,
) {
    val context = LocalContext.current
    val (uiText, uiLanguageNameFor) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }
    val switchLanguage = rememberAppLanguageSwitcher(appLanguageState, onUpdateAppLanguage)

    Scaffold { padding ->
        OnboardingContent(
            languages = OnboardingLanguages(
                codes = uiLanguages.map { it.first },
                selected = appLanguageState.selectedUiLanguage,
                localNameFor = uiLanguageNameFor,
                onPick = switchLanguage,
            ),
            t = t,
            onFinish = {
                markOnboardingComplete(context)
                onComplete()
            },
            modifier = Modifier.padding(padding),
        )
    }
}

/** The pager, page dots and buttons, without the Scaffold, so screenshot tests can show any page. */
@Composable
internal fun OnboardingContent(
    languages: OnboardingLanguages,
    t: (UiTextKey) -> String,
    onFinish: () -> Unit,
    modifier: Modifier = Modifier,
    initialPage: Int = 0,
) {
    val pagerState = rememberPagerState(initialPage = initialPage, pageCount = { ONBOARDING_PAGE_COUNT })
    val scope = rememberCoroutineScope()
    val isLast = isLastOnboardingPage(pagerState.currentPage)

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppSpacing.small),
            horizontalArrangement = Arrangement.End,
        ) {
            TextButton(onClick = onFinish, modifier = Modifier.heightIn(min = AppSizes.minTouchTarget)) {
                Text(t(UiTextKey.OnboardingSkipButton))
            }
        }

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        ) { page ->
            if (page == 0) {
                LanguagePage(languages = languages, t = t)
            } else {
                InfoPage(page = infoPages[page - 1], t = t)
            }
        }

        PageDots(
            current = pagerState.currentPage,
            label = onboardingPageLabel(t(UiTextKey.OnboardingPageIndicator), pagerState.currentPage),
        )

        Button(
            onClick = {
                if (isLast) onFinish() else scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppSpacing.xxLarge)
                .padding(bottom = AppSpacing.xxLarge)
                .heightIn(min = AppSizes.minTouchTarget),
        ) {
            Text(if (isLast) t(UiTextKey.OnboardingGetStartedButton) else t(UiTextKey.OnboardingNextButton))
        }
    }
}

@Composable
private fun LanguagePage(languages: OnboardingLanguages, t: (UiTextKey) -> String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = AppSpacing.xxLarge),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(AppSpacing.medium),
    ) {
        PageHeader(
            icon = Icons.Filled.Translate,
            title = t(UiTextKey.OnboardingLanguageTitle),
            description = t(UiTextKey.OnboardingLanguageDesc),
            iconSize = SMALL_HERO_ICON,
        )
        Surface(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surfaceContainerLow,
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .selectableGroup()
                    .padding(vertical = AppSpacing.small),
            ) {
                languages.codes.forEach { code ->
                    LanguageRow(
                        nativeName = nativeLanguageName(code),
                        localName = languages.localNameFor(code),
                        selected = code == languages.selected,
                        onClick = { languages.onPick(code) },
                    )
                }
            }
        }
    }
}

/** One radio row: the language in its own words, and in the current UI language when that differs. */
@Composable
private fun LanguageRow(nativeName: String, localName: String, selected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = AppSizes.minTouchTarget)
            .selectable(selected = selected, onClick = onClick, role = Role.RadioButton)
            .padding(horizontal = AppSpacing.large, vertical = AppSpacing.extraSmall),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.medium),
    ) {
        RadioButton(selected = selected, onClick = null)
        Column {
            Text(text = nativeName, style = MaterialTheme.typography.bodyLarge)
            if (localName != nativeName) {
                Text(
                    text = localName,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun InfoPage(page: OnboardingPage, t: (UiTextKey) -> String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = AppSpacing.xxxLarge),
        contentAlignment = Alignment.Center,
    ) {
        PageHeader(
            icon = page.icon,
            title = t(page.titleKey),
            description = t(page.descKey),
            iconSize = HERO_ICON,
        )
    }
}

/** A decorative icon in a tinted circle, then the page title and its description. */
@Composable
private fun PageHeader(icon: ImageVector, title: String, description: String, iconSize: Dp) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(AppSpacing.large),
    ) {
        Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier
                    .padding(AppSpacing.xxLarge)
                    .size(iconSize),
            )
        }
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier.semantics { heading() },
        )
        Text(
            text = description,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

/** Page dots. The current dot is bigger, not only a different colour; TalkBack reads [label]. */
@Composable
private fun PageDots(current: Int, label: String) {
    Row(
        modifier = Modifier
            .padding(vertical = AppSpacing.large)
            .clearAndSetSemantics { contentDescription = label },
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.small),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        repeat(ONBOARDING_PAGE_COUNT) { index ->
            val selected = index == current
            Box(
                modifier = Modifier
                    .size(if (selected) DOT_SELECTED else DOT)
                    .background(
                        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
                        shape = CircleShape,
                    ),
            )
        }
    }
}

private val HERO_ICON = 72.dp
private val SMALL_HERO_ICON = 40.dp
private val DOT = 8.dp
private val DOT_SELECTED = 12.dp
