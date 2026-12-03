package com.translator.TalknLearn

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.screens.login.LoginScreen
import com.translator.TalknLearn.screens.login.ResetPasswordScreen
import com.translator.TalknLearn.screens.onboarding.OnboardingScreen

/**
 * Navigation sub-graph: onboarding, login, and password reset.
 * There is no in-app splash: the OS splash stays up until the start
 * destination is known (see MainActivity and AppNavigation).
 */
internal fun NavGraphBuilder.startupAuthGraph(
    navController: NavController,
    appLanguageState: AppLanguageState,
    updateAppLanguage: (String, Map<UiTextKey, String>) -> Unit,
    uiLanguages: List<Pair<String, String>>,
) {
    composable(AppScreen.Onboarding.route) {
        OnboardingScreen(
            appLanguageState = appLanguageState,
            uiLanguages = uiLanguages,
            onUpdateAppLanguage = updateAppLanguage,
            onComplete = {
                navController.navigate(AppScreen.Home.route) {
                    popUpTo(AppScreen.Onboarding.route) { inclusive = true }
                    launchSingleTop = true
                }
            }
        )
    }

    composable(AppScreen.Login.route) {
        LoginScreen(
            uiLanguages = uiLanguages,
            appLanguageState = appLanguageState,
            onUpdateAppLanguage = updateAppLanguage,
            onBack = { navController.popBackStack() },
            onLoginSuccess = { navController.popBackStack() },
            onOpenResetPassword = { navController.navigate(AppScreen.ResetPassword.route) }
        )
    }

    composable(AppScreen.ResetPassword.route) {
        ResetPasswordScreen(
            uiLanguages = uiLanguages,
            appLanguageState = appLanguageState,
            onUpdateAppLanguage = updateAppLanguage,
            onBack = { navController.popBackStack() }
        )
    }
}
