package com.translator.TalknLearn.data.offline

import com.translator.TalknLearn.core.AppLogger
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

/** Where one offline language pack stands on this phone. */
enum class PackStatus { NotDownloaded, Downloading, Downloaded, Failed }

/**
 * The offline language packs (plan §2.4): their state for the Offline
 * languages screen, and download and delete.
 *
 * Pack state is per phone, not per account, so it is never saved in Firestore
 * or DataStore: it is read from ML Kit ([refresh]). Downloads run in this
 * object's own scope, so they go on when the user leaves the screen.
 * ML Kit has no way to cancel a download, so there is no cancel here.
 *
 * English is needed for every offline pair (ML Kit translates through it),
 * so downloading Chinese or Japanese downloads English too.
 */
@Singleton
class LanguagePackRepository internal constructor(
    private val modelManager: TranslateModelManager,
    private val onDeviceTranslator: OnDeviceTranslator,
    private val scope: CoroutineScope,
) {
    @Inject constructor(
        modelManager: TranslateModelManager,
        onDeviceTranslator: OnDeviceTranslator,
    ) : this(modelManager, onDeviceTranslator, CoroutineScope(SupervisorJob() + Dispatchers.Default))

    private val _packs = MutableStateFlow(OfflineLanguage.entries.associateWith { PackStatus.NotDownloaded })

    /** Every offline language and its state. */
    val packs: StateFlow<Map<OfflineLanguage, PackStatus>> = _packs.asStateFlow()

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

    /** Starts downloading [language] (and English, if it is missing). Returns at once. */
    @Suppress("TooGenericExceptionCaught") // ML Kit fails with several exception types
    fun download(language: OfflineLanguage, wifiOnly: Boolean) {
        val needed = buildList {
            if (!language.isPivot && _packs.value[OfflineLanguage.ENGLISH] != PackStatus.Downloaded) {
                add(OfflineLanguage.ENGLISH)
            }
            add(language)
        }.filter { _packs.value[it] != PackStatus.Downloading && _packs.value[it] != PackStatus.Downloaded }
        if (needed.isEmpty()) return
        setStatus(needed, PackStatus.Downloading)
        scope.launch {
            for (pack in needed) {
                val ok = try {
                    modelManager.download(pack, wifiOnly)
                    true
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    AppLogger.w(TAG, "Offline pack download failed: ${pack.mlKitCode}", e)
                    false
                }
                setStatus(listOf(pack), if (ok) PackStatus.Downloaded else PackStatus.Failed)
                if (!ok) {
                    // The language cannot be used without English, so stop here.
                    setStatus(needed.filter { _packs.value[it] == PackStatus.Downloading }, PackStatus.Failed)
                    break
                }
            }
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

    private fun setStatus(languages: List<OfflineLanguage>, status: PackStatus) {
        if (languages.isEmpty()) return
        _packs.update { current -> current + languages.associateWith { status } }
    }

    private companion object {
        const val TAG = "LanguagePacks"
    }
}
