package com.translator.TalknLearn.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.translator.TalknLearn.AppScreen
import com.translator.TalknLearn.model.ui.UiTextKey
import com.translator.TalknLearn.model.user.AuthState

/** One tab in the bottom bar. */
internal data class BottomNavItem(
    val route: String,
    val icon: ImageVector,
    val labelKey: UiTextKey,
    val defaultLabel: String,
)

/** The five tabs, in bar order. */
internal val bottomNavItems: List<BottomNavItem> = listOf(
    BottomNavItem(AppScreen.Home.route, Icons.Default.Home, UiTextKey.NavHome, "Home"),
    BottomNavItem(AppScreen.Speech.route, Icons.Default.Mic, UiTextKey.NavTranslate, "Translate"),
    BottomNavItem(AppScreen.Learning.route, Icons.AutoMirrored.Filled.MenuBook, UiTextKey.NavLearn, "Learn"),
    BottomNavItem(AppScreen.Friends.route, Icons.Default.People, UiTextKey.NavFriends, "Friends"),
    BottomNavItem(AppScreen.Settings.route, Icons.Default.Settings, UiTextKey.NavSettings, "Settings"),
)

/** Routes of the tab roots: the bottom bar shows only on these. */
internal val tabRootRoutes: Set<String> = bottomNavItems.map { it.route }.toSet()

/** Tabs a guest can open. The others need an account. */
private val guestTabRoutes = setOf(AppScreen.Home.route, AppScreen.Settings.route)

/** True when [route] needs an account and the user is a guest. */
internal fun isTabLocked(route: String, authState: AuthState): Boolean =
    authState == AuthState.LoggedOut && route !in guestTabRoutes

internal fun isTabAwaitingAuth(route: String, authState: AuthState): Boolean =
    authState == AuthState.Loading && route !in guestTabRoutes

/** Text shown on the badge: the count, or "99+" above 99. */
internal fun badgeText(count: Int): String = if (count > MAX_BADGE_COUNT) "99+" else "$count"

private const val MAX_BADGE_COUNT = 99
