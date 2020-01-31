package org.jetbrains.dokka.tests.format

import com.google.inject.Guice
import com.google.inject.Injector
import com.google.inject.Module
import com.google.inject.name.Names
import org.jetbrains.dokka.DocumentationNode
import org.jetbrains.dokka.DocumentationOptions
import org.jetbrains.dokka.DokkaLogger
import org.jetbrains.dokka.Formats.JavaLayoutHtmlFormatDescriptorBase
import org.jetbrains.dokka.Formats.JavaLayoutHtmlFormatGenerator
import org.jetbrains.dokka.Generator
import org.jetbrains.dokka.Utilities.bind
import org.jetbrains.dokka.tests.verifyOutput
import org.jetbrains.kotlin.cli.common.config.ContentRoot
import org.jetbrains.kotlin.cli.jvm.config.JavaSourceRoot
import org.junit.Rule
import org.junit.rules.TemporaryFolder
import java.io.File
import java.net.URI

abstract class DacFormatTestCase {
    abstract val formatDescriptor: JavaLayoutHtmlFormatDescriptorBase
    abstract val dokkaFormat: String
    @get:Rule
    var folder = TemporaryFolder()

    val injector: Injector by lazy {
        val options =
            DocumentationOptions(
                folder.toString(),
                dokkaFormat,
                apiVersion = null,
                languageVersion = null,
                generateClassIndexPage = false,
                generatePackageIndexPage = false,
                noStdlibLink = false,
                noJdkLink = false,
                collectInheritedExtensionsFromLibraries = true
            )

        Guice.createInjector(Module { binder ->

            binder.bind<Boolean>().annotatedWith(Names.named("generateClassIndex")).toInstance(false)
            binder.bind<Boolean>().annotatedWith(Names.named("generatePackageIndex")).toInstance(false)

            binder.bind<String>().annotatedWith(Names.named("dacRoot")).toInstance("")
            binder.bind<String>().annotatedWith(Names.named("outlineRoot")).toInstance("")
            binder.bind<File>().annotatedWith(Names.named("outputDir")).toInstance(folder.root)

            binder.bind<DocumentationOptions>().toProvider { options }
            binder.bind<DokkaLogger>().toInstance(object : DokkaLogger {
                override fun info(message: String) {
                    println(message)
                }

                override fun warn(message: String) {
                    println("WARN: $message")
                }

                override fun error(message: String) {
                    println("ERROR: $message")
                }
            })

            formatDescriptor.configureOutput(binder)
        })
    }

    protected fun verifyJavaHtmlNode(
        primarySourceFilePath: String,
        primarySourceClassName: String,
        additionalSourceFiles: List<String> = emptyList()
    ) {
        val primarySource: List<ContentRoot> = listOf(
            JavaSourceRoot(File("testdata/format/$dokkaFormat/$primarySourceFilePath"), null)
        )
        val secondarySources: List<ContentRoot> = additionalSourceFiles.map { additionalFile ->
            JavaSourceRoot(File("testdata/format/$dokkaFormat/$additionalFile"), null)
        }
        verifyOutput(
            (primarySource + secondarySources).toTypedArray(),
            ".html",
            format = dokkaFormat
        ) { model, output ->
            buildPagesAndReadInto(
                model,
                model.members.single().members.filter { it.name == primarySourceClassName },
                output
            )
        }
    }

    protected fun buildPagesAndReadInto(model: DocumentationNode, nodes: List<DocumentationNode>, sb: StringBuilder) =
        with(injector.getInstance(Generator::class.java)) {
            this as JavaLayoutHtmlFormatGenerator
            buildPages(listOf(model))
            val byLocations = nodes.groupBy { mainUri(it) }
            val tmpFolder = folder.root.toURI().resolve(model.name+"/")
            byLocations.forEach { (loc, _) ->
                sb.append(tmpFolder.resolve(URI("/").relativize(loc)).toURL().readText())
            }
        }
}