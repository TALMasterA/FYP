package com.translator.TalknLearn.screens.speech.photo

import com.translator.TalknLearn.data.clients.DetectedLanguage
import com.translator.TalknLearn.data.repositories.TranslationRepository
import com.translator.TalknLearn.model.SpeechResult
import com.translator.TalknLearn.model.TextBlock
import com.translator.TalknLearn.model.TextBox
import com.translator.TalknLearn.model.TextLine
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PhotoBlocksTest {

    /** Translates by adding "jp:" and counts batch calls. */
    private class FakeTranslation(private val fail: Boolean = false) : TranslationRepository {
        val batches = mutableListOf<List<String>>()

        override suspend fun translate(text: String, fromLanguage: String, toLanguage: String): SpeechResult =
            error("photo translation must use one batch call")

        override suspend fun translateBatch(
            texts: List<String>,
            fromLanguage: String,
            toLanguage: String,
        ): Result<Map<String, String>> {
            batches += texts
            if (fail) return Result.failure(IllegalStateException("down"))
            return Result.success(texts.associateWith { "jp:$it" })
        }

        override suspend fun detectLanguage(text: String): DetectedLanguage? = null
    }

    private fun line(text: String, top: Int, angle: Float = 0f, left: Int = 10, right: Int = 200) =
        TextLine(text, TextBox(left, top, right, top + 20), angle)

    @Test
    fun `a block's lines become one text inside one box`() {
        val blocks = PhotoBlocks.from(
            listOf(
                TextBlock("Please wait\nhere", lines = listOf(line("Please wait", 100), line("here", 124, right = 80))),
            ),
        )

        val block = blocks.single()
        assertEquals("Please wait here", block.original)
        assertEquals(OverlayBox(10f, 100f, 200f, 144f), block.box)
        assertEquals(20f, block.lineHeight, 0f)
    }

    @Test
    fun `blocks without letters, too small or without lines are left out, and ids follow the kept blocks`() {
        val blocks = PhotoBlocks.from(
            listOf(
                TextBlock("---", lines = listOf(line("---", 0))),
                TextBlock("tiny", lines = listOf(TextLine("tiny", TextBox(0, 0, 3, 3)))),
                TextBlock("no lines"),
                TextBlock("Exit", lines = listOf(line("Exit", 50))),
                TextBlock("出口", lines = listOf(line("出口", 90))),
            ),
        )

        assertEquals(listOf("Exit", "出口"), blocks.map { it.original })
        assertEquals(listOf(0, 1), blocks.map { it.id })
    }

    @Test
    fun `the block's tilt is the middle of its lines' tilts`() {
        val block = PhotoBlocks.from(
            listOf(TextBlock("a b c", lines = listOf(line("a", 0, 2f), line("b", 22, 3f), line("c", 44, 40f)))),
        ).single()

        assertEquals(3f, block.angle, 0f)
    }

    @Test
    fun `all blocks are translated in one call, and repeated text is sent once`() = runTest {
        val repository = FakeTranslation()
        val blocks = PhotoBlocks.from(
            listOf(
                TextBlock("Exit", lines = listOf(line("Exit", 0))),
                TextBlock("Exit", lines = listOf(line("Exit", 100))),
                TextBlock("Toilet", lines = listOf(line("Toilet", 200))),
            ),
        )

        val translated = PhotoBlocks.translate(blocks, "en-US", "ja-JP", repository).getOrThrow()

        assertEquals(listOf(listOf("Exit", "Toilet")), repository.batches)
        assertEquals(listOf("jp:Exit", "jp:Exit", "jp:Toilet"), translated.map { it.translated })
    }

    @Test
    fun `a failed batch is passed on`() = runTest {
        val blocks = PhotoBlocks.from(listOf(TextBlock("Exit", lines = listOf(line("Exit", 0)))))

        val result = PhotoBlocks.translate(blocks, "en-US", "ja-JP", FakeTranslation(fail = true))

        assertTrue(result.isFailure)
    }

    @Test
    fun `no blocks needs no call`() = runTest {
        val repository = FakeTranslation()

        val result = PhotoBlocks.translate(emptyList(), "en-US", "ja-JP", repository).getOrThrow()

        assertEquals(emptyList<PhotoBlock>(), result)
        assertTrue(repository.batches.isEmpty())
    }
}
