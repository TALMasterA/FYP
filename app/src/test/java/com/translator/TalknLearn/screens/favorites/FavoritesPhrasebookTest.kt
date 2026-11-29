package com.translator.TalknLearn.screens.favorites

import com.translator.TalknLearn.model.FavoriteRecord
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class FavoritesPhrasebookTest {

    private fun favorite(id: String, source: String, target: String) =
        FavoriteRecord(id = id, sourceLang = source, targetLang = target)

    private val favorites = listOf(
        favorite("1", "en-US", "ja-JP"),
        favorite("2", "en-US", "fr-FR"),
        favorite("3", "en-US", "ja-JP"),
    )

    @Test
    fun `cleanFavoriteNote trims, collapses spaces and caps the length`() {
        assertEquals("Ask for the bill", cleanFavoriteNote("  Ask   for\nthe bill "))
        assertEquals(MAX_FAVORITE_NOTE_LENGTH, cleanFavoriteNote("a".repeat(MAX_FAVORITE_NOTE_LENGTH + 50)).length)
        assertEquals("", cleanFavoriteNote("   "))
    }

    @Test
    fun `favoriteLanguagePairs lists each pair once, in list order`() {
        assertEquals(
            listOf(FavoriteLanguagePair("en-US", "ja-JP"), FavoriteLanguagePair("en-US", "fr-FR")),
            favoriteLanguagePairs(favorites),
        )
        assertEquals(emptyList<FavoriteLanguagePair>(), favoriteLanguagePairs(emptyList()))
    }

    @Test
    fun `activeFavoritePair falls back to All when the chosen pair is gone`() {
        val pairs = favoriteLanguagePairs(favorites)
        assertEquals("en-US>fr-FR", activeFavoritePair(pairs, "en-US>fr-FR"))
        assertNull(activeFavoritePair(pairs, "de-DE>it-IT"))
        assertNull(activeFavoritePair(pairs, null))
    }

    @Test
    fun `filterFavoritesByPair keeps only that pair, or everything for null`() {
        assertEquals(listOf("1", "3"), filterFavoritesByPair(favorites, "en-US>ja-JP").map { it.id })
        assertEquals(favorites, filterFavoritesByPair(favorites, null))
    }
}
