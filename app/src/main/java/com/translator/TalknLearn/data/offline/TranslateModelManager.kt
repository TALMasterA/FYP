package com.translator.TalknLearn.data.offline

import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.common.model.RemoteModelManager
import com.google.mlkit.nl.translate.TranslateRemoteModel
import kotlinx.coroutines.tasks.await

/**
 * Lists, downloads and deletes the on-device translation packs. ML Kit keeps
 * the files in the app's private storage; this app never picks the folder.
 * Faked in tests.
 */
interface TranslateModelManager {
    /** The packs on this phone now. */
    suspend fun downloadedLanguages(): Set<OfflineLanguage>

    /** Downloads [language]; with [wifiOnly] ML Kit waits for Wi-Fi before it starts. */
    suspend fun download(language: OfflineLanguage, wifiOnly: Boolean)

    suspend fun delete(language: OfflineLanguage)
}

/** [TranslateModelManager] on ML Kit's [RemoteModelManager]. */
class MlKitTranslateModelManager : TranslateModelManager {

    private val manager: RemoteModelManager by lazy { RemoteModelManager.getInstance() }

    override suspend fun downloadedLanguages(): Set<OfflineLanguage> =
        manager.getDownloadedModels(TranslateRemoteModel::class.java).await()
            .mapNotNull { model -> OfflineLanguage.forMlKitCode(model.language) }
            .toSet()

    override suspend fun download(language: OfflineLanguage, wifiOnly: Boolean) {
        val conditions = DownloadConditions.Builder().apply { if (wifiOnly) requireWifi() }.build()
        manager.download(model(language), conditions).await()
    }

    override suspend fun delete(language: OfflineLanguage) {
        manager.deleteDownloadedModel(model(language)).await()
    }

    private fun model(language: OfflineLanguage): TranslateRemoteModel =
        TranslateRemoteModel.Builder(language.mlKitCode).build()
}
