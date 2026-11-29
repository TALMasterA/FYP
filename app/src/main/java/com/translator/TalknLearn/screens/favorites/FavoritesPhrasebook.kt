package com.translator.TalknLearn.screens.favorites

import com.translator.TalknLearn.core.security.sanitizeInput
import com.translator.TalknLearn.model.FavoriteRecord

/** Longest note a favorite can hold. Short, because it is a reminder, not a document. */
const val MAX_FAVORITE_NOTE_LENGTH = 200

/** One "from → to" language pair, used by the phrasebook filter. */
data class FavoriteLanguagePair(val source: String, val target: String) {
    /** A plain string form, so the chosen filter survives rotation in rememberSaveable. */
    val key: String get() = "$source>$target"
}

/** Cleans a note the same way as other saved user text, then cuts it to [MAX_FAVORITE_NOTE_LENGTH]. */
fun cleanFavoriteNote(note: String): String = sanitizeInput(note).take(MAX_FAVORITE_NOTE_LENGTH)

/** The pairs in [favorites], each once, in list order (newest first). */
fun favoriteLanguagePairs(favorites: List<FavoriteRecord>): List<FavoriteLanguagePair> =
    favorites.map { FavoriteLanguagePair(it.sourceLang, it.targetLang) }.distinct()

/**
 * The chosen filter, or null ("All") when nothing is chosen or the chosen
 * pair is gone (for example, its last favorite was deleted).
 */
fun activeFavoritePair(pairs: List<FavoriteLanguagePair>, chosenKey: String?): String? =
    chosenKey?.takeIf { key -> pairs.any { it.key == key } }

/** The favorites for the pair with [pairKey], or all of them when [pairKey] is null. */
fun filterFavoritesByPair(favorites: List<FavoriteRecord>, pairKey: String?): List<FavoriteRecord> =
    if (pairKey == null) {
        favorites
    } else {
        favorites.filter { FavoriteLanguagePair(it.sourceLang, it.targetLang).key == pairKey }
    }
