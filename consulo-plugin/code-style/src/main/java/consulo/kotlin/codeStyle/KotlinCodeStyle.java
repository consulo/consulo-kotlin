/*
 * Copyright 2013-2026 consulo.io
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package consulo.kotlin.codeStyle;

import consulo.kotlin.localize.KotlinCodeStyleLocalize;
import consulo.language.codeStyle.WrapType;
import consulo.language.codeStyle.property.CodeStyleChoices;
import consulo.language.codeStyle.property.CodeStylePageType;
import consulo.language.codeStyle.property.CodeStyleProperty;
import consulo.language.codeStyle.property.CodeStylePropertyGroup;
import consulo.language.codeStyle.property.StandardCodeStyle;

import java.util.List;

/**
 * The options of the code style only Kotlin has, their defaults are the ones of the official Kotlin style guide. The names in
 * {@code .editorconfig} are the ones of IntelliJ IDEA.
 *
 * @author VISTALL
 * @since 2026-12-30
 */
public final class KotlinCodeStyle {
    private static final int MAX_BLANK_LINES = 10;
    private static final int NO_STAR_IMPORT = 999;

    public static final CodeStylePropertyGroup GROUP = CodeStylePropertyGroup.create("JetCodeStyleSettings");

    public static final CodeStylePageType IMPORTS = new CodeStylePageType("kotlin.imports", KotlinCodeStyleLocalize.pageImports());

    public static final CodeStylePageType KDOC = new CodeStylePageType("kotlin.kdoc", KotlinCodeStyleLocalize.pageKdoc());

    public static final CodeStylePageType OTHER = new CodeStylePageType("kotlin.other", KotlinCodeStyleLocalize.pageOther());

    // spaces

    public static final CodeStyleProperty<Boolean> SPACE_AROUND_RANGE = GROUP.bool("SPACE_AROUND_RANGE")
        .title(KotlinCodeStyleLocalize.optionSpaceAroundRange())
        .section(StandardCodeStyle.SPACE_AROUND_ASSIGNMENT_OPERATORS.getSection())
        .build();

    public static final CodeStyleProperty<Boolean> SPACE_AROUND_ELVIS = GROUP.bool("SPACE_AROUND_ELVIS")
        .title(KotlinCodeStyleLocalize.optionSpaceAroundElvis())
        .section(StandardCodeStyle.SPACE_AROUND_ASSIGNMENT_OPERATORS.getSection())
        .defaultValue(true)
        .build();

    public static final CodeStyleProperty<Boolean> SPACE_BEFORE_WHEN_PARENTHESES = GROUP.bool("SPACE_BEFORE_WHEN_PARENTHESES")
        .title(KotlinCodeStyleLocalize.optionSpaceBeforeWhenParentheses())
        .section(StandardCodeStyle.SPACE_BEFORE_IF_PARENTHESES.getSection())
        .defaultValue(true)
        .build();

    public static final CodeStyleProperty<Boolean> SPACE_BEFORE_TYPE_COLON = GROUP.bool("SPACE_BEFORE_TYPE_COLON")
        .title(KotlinCodeStyleLocalize.optionSpaceBeforeTypeColon())
        .section(StandardCodeStyle.SPACE_BEFORE_COMMA.getSection())
        .build();

    public static final CodeStyleProperty<Boolean> SPACE_AFTER_TYPE_COLON = GROUP.bool("SPACE_AFTER_TYPE_COLON")
        .title(KotlinCodeStyleLocalize.optionSpaceAfterTypeColon())
        .section(StandardCodeStyle.SPACE_BEFORE_COMMA.getSection())
        .defaultValue(true)
        .build();

    public static final CodeStyleProperty<Boolean> SPACE_BEFORE_EXTEND_COLON = GROUP.bool("SPACE_BEFORE_EXTEND_COLON")
        .title(KotlinCodeStyleLocalize.optionSpaceBeforeExtendColon())
        .section(StandardCodeStyle.SPACE_BEFORE_COMMA.getSection())
        .defaultValue(true)
        .build();

