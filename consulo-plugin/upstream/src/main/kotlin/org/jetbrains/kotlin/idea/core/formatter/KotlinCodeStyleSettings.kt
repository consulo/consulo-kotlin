// Replaces formatter/minimal KotlinCodeStyleSettings.java (seeds.txt --replace): the settings are typed properties
// (consulo.kotlin.codeStyle.KotlinCodeStyle), the formatter sees them here, under the names of the upstream fields.
package org.jetbrains.kotlin.idea.core.formatter

import com.intellij.psi.codeStyle.CommonCodeStyleSettings
import consulo.kotlin.codeStyle.KotlinCodeStyle
import consulo.kotlin.codeStyle.KotlinImportEntry
import consulo.language.codeStyle.WrapType
import consulo.language.codeStyle.property.CodeStyleProperty
import consulo.language.codeStyle.property.CodeStyleValues

class KotlinCodeStyleSettings(private val values: CodeStyleValues) {
    val PACKAGES_TO_USE_STAR_IMPORTS: KotlinPackageEntryTable get() = table(KotlinCodeStyle.PACKAGES_TO_USE_STAR_IMPORTS)
    val PACKAGES_IMPORT_LAYOUT: KotlinPackageEntryTable get() = table(KotlinCodeStyle.PACKAGES_IMPORT_LAYOUT)

