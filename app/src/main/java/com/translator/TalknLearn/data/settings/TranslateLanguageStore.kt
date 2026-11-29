package com.translator.TalknLearn.data.settings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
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

private val Context.translateLanguageDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "translate_languages"
)

/** The source and target language last used on the Translate screen. */
data class TranslateLanguages(val source: String, val target: String)

/**
 * Remembers the Translate screen's languages on this device.
 *
 * This is a local convenience, not account data, so it lives in DataStore and
 * not in Firestore (ADR 0003 allows non-authoritative state here).
 */
@Singleton
class TranslateLanguageStore @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val keySource = stringPreferencesKey("source")
    private val keyTarget = stringPreferencesKey("target")

    /** The saved pair, or null if nothing was saved yet or the file cannot be read. */
    suspend fun load(): TranslateLanguages? {
        val prefs = context.translateLanguageDataStore.data
            .catch { error -> if (error is IOException) emit(emptyPreferences()) else throw error }
            .first()
        val source = prefs[keySource] ?: return null
        val target = prefs[keyTarget] ?: return null
        return TranslateLanguages(source, target)
    }

    suspend fun save(languages: TranslateLanguages) {
        context.translateLanguageDataStore.edit {
            it[keySource] = languages.source
            it[keyTarget] = languages.target
        }
    }
}
