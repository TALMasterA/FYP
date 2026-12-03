package com.translator.TalknLearn.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.translator.TalknLearn.ui.theme.AppSpacing

/**
 * Shows [markdown] as styled text (see [parseMarkdownBlocks]). Headings are
 * TalkBack headings, so a reader can jump between sections. The whole block
 * is one column; put it inside a scrolling parent.
 */
@Composable
fun MarkdownText(markdown: String, modifier: Modifier = Modifier) {
    val blocks = remember(markdown) { parseMarkdownBlocks(markdown) }
    val codeStyle = SpanStyle(
        fontFamily = FontFamily.Monospace,
        background = MaterialTheme.colorScheme.surfaceContainerHighest,
    )
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(AppSpacing.small)) {
        blocks.forEach { block -> MarkdownBlockView(block, codeStyle) }
    }
}

@Composable
private fun MarkdownBlockView(block: MarkdownBlock, codeStyle: SpanStyle) {
    val typography = MaterialTheme.typography
    when (block) {
        is MarkdownBlock.Heading -> Text(
            text = parseInlineMarkdown(block.text, codeStyle),
            style = headingStyle(block.level),
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .padding(top = AppSpacing.small)
                .semantics { heading() },
        )
        is MarkdownBlock.Bullet -> ListItemRow(
            marker = if (block.depth == 0) "•" else "◦",
            depth = block.depth,
            text = block.text,
            codeStyle = codeStyle,
        )
        is MarkdownBlock.Numbered -> ListItemRow(
            marker = "${block.label}.",
            depth = block.depth,
            text = block.text,
            codeStyle = codeStyle,
        )
        is MarkdownBlock.Quote -> QuoteRow(block.text, codeStyle)
        MarkdownBlock.Divider -> HorizontalDivider(modifier = Modifier.padding(vertical = AppSpacing.extraSmall))
        is MarkdownBlock.TableRow -> TableRowView(block, codeStyle)
        is MarkdownBlock.Paragraph -> Text(
            text = parseInlineMarkdown(block.text, codeStyle),
            style = typography.bodyLarge,
        )
    }
}

@Composable
private fun headingStyle(level: Int): TextStyle = when (level) {
    1 -> MaterialTheme.typography.titleLarge
    2 -> MaterialTheme.typography.titleMedium
    else -> MaterialTheme.typography.titleSmall
}

@Composable
private fun ListItemRow(marker: String, depth: Int, text: String, codeStyle: SpanStyle) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = LIST_INDENT * depth),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.small),
    ) {
        Text(
            text = marker,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.widthIn(min = MARKER_WIDTH),
        )
        Text(
            text = parseInlineMarkdown(text, codeStyle),
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
private fun QuoteRow(text: String, codeStyle: SpanStyle) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.medium),
    ) {
        Spacer(
            modifier = Modifier
                .width(QUOTE_BAR)
                .fillMaxHeight()
                .background(MaterialTheme.colorScheme.outlineVariant),
        )
        Text(
            text = parseInlineMarkdown(text, codeStyle),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
private fun TableRowView(row: MarkdownBlock.TableRow, codeStyle: SpanStyle) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.small),
    ) {
        row.cells.forEach { cell ->
            Text(
                text = parseInlineMarkdown(cell, codeStyle),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (row.isHeader) FontWeight.Bold else null,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

private val LIST_INDENT = 16.dp
private val MARKER_WIDTH = 16.dp
private val QUOTE_BAR = 3.dp
