package com.translator.TalknLearn.screens.speech.photo

import com.translator.TalknLearn.data.repositories.TranslationRepository
import com.translator.TalknLearn.model.TextBlock
import com.translator.TalknLearn.model.TextBox

/**
 * One paragraph of text on the photo: what it says, where it is, and its
 * translation. One block is one translation unit, because a sentence often
 * wraps over several lines (plan §3.2 step 3).
 */
data class PhotoBlock(
    val id: Int,
    val original: String,
    val box: OverlayBox,
    val lineHeight: Float,
    val angle: Float,
    val translated: String = "",
)

/** Turns OCR blocks into [PhotoBlock]s and translates them all in one call. */
object PhotoBlocks {

    /** Blocks smaller than this (in pixels) are noise, not text to translate. */
    private const val MIN_BLOCK_PX = 6f

    /**
     * Blocks with their lines joined into one text. Blocks without line
     * positions, without letters, or too small to read are left out.
     */
    fun from(blocks: List<TextBlock>): List<PhotoBlock> = blocks.mapNotNull { block ->
        val lineBoxes = block.lines.map { it.box.toOverlayBox() }
        val box = OverlayLayout.unionOf(lineBoxes) ?: return@mapNotNull null
        val text = OverlayLayout.joinLines(block.lines.map { it.text })
        val lineHeight = lineBoxes.map { it.height }.sorted()[lineBoxes.size / 2]
        when {
            text.none { it.isLetterOrDigit() } -> null
            box.height < MIN_BLOCK_PX || box.width < MIN_BLOCK_PX -> null
            else -> PhotoBlock(
                id = 0,
                original = text,
                box = box,
                lineHeight = lineHeight,
                angle = OverlayLayout.medianAngle(block.lines.map { it.angle }),
            )
        }
    }.mapIndexed { index, block -> block.copy(id = index) }

    /**
     * Translates every block with one batch request, so a photo counts once
     * against the translation limits (plan §7, decision 6). The same text
     * twice on one photo is sent once.
     */
    suspend fun translate(
        blocks: List<PhotoBlock>,
        fromLanguage: String,
        toLanguage: String,
        repository: TranslationRepository,
    ): Result<List<PhotoBlock>> {
        if (blocks.isEmpty()) return Result.success(emptyList())
        val texts = blocks.map { it.original }.distinct()
        return repository.translateBatch(texts, fromLanguage, toLanguage).map { translations ->
            blocks.map { it.copy(translated = translations[it.original].orEmpty()) }
        }
    }

    private fun TextBox.toOverlayBox() =
        OverlayBox(left.toFloat(), top.toFloat(), right.toFloat(), bottom.toFloat())
}
