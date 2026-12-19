package com.translator.TalknLearn.data.settings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

private val Context.translatePreferencesDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "translate_preferences"
)

/** The source and target language last used on the Translate screen. */
data class TranslateLanguages(val source: String, val target: String)

/**
 * Remembers the Translate screen's choices on this device: the language pair,
 * the "Translate after speaking" switch and the Offline languages screen's
 * "Download over Wi-Fi only" switch.
 *
 * These are local conveniences, not account data, so they live in DataStore
 * and not in Firestore (ADR 0003 allows non-authoritative state here).
 */
@Singleton
class TranslatePreferencesStore @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val keySource = stringPreferencesKey("source")
    private val keyTarget = stringPreferencesKey("target")
    private val keyAutoTranslate = booleanPreferencesKey("auto_translate")
    private val keyOfflineWifiOnly = booleanPreferencesKey("offline_wifi_only")

    private suspend fun read(): Preferences = context.translatePreferencesDataStore.data
        .catch { error -> if (error is IOException) emit(emptyPreferences()) else throw error }
        .first()

    /** The saved pair, or null if nothing was saved yet or the file cannot be read. */
    suspend fun load(): TranslateLanguages? {
        val prefs = read()
        val source = prefs[keySource] ?: return null
        val target = prefs[keyTarget] ?: return null
        return TranslateLanguages(source, target)
    }

    suspend fun save(languages: TranslateLanguages) {
        context.translatePreferencesDataStore.edit {
            it[keySource] = languages.source
            it[keyTarget] = languages.target
        }
    }

    /** The saved switch, or null if the user never changed it (the caller picks the default). */
    suspend fun loadAutoTranslate(): Boolean? = read()[keyAutoTranslate]

    suspend fun saveAutoTranslate(enabled: Boolean) {
        context.translatePreferencesDataStore.edit { it[keyAutoTranslate] = enabled }
    }

    /** "Download over Wi-Fi only" on the Offline languages screen; on until the user turns it off. */
    suspend fun loadOfflineWifiOnly(): Boolean = read()[keyOfflineWifiOnly] ?: true

    suspend fun saveOfflineWifiOnly(enabled: Boolean) {
        context.translatePreferencesDataStore.edit { it[keyOfflineWifiOnly] = enabled }
    }
}
