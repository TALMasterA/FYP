package com.translator.TalknLearn.data.offline

import com.translator.TalknLearn.core.AppLogger
import com.translator.TalknLearn.core.connectivity.NetworkStatus
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

/** Where one offline language pack stands on this phone. */
enum class PackStatus { NotDownloaded, Downloading, Downloaded, Failed }

/** The active or queued Wi-Fi rule for a pack currently in [PackStatus.Downloading]. */
data class PendingPackDownload(
    val requiresWifi: Boolean,
    val inFlight: Boolean,
)

/**
 * The offline language packs (plan §2.4): their state for the Offline
 * languages screen, and download and delete.
 *
 * Pack state is per phone, not per account, so it is never saved in Firestore
 * or DataStore: it is read from ML Kit ([refresh]). Downloads run in this
 * object's own scope, so they go on when the user leaves the screen.
 * ML Kit has no way to cancel or reconfigure a running download, so requests
 * that need Wi-Fi while the phone is off Wi-Fi wait in an app-managed queue
 * until Wi-Fi connects or the user turns the Wi-Fi restriction off.
 *
 * English is needed for every offline pair (ML Kit translates through it),
 * so downloading Chinese or Japanese downloads English too.
 */
@Singleton
class LanguagePackRepository internal constructor(
    private val modelManager: TranslateModelManager,
    private val onDeviceTranslator: OnDeviceTranslator,
    private val scope: CoroutineScope,
    private val network: NetworkStatus = AlwaysOnWifiNetwork,
) {
    @Inject constructor(
        modelManager: TranslateModelManager,
        onDeviceTranslator: OnDeviceTranslator,
        network: NetworkStatus,
    ) : this(
        modelManager = modelManager,
        onDeviceTranslator = onDeviceTranslator,
        scope = CoroutineScope(SupervisorJob() + Dispatchers.Default),
        network = network,
    )

    private val _packs = MutableStateFlow(OfflineLanguage.entries.associateWith { PackStatus.NotDownloaded })

    /** Every offline language and its state. */
    val packs: StateFlow<Map<OfflineLanguage, PackStatus>> = _packs.asStateFlow()

    private val _pending = MutableStateFlow<Map<OfflineLanguage, PendingPackDownload>>(emptyMap())

    /** Actual Wi-Fi condition and in-flight state for each pending pack. */
    val pendingDownloads: StateFlow<Map<OfflineLanguage, PendingPackDownload>> = _pending.asStateFlow()

    private val queueLock = Any()
    private val wifiQueue = ArrayDeque<OfflineLanguage>()
    private var wifiWaitJob: Job? = null
    private var pivotJob: Job? = null

    /** Reads the downloaded packs from ML Kit. Downloads in progress keep their state. */
    @Suppress("TooGenericExceptionCaught") // ML Kit fails with several exception types
    suspend fun refresh() {
        val downloaded = try {
            modelManager.downloadedLanguages()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            AppLogger.w(TAG, "Could not list offline packs", e)
            return
        }
        _packs.update { current ->
            current.mapValues { (language, status) ->
                when {
                    language in downloaded -> PackStatus.Downloaded
                    status == PackStatus.Downloading || status == PackStatus.Failed -> status
                    else -> PackStatus.NotDownloaded
                }
            }
        }
    }

    /** True when every pack that [from] → [to] needs is on the phone. Reads ML Kit, so it is current. */
    suspend fun hasPacksFor(from: OfflineLanguage, to: OfflineLanguage): Boolean {
        refresh()
        val current = _packs.value
        return OfflineLanguage.packsFor(from, to).all { current[it] == PackStatus.Downloaded }
    }

    /** Starts downloading [language] (and English, if it is missing), or queues it for Wi-Fi. Returns at once. */
    fun download(language: OfflineLanguage, wifiOnly: Boolean) {
        val needed = buildList {
            if (!language.isPivot && _packs.value[OfflineLanguage.ENGLISH] != PackStatus.Downloaded) {
                add(OfflineLanguage.ENGLISH)
            }
            add(language)
        }.filter { _packs.value[it] != PackStatus.Downloading && _packs.value[it] != PackStatus.Downloaded }
        if (needed.isEmpty()) return

        if (wifiOnly && !network.isOnWifi.value) {
            enqueueForWifi(needed)
        } else {
            markPending(needed, PendingPackDownload(requiresWifi = wifiOnly, inFlight = true))
            setStatus(needed, PackStatus.Downloading)
            launchBatch(needed, requiresWifi = wifiOnly)
        }
    }

    /** Reevaluates queued Wi-Fi waits when the user changes the Wi-Fi-only preference. */
    fun setWifiOnly(wifiOnly: Boolean) {
        if (!wifiOnly) {
            releaseWifiQueue(requiresWifi = false)
        }
    }

    /** Deletes [language]. English is never deleted: every offline pair needs it. */
    @Suppress("TooGenericExceptionCaught") // ML Kit fails with several exception types
    suspend fun delete(language: OfflineLanguage): Boolean {
        if (language.isPivot) return false
        return try {
            modelManager.delete(language)
            onDeviceTranslator.closeAll()
            setStatus(listOf(language), PackStatus.NotDownloaded)
            true
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            AppLogger.w(TAG, "Offline pack delete failed: ${language.mlKitCode}", e)
            false
        }
    }

    private fun enqueueForWifi(needed: List<OfflineLanguage>) {
        synchronized(queueLock) {
            for (pack in needed) {
                if (pack !in wifiQueue) {
                    if (pack.isPivot) wifiQueue.addFirst(pack) else wifiQueue.addLast(pack)
                }
            }
        }
        markPending(needed, PendingPackDownload(requiresWifi = true, inFlight = false))
        setStatus(needed, PackStatus.Downloading)
        synchronized(queueLock) {
            if (wifiQueue.isNotEmpty() && wifiWaitJob?.isActive != true) {
                wifiWaitJob = scope.launch {
                    network.isOnWifi.first { it }
                    releaseWifiQueue(requiresWifi = true)
                }
            }
        }
    }

    private fun releaseWifiQueue(requiresWifi: Boolean) {
        val drained = synchronized(queueLock) {
            wifiWaitJob?.cancel()
            wifiWaitJob = null
            if (wifiQueue.isEmpty()) return
            val ordered = wifiQueue.sortedBy { !it.isPivot }
            wifiQueue.clear()
            ordered
        }
        markPending(drained, PendingPackDownload(requiresWifi = requiresWifi, inFlight = true))
        launchBatch(drained, requiresWifi = requiresWifi)
    }

    private fun launchBatch(packs: List<OfflineLanguage>, requiresWifi: Boolean) {
        val includesPivot = OfflineLanguage.ENGLISH in packs
        val job = scope.launch {
            for (index in packs.indices) {
                if (!downloadInBatch(packs[index], includesPivot, requiresWifi)) {
                    // The language cannot be used without English, so stop here.
                    val remaining = packs.subList(index + 1, packs.size)
                        .filter { _packs.value[it] == PackStatus.Downloading }
                    failPacks(remaining)
                    break
                }
            }
        }
        if (includesPivot && job.isActive) {
            synchronized(queueLock) { pivotJob = job }
            job.invokeOnCompletion {
                synchronized(queueLock) {
                    if (pivotJob === job) pivotJob = null
                }
            }
        }
    }

    /**
     * Downloads one pack of a batch. A language waits for an English download
     * that another batch is running. Returns false only when English itself
     * failed, so the rest of the batch cannot be used.
     */
    private suspend fun downloadInBatch(pack: OfflineLanguage, batchHasPivot: Boolean, requiresWifi: Boolean): Boolean {
        if (!pack.isPivot && !batchHasPivot && !ensurePivotReady()) {
            failPacks(listOf(pack))
            return true
        }
        val ok = downloadOne(pack, requiresWifi)
        finishPack(pack, if (ok) PackStatus.Downloaded else PackStatus.Failed)
        return ok || !pack.isPivot
    }

    private suspend fun ensurePivotReady(): Boolean {
        val activePivot = synchronized(queueLock) { pivotJob }
        activePivot?.join()
        return _packs.value[OfflineLanguage.ENGLISH] == PackStatus.Downloaded
    }

    @Suppress("TooGenericExceptionCaught") // ML Kit fails with several exception types
    private suspend fun downloadOne(pack: OfflineLanguage, requiresWifi: Boolean): Boolean = try {
        modelManager.download(pack, requiresWifi)
        true
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        AppLogger.w(TAG, "Offline pack download failed: ${pack.mlKitCode}", e)
        false
    }

    private fun markPending(languages: List<OfflineLanguage>, pending: PendingPackDownload) {
        if (languages.isEmpty()) return
        _pending.update { current -> current + languages.associateWith { pending } }
    }

    private fun finishPack(pack: OfflineLanguage, status: PackStatus) {
        _pending.update { it - pack }
        setStatus(listOf(pack), status)
    }

    private fun failPacks(languages: List<OfflineLanguage>) {
        if (languages.isEmpty()) return
        _pending.update { current -> current - languages.toSet() }
        setStatus(languages, PackStatus.Failed)
    }

    private fun setStatus(languages: List<OfflineLanguage>, status: PackStatus) {
        if (languages.isEmpty()) return
        _packs.update { current -> current + languages.associateWith { status } }
    }

    private companion object {
        const val TAG = "LanguagePacks"
    }
}

private object AlwaysOnWifiNetwork : NetworkStatus {
    override val isOnline: StateFlow<Boolean> = MutableStateFlow(true)
    override val isOnWifi: StateFlow<Boolean> = MutableStateFlow(true)
}
