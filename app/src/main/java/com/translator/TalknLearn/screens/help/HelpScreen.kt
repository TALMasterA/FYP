package com.translator.TalknLearn.screens.help

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.BuildConfig
import com.translator.TalknLearn.core.AppLanguageDropdown
import com.translator.TalknLearn.core.StandardScreenBody
import com.translator.TalknLearn.core.StandardScreenScaffold
import com.translator.TalknLearn.core.rememberUiTextFunctions
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.BaseUiTexts
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.AuthState
import com.translator.TalknLearn.screens.login.AuthViewModel
import com.translator.TalknLearn.ui.components.SectionHeader
import com.translator.TalknLearn.ui.theme.AppSpacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelpScreen(
    uiLanguages: List<Pair<String, String>>,
    appLanguageState: AppLanguageState,
    onUpdateAppLanguage: (String, Map<UiTextKey, String>) -> Unit,
    onBack: () -> Unit
) {
    val authViewModel: AuthViewModel = hiltViewModel()
    val authState by authViewModel.authState.collectAsStateWithLifecycle()
    val isLoggedIn = authState is AuthState.LoggedIn

    val (uiText, _) = rememberUiTextFunctions(appLanguageState)
    val t: (UiTextKey) -> String = { key -> uiText(key, BaseUiTexts[key.ordinal]) }

    StandardScreenScaffold(
        title = t(UiTextKey.HelpTitle),
        onBack = onBack,
        backContentDescription = t(UiTextKey.NavBack)
    ) { innerPadding ->
        StandardScreenBody(
            innerPadding = innerPadding,
            scrollable = true,
            verticalArrangement = Arrangement.spacedBy(AppSpacing.extraLarge)
        ) {
            AppLanguageDropdown(
                uiLanguages = uiLanguages,
                appLanguageState = appLanguageState,
                onUpdateAppLanguage = onUpdateAppLanguage,
                uiText = uiText,
                isLoggedIn = isLoggedIn
            )

            HelpSection(t(UiTextKey.HelpCautionTitle), t(UiTextKey.HelpCaution), isWarning = true)
            HelpSection(t(UiTextKey.HelpCurrentTitle), t(UiTextKey.HelpCurrentFeatures))
            HelpSection(t(UiTextKey.HelpNotesTitle), t(UiTextKey.HelpNotes))
            HelpSection(t(UiTextKey.OfflineLanguagesTitle), t(UiTextKey.HelpOfflineBody))
            HelpSection(t(UiTextKey.PhotoTranslateTitle), t(UiTextKey.HelpPhotoBody))
            HelpSection(t(UiTextKey.HelpPrimaryLanguageTitle), t(UiTextKey.HelpPrimaryLanguageBody))
            HelpSection(t(UiTextKey.HelpFriendSystemTitle), t(UiTextKey.HelpFriendSystemBody))
            HelpSection(t(UiTextKey.HelpProfileVisibilityTitle), t(UiTextKey.HelpProfileVisibilityBody))
            HelpSection(t(UiTextKey.HelpColorPalettesTitle), t(UiTextKey.HelpColorPalettesBody))
            HelpSection(t(UiTextKey.HelpPrivacyTitle), t(UiTextKey.HelpPrivacyBody), isWarning = true)
            HelpSection(
                title = t(UiTextKey.HelpAppVersionTitle),
                body = t(UiTextKey.HelpVersionTemplate)
                    .replace("{version}", "${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})") +
                    "\n\n" + t(UiTextKey.HelpAppVersionNotes)
            )
        }
    }
}

/**
 * One help topic: a [SectionHeader] and its text on a tonal card. Warnings
 * (cautions, privacy) use the error container so they stand out, and keep
 * their meaning in the title text, not in the colour alone.
 */
@Composable
private fun HelpSection(title: String, body: String, isWarning: Boolean = false) {
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
        SectionHeader(title = title)
        Card(
            colors = CardDefaults.cardColors(
                containerColor = if (isWarning) {
                    MaterialTheme.colorScheme.errorContainer
                } else {
                    MaterialTheme.colorScheme.surfaceContainerLow
                },
                contentColor = if (isWarning) {
                    MaterialTheme.colorScheme.onErrorContainer
                } else {
                    MaterialTheme.colorScheme.onSurface
                }
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(AppSpacing.large)
            )
        }
    }
}
