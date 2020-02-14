package org.jetbrains.dokka.Model

import org.jsoup.helper.StringUtil.isWhitespace
import org.jsoup.nodes.TextNode

class CodeNode(text: String, baseUri: String): TextNode(text, baseUri) {

    override fun text(): String {
        return wholeText.removePrefix("<code>").removeSuffix("</code>").trimStart()
    }
}