    public static final CodeStyleProperty<Boolean> SPACE_AFTER_EXTEND_COLON = GROUP.bool("SPACE_AFTER_EXTEND_COLON")
        .title(KotlinCodeStyleLocalize.optionSpaceAfterExtendColon())
        .section(StandardCodeStyle.SPACE_BEFORE_COMMA.getSection())
        .defaultValue(true)
        .build();

    public static final CodeStyleProperty<Boolean> INSERT_WHITESPACES_IN_SIMPLE_ONE_LINE_METHOD =
        GROUP.bool("INSERT_WHITESPACES_IN_SIMPLE_ONE_LINE_METHOD")
            .title(KotlinCodeStyleLocalize.optionInsertWhitespacesInSimpleOneLineMethod())
            .section(StandardCodeStyle.SPACE_BEFORE_COMMA.getSection())
            .defaultValue(true)
            .build();

    public static final CodeStyleProperty<Boolean> SPACE_AROUND_FUNCTION_TYPE_ARROW = GROUP.bool("SPACE_AROUND_FUNCTION_TYPE_ARROW")
        .title(KotlinCodeStyleLocalize.optionSpaceAroundFunctionTypeArrow())
        .section(StandardCodeStyle.SPACE_BEFORE_COMMA.getSection())
        .defaultValue(true)
        .build();

    public static final CodeStyleProperty<Boolean> SPACE_AROUND_WHEN_ARROW = GROUP.bool("SPACE_AROUND_WHEN_ARROW")
        .title(KotlinCodeStyleLocalize.optionSpaceAroundWhenArrow())
        .section(StandardCodeStyle.SPACE_BEFORE_COMMA.getSection())
        .defaultValue(true)
        .build();

    public static final CodeStyleProperty<Boolean> SPACE_BEFORE_LAMBDA_ARROW = GROUP.bool("SPACE_BEFORE_LAMBDA_ARROW")
        .title(KotlinCodeStyleLocalize.optionSpaceBeforeLambdaArrow())
        .section(StandardCodeStyle.SPACE_BEFORE_COMMA.getSection())
        .defaultValue(true)
        .build();

    public static final CodeStyleProperty<Boolean> SPACE_AFTER_CONTEXT_PARAMETER_LIST_IN_FUNCTION_TYPE =
        GROUP.bool("SPACE_AFTER_CONTEXT_PARAMETER_LIST_IN_FUNCTION_TYPE")
            .title(KotlinCodeStyleLocalize.optionSpaceAfterContextParameterListInFunctionType())
            .section(StandardCodeStyle.SPACE_BEFORE_COMMA.getSection())
            .defaultValue(true)
            .build();

    // blank lines

    public static final CodeStyleProperty<Integer> BLANK_LINES_AROUND_BLOCK_WHEN_BRANCHES =
        GROUP.integer("BLANK_LINES_AROUND_BLOCK_WHEN_BRANCHES", 0, MAX_BLANK_LINES)
            .title(KotlinCodeStyleLocalize.optionBlankLinesAroundBlockWhenBranches())
            .section(StandardCodeStyle.BLANK_LINES_AFTER_CLASS_HEADER.getSection())
            .build();

    public static final CodeStyleProperty<Integer> BLANK_LINES_BEFORE_DECLARATION_WITH_COMMENT_OR_ANNOTATION_ON_SEPARATE_LINE =
        GROUP.integer("BLANK_LINES_BEFORE_DECLARATION_WITH_COMMENT_OR_ANNOTATION_ON_SEPARATE_LINE", 0, MAX_BLANK_LINES)
            .title(KotlinCodeStyleLocalize.optionBlankLinesBeforeDeclarationWithCommentOrAnnotationOnSeparateLine())
            .section(StandardCodeStyle.BLANK_LINES_AFTER_CLASS_HEADER.getSection())
            .defaultValue(1)
            .build();

    // wrapping

