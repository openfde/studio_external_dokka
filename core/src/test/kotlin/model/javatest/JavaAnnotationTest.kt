package org.jetbrains.dokka.tests

import org.jetbrains.dokka.NodeKind
import org.junit.Assert.*
import org.junit.Ignore
import org.junit.Test

public class JavaAnnotationTest {

    /**
     *  `@suppress` not supported in Java!
     *
     *  [Proposed tags](http://www.oracle.com/technetwork/java/javase/documentation/proposed-tags-142378.html)
     *  Proposed tag `@exclude` for it, but not supported yet
     */
    @Ignore("@suppress not supported in Java!") @Test fun suppressTag() {
        verifyJavaPackageMember("testdata/java/suppressTag.java") { cls ->
                assertEquals(1, cls.members(NodeKind.Function).size)
        }
    }

    @Test fun hideAnnotation() {
        verifyJavaPackageMember("testdata/java/hideAnnotation.java") { cls ->
                assertEquals(1, cls.members(NodeKind.Function).size)
            assertEquals(1, cls.members(NodeKind.Property).size)

            // The test file contains two classes, one of which is hidden.
            // The test for @hide annotation on classes is via verifyJavaPackageMember(),
            // which will throw an IllegalArgumentException if it detects more than one class.
        }
    }

    @Test fun annotatedAnnotation() {
        verifyJavaPackageMember("testdata/java/annotatedAnnotation.java") { cls ->
                assertEquals(1, cls.annotations.size)
            with(cls.annotations[0]) {
                assertEquals(1, details.count())
                with(details[0]) {
                    assertEquals(NodeKind.Parameter, kind)
                    assertEquals(1, details.count())
                    with(details[0]) {
                        assertEquals(NodeKind.Value, kind)
                        assertEquals("[AnnotationTarget.FIELD, AnnotationTarget.CLASS, AnnotationTarget.FILE, AnnotationTarget.FUNCTION, AnnotationTarget.PROPERTY_GETTER, AnnotationTarget.PROPERTY_SETTER]", name)
                    }
                }
            }
        }
    }

    @Test fun deprecation() {
        verifyJavaPackageMember("testdata/java/deprecation.java") { cls ->
                val fn = cls.members(NodeKind.Function).single()
            assertEquals("This should no longer be used", fn.deprecation!!.content.toTestString())
        }
    }

}