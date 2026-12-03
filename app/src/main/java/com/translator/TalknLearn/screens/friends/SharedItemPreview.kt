package com.translator.TalknLearn.screens.friends

import com.translator.TalknLearn.model.friends.SharedItem
import com.translator.TalknLearn.model.friends.SharedItemType
import com.translator.TalknLearn.ui.components.MarkdownBlock
import com.translator.TalknLearn.ui.components.parseInlineMarkdown
import com.translator.TalknLearn.ui.components.parseMarkdownBlocks

/** What a shared-inbox card shows as its content preview. */
sealed interface SharedItemPreview {
    /** A shared word. [languages] is "English → Japanese", or empty when the codes are missing. */
    data class Word(
        val source: String,
        val target: String,
        val notes: String,
        val languages: String,
    ) : SharedItemPreview

    /** A shared learning sheet: its language pair and the start of its text, without Markdown marks. */
    data class Sheet(val languages: String, val excerpt: String) : SharedItemPreview
}

/** Builds the preview of [item]. [languageName] turns a code such as "ja-JP" into a name in the UI language. */
fun sharedItemPreview(item: SharedItem, languageName: (String) -> String): SharedItemPreview = when (item.type) {
    SharedItemType.WORD -> SharedItemPreview.Word(
        source = item.content.text("sourceText"),
        target = item.content.text("targetText"),
        notes = item.content.text("notes"),
        languages = languagePair(item.content.text("sourceLang"), item.content.text("targetLang"), languageName),
    )
    SharedItemType.LEARNING_SHEET -> SharedItemPreview.Sheet(
        languages = sheetLanguages(item.content.text("title"), languageName),
        excerpt = markdownExcerpt(item.content.text("description")),
    )
}

private fun Map<String, Any>.text(key: String): String = (this[key] as? String).orEmpty().trim()

/** "English → Japanese", or empty when either code is missing. */
internal fun languagePair(source: String, target: String, languageName: (String) -> String): String =
    if (source.isBlank() || target.isBlank()) "" else "${languageName(source)} → ${languageName(target)}"

/**
 * The language pair of a shared sheet. The sender's app writes the title as
 * "Learning Sheet: en-US → ja-JP" (English, from older versions too), so only
 * the codes are used. A title in any other form is shown as it is.
 */
internal fun sheetLanguages(title: String, languageName: (String) -> String): String {
    val arrow = title.indexOf(SHEET_TITLE_ARROW)
    val colon = title.indexOf(SHEET_TITLE_COLON)
    if (arrow == -1 || colon == -1 || colon + SHEET_TITLE_COLON.length >= arrow) return title
    val source = title.substring(colon + SHEET_TITLE_COLON.length, arrow).trim()
    val target = title.substring(arrow + SHEET_TITLE_ARROW.length).trim()
    return languagePair(source, target, languageName).ifEmpty { title }
}

/**
 * The sheet's opening text as one plain line: headings, list items, quotes and
 * table cells, with the Markdown marks (`#`, `**`, `-`, links) removed.
 */
internal fun markdownExcerpt(markdown: String): String =
    parseMarkdownBlocks(markdown)
        .mapNotNull { block ->
            when (block) {
                is MarkdownBlock.Heading -> block.text
                is MarkdownBlock.Bullet -> block.text
                is MarkdownBlock.Numbered -> block.text
                is MarkdownBlock.Quote -> block.text
                is MarkdownBlock.Paragraph -> block.text
                is MarkdownBlock.TableRow -> block.cells.joinToString(" ")
                MarkdownBlock.Divider -> null
            }
        }
        .joinToString(" ") { parseInlineMarkdown(it).text }
        .replace(whitespaceRegex, " ")
        .trim()

private const val SHEET_TITLE_ARROW = " → "
private const val SHEET_TITLE_COLON = ": "
private val whitespaceRegex = Regex("""\s+""")