    public static final CodeStyleProperty<WrapType> PROPERTY_CONTEXT_PARAMETERS_WRAP =
        GROUP.choice("PROPERTY_CONTEXT_PARAMETERS_WRAP", CodeStyleChoices.WRAP)
            .title(KotlinCodeStyleLocalize.sectionPropertyContextParameters())
            .section(KotlinCodeStyleLocalize.sectionPropertyContextParameters())
            .defaultValue(WrapType.ALWAYS)
            .build();

    public static final CodeStyleProperty<WrapType> FUNCTION_CONTEXT_PARAMETERS_WRAP =
        GROUP.choice("FUNCTION_CONTEXT_PARAMETERS_WRAP", CodeStyleChoices.WRAP)
            .title(KotlinCodeStyleLocalize.sectionFunctionContextParameters())
            .section(KotlinCodeStyleLocalize.sectionFunctionContextParameters())
            .defaultValue(WrapType.ALWAYS)
            .build();

    public static final CodeStyleProperty<Boolean> CONTINUATION_INDENT_IN_PARAMETER_LISTS =
        GROUP.bool("CONTINUATION_INDENT_IN_PARAMETER_LISTS")
            .title(KotlinCodeStyleLocalize.optionContinuationIndent())
            .section(KotlinCodeStyleLocalize.sectionFunctionDeclarationParameters())
            .build();

    public static final CodeStyleProperty<Boolean> CONTINUATION_INDENT_IN_CONTEXT_PARAMETER_LISTS =
        GROUP.bool("CONTINUATION_INDENT_IN_CONTEXT_PARAMETER_LISTS")
            .title(KotlinCodeStyleLocalize.optionContinuationIndentInContextParameterLists())
            .section(KotlinCodeStyleLocalize.sectionFunctionDeclarationParameters())
            .build();

    public static final CodeStyleProperty<Boolean> CONTINUATION_INDENT_IN_ARGUMENT_LISTS =
        GROUP.bool("CONTINUATION_INDENT_IN_ARGUMENT_LISTS")
            .title(KotlinCodeStyleLocalize.optionContinuationIndent())
            .section(KotlinCodeStyleLocalize.sectionFunctionCallArguments())
            .build();

    public static final CodeStyleProperty<Boolean> CONTINUATION_INDENT_FOR_CHAINED_CALLS =
        GROUP.bool("CONTINUATION_INDENT_FOR_CHAINED_CALLS")
            .title(KotlinCodeStyleLocalize.optionContinuationIndent())
            .section(KotlinCodeStyleLocalize.sectionChainedFunctionCalls())
            .build();

    public static final CodeStyleProperty<Boolean> CONTINUATION_INDENT_IN_SUPERTYPE_LISTS =
        GROUP.bool("CONTINUATION_INDENT_IN_SUPERTYPE_LISTS")
            .title(KotlinCodeStyleLocalize.optionContinuationIndent())
            .section(StandardCodeStyle.EXTENDS_LIST_WRAP.getSection())
            .build();

    public static final CodeStyleProperty<WrapType> WRAP_EXPRESSION_BODY_FUNCTIONS =
        GROUP.choice("WRAP_EXPRESSION_BODY_FUNCTIONS", CodeStyleChoices.WRAP_SINGLE)
            .title(KotlinCodeStyleLocalize.sectionExpressionBodyFunctions())
            .section(KotlinCodeStyleLocalize.sectionExpressionBodyFunctions())
            .defaultValue(WrapType.NORMAL)
            .build();

    public static final CodeStyleProperty<Boolean> CONTINUATION_INDENT_FOR_EXPRESSION_BODIES =
        GROUP.bool("CONTINUATION_INDENT_FOR_EXPRESSION_BODIES")
            .title(KotlinCodeStyleLocalize.optionContinuationIndent())
            .section(KotlinCodeStyleLocalize.sectionExpressionBodyFunctions())
            .build();

