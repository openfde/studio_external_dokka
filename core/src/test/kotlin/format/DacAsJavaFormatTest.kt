package org.jetbrains.dokka.tests.format

import org.jetbrains.dokka.Formats.DacAsJavaFormatDescriptor
import org.junit.Test

class DacAsJavaFormatTest: DacFormatTestCase() {
    override val formatDescriptor = DacAsJavaFormatDescriptor()
    override val dokkaFormat = "dac-as-java"

    @Test
    fun javaSeeTag() {
        verifyJavaHtmlNode("javaSeeTag/Foo.java", "Foo")
    }

    @Test
    fun javaConstructor() {
        verifyJavaHtmlNode("javaConstructor/Foo.java", "Foo")
    }

    @Test
    fun javaDefaultConstructor() {
        verifyJavaHtmlNode("javaDefaultConstructor/Foo.java", "Foo")
    }

    @Test
    fun javaInheritedMethods() {
        verifyJavaHtmlNode(
            "inheritedMethods/Child.java",
            "Child",
            listOf("inheritedMethods/Parent.java")
        )
    }
}
