package rayzinnz.jobapplier.util

import io.github.furstenheim.CopyDown
import io.github.furstenheim.OptionsBuilder
import io.github.furstenheim.HeadingStyle

object MarkdownConverter {
    private val options = OptionsBuilder.anOptions()
        .withHeadingStyle(HeadingStyle.ATX)
        .build()
    private val converter = CopyDown(options)

    fun fromHtml(html: String): String {
        return converter.convert(html)
    }
}