    public static final CodeStyleProperty<WrapType> WRAP_ELVIS_EXPRESSIONS =
        GROUP.choice("WRAP_ELVIS_EXPRESSIONS", CodeStyleChoices.WRAP_SINGLE)
            .title(KotlinCodeStyleLocalize.sectionElvisExpressions())
            .section(KotlinCodeStyleLocalize.sectionElvisExpressions())
            .defaultValue(WrapType.NORMAL)
            .build();

    public static final CodeStyleProperty<Boolean> CONTINUATION_INDENT_IN_ELVIS = GROUP.bool("CONTINUATION_INDENT_IN_ELVIS")
        .title(KotlinCodeStyleLocalize.optionContinuationIndent())
        .section(KotlinCodeStyleLocalize.sectionElvisExpressions())
        .build();

    public static final CodeStyleProperty<Boolean> IF_RPAREN_ON_NEW_LINE = GROUP.bool("IF_RPAREN_ON_NEW_LINE")
        .title(StandardCodeStyle.METHOD_PARAMETERS_RPAREN_ON_NEXT_LINE.getTitle())
        .section(StandardCodeStyle.ELSE_ON_NEW_LINE.getSection())
        .defaultValue(true)
        .build();

    public static final CodeStyleProperty<Boolean> CONTINUATION_INDENT_IN_IF_CONDITIONS = GROUP.bool("CONTINUATION_INDENT_IN_IF_CONDITIONS")
        .title(KotlinCodeStyleLocalize.optionContinuationIndentInIfConditions())
        .section(StandardCodeStyle.ELSE_ON_NEW_LINE.getSection())
        .build();

    public static final CodeStyleProperty<Boolean> ALIGN_IN_COLUMNS_CASE_BRANCH = GROUP.bool("ALIGN_IN_COLUMNS_CASE_BRANCH")
        .title(KotlinCodeStyleLocalize.optionAlignInColumnsCaseBranch())
        .section(KotlinCodeStyleLocalize.sectionWhenStatements())
        .build();

    public static final CodeStyleProperty<Boolean> LINE_BREAK_AFTER_MULTILINE_WHEN_ENTRY =
        GROUP.bool("LINE_BREAK_AFTER_MULTILINE_WHEN_ENTRY")
            .title(KotlinCodeStyleLocalize.optionLineBreakAfterMultilineWhenEntry())
            .section(KotlinCodeStyleLocalize.sectionWhenStatements())
            .defaultValue(true)
            .build();

    public static final CodeStyleProperty<Boolean> INDENT_BEFORE_ARROW_ON_NEW_LINE = GROUP.bool("INDENT_BEFORE_ARROW_ON_NEW_LINE")
        .title(KotlinCodeStyleLocalize.optionIndentBeforeArrowOnNewLine())
        .section(KotlinCodeStyleLocalize.sectionWhenStatements())
        .defaultValue(true)
        .build();

    public static final CodeStyleProperty<Boolean> LBRACE_ON_NEXT_LINE = GROUP.bool("LBRACE_ON_NEXT_LINE")
        .title(KotlinCodeStyleLocalize.optionLbraceOnNextLine())
        .section(StandardCodeStyle.BRACE_STYLE.getSection())
        .build();

    // KDoc

    public static final CodeStyleProperty<Boolean> ENABLE_KDOC_FORMATTING = GROUP.bool("ENABLE_KDOC_FORMATTING")
        .title(KotlinCodeStyleLocalize.optionEnableKdocFormatting())
        .defaultValue(true)
        .build();

    /**
     * There is no KDoc without them, so this is no option. Only the actions of the platform ask it.
     */
    public static final CodeStyleProperty<Boolean> KDOC_LEADING_ASTERISKS = GROUP.bool("KDOC_LEADING_ASTERISKS")
        .defaultValue(true)
        .build();

    public static final CodeStyleProperty<Boolean> KDOC_PRESERVE_LINE_FEEDS = GROUP.bool("KDOC_PRESERVE_LINE_FEEDS")
        .title(KotlinCodeStyleLocalize.optionKdocPreserveLineFeeds())
        .section(StandardCodeStyle.WRAP_COMMENTS.getSection())
        .defaultValue(true)
        .enabledWhen(values -> values.get(ENABLE_KDOC_FORMATTING), true, KotlinCodeStyleLocalize.kdocFormattingIsDisabled())
        .build();

