package com.translator.TalknLearn.navigation

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.AppScreen

private val LockBadgeIconSize = 10.dp

/**
 * The app's bottom navigation bar.
 *
 * Tabs that need an account stay tappable for guests and show a small lock.
 * Tapping one calls [onTabClick] with `isLocked = true`, so the caller can
 * explain why and offer sign-in, instead of a greyed-out tab that does nothing.
 * Tapping the selected tab does nothing.
 */
@Composable
internal fun AppBottomBar(
    currentRoute: String?,
    isLoggedIn: Boolean,
    friendsBadgeCount: Int,
    label: (BottomNavItem) -> String,
    lockedDescription: (BottomNavItem) -> String,
    onTabClick: (item: BottomNavItem, isLocked: Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    NavigationBar(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        tonalElevation = 0.dp,
        windowInsets = WindowInsets.navigationBars,
    ) {
        bottomNavItems.forEach { item ->
            val isSelected = currentRoute == item.route
            val isLocked = isTabLocked(item.route, isLoggedIn)
            // Friends shows all three social counts: friend requests,
            // unread messages and unseen shared items.
            val badgeCount = if (item.route == AppScreen.Friends.route) friendsBadgeCount else 0
            NavigationBarItem(
                icon = {
                    BadgedBox(
                        badge = {
                            when {
                                isLocked -> Badge(
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                ) {
                                    Icon(Icons.Default.Lock, null, Modifier.size(LockBadgeIconSize))
                                }
                                badgeCount > 0 -> Badge { Text(badgeText(badgeCount)) }
                            }
                        },
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = if (isLocked) lockedDescription(item) else label(item),
                        )
                    }
                },
                label = { Text(label(item), style = MaterialTheme.typography.labelSmall) },
                selected = isSelected,
                onClick = { if (!isSelected) onTabClick(item, isLocked) },
            )
        }
    }
}
