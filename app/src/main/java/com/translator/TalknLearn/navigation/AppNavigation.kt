/**
 * Root composable navigation graph for the FYP app.
 *
 * Sets up the [NavHost] with animated transitions, a persistent bottom
 * navigation bar (Home · Speech · Learning · Friends · Settings), and
 * delegates to feature-specific sub-graphs defined in separate files
 * (e.g. [MainFeatureGraph], [FriendsChatGraph], [LearningWordBankGraph]).
 *
 * Also handles cross-cutting concerns: notification-permission prompt,
 * app-wide UI-language state, and theme/font-size observation.
 */
package com.translator.TalknLearn

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.translator.TalknLearn.appstate.AppViewModel
import com.translator.TalknLearn.core.LocalAppLanguageState
import com.translator.TalknLearn.core.LocalFontSizeScale
import com.translator.TalknLearn.core.LocalUiLanguages
import com.translator.TalknLearn.core.LocalUpdateAppLanguage
import com.translator.TalknLearn.core.OfflineBanner
import com.translator.TalknLearn.core.createScaledTypography
import com.translator.TalknLearn.core.rememberConnectivityState
import com.translator.TalknLearn.core.validateScale
import com.translator.TalknLearn.data.azure.AzureLanguageConfig
import com.translator.TalknLearn.data.azure.LanguageDisplayNames
import com.translator.TalknLearn.data.ui.rememberUiLanguageState
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.navigation.AppBottomBar
import com.translator.TalknLearn.navigation.BottomNavItem
import com.translator.TalknLearn.navigation.appEnterTransition
import com.translator.TalknLearn.navigation.appExitTransition
import com.translator.TalknLearn.navigation.appPopEnterTransition
import com.translator.TalknLearn.navigation.appPopExitTransition
import com.translator.TalknLearn.navigation.tabRootRoutes
import com.translator.TalknLearn.screens.learning.LearningViewModel
import com.translator.TalknLearn.screens.onboarding.isOnboardingComplete
import com.translator.TalknLearn.screens.settings.SettingsViewModel
import com.translator.TalknLearn.screens.wordbank.WordBankViewModel
import com.translator.TalknLearn.ui.components.AppSnackbarHost
import com.translator.TalknLearn.ui.components.LocalAppSnackbarHostState
import com.translator.TalknLearn.ui.components.showAppSnackbar
import com.translator.TalknLearn.ui.theme.FYPTheme
import com.translator.TalknLearn.ui.theme.ThemeHelper
import kotlinx.coroutines.launch
import com.translator.TalknLearn.ui.theme.Typography as AppTypography

// AppScreen route destinations are defined in AppScreens.kt

