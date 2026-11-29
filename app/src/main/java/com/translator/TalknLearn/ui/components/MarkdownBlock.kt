package com.translator.TalknLearn.ui.components

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle

/**
 * A small Markdown reader for AI learning sheets.
 *
 * It covers what the sheets use: headings, bullet and numbered lists,
 * quotes, dividers, simple tables, and bold, italic and `code` text. Anything
 * else is shown as plain text, so a sheet is never lost. It is in-house on
 * purpose (see the Phase 4 decision in docs/ROADMAP.md): a library would be a
 * new dependency for a very small format.
 */
sealed interface MarkdownBlock {
    /** `#` to `######`. [level] is 1 to 6. */
    data class Heading(val level: Int, val text: String) : MarkdownBlock

    /** `-`, `*`, `+` or `•`. [depth] is 0 for a top-level item. */
    data class Bullet(val depth: Int, val text: String) : MarkdownBlock

    /** `1.` or `1)`. [label] is the number as written. */
    data class Numbered(val depth: Int, val label: String, val text: String) : MarkdownBlock

    /** `> text`. */
    data class Quote(val text: String) : MarkdownBlock

    /** `---`, `***` or `___`. */
    data object Divider : MarkdownBlock

    /** `| a | b |`. The `|---|` line under a header is dropped. */
    data class TableRow(val cells: List<String>, val isHeader: Boolean) : MarkdownBlock

    /** Plain lines with no blank line between them, kept on their own lines. */
    data class Paragraph(val text: String) : MarkdownBlock
}

private val headingRegex = Regex("""^(#{1,6})\s+(.*?)\s*#*\s*$""")
private val bulletRegex = Regex("""^(\s*)[-*+•]\s+(.*)$""")
private val numberedRegex = Regex("""^(\s*)(\d{1,3})[.)]\s+(.*)$""")
private val dividerRegex = Regex("""^\s*([-*_])(\s*\1){2,}\s*$""")
private val tableSeparatorRegex = Regex("""^\s*\|?\s*:?-{2,}:?\s*(\|\s*:?-{2,}:?\s*)*\|?\s*$""")
private val linkRegex = Regex("""\[([^\]]+)]\([^)\s]+\)""")

/** Spaces of indent per list level (tabs count as one level). */
private const val INDENT_PER_LEVEL = 2
private const val MAX_LIST_DEPTH = 3

/** Splits [markdown] into blocks. Blank lines and code-fence lines are dropped. */
fun parseMarkdownBlocks(markdown: String): List<MarkdownBlock> {
    val out = BlockCollector()
    // True while inside a table, so only its first row can be the header.
    var inTable = false
    val lines = markdown.replace("\r\n", "\n").lines()
    for ((index, raw) in lines.withIndex()) {
        val line = raw.trimEnd()
        val trimmed = line.trim()
        when {
            trimmed.isEmpty() || trimmed.startsWith("```") -> {
                out.endParagraph()
                inTable = false
            }
            trimmed.startsWith("|") && trimmed.length > 1 -> {
                if (!tableSeparatorRegex.matches(trimmed)) {
                    out.add(tableRow(trimmed, next = lines.getOrNull(index + 1), isFirstRow = !inTable))
                }
                inTable = true
            }
            else -> {
                inTable = false
                out.add(if (dividerRegex.matches(trimmed)) MarkdownBlock.Divider else lineBlock(line, trimmed))
            }
        }
    }
    out.endParagraph()
    return out.blocks
}

/** Joins plain lines into one paragraph until a blank line or another block. */
private class BlockCollector {
    val blocks = mutableListOf<MarkdownBlock>()
    private val paragraph = mutableListOf<String>()

    fun add(block: MarkdownBlock) {
        if (block is MarkdownBlock.Paragraph) {
            paragraph += block.text
        } else {
            endParagraph()
            blocks += block
        }
    }

    fun endParagraph() {
        if (paragraph.isNotEmpty()) {
            blocks += MarkdownBlock.Paragraph(paragraph.joinToString("\n"))
            paragraph.clear()
        }
    }
}

/** A table row is the header when it is the first row and a `|---|` line follows it. */
private fun tableRow(trimmed: String, next: String?, isFirstRow: Boolean): MarkdownBlock.TableRow {
    val nextLine = next?.trim().orEmpty()
    val isHeader = isFirstRow && nextLine.isNotEmpty() && tableSeparatorRegex.matches(nextLine)
    return MarkdownBlock.TableRow(splitTableCells(trimmed), isHeader)
}

