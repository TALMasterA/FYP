package com.translator.TalknLearn.data.offline

import kotlinx.coroutines.CompletableDeferred

/** A [TranslateModelManager] that keeps its packs in memory; downloads can be held open with [holdDownloads]. */
class FakeTranslateModelManager(
    initial: Set<OfflineLanguage> = emptySet(),
) : TranslateModelManager {
    val downloaded = initial.toMutableSet()
    val downloadCalls = mutableListOf<Pair<OfflineLanguage, Boolean>>()
    var failDownloadOf: OfflineLanguage? = null
    var failDelete = false
    var failList = false
    var holdDownloads: CompletableDeferred<Unit>? = null

    override suspend fun downloadedLanguages(): Set<OfflineLanguage> {
        if (failList) error("list failed")
        return downloaded.toSet()
    }

    override suspend fun download(language: OfflineLanguage, wifiOnly: Boolean) {
        downloadCalls += language to wifiOnly
        holdDownloads?.await()
        if (language == failDownloadOf) error("download failed")
        downloaded += language
    }

    override suspend fun delete(language: OfflineLanguage) {
        if (failDelete) error("delete failed")
        downloaded -= language
    }
}

/** An [OnDeviceTranslator] that returns "[from>to] text", or throws when [fail] is set. */
class FakeOnDeviceTranslator : OnDeviceTranslator {
    val calls = mutableListOf<Triple<String, OfflineLanguage, OfflineLanguage>>()
    var fail = false
    var output: ((String) -> String)? = null
    var closed = 0

    override suspend fun translate(text: String, from: OfflineLanguage, to: OfflineLanguage): String {
        calls += Triple(text, from, to)
        if (fail) error("ML Kit failed")
        return output?.invoke(text) ?: "[${from.mlKitCode}>${to.mlKitCode}] $text"
    }

    override fun closeAll() {
        closed++
    }
}
