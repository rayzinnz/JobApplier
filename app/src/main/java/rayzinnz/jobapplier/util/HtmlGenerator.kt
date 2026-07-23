package rayzinnz.jobapplier.util

import org.commonmark.parser.Parser
import org.commonmark.renderer.html.HtmlRenderer

object HtmlGenerator {
    private val parser = Parser.builder().build()
    private val renderer = HtmlRenderer.builder().build()

    fun toHtml(markdown: String): String {
        val document = parser.parse(markdown)
        return renderer.render(document)
    }

    fun wrapInStyledHtml(htmlBody: String, scaleFactor: Float): String {
        // scaleFactor is like 1.0 for 100%, 0.8 for 80% etc.
        val fontSize = 12 * scaleFactor
        val spacing = 1.5 * scaleFactor
        
        return """
            <!DOCTYPE html>
            <html>
            <head>
            <style>
                body {
                    font-family: Arial, sans-serif;
                    font-size: ${fontSize}pt;
                    line-height: $spacing;
                    margin: 0;
                    padding: 40px;
                }
                h1 { font-size: ${fontSize * 1.5}pt; }
                h2 { font-size: ${fontSize * 1.3}pt; }
                h3 { font-size: ${fontSize * 1.1}pt; }
            </style>
            </head>
            <body>
                $htmlBody
            </body>
            </html>
        """.trimIndent()
    }
}
