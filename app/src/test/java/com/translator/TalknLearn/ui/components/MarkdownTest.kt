package com.translator.TalknLearn.ui.components

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MarkdownTest {

    private fun AnnotatedString.styledText(predicate: (androidx.compose.ui.text.SpanStyle) -> Boolean): List<String> =
        spanStyles.filter { predicate(it.item) }.map { text.substring(it.start, it.end) }

    private fun AnnotatedString.boldText() = styledText { it.fontWeight == FontWeight.Bold }

    private fun AnnotatedString.italicText() = styledText { it.fontStyle == FontStyle.Italic }

    @Test
    fun `headings, lists, quotes and dividers become blocks`() {
        val blocks = parseMarkdownBlocks(
            """
            # Study sheet
            ## Vocabulary ##
            - First item
              - Nested item
            * Star item
            1. One
            2) Two
            > A tip
            ---
            """.trimIndent()
        )

        assertEquals(
            listOf(
                MarkdownBlock.Heading(1, "Study sheet"),
                MarkdownBlock.Heading(2, "Vocabulary"),
                MarkdownBlock.Bullet(0, "First item"),
                MarkdownBlock.Bullet(1, "Nested item"),
                MarkdownBlock.Bullet(0, "Star item"),
                MarkdownBlock.Numbered(0, "1", "One"),
                MarkdownBlock.Numbered(0, "2", "Two"),
                MarkdownBlock.Quote("A tip"),
                MarkdownBlock.Divider,
            ),
            blocks,
        )
    }

    @Test
    fun `plain lines stay together until a blank line`() {
        val blocks = parseMarkdownBlocks("Line one\nLine two\n\nNext paragraph")

        assertEquals(
            listOf(
                MarkdownBlock.Paragraph("Line one\nLine two"),
                MarkdownBlock.Paragraph("Next paragraph"),
            ),
            blocks,
        )
    }

    @Test
    fun `a table keeps its rows, marks the header and drops the separator`() {
        val blocks = parseMarkdownBlocks(
            """
            | Word | Meaning |
            |------|:-------:|
            | 水 | water |
            """.trimIndent()
        )

        assertEquals(
            listOf(
                MarkdownBlock.TableRow(listOf("Word", "Meaning"), isHeader = true),
                MarkdownBlock.TableRow(listOf("水", "water"), isHeader = false),
            ),
            blocks,
        )
    }

    @Test
    fun `code fences and blank text give no blocks`() {
        assertTrue(parseMarkdownBlocks("").isEmpty())
        assertEquals(
            listOf(MarkdownBlock.Paragraph("inside")),
            parseMarkdownBlocks("```\ninside\n```"),
        )
    }

    @Test
    fun `hashtag without a space is not a heading`() {
        assertEquals(listOf(MarkdownBlock.Paragraph("#tag")), parseMarkdownBlocks("#tag"))
    }

    @Test
    fun `bold and italic markers are removed and styled`() {
        val result = parseInlineMarkdown("**ありがとう** means *thank you* and __more__ _here_")

        assertEquals("ありがとう means thank you and more here", result.text)
        assertEquals(listOf("ありがとう", "more"), result.boldText())
        assertEquals(listOf("thank you", "here"), result.italicText())
    }

    @Test
    fun `italic inside bold keeps both styles`() {
        val result = parseInlineMarkdown("**Word: *mizu***")

        assertEquals("Word: mizu", result.text)
        assertEquals(listOf("Word: mizu"), result.boldText())
        assertEquals(listOf("mizu"), result.italicText())
    }

    @Test
    fun `code and links show their text`() {
        val result = parseInlineMarkdown("Say `konnichiwa` or see [the guide](https://example.com)")

        assertEquals("Say konnichiwa or see the guide", result.text)
        assertEquals(1, result.spanStyles.size)
    }

    @Test
    fun `unclosed or spaced markers stay as typed`() {
        assertEquals("2 * 3 = 6", parseInlineMarkdown("2 * 3 = 6").text)
        assertEquals("**not closed", parseInlineMarkdown("**not closed").text)
        assertTrue(parseInlineMarkdown("**not closed").spanStyles.isEmpty())
    }

    @Test
    fun `underscores inside words and escaped stars are literal`() {
        val result = parseInlineMarkdown("snake_case_name and \\*star\\*")

        assertEquals("snake_case_name and *star*", result.text)
        assertTrue(result.spanStyles.isEmpty())
    }
}