    // imports

    public static final CodeStyleProperty<Integer> NAME_COUNT_TO_USE_STAR_IMPORT = starImport("NAME_COUNT_TO_USE_STAR_IMPORT")
        .title(KotlinCodeStyleLocalize.optionNameCountToUseStarImport())
        .section(KotlinCodeStyleLocalize.sectionTopLevelSymbols())
        .defaultValue(5)
        .build();

    public static final CodeStyleProperty<Integer> NAME_COUNT_TO_USE_STAR_IMPORT_FOR_MEMBERS =
        starImport("NAME_COUNT_TO_USE_STAR_IMPORT_FOR_MEMBERS")
            .title(KotlinCodeStyleLocalize.optionNameCountToUseStarImport())
            .section(KotlinCodeStyleLocalize.sectionJavaStaticsAndEnumMembers())
            .defaultValue(3)
            .build();

    public static final CodeStyleProperty<Boolean> IMPORT_NESTED_CLASSES = GROUP.bool("IMPORT_NESTED_CLASSES")
        .title(KotlinCodeStyleLocalize.optionImportNestedClasses())
        .section(KotlinCodeStyleLocalize.sectionOther())
        .build();

    public static final CodeStyleProperty<List<KotlinImportEntry>> PACKAGES_TO_USE_STAR_IMPORTS =
        KotlinImportEntry.list(GROUP, "PACKAGES_TO_USE_STAR_IMPORTS", KotlinImportEntry.DEFAULT_STAR_IMPORTS)
            .title(KotlinCodeStyleLocalize.optionPackagesToUseStarImports())
            .externalName("packages_to_use_import_on_demand")
            .build();

    public static final CodeStyleProperty<List<KotlinImportEntry>> PACKAGES_IMPORT_LAYOUT =
        KotlinImportEntry.list(GROUP, "PACKAGES_IMPORT_LAYOUT", KotlinImportEntry.DEFAULT_LAYOUT)
            .title(KotlinCodeStyleLocalize.optionPackagesImportLayout())
            .externalName("imports_layout")
            .build();

    // trailing commas

    public static final CodeStyleProperty<Boolean> ALLOW_TRAILING_COMMA = GROUP.bool("ALLOW_TRAILING_COMMA")
        .title(KotlinCodeStyleLocalize.optionAllowTrailingComma())
        .section(KotlinCodeStyleLocalize.sectionTrailingComma())
        .build();

    /**
     * Has never been on a page, but it can be set in {@code .editorconfig}.
     */
    public static final CodeStyleProperty<Boolean> ALLOW_TRAILING_COMMA_ON_CALL_SITE = GROUP.bool("ALLOW_TRAILING_COMMA_ON_CALL_SITE")
        .build();

    public static final CodeStyleProperty<Boolean> ALLOW_TRAILING_COMMA_TYPE_PARAMETER_LIST =
        trailingComma("ALLOW_TRAILING_COMMA_TYPE_PARAMETER_LIST")
            .title(KotlinCodeStyleLocalize.optionAllowTrailingCommaTypeParameterList())
            .section(KotlinCodeStyleLocalize.sectionTrailingComma())
            .defaultValue(true)
            .build();

    public static final CodeStyleProperty<Boolean> ALLOW_TRAILING_COMMA_DESTRUCTURING_DECLARATION =
        trailingComma("ALLOW_TRAILING_COMMA_DESTRUCTURING_DECLARATION")
            .title(KotlinCodeStyleLocalize.optionAllowTrailingCommaDestructuringDeclaration())
            .section(KotlinCodeStyleLocalize.sectionTrailingComma())
            .defaultValue(true)
            .build();

