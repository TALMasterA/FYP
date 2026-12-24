package com.translator.TalknLearn

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.translator.TalknLearn.core.composableRequireLogin
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.screens.help.HelpScreen
import com.translator.TalknLearn.screens.history.HistoryScreen
import com.translator.TalknLearn.screens.home.HomeActions
import com.translator.TalknLearn.screens.home.HomeScreen
import com.translator.TalknLearn.screens.speech.ContinuousConversationScreen
import com.translator.TalknLearn.screens.speech.SpeechRecognitionScreen
import com.translator.TalknLearn.screens.stats.StatsScreen

/**
 * Navigation sub-graph: Home, speech/translation, continuous conversation, help, history and stats.
 */
internal fun NavGraphBuilder.mainFeatureGraph(
    navController: NavController,
    navigateToLogin: () -> Unit,
    appLanguageState: AppLanguageState,
    updateAppLanguage: (String, Map<UiTextKey, String>) -> Unit,
    uiLanguages: List<Pair<String, String>>,
    currentUsername: String?,
) {
    composable(AppScreen.Home.route) {
        HomeScreen(
            appLanguageState = appLanguageState,
            currentUsername = currentUsername,
            actions = HomeActions(
                onStartSpeech = { navController.navigate(AppScreen.Speech.route) { launchSingleTop = true } },
                onStartContinuous = { navController.navigate(AppScreen.Continuous.route) { launchSingleTop = true } },
                onOpenLearning = { navController.navigate(AppScreen.Learning.route) { launchSingleTop = true } },
                onOpenHistory = { navController.navigate(AppScreen.History.route) { launchSingleTop = true } },
                onOpenHelp = { navController.navigate(AppScreen.Help.route) { launchSingleTop = true } },
                onOpenLogin = { navController.navigate(AppScreen.Login.route) { launchSingleTop = true } },
                onOpenStats = { navController.navigate(AppScreen.Stats.route) { launchSingleTop = true } },
            ),
        )
    }

    composable(AppScreen.Help.route) {
        HelpScreen(
            uiLanguages = uiLanguages,
            appLanguageState = appLanguageState,
            onUpdateAppLanguage = updateAppLanguage,
            onBack = { navController.popBackStack() }
        )
    }

    composableRequireLogin(
        route = AppScreen.Speech.route,
        onNeedLogin = navigateToLogin
    ) {
        SpeechRecognitionScreen(
            appLanguageState = appLanguageState,
            onBack = { navController.popBackStack() },
            onOpenConversation = {
                navController.navigate(AppScreen.Continuous.route) { launchSingleTop = true }
            },
            onOpenOfflineLanguages = {
                navController.navigate(AppScreen.OfflineLanguages.route) { launchSingleTop = true }
            }
        )
    }

    composableRequireLogin(
        route = AppScreen.Continuous.route,
        onNeedLogin = navigateToLogin
    ) {
        ContinuousConversationScreen(
            uiLanguages = uiLanguages,
            appLanguageState = appLanguageState,
            onUpdateAppLanguage = updateAppLanguage,
            onBack = { navController.popBackStack() }
        )
    }

    composableRequireLogin(
        route = AppScreen.History.route,
        onNeedLogin = navigateToLogin
    ) {
        HistoryScreen(
            uiLanguages = uiLanguages,
            appLanguageState = appLanguageState,
            onUpdateAppLanguage = updateAppLanguage,
            onBack = { navController.popBackStack() },
            onOpenFavorites = { navController.navigate(AppScreen.Favorites.route) { launchSingleTop = true } }
        )
    }

    composableRequireLogin(
        route = AppScreen.Stats.route,
        onNeedLogin = navigateToLogin
    ) {
        StatsScreen(
            appLanguageState = appLanguageState,
            onBack = { navController.popBackStack() }
        )
    }
}