    val SPACE_AROUND_ELVIS: Boolean get() = values.get(KotlinCodeStyle.SPACE_AROUND_ELVIS)
    val SPACE_AROUND_RANGE: Boolean get() = values.get(KotlinCodeStyle.SPACE_AROUND_RANGE)
    val SPACE_BEFORE_TYPE_COLON: Boolean get() = values.get(KotlinCodeStyle.SPACE_BEFORE_TYPE_COLON)
    val SPACE_AFTER_TYPE_COLON: Boolean get() = values.get(KotlinCodeStyle.SPACE_AFTER_TYPE_COLON)
    val SPACE_BEFORE_EXTEND_COLON: Boolean get() = values.get(KotlinCodeStyle.SPACE_BEFORE_EXTEND_COLON)
    val SPACE_AFTER_EXTEND_COLON: Boolean get() = values.get(KotlinCodeStyle.SPACE_AFTER_EXTEND_COLON)
    val INSERT_WHITESPACES_IN_SIMPLE_ONE_LINE_METHOD: Boolean get() = values.get(KotlinCodeStyle.INSERT_WHITESPACES_IN_SIMPLE_ONE_LINE_METHOD)
    val ALIGN_IN_COLUMNS_CASE_BRANCH: Boolean get() = values.get(KotlinCodeStyle.ALIGN_IN_COLUMNS_CASE_BRANCH)
    val LINE_BREAK_AFTER_MULTILINE_WHEN_ENTRY: Boolean get() = values.get(KotlinCodeStyle.LINE_BREAK_AFTER_MULTILINE_WHEN_ENTRY)
    val INDENT_BEFORE_ARROW_ON_NEW_LINE: Boolean get() = values.get(KotlinCodeStyle.INDENT_BEFORE_ARROW_ON_NEW_LINE)
    val SPACE_AROUND_FUNCTION_TYPE_ARROW: Boolean get() = values.get(KotlinCodeStyle.SPACE_AROUND_FUNCTION_TYPE_ARROW)
    val SPACE_AROUND_WHEN_ARROW: Boolean get() = values.get(KotlinCodeStyle.SPACE_AROUND_WHEN_ARROW)
    val SPACE_BEFORE_LAMBDA_ARROW: Boolean get() = values.get(KotlinCodeStyle.SPACE_BEFORE_LAMBDA_ARROW)
    val SPACE_BEFORE_WHEN_PARENTHESES: Boolean get() = values.get(KotlinCodeStyle.SPACE_BEFORE_WHEN_PARENTHESES)
    val SPACE_AFTER_CONTEXT_PARAMETER_LIST_IN_FUNCTION_TYPE: Boolean get() = values.get(KotlinCodeStyle.SPACE_AFTER_CONTEXT_PARAMETER_LIST_IN_FUNCTION_TYPE)
    val LBRACE_ON_NEXT_LINE: Boolean get() = values.get(KotlinCodeStyle.LBRACE_ON_NEXT_LINE)
    val ENABLE_KDOC_FORMATTING: Boolean get() = values.get(KotlinCodeStyle.ENABLE_KDOC_FORMATTING)
    val KDOC_PRESERVE_LINE_FEEDS: Boolean get() = values.get(KotlinCodeStyle.KDOC_PRESERVE_LINE_FEEDS)
    val NAME_COUNT_TO_USE_STAR_IMPORT: Int get() = values.get(KotlinCodeStyle.NAME_COUNT_TO_USE_STAR_IMPORT)
    val NAME_COUNT_TO_USE_STAR_IMPORT_FOR_MEMBERS: Int get() = values.get(KotlinCodeStyle.NAME_COUNT_TO_USE_STAR_IMPORT_FOR_MEMBERS)
    val IMPORT_NESTED_CLASSES: Boolean get() = values.get(KotlinCodeStyle.IMPORT_NESTED_CLASSES)
    val CONTINUATION_INDENT_IN_PARAMETER_LISTS: Boolean get() = values.get(KotlinCodeStyle.CONTINUATION_INDENT_IN_PARAMETER_LISTS)
    val CONTINUATION_INDENT_IN_CONTEXT_PARAMETER_LISTS: Boolean get() = values.get(KotlinCodeStyle.CONTINUATION_INDENT_IN_CONTEXT_PARAMETER_LISTS)
    val CONTINUATION_INDENT_IN_ARGUMENT_LISTS: Boolean get() = values.get(KotlinCodeStyle.CONTINUATION_INDENT_IN_ARGUMENT_LISTS)
    val CONTINUATION_INDENT_FOR_EXPRESSION_BODIES: Boolean get() = values.get(KotlinCodeStyle.CONTINUATION_INDENT_FOR_EXPRESSION_BODIES)
    val CONTINUATION_INDENT_FOR_CHAINED_CALLS: Boolean get() = values.get(KotlinCodeStyle.CONTINUATION_INDENT_FOR_CHAINED_CALLS)
    val CONTINUATION_INDENT_IN_SUPERTYPE_LISTS: Boolean get() = values.get(KotlinCodeStyle.CONTINUATION_INDENT_IN_SUPERTYPE_LISTS)
    val CONTINUATION_INDENT_IN_IF_CONDITIONS: Boolean get() = values.get(KotlinCodeStyle.CONTINUATION_INDENT_IN_IF_CONDITIONS)
    val CONTINUATION_INDENT_IN_ELVIS: Boolean get() = values.get(KotlinCodeStyle.CONTINUATION_INDENT_IN_ELVIS)
    val BLANK_LINES_AROUND_BLOCK_WHEN_BRANCHES: Int get() = values.get(KotlinCodeStyle.BLANK_LINES_AROUND_BLOCK_WHEN_BRANCHES)
    val WRAP_EXPRESSION_BODY_FUNCTIONS: Int get() = wrap(KotlinCodeStyle.WRAP_EXPRESSION_BODY_FUNCTIONS)
    val WRAP_ELVIS_EXPRESSIONS: Int get() = wrap(KotlinCodeStyle.WRAP_ELVIS_EXPRESSIONS)
    val PROPERTY_CONTEXT_PARAMETERS_WRAP: Int get() = wrap(KotlinCodeStyle.PROPERTY_CONTEXT_PARAMETERS_WRAP)
    val FUNCTION_CONTEXT_PARAMETERS_WRAP: Int get() = wrap(KotlinCodeStyle.FUNCTION_CONTEXT_PARAMETERS_WRAP)
    val IF_RPAREN_ON_NEW_LINE: Boolean get() = values.get(KotlinCodeStyle.IF_RPAREN_ON_NEW_LINE)
    val ALLOW_TRAILING_COMMA: Boolean get() = values.get(KotlinCodeStyle.ALLOW_TRAILING_COMMA)
    val ALLOW_TRAILING_COMMA_ON_CALL_SITE: Boolean get() = values.get(KotlinCodeStyle.ALLOW_TRAILING_COMMA_ON_CALL_SITE)
    val ALLOW_TRAILING_COMMA_TYPE_PARAMETER_LIST: Boolean get() = values.get(KotlinCodeStyle.ALLOW_TRAILING_COMMA_TYPE_PARAMETER_LIST)
    val ALLOW_TRAILING_COMMA_DESTRUCTURING_DECLARATION: Boolean get() = values.get(KotlinCodeStyle.ALLOW_TRAILING_COMMA_DESTRUCTURING_DECLARATION)
    val ALLOW_TRAILING_COMMA_WHEN_ENTRY: Boolean get() = values.get(KotlinCodeStyle.ALLOW_TRAILING_COMMA_WHEN_ENTRY)
    val ALLOW_TRAILING_COMMA_FUNCTION_LITERAL: Boolean get() = values.get(KotlinCodeStyle.ALLOW_TRAILING_COMMA_FUNCTION_LITERAL)
    val ALLOW_TRAILING_COMMA_VALUE_PARAMETER_LIST: Boolean get() = values.get(KotlinCodeStyle.ALLOW_TRAILING_COMMA_VALUE_PARAMETER_LIST)
    val ALLOW_TRAILING_COMMA_CONTEXT_RECEIVER_LIST: Boolean get() = values.get(KotlinCodeStyle.ALLOW_TRAILING_COMMA_CONTEXT_RECEIVER_LIST)
    val ALLOW_TRAILING_COMMA_COLLECTION_LITERAL_EXPRESSION: Boolean get() = values.get(KotlinCodeStyle.ALLOW_TRAILING_COMMA_COLLECTION_LITERAL_EXPRESSION)
    val ALLOW_TRAILING_COMMA_TYPE_ARGUMENT_LIST: Boolean get() = values.get(KotlinCodeStyle.ALLOW_TRAILING_COMMA_TYPE_ARGUMENT_LIST)
    val ALLOW_TRAILING_COMMA_INDICES: Boolean get() = values.get(KotlinCodeStyle.ALLOW_TRAILING_COMMA_INDICES)
    val ALLOW_TRAILING_COMMA_VALUE_ARGUMENT_LIST: Boolean get() = values.get(KotlinCodeStyle.ALLOW_TRAILING_COMMA_VALUE_ARGUMENT_LIST)
    val BLANK_LINES_BEFORE_DECLARATION_WITH_COMMENT_OR_ANNOTATION_ON_SEPARATE_LINE: Int get() = values.get(KotlinCodeStyle.BLANK_LINES_BEFORE_DECLARATION_WITH_COMMENT_OR_ANNOTATION_ON_SEPARATE_LINE)

    private fun wrap(property: CodeStyleProperty<WrapType>): Int = when (values.get(property)) {
        WrapType.NONE -> CommonCodeStyleSettings.DO_NOT_WRAP
        WrapType.NORMAL -> CommonCodeStyleSettings.WRAP_AS_NEEDED
        WrapType.CHOP_DOWN_IF_LONG -> CommonCodeStyleSettings.WRAP_AS_NEEDED or CommonCodeStyleSettings.WRAP_ON_EVERY_ITEM
        else -> CommonCodeStyleSettings.WRAP_ALWAYS
    }

    /** A new one every time, the caller may change it. */
    private fun table(property: CodeStyleProperty<List<KotlinImportEntry>>): KotlinPackageEntryTable =
        KotlinPackageEntryTable(values.get(property).mapTo(mutableListOf()) { entry ->
            when (entry) {
                KotlinImportEntry.ALL_OTHER -> KotlinPackageEntry.ALL_OTHER_IMPORTS_ENTRY
                KotlinImportEntry.ALL_OTHER_ALIASES -> KotlinPackageEntry.ALL_OTHER_ALIAS_IMPORTS_ENTRY
                else -> KotlinPackageEntry(entry.packageName, entry.withSubpackages)
            }
        })
}