    public static final CodeStyleProperty<Boolean> ALLOW_TRAILING_COMMA_WHEN_ENTRY = trailingComma("ALLOW_TRAILING_COMMA_WHEN_ENTRY")
        .title(KotlinCodeStyleLocalize.optionAllowTrailingCommaWhenEntry())
        .section(KotlinCodeStyleLocalize.sectionTrailingComma())
        .defaultValue(true)
        .build();

    public static final CodeStyleProperty<Boolean> ALLOW_TRAILING_COMMA_FUNCTION_LITERAL =
        trailingComma("ALLOW_TRAILING_COMMA_FUNCTION_LITERAL")
            .title(KotlinCodeStyleLocalize.optionAllowTrailingCommaFunctionLiteral())
            .section(KotlinCodeStyleLocalize.sectionTrailingComma())
            .defaultValue(true)
            .build();

    public static final CodeStyleProperty<Boolean> ALLOW_TRAILING_COMMA_VALUE_PARAMETER_LIST =
        trailingComma("ALLOW_TRAILING_COMMA_VALUE_PARAMETER_LIST")
            .title(KotlinCodeStyleLocalize.optionAllowTrailingCommaValueParameterList())
            .section(KotlinCodeStyleLocalize.sectionTrailingComma())
            .defaultValue(true)
            .build();

    public static final CodeStyleProperty<Boolean> ALLOW_TRAILING_COMMA_CONTEXT_RECEIVER_LIST =
        trailingComma("ALLOW_TRAILING_COMMA_CONTEXT_RECEIVER_LIST")
            .title(KotlinCodeStyleLocalize.optionAllowTrailingCommaContextReceiverList())
            .section(KotlinCodeStyleLocalize.sectionTrailingComma())
            .defaultValue(true)
            .build();

    public static final CodeStyleProperty<Boolean> ALLOW_TRAILING_COMMA_COLLECTION_LITERAL_EXPRESSION =
        trailingComma("ALLOW_TRAILING_COMMA_COLLECTION_LITERAL_EXPRESSION")
            .title(KotlinCodeStyleLocalize.optionAllowTrailingCommaCollectionLiteralExpression())
            .section(KotlinCodeStyleLocalize.sectionTrailingComma())
            .build();

    public static final CodeStyleProperty<Boolean> ALLOW_TRAILING_COMMA_TYPE_ARGUMENT_LIST =
        trailingComma("ALLOW_TRAILING_COMMA_TYPE_ARGUMENT_LIST")
            .title(KotlinCodeStyleLocalize.optionAllowTrailingCommaTypeArgumentList())
            .section(KotlinCodeStyleLocalize.sectionTrailingComma())
            .build();

    public static final CodeStyleProperty<Boolean> ALLOW_TRAILING_COMMA_INDICES = trailingComma("ALLOW_TRAILING_COMMA_INDICES")
        .title(KotlinCodeStyleLocalize.optionAllowTrailingCommaIndices())
        .section(KotlinCodeStyleLocalize.sectionTrailingComma())
        .build();

    public static final CodeStyleProperty<Boolean> ALLOW_TRAILING_COMMA_VALUE_ARGUMENT_LIST =
        trailingComma("ALLOW_TRAILING_COMMA_VALUE_ARGUMENT_LIST")
            .title(KotlinCodeStyleLocalize.optionAllowTrailingCommaValueArgumentList())
            .section(KotlinCodeStyleLocalize.sectionTrailingComma())
            .build();

    private KotlinCodeStyle() {
    }

    /**
     * Older versions had the biggest number for "never", it does not fit a field.
     */
    private static CodeStyleProperty.Builder<Integer> starImport(String name) {
        return GROUP.integer(name, 1, NO_STAR_IMPORT).oldText(String.valueOf(Integer.MAX_VALUE), NO_STAR_IMPORT);
    }

    private static CodeStyleProperty.Builder<Boolean> trailingComma(String name) {
        return GROUP.bool(name).enabledWhen(
            values -> values.get(ALLOW_TRAILING_COMMA),
            false,
            KotlinCodeStyleLocalize.trailingCommaIsDisabled()
        );
    }
}