@Composable
fun AppNavigation(onStartDestinationReady: () -> Unit = {}) {
    val navController = rememberNavController()
    val context = LocalContext.current

    // §9 Observability (items 49 & 51): obtain the singleton observability
    // helpers via Hilt entry point so we can use them from this top-level
    // Composable without converting it into a ViewModel-driven screen.
    val observabilityEntry = remember(context) {
        dagger.hilt.android.EntryPointAccessors.fromApplication(
            context.applicationContext,
            com.translator.TalknLearn.observability.ObservabilityEntryPoint::class.java
        )
    }
    val crashlyticsKeysController = remember(observabilityEntry) {
        observabilityEntry.crashlyticsKeysController()
    }

    // §5.2: surface the current top-level destination on every Crashlytics report
    // so non-fatal logs and crashes carry the screen the user was looking at.
    androidx.compose.runtime.DisposableEffect(navController) {
        val listener = androidx.navigation.NavController.OnDestinationChangedListener { _, destination, _ ->
            crashlyticsKeysController.setCurrentScreenRoute(destination.route)
        }
        navController.addOnDestinationChangedListener(listener)
        onDispose { navController.removeOnDestinationChangedListener(listener) }
    }

    // Async check, so SharedPreferences I/O never blocks the main thread.
    // null = not known yet: the OS splash stays up until it is (MainActivity),
    // then the NavHost starts straight on Home or Onboarding.
    val isOnboardingDone by produceState<Boolean?>(initialValue = null) {
        value = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            runCatching { isOnboardingComplete(context) }.getOrDefault(true)
        }
    }
    LaunchedEffect(isOnboardingDone != null) {
        if (isOnboardingDone != null) onStartDestinationReady()
    }

    val supported by produceState(initialValue = listOf("en-US")) {
        value = AzureLanguageConfig.loadSupportedLanguagesSuspend(context)
    }

    val uiLanguages = remember(supported) {
        supported.distinct().map { code ->
            code to LanguageDisplayNames.displayName(code)
        }
    }

    val (appLanguageState, updateAppLanguage) = rememberUiLanguageState(uiLanguages)

    // Application-level ViewModel for cross-cutting concerns (used for side effects)
    val appViewModel: AppViewModel = hiltViewModel()
    val pendingFriendRequestCount by appViewModel.pendingFriendRequestCount.collectAsStateWithLifecycle()
    val hasUnreadMessages by appViewModel.hasUnreadMessages.collectAsStateWithLifecycle()
    val hasUnseenSharedItems by appViewModel.hasUnseenSharedItems.collectAsStateWithLifecycle()
    val unreadMessageCount by appViewModel.unreadMessageCount.collectAsStateWithLifecycle()
    val unseenSharedItemsCount by appViewModel.unseenSharedItemsCount.collectAsStateWithLifecycle()

    // One SettingsViewModel shared across app
    val settingsViewModel: SettingsViewModel = hiltViewModel()
    val settingsUiState by settingsViewModel.uiState.collectAsStateWithLifecycle()

    // §9 Observability (item 49): keep Crashlytics user-context keys in sync
    // with the active UI language, primary translation language, and account-age
    // bucket so Crashlytics reports are filterable by these dimensions. The
    // raw account creation timestamp is *never* sent — only the bucket label.
    LaunchedEffect(
        appLanguageState.selectedUiLanguage,
        settingsUiState.settings.primaryLanguageCode,
        settingsUiState.uid,
    ) {
        val creationTimestamp = runCatching {
            com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.metadata?.creationTimestamp
        }.getOrNull()
        crashlyticsKeysController.setUserContext(
            appUiLanguage = appLanguageState.selectedUiLanguage,
            primaryLanguage = settingsUiState.settings.primaryLanguageCode,
            accountCreationTimestampMillis = creationTimestamp,
            nowMillis = System.currentTimeMillis(),
        )
    }

    // Request POST_NOTIFICATIONS permission on Android 13+ after the user logs in.
    // Session flag prevents the prompt from refiring every time the uid observable re-emits.
    val notifPermLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { /* result handled by the system; no action needed */ }
    var notifPermAsked by rememberSaveable { mutableStateOf(false) }
    val settingsUidForPerm = settingsUiState.uid
    LaunchedEffect(settingsUidForPerm) {
        if (!notifPermAsked && settingsUidForPerm != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            notifPermAsked = true
            notifPermLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    // One LearningViewModel shared for Learning + Sheet
    val learningViewModel: LearningViewModel = hiltViewModel()
    val learningUiState by learningViewModel.uiState.collectAsStateWithLifecycle()

    // One WordBankViewModel shared across app (so generation continues when leaving page)
    val wordBankViewModel: WordBankViewModel = hiltViewModel()
    val wordBankUiState by wordBankViewModel.uiState.collectAsStateWithLifecycle()
    val customWordsViewModel: com.translator.TalknLearn.screens.wordbank.CustomWordsViewModel = hiltViewModel()

    val fontSizeScale = validateScale(settingsUiState.settings.fontSizeScale)
    val scaledTypography = createScaledTypography(AppTypography, fontSizeScale)

    // Use ThemeHelper to determine dark theme based on settings and time
    val systemDarkTheme = isSystemInDarkTheme()
    val darkTheme = ThemeHelper.shouldUseDarkTheme(settingsUiState.settings, systemDarkTheme)
    val colorPaletteId = settingsUiState.settings.colorPaletteId

    // Observe network connectivity for offline indicator
    val isConnected by rememberConnectivityState()

    // The one snackbar host for the app: generation banners here, and every
    // screen through LocalAppSnackbarHostState (ui/components/AppSnackbar.kt).
    val snackbarHostState = remember { SnackbarHostState() }

    // Observe generation completion events and show banners
    val sheetDone = learningUiState.sheetGenerationCompleted
    LaunchedEffect(sheetDone) {
        if (sheetDone != null) {
            val result = snackbarHostState.showAppSnackbar(
                message = appLanguageState.uiTexts[com.translator.TalknLearn.model.ui.UiTextKey.GenerationBannerSheet]
                    ?: "Learning sheet ready! Tap to open.",
                actionLabel = appLanguageState.uiTexts[com.translator.TalknLearn.model.ui.UiTextKey.ActionOpen] ?: "Open",
            )
            learningViewModel.consumeSheetGenerationCompleted()
            if (result == SnackbarResult.ActionPerformed) {
                navController.navigate(
                    AppScreen.LearningSheet.routeFor(
                        learningUiState.primaryLanguageCode, sheetDone
                    )
                ) { launchSingleTop = true }
            }
        }
    }

    val quizDone = learningUiState.quizGenerationCompleted
    LaunchedEffect(quizDone) {
        if (quizDone != null) {
            val result = snackbarHostState.showAppSnackbar(
                message = appLanguageState.uiTexts[com.translator.TalknLearn.model.ui.UiTextKey.GenerationBannerQuiz]
                    ?: "Quiz ready! Tap to start.",
                actionLabel = appLanguageState.uiTexts[com.translator.TalknLearn.model.ui.UiTextKey.ActionOpen] ?: "Open",
            )
            learningViewModel.consumeQuizGenerationCompleted()
            if (result == SnackbarResult.ActionPerformed) {
                navController.navigate(
                    AppScreen.Quiz.routeFor(
                        learningUiState.primaryLanguageCode, quizDone
                    )
                ) { launchSingleTop = true }
            }
        }
    }

    val wordBankDone = wordBankUiState.wordBankGenerationCompleted
    LaunchedEffect(wordBankDone) {
        if (wordBankDone != null) {
            val result = snackbarHostState.showAppSnackbar(
                message = appLanguageState.uiTexts[com.translator.TalknLearn.model.ui.UiTextKey.GenerationBannerWordBank]
                    ?: "Word bank ready! Tap to view.",
                actionLabel = appLanguageState.uiTexts[com.translator.TalknLearn.model.ui.UiTextKey.ActionOpen] ?: "Open",
            )
            wordBankViewModel.consumeWordBankGenerationCompleted()
            if (result == SnackbarResult.ActionPerformed) {
                navController.navigate(AppScreen.WordBank.route) { launchSingleTop = true }
            }
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        CompositionLocalProvider(
            LocalFontSizeScale provides fontSizeScale,
            LocalAppLanguageState provides appLanguageState,
            LocalUiLanguages provides uiLanguages,
            LocalUpdateAppLanguage provides updateAppLanguage,
            LocalAppSnackbarHostState provides snackbarHostState
        ) {
            FYPTheme(darkTheme = darkTheme, colorPaletteId = colorPaletteId, typography = scaledTypography) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                val showBottomNav = currentRoute in tabRootRoutes

                val navigateToLogin: () -> Unit = {
                    navController.navigate(AppScreen.Login.route) { launchSingleTop = true }
                }
                val scope = rememberCoroutineScope()
                val tabLabel: (BottomNavItem) -> String = { item ->
                    appLanguageState.uiTexts[item.labelKey] ?: item.defaultLabel
                }
                val lockedTabMessage: (BottomNavItem) -> String = { item ->
                    (appLanguageState.uiTexts[UiTextKey.NavSignInToUse] ?: "Sign in to use {feature}.")
                        .replace("{feature}", tabLabel(item))
                }

                Scaffold(
                    containerColor = MaterialTheme.colorScheme.background,
                    contentWindowInsets = WindowInsets(0),
                    snackbarHost = {
                        // Content screens draw under the system bars (edge to edge),
                        // so lift the snackbar above them and the keyboard. Tab
                        // screens already have it above the bottom bar.
                        AppSnackbarHost(
                            hostState = snackbarHostState,
                            modifier = if (showBottomNav) {
                                Modifier
                            } else {
                                Modifier.windowInsetsPadding(WindowInsets.navigationBars.union(WindowInsets.ime))
                            },
                        )
                    },
                    bottomBar = {
                        if (showBottomNav) {
                            AppBottomBar(
                                currentRoute = currentRoute,
                                isLoggedIn = settingsUiState.uid != null,
                                friendsBadgeCount = pendingFriendRequestCount +
                                    unreadMessageCount +
                                    unseenSharedItemsCount,
                                label = tabLabel,
                                lockedDescription = lockedTabMessage,
                                onTabClick = { item, isLocked ->
                                    if (!isLocked) {
                                        navigateToTab(navController, item.route)
                                    } else {
                                        // Explain the lock and offer sign-in.
                                        scope.launch {
                                            snackbarHostState.currentSnackbarData?.dismiss()
                                            val result = snackbarHostState.showAppSnackbar(
                                                message = lockedTabMessage(item),
                                                actionLabel = appLanguageState.uiTexts[UiTextKey.NavSignInAction]
                                                    ?: "Sign in",
                                            )
                                            if (result == SnackbarResult.ActionPerformed) navigateToLogin()
                                        }
                                    }
                                },
                            )
                        }
                    }
                ) { scaffoldPadding ->
                    Column(modifier = Modifier.padding(scaffoldPadding).fillMaxSize()) {
                        OfflineBanner(isConnected = isConnected)

                        val onboardingDone = isOnboardingDone ?: return@Column
                        NavHost(
                            navController = navController,
                            startDestination = if (onboardingDone) AppScreen.Home.route else AppScreen.Onboarding.route,
                            enterTransition = { appEnterTransition() },
                            exitTransition = { appExitTransition() },
                            popEnterTransition = { appPopEnterTransition() },
                            popExitTransition = { appPopExitTransition() },
                            modifier = Modifier.weight(1f)
                        ) {
                            startupAuthGraph(
                                navController = navController,
                                appLanguageState = appLanguageState,
                                updateAppLanguage = updateAppLanguage,
                                uiLanguages = uiLanguages,
                            )
                            mainFeatureGraph(
                                navController = navController,
                                navigateToLogin = navigateToLogin,
                                appLanguageState = appLanguageState,
                                updateAppLanguage = updateAppLanguage,
                                uiLanguages = uiLanguages,
                                pendingFriendRequestCount = pendingFriendRequestCount,
                                unreadMessageCount = unreadMessageCount,
                                unseenSharedItemsCount = unseenSharedItemsCount,
                            )
                            learningWordBankGraph(
                                navController = navController,
                                navigateToLogin = navigateToLogin,
                                appLanguageState = appLanguageState,
                                updateAppLanguage = updateAppLanguage,
                                uiLanguages = uiLanguages,
                                learningViewModel = learningViewModel,
                                wordBankViewModel = wordBankViewModel,
                                customWordsViewModel = customWordsViewModel,
                            )
                            friendsChatGraph(
                                navController = navController,
                                navigateToLogin = navigateToLogin,
                                appLanguageState = appLanguageState,
                                hasUnseenSharedItems = hasUnseenSharedItems,
                                unseenSharedItemsCount = unseenSharedItemsCount,
                                hasUnreadMessages = hasUnreadMessages,
                                unseenFriendRequestCount = pendingFriendRequestCount,
                            )
                            settingsProfileGraph(
                                navController = navController,
                                navigateToLogin = navigateToLogin,
                                appLanguageState = appLanguageState,
                                updateAppLanguage = updateAppLanguage,
                                uiLanguages = uiLanguages,
                                settingsViewModel = settingsViewModel,
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Opens a tab. Home clears the back stack; the other tabs keep and restore
 * their own state, so switching back returns to where the user was.
 */
private fun navigateToTab(navController: NavHostController, route: String) {
    if (route == AppScreen.Home.route) {
        navController.navigate(AppScreen.Home.route) {
            popUpTo(0) { inclusive = true }
            launchSingleTop = true
        }
    } else {
        navController.navigate(route) {
            popUpTo(AppScreen.Home.route) {
                saveState = true
                inclusive = false
            }
            launchSingleTop = true
            restoreState = true
        }
    }
}
