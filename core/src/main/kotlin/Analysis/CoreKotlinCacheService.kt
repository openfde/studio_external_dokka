<<<<<<< HEAD   (7f79c3 Snap for 5754798 from f1827c37b50434598d91e7df414f985343e2e7)
=======
package org.jetbrains.dokka

import com.intellij.psi.PsiFile
import org.jetbrains.kotlin.analyzer.ModuleInfo
import org.jetbrains.kotlin.caches.resolve.KotlinCacheService
import org.jetbrains.kotlin.idea.resolve.ResolutionFacade
import org.jetbrains.kotlin.psi.KtElement
import org.jetbrains.kotlin.resolve.diagnostics.KotlinSuppressCache


class CoreKotlinCacheService(private val resolutionFacade: DokkaResolutionFacade) : KotlinCacheService {
    override fun getResolutionFacade(elements: List<KtElement>): ResolutionFacade {
        return resolutionFacade
    }

    override fun getResolutionFacade(
        elements: List<KtElement>,
        platform: org.jetbrains.kotlin.platform.TargetPlatform
    ): ResolutionFacade {
        return resolutionFacade
    }

    override fun getResolutionFacadeByFile(
        file: PsiFile,
        platform: org.jetbrains.kotlin.platform.TargetPlatform
    ): ResolutionFacade? {
        return resolutionFacade
    }

    override fun getResolutionFacadeByModuleInfo(
        moduleInfo: ModuleInfo,
        platform: org.jetbrains.kotlin.platform.TargetPlatform
    ): ResolutionFacade? {
        return resolutionFacade
    }

    override fun getSuppressionCache(): KotlinSuppressCache {
        throw UnsupportedOperationException()
    }

}

>>>>>>> BRANCH (77665b Remove -language-version flags from dokka am: 7b150bbe96)
