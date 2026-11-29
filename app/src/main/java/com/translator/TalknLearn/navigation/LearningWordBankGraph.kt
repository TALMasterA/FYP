package com.translator.TalknLearn

import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import com.translator.TalknLearn.core.composableRequireLogin
import com.translator.TalknLearn.core.composableRequireLoginWithArgs
import com.translator.TalknLearn.model.ui.AppLanguageState
import com.translator.TalknLearn.screens.learning.LearningScreen
import com.translator.TalknLearn.screens.learning.LearningSheetScreen
import com.translator.TalknLearn.screens.learning.LearningViewModel
import com.translator.TalknLearn.screens.learning.QuizScreen
import com.translator.TalknLearn.screens.review.ReviewScreen
import com.translator.TalknLearn.screens.wordbank.CustomWordsViewModel
import com.translator.TalknLearn.screens.wordbank.WordBankScreen
import com.translator.TalknLearn.screens.wordbank.WordBankViewModel

/**
 * Navigation sub-graph: Learning sheets, quizzes, and word bank.
 */
internal fun NavGraphBuilder.learningWordBankGraph(
    navController: NavController,
    navigateToLogin: () -> Unit,
    appLanguageState: AppLanguageState,
    learningViewModel: LearningViewModel,
    wordBankViewModel: WordBankViewModel,
    customWordsViewModel: CustomWordsViewModel,
) {
    composableRequireLogin(
        route = AppScreen.Learning.route,
        onNeedLogin = navigateToLogin
    ) {
        LearningScreen(
            appLanguageState = appLanguageState,
            onBack = { navController.navigateUpOrHome() },
            viewModel = learningViewModel,
            onOpenSheet = { primary, target ->
                navController.navigate(AppScreen.LearningSheet.routeFor(primary, target)) {
                    launchSingleTop = true
                }
            },
            onOpenWordBank = {
                navController.navigate(AppScreen.WordBank.route) { launchSingleTop = true }
            },
            onReview = { primary, target ->
                navController.navigate(AppScreen.Review.routeFor(primary, target)) { launchSingleTop = true }
            },
        )
    }

    composableRequireLoginWithArgs(
        route = AppScreen.LearningSheet.route,
        argNames = listOf("primaryCode", "targetCode"),
        onNeedLogin = navigateToLogin
    ) { backStackEntry ->
        val primaryCode = backStackEntry.arguments?.getString("primaryCode").orEmpty()
        val targetCode  = backStackEntry.arguments?.getString("targetCode").orEmpty()

        if (primaryCode.isBlank() || targetCode.isBlank()) {
            // Navigate in an effect, never directly during composition.
            LaunchedEffect(Unit) { navController.popBackStack() }
            return@composableRequireLoginWithArgs
        }

        LearningSheetScreen(
            appLanguageState = appLanguageState,
            primaryCode = primaryCode,
            targetCode = targetCode,
            onBack = { navController.popBackStack() },
            learningViewModel = learningViewModel,
            onOpenQuiz = {
                navController.navigate(AppScreen.Quiz.routeFor(primaryCode, targetCode)) {
                    launchSingleTop = true
                }
            }
        )
    }

    composableRequireLoginWithArgs(
        route = AppScreen.Quiz.route,
        argNames = listOf("primaryCode", "targetCode"),
        onNeedLogin = navigateToLogin
    ) { backStackEntry ->
        val primaryCode = backStackEntry.arguments?.getString("primaryCode").orEmpty()
        val targetCode  = backStackEntry.arguments?.getString("targetCode").orEmpty()

        if (primaryCode.isBlank() || targetCode.isBlank()) {
            // Navigate in an effect, never directly during composition.
            LaunchedEffect(Unit) { navController.popBackStack() }
            return@composableRequireLoginWithArgs
        }

        QuizScreen(
            appLanguageState = appLanguageState,
            primaryCode = primaryCode,
            targetCode = targetCode,
            onBack = { navController.popBackStack() },
            learningViewModel = learningViewModel
        )
    }

    reviewDestination(navController, navigateToLogin, appLanguageState)

    composableRequireLogin(
        route = AppScreen.WordBank.route,
        onNeedLogin = navigateToLogin
    ) {
        WordBankScreen(
            viewModel = wordBankViewModel,
            customWordsViewModel = customWordsViewModel,
            appLanguageState = appLanguageState,
            onBack = { navController.popBackStack() }
        )
    }
}

/** Flashcard review for one language pair; the codes come from the route. */
private fun NavGraphBuilder.reviewDestination(
    navController: NavController,
    navigateToLogin: () -> Unit,
    appLanguageState: AppLanguageState,
) {
    composableRequireLoginWithArgs(
        route = AppScreen.Review.route,
        argNames = listOf("primaryCode", "targetCode"),
        onNeedLogin = navigateToLogin
    ) { backStackEntry ->
        val args = backStackEntry.arguments
        if (args?.getString("primaryCode").isNullOrBlank() || args?.getString("targetCode").isNullOrBlank()) {
            LaunchedEffect(Unit) { navController.popBackStack() }
            return@composableRequireLoginWithArgs
        }
        // The ViewModel reads both codes from the route through SavedStateHandle.
        ReviewScreen(
            appLanguageState = appLanguageState,
            onBack = { navController.popBackStack() },
            onOpenWordBank = {
                navController.navigate(AppScreen.WordBank.route) { launchSingleTop = true }
            },
        )
    }
}

/** Goes back, or to Home when there is nothing to go back to (e.g. the Learn tab root). */
private fun NavController.navigateUpOrHome() {
    if (!navigateUp()) {
        navigate(AppScreen.Home.route) {
            popUpTo(AppScreen.Home.route) { inclusive = false }
            launchSingleTop = true
        }
    }
}