private fun lineBlock(line: String, trimmed: String): MarkdownBlock {
    headingRegex.matchEntire(trimmed)?.let { match ->
        return MarkdownBlock.Heading(match.groupValues[1].length, match.groupValues[2])
    }
    if (trimmed.startsWith(">")) {
        return MarkdownBlock.Quote(trimmed.removePrefix(">").trim())
    }
    bulletRegex.matchEntire(line)?.let { match ->
        return MarkdownBlock.Bullet(depthOf(match.groupValues[1]), match.groupValues[2].trim())
    }
    numberedRegex.matchEntire(line)?.let { match ->
        return MarkdownBlock.Numbered(
            depth = depthOf(match.groupValues[1]),
            label = match.groupValues[2],
            text = match.groupValues[3].trim(),
        )
    }
    return MarkdownBlock.Paragraph(trimmed)
}

private fun depthOf(indent: String): Int {
    val spaces = indent.sumOf { if (it == '\t') INDENT_PER_LEVEL else 1 }
    return (spaces / INDENT_PER_LEVEL).coerceAtMost(MAX_LIST_DEPTH)
}

private fun splitTableCells(line: String): List<String> =
    line.trim().removePrefix("|").removeSuffix("|").split("|").map { it.trim() }

/** How `code` text looks. The default only changes the font. */
val DefaultMarkdownCodeStyle = SpanStyle(fontFamily = FontFamily.Monospace)

private val boldStyle = SpanStyle(fontWeight = FontWeight.Bold)
private val italicStyle = SpanStyle(fontStyle = FontStyle.Italic)

/**
 * Turns inline Markdown into styled text: `**bold**` / `__bold__`,
 * `*italic*` / `_italic_`, `` `code` `` and `[link](url)` (shown as its
 * text). A marker with no closing pair is kept as typed, and `\*` is a
 * literal star. Underscores inside a word (`snake_case`) are not italic.
 */
fun parseInlineMarkdown(
    text: String,
    codeStyle: SpanStyle = DefaultMarkdownCodeStyle,
): AnnotatedString = buildAnnotatedString {
    appendInline(linkRegex.replace(text) { it.groupValues[1] }, codeStyle)
}

private fun AnnotatedString.Builder.appendInline(text: String, codeStyle: SpanStyle) {
    var i = 0
    while (i < text.length) {
        val consumed = appendMarkerAt(text, i, codeStyle)
        if (consumed > 0) {
            i += consumed
        } else {
            append(text[i])
            i++
        }
    }
}

/** Appends the styled run that starts at [i] and returns its length, or 0 if none starts there. */
private fun AnnotatedString.Builder.appendMarkerAt(text: String, i: Int, codeStyle: SpanStyle): Int {
    val c = text[i]
    if (c == '\\' && i + 1 < text.length && text[i + 1] in ESCAPABLE) {
        append(text[i + 1])
        return 2
    }
    if (c == '`') {
        val end = text.indexOf('`', i + 1)
        if (end > i + 1) {
            withStyle(codeStyle) { append(text.substring(i + 1, end)) }
            return end + 1 - i
        }
        return 0
    }
    if (c != '*' && c != '_') return 0
    val double = text.startsWith("$c$c", i)
    val marker = if (double) "$c$c" else "$c"
    if (!canOpen(text, i, marker)) return 0
    val end = findClose(text, i + marker.length, marker) ?: return 0
    withStyle(if (double) boldStyle else italicStyle) {
        appendInline(text.substring(i + marker.length, end), codeStyle)
    }
    return end + marker.length - i
}

private const val ESCAPABLE = "*_`\\#[]"

private fun canOpen(text: String, i: Int, marker: String): Boolean {
    val after = text.getOrNull(i + marker.length) ?: return false
    if (after.isWhitespace()) return false
    // `snake_case`: an underscore right after a letter or digit is not a marker.
    val before = text.getOrNull(i - 1)
    return !(marker[0] == '_' && before != null && before.isLetterOrDigit())
}

private fun findClose(text: String, from: Int, marker: String): Int? {
    var j = text.indexOf(marker, from)
    while (j >= 0) {
        // In "***", the bold close is the last two stars; the first one closes an inner italic.
        while (marker.length == 2 && text.getOrNull(j + 2) == marker[0]) j++
        val before = text[j - 1]
        val after = text.getOrNull(j + marker.length)
        val isDoubled = marker.length == 1 && (after == marker[0] || before == marker[0])
        val underscoreInWord = marker[0] == '_' && after != null && after.isLetterOrDigit()
        val closesAfterText = j > from && !before.isWhitespace()
        if (closesAfterText && !isDoubled && !underscoreInWord) return j
        j = text.indexOf(marker, j + 1)
    }
    return null
}
