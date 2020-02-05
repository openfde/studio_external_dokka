package org.jetbrains.dokka.tests.model.javatest

import org.jetbrains.dokka.NodeKind
import org.jetbrains.dokka.RefKind
import org.jetbrains.dokka.tests.verifyJavaPackageMember
import org.junit.Assert
import org.junit.Test

class JavaInheritanceTest {

    @Test
    fun inheritorLinks() {
        verifyJavaPackageMember("testdata/java/InheritorLinks.java") { cls ->
            val fooClass = cls.members.single { it.name == "FooParent" }
            val barClass = cls.members.single { it.name == "BarChild" }
            val inheritors = fooClass.references(RefKind.Inheritor)
            val inheritees = barClass.references(RefKind.Superclass)
            Assert.assertEquals(1, inheritors.size)
            Assert.assertEquals(1, inheritees.size)
            Assert.assertEquals(RefKind.Inheritor, inheritors.first().kind)
            Assert.assertEquals(RefKind.Superclass, inheritees.first().kind)
            Assert.assertEquals(fooClass, inheritors.first().from)
            Assert.assertEquals(barClass, inheritees.first().from)
            Assert.assertEquals(barClass, inheritors.first().to)
            Assert.assertEquals(fooClass, inheritees.first().to)
        }
    }

    @Test fun superClass() {
        verifyJavaPackageMember("testdata/java/superClass.java") { cls ->
            val superTypes = cls.details(NodeKind.Supertype)
            Assert.assertEquals(2, superTypes.size)
            Assert.assertEquals("Exception", superTypes[0].name)
            Assert.assertEquals("Cloneable", superTypes[1].name)
        }
    }
}