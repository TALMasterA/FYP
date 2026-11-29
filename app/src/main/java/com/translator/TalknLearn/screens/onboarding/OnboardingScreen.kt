package com.translator.TalknLearn.screens.onboarding

import android.content.Context
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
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
        currentVersion = com.translator.TalknLearn.BuildConfig.VERSION_NAME,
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
        .putString(KEY_ONBOARDING_VERSION, com.translator.TalknLearn.BuildConfig.VERSION_NAME)
        .apply()
    // Item 51 (Observability): emit the onboarding_complete funnel event
    // exactly once per install via FunnelAnalyticsTracker, resolved here from
    // the application Hilt component since this is a top-level helper, not a
    // ViewModel.
    runCatching {
        val entryPoint = dagger.hilt.android.EntryPointAccessors.fromApplication(
            context.applicationContext,
            com.translator.TalknLearn.observability.ObservabilityEntryPoint::class.java
        )
        entryPoint.funnelAnalyticsTracker().logOnboardingComplete()
    }
}

private data class OnboardingPage(
    val icon: ImageVector,
    val titleKey: UiTextKey,
    val descKey: UiTextKey
)

private val onboardingPages = listOf(
    OnboardingPage(Icons.Default.Mic, UiTextKey.OnboardingPage1Title, UiTextKey.OnboardingPage1Desc),
    OnboardingPage(Icons.Default.School, UiTextKey.OnboardingPage2Title, UiTextKey.OnboardingPage2Desc),
    OnboardingPage(Icons.Default.People, UiTextKey.OnboardingPage3Title, UiTextKey.OnboardingPage3Desc)
)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(
    appLanguageState: AppLanguageState,
    onComplete: () -> Unit
) {
    val context = LocalContext.current
    val pagerState = rememberPagerState(pageCount = { onboardingPages.size })
    val scope = rememberCoroutineScope()
    val (uiText) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }

    val dismiss: () -> Unit = {
        markOnboardingComplete(context)
        onComplete()
    }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Skip button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 16.dp, top = 8.dp),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = dismiss) {
                    Text(t(UiTextKey.OnboardingSkipButton))
                }
            }

            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) { page ->
                val data = onboardingPages[page]
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 32.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = data.icon,
                        contentDescription = t(data.titleKey),
                        modifier = Modifier.size(96.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(32.dp))
                    Text(
                        text = t(data.titleKey),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = t(data.descKey),
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Dot indicators
            Row(
                modifier = Modifier
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(onboardingPages.size) { index ->
                    val isSelected = pagerState.currentPage == index
                    Box(
                        modifier = Modifier
                            .size(if (isSelected) 12.dp else 8.dp)
                            .background(
                                color = if (isSelected) MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                                shape = CircleShape
                            )
                    )
                }
            }

            // Next / Get Started button
            Button(
                onClick = {
                    if (pagerState.currentPage < onboardingPages.size - 1) {
                        scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                    } else {
                        dismiss()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp)
                    .padding(bottom = 32.dp)
            ) {
                Text(
                    if (pagerState.currentPage < onboardingPages.size - 1)
                        t(UiTextKey.OnboardingNextButton)
                    else
                        t(UiTextKey.OnboardingGetStartedButton)
                )
            }
        }
    }
}
