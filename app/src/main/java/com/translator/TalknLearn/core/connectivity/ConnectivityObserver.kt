package com.translator.TalknLearn.core

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.translator.TalknLearn.core.connectivity.ConnectivityEntryPoint
import com.translator.TalknLearn.model.ui.UiTextKey
import dagger.hilt.android.EntryPointAccessors

/**
 * Observe current network connectivity state.
 * Returns a State<Boolean> that is true when online, false when offline.
 * It reads the same `ConnectivityMonitor` as the data layer, so the offline
 * banner and offline translation always agree (plan §2.5).
 */
@Composable
fun rememberConnectivityState(): State<Boolean> {
    val context = LocalContext.current.applicationContext
    val monitor = remember(context) {
        EntryPointAccessors.fromApplication(context, ConnectivityEntryPoint::class.java).connectivityMonitor()
    }
    return monitor.isOnline.collectAsStateWithLifecycle()
}

/**
 * A compact offline banner that appears when the device has no internet connection.
 * Includes status bar padding to avoid being obscured by the system status bar.
 */
@Composable
fun OfflineBanner(isConnected: Boolean) {
    val appLanguageState = LocalAppLanguageState.current
    val t = rememberTranslator(appLanguageState)
    val statusBarPadding = WindowInsets.statusBars.asPaddingValues()

    AnimatedVisibility(
        visible = !isConnected,
        enter = expandVertically(),
        exit = shrinkVertically()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.errorContainer)
                .padding(top = statusBarPadding.calculateTopPadding())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.CloudOff,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = MaterialTheme.colorScheme.onErrorContainer
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = t(UiTextKey.OfflineSyncPending),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onErrorContainer
            )
        }
    }
}
