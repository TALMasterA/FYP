package com.translator.TalknLearn

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.translator.TalknLearn.core.composableRequireLogin
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.screens.favorites.FavoritesScreen
import com.translator.TalknLearn.screens.feedback.FeedbackScreen
import com.translator.TalknLearn.screens.login.AuthViewModel
import com.translator.TalknLearn.screens.settings.NotificationSettingsScreen
import com.translator.TalknLearn.screens.settings.OfflineLanguagesScreen
import com.translator.TalknLearn.screens.settings.ProfileScreen
import com.translator.TalknLearn.screens.settings.SettingsActions
import com.translator.TalknLearn.screens.settings.SettingsScreen
import com.translator.TalknLearn.screens.settings.SettingsViewModel
import com.translator.TalknLearn.screens.settings.ShopScreen

/**
 * Navigation sub-graph: Settings hub, profile, shop, voice, notifications,
 * offline languages, favorites, and feedback.
 */
internal fun NavGraphBuilder.settingsProfileGraph(
    navController: NavController,
    navigateToLogin: () -> Unit,
    appLanguageState: AppLanguageState,
    updateAppLanguage: (String, Map<UiTextKey, String>) -> Unit,
    uiLanguages: List<Pair<String, String>>,
    settingsViewModel: SettingsViewModel,
) {
    composable(AppScreen.Settings.route) {
        // Logout lives in Settings (Account section) since Phase 6.
        val authViewModel: AuthViewModel = hiltViewModel()
        val open: (String) -> Unit = { route -> navController.navigate(route) { launchSingleTop = true } }
        SettingsScreen(
            uiLanguages = uiLanguages,
            appLanguageState = appLanguageState,
            onUpdateAppLanguage = updateAppLanguage,
            onBack = { navController.popBackStack() },
            actions = SettingsActions(
                onOpenLogin = navigateToLogin,
                onOpenProfile = { open(AppScreen.Profile.route) },
                onOpenMyProfile = { open(AppScreen.MyProfile.route) },
                onOpenShop = { open(AppScreen.Shop.route) },
                onOpenResetPassword = { open(AppScreen.ResetPassword.route) },
                onOpenNotifications = { open(AppScreen.NotificationSettings.route) },
                onOpenOfflineLanguages = { open(AppScreen.OfflineLanguages.route) },
                onOpenFeedback = { open(AppScreen.Feedback.route) },
                onLogout = authViewModel::logout,
            ),
            viewModel = settingsViewModel
        )
    }

    composableRequireLogin(
        route = AppScreen.Shop.route,
        onNeedLogin = navigateToLogin
    ) {
        ShopScreen(
            appLanguageState = appLanguageState,
            onBack = { navController.popBackStack() }
        )
    }

    composableRequireLogin(
        route = AppScreen.Profile.route,
        onNeedLogin = navigateToLogin
    ) {
        ProfileScreen(
            appLanguageState = appLanguageState,
            onBack = { navController.popBackStack() },
            onAccountDeleted = {
                navController.navigate(AppScreen.Home.route) {
                    popUpTo(0) { inclusive = true }
                    launchSingleTop = true
                }
            }
        )
    }

    composableRequireLogin(
        route = AppScreen.Favorites.route,
        onNeedLogin = navigateToLogin
    ) {
        FavoritesScreen(
            appLanguageState = appLanguageState,
            onBack = { navController.popBackStack() }
        )
    }

    composable(AppScreen.Feedback.route) {
        FeedbackScreen(
            appLanguageState = appLanguageState,
            onBack = { navController.popBackStack() }
        )
    }

    composableRequireLogin(
        route = AppScreen.NotificationSettings.route,
        onNeedLogin = navigateToLogin
    ) {
        NotificationSettingsScreen(
            appLanguageState = appLanguageState,
            onBack = { navController.popBackStack() },
            viewModel = settingsViewModel
        )
    }

    offlineLanguagesRoute(navController, navigateToLogin, appLanguageState)
}

/** Settings → Offline languages. Offline translation needs a signed-in user too (plan §7, decision 4). */
private fun NavGraphBuilder.offlineLanguagesRoute(
    navController: NavController,
    navigateToLogin: () -> Unit,
    appLanguageState: AppLanguageState,
) {
    composableRequireLogin(
        route = AppScreen.OfflineLanguages.route,
        onNeedLogin = navigateToLogin
    ) {
        OfflineLanguagesScreen(
            appLanguageState = appLanguageState,
            onBack = { navController.popBackStack() }
        )
    }
}
