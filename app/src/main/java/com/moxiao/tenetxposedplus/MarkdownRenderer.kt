package com.moxiao.tenetxposedplus

import android.text.Html
import android.text.Spanned
import org.commonmark.parser.Parser
import org.commonmark.renderer.html.HtmlRenderer

/**
 * Converts user-provided Markdown to Android styled text.
 * Rendering stays on-device; this class does not transmit document content.
 */
object MarkdownRenderer {
    private val parser: Parser = Parser.builder().build()
    private val renderer: HtmlRenderer = HtmlRenderer.builder().escapeHtml(true).build()

    fun render(markdown: String): Spanned {
        val document = parser.parse(markdown)
        val html = renderer.render(document)
        @Suppress("DEPRECATION")
        return Html.fromHtml(html, Html.FROM_HTML_MODE_COMPACT)
    }
}
