package com.translator.TalknLearn.core.connectivity

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

/** Lets a composable reach the app's one [ConnectivityMonitor] (`rememberConnectivityState`). */
@EntryPoint
@InstallIn(SingletonComponent::class)
interface ConnectivityEntryPoint {
    fun connectivityMonitor(): ConnectivityMonitor
}

/** What the data layer and the UI know about the network. Faked in tests. */
interface NetworkStatus {
    /** True when the phone has a network that reaches the internet (validated, so a Wi-Fi login page counts as offline). */
    val isOnline: StateFlow<Boolean>

    /** True when that network is Wi-Fi or Ethernet, which ML Kit's "Wi-Fi only" downloads wait for. */
    val isOnWifi: StateFlow<Boolean>
}

/**
 * The app's one view of the network (plan §2.5). It follows the default
 * network with a [ConnectivityManager.NetworkCallback] for the whole app's life.
 *
 * "Online" needs [NetworkCapabilities.NET_CAPABILITY_VALIDATED], not only
 * `INTERNET`: a captive portal (a Wi-Fi with a login page) has `INTERNET` but
 * no `VALIDATED`, and calls to Azure would hang there until they time out.
 * [HybridTranslationRepository][com.translator.TalknLearn.data.repositories.HybridTranslationRepository]
 * also falls back on network errors, for the networks this check gets wrong.
 */
@Singleton
class ConnectivityMonitor @Inject constructor(
    @ApplicationContext context: Context,
) : NetworkStatus {

    private val connectivityManager =
        context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

    private val online = MutableStateFlow(false)
    private val wifi = MutableStateFlow(false)

    override val isOnline: StateFlow<Boolean> = online.asStateFlow()
    override val isOnWifi: StateFlow<Boolean> = wifi.asStateFlow()

    init {
        val active = connectivityManager.activeNetwork
        update(active?.let { connectivityManager.getNetworkCapabilities(it) })
        connectivityManager.registerDefaultNetworkCallback(
            object : ConnectivityManager.NetworkCallback() {
                override fun onCapabilitiesChanged(network: Network, capabilities: NetworkCapabilities) {
                    update(capabilities)
                }

                override fun onLost(network: Network) {
                    update(null)
                }
            }
        )
    }

    private fun update(capabilities: NetworkCapabilities?) {
        online.value = capabilities.isValidatedInternet()
        wifi.value = capabilities.isWifiOrEthernet()
    }
}

/** True when [this] reaches the internet and Android has checked that it does. */
private fun NetworkCapabilities?.isValidatedInternet(): Boolean {
    if (this == null) return false
    return hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
        hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
}

/** True when [this] is Wi-Fi or Ethernet. */
private fun NetworkCapabilities?.isWifiOrEthernet(): Boolean {
    if (this == null) return false
    return hasTransport(NetworkCapabilities.TRANSPORT_WIFI) || hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)
}
