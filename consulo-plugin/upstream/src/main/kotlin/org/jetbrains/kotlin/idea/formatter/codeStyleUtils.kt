// Replaces formatter/minimal codeStyleUtils.kt and KotlinCommonCodeStyleSettings.java (seeds.txt --replace): the platform keeps the
// common settings of a language in step with its typed properties, so there is no subclass for Kotlin.
package org.jetbrains.kotlin.idea.formatter

import com.intellij.application.options.CodeStyle
import com.intellij.psi.PsiFile
import com.intellij.psi.codeStyle.CodeStyleSettings
import com.intellij.psi.codeStyle.CommonCodeStyleSettings
import org.jetbrains.kotlin.idea.KotlinLanguage
import org.jetbrains.kotlin.idea.core.formatter.KotlinCodeStyleSettings

typealias KotlinCommonCodeStyleSettings = CommonCodeStyleSettings

val CodeStyleSettings.kotlinCommonSettings: KotlinCommonCodeStyleSettings
    get() = getCommonSettings(KotlinLanguage.INSTANCE)

// The remap makes the IntelliJ settings and language the ones of Consulo, which have the typed values.
val CodeStyleSettings.kotlinCustomSettings: KotlinCodeStyleSettings
    get() {
        val settings: Any = this
        val language: Any = KotlinLanguage.INSTANCE
        return KotlinCodeStyleSettings(
            (settings as consulo.language.codeStyle.CodeStyleSettings).getValues(language as consulo.language.Language)
        )
    }

val PsiFile.kotlinCommonSettings: KotlinCommonCodeStyleSettings get() = CodeStyle.getSettings(this).kotlinCommonSettings
val PsiFile.kotlinCustomSettings: KotlinCodeStyleSettings get() = CodeStyle.getSettings(this).kotlinCustomSettings
val PsiFile.rightMarginOrDefault: Int get() = CodeStyle.getSettings(this).getRightMargin(KotlinLanguage.INSTANCE)
