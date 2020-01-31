package org.jetbrains.dokka.tests.format

import org.jetbrains.dokka.Formats.DacFormatDescriptor
import org.junit.Test

class DacFormatTest: DacFormatTestCase() {
    override val formatDescriptor = DacFormatDescriptor()
    override val dokkaFormat = "dac"

    @Test fun javaSeeTag() {
        verifyJavaHtmlNode("javaSeeTag/Foo.java", "Foo")
    }

    @Test fun javaConstructor() {
        verifyJavaHtmlNode("javaConstructor/Foo.java", "Foo")
    }
}