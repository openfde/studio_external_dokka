package com.android.dokka.dac

import com.android.dokka.dac.signatures.JavaSignatureProvider
import com.android.dokka.dac.transformers.KotlinAsJavaDocumentableTransformer
import org.jetbrains.dokka.CoreExtensions
import org.jetbrains.dokka.base.DokkaBase
import org.jetbrains.dokka.plugability.DokkaPlugin

class DacPlugin : DokkaPlugin() {
    val kotlinAsJavaDocumentableToPageTranslator by extending {
        CoreExtensions.documentableTransformer with KotlinAsJavaDocumentableTransformer()
    }
    val javaSignatureProvider by extending {
        val dokkaBasePlugin = plugin<DokkaBase>()
        dokkaBasePlugin.signatureProvider providing { ctx ->
            JavaSignatureProvider(
                ctx.single(
                    dokkaBasePlugin.commentsToContentConverter
                ), ctx.logger
            )
        }
    }
}