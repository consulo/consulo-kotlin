// KotlinSpacingBuilderUtilImpl (KotlinBlock.kt) extends DependantSpacingImpl, which is internal in Consulo and not visible to a plugin.
// The remap sends the calls of KotlinSpacingBuilderUtil.createLineFeedDependentSpacing here (consulo-plugin/remap/remap.xml).
@file:JvmName("ConsuloSpacing")

package org.jetbrains.kotlin.idea.formatter

import com.intellij.formatting.DependentSpacingRule
import com.intellij.formatting.Spacing
import com.intellij.openapi.util.TextRange

@Suppress("unused", "UnusedReceiverParameter", "EXTENSION_SHADOWED_BY_MEMBER")
fun KotlinSpacingBuilderUtil.createLineFeedDependentSpacing(
    minSpaces: Int,
    maxSpaces: Int,
    minimumLineFeeds: Int,
    keepLineBreaks: Boolean,
    keepBlankLines: Int,
    dependency: TextRange,
    rule: DependentSpacingRule,
): Spacing {
    val range: Any = dependency
    val consuloRule: Any = rule
    val spacing: Any = consulo.language.codeStyle.Spacing.createDependentLFSpacing(
        minSpaces,
        maxSpaces,
        minimumLineFeeds,
        range as consulo.document.util.TextRange,
        keepLineBreaks,
        keepBlankLines,
        consuloRule as consulo.language.codeStyle.DependentSpacingRule
    )
    return spacing as Spacing
}
