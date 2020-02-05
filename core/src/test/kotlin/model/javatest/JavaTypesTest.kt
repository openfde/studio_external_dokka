package org.jetbrains.dokka.tests.model.javatest

import org.jetbrains.dokka.NodeKind
import org.jetbrains.dokka.tests.verifyJavaPackageMember
import org.junit.Assert
import org.junit.Test

class JavaTypesTest {

    @Test
    fun arrayType() {
        verifyJavaPackageMember("testdata/java/arrayType.java") { cls ->
            with(cls.members(NodeKind.Function).single()) {
                val type = detail(NodeKind.Type)
                Assert.assertEquals("Array", type.name)
                Assert.assertEquals("String", type.detail(NodeKind.Type).name)
                with(details(NodeKind.Parameter).single()) {
                    val parameterType = detail(NodeKind.Type)
                    Assert.assertEquals("IntArray", parameterType.name)
                }
            }
        }
    }

    @Test fun typeParameter() {
        verifyJavaPackageMember("testdata/java/typeParameter.java") { cls ->
            val typeParameters = cls.details(NodeKind.TypeParameter)
            with(typeParameters.single()) {
                Assert.assertEquals("T", name)
                with(detail(NodeKind.UpperBound)) {
                    Assert.assertEquals("Comparable", name)
                    Assert.assertEquals("T", detail(NodeKind.Type).name)
                }
            }
            with(cls.members(NodeKind.Function).single()) {
                val methodTypeParameters = details(NodeKind.TypeParameter)
                with(methodTypeParameters.single()) {
                    Assert.assertEquals("E", name)
                }
            }
        }
    }

    @Test fun javaLangObject() {
        verifyJavaPackageMember("testdata/java/javaLangObject.java") { cls ->
            val fn = cls.members(NodeKind.Function).single()
            Assert.assertEquals("Any", fn.detail(NodeKind.Type).name)
        }
    }

    @Test fun enumValues() {
        verifyJavaPackageMember("testdata/java/enumValues.java") { cls ->
            val superTypes = cls.details(NodeKind.Supertype)
            Assert.assertEquals(1, superTypes.size)
            Assert.assertEquals(1, cls.members(NodeKind.EnumItem).size)
        }
    }

    @Test fun innerClass() {
        verifyJavaPackageMember("testdata/java/InnerClass.java") { cls ->
            val innerClass = cls.members(NodeKind.Class).single()
            Assert.assertEquals("D", innerClass.name)
        }
    }
}