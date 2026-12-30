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
package consulo.kotlin.impl.codeStyle;

import consulo.annotation.component.ExtensionImpl;
import consulo.kotlin.codeStyle.KotlinCodeStyle;
import consulo.kotlin.compiler.idea.KotlinFileType;
import consulo.kotlin.compiler.idea.KotlinLanguage;
import consulo.kotlin.localize.KotlinCodeStyleLocalize;
import consulo.language.Language;
import consulo.language.codeStyle.WrapType;
import consulo.language.codeStyle.property.CodeStyleDescription;
import consulo.language.codeStyle.property.CodeStylePage;
import consulo.language.codeStyle.property.LanguageCodeStyleProvider;
import consulo.language.codeStyle.property.StandardCodeStyle;
import consulo.language.codeStyle.property.StandardCodeStylePages;
import consulo.language.codeStyle.property.StandardIndents;
import consulo.localize.LocalizeValue;

import java.util.List;

/**
 * The code style of Kotlin. All defaults are the ones of the official Kotlin style guide.
 *
 * @author VISTALL
 * @since 2026-12-30
 */
@ExtensionImpl
public class KotlinCodeStyleProvider implements LanguageCodeStyleProvider {
    @Override
    public Language getLanguage() {
        return KotlinLanguage.INSTANCE;
    }

    @Override
    public void describe(CodeStyleDescription description) {
        description.group(KotlinCodeStyle.GROUP);
        description.defaults()
            .set(StandardCodeStyle.CALL_PARAMETERS_WRAP, WrapType.CHOP_DOWN_IF_LONG)
            .set(StandardCodeStyle.CALL_PARAMETERS_LPAREN_ON_NEXT_LINE, true)
            .set(StandardCodeStyle.CALL_PARAMETERS_RPAREN_ON_NEXT_LINE, true)
            .set(StandardCodeStyle.METHOD_PARAMETERS_WRAP, WrapType.CHOP_DOWN_IF_LONG)
            .set(StandardCodeStyle.METHOD_PARAMETERS_LPAREN_ON_NEXT_LINE, true)
            .set(StandardCodeStyle.METHOD_PARAMETERS_RPAREN_ON_NEXT_LINE, true)
            .set(StandardCodeStyle.EXTENDS_LIST_WRAP, WrapType.NORMAL)
            .set(StandardCodeStyle.METHOD_CALL_CHAIN_WRAP, WrapType.NORMAL)
            .set(StandardCodeStyle.ASSIGNMENT_WRAP, WrapType.NORMAL);

        description.fixed(KotlinCodeStyle.KDOC_LEADING_ASTERISKS, true);
        // no tag is ever removed for being empty
        description.docComments(KotlinCodeStyle.ENABLE_KDOC_FORMATTING, KotlinCodeStyle.KDOC_LEADING_ASTERISKS, List.of());

        description.indents(StandardIndents.SMART);
        description.page(StandardCodeStylePages.INDENTS).sample(KotlinCodeStyleLocalize.codestyleGeneral(), KotlinFileType.INSTANCE);

        describeSpaces(description);
        describeWrapping(description);
        describeBlankLines(description);
        describeImports(description);
        describeKDoc(description);

        description.page(StandardCodeStylePages.CODE_GENERATION).add(
            StandardCodeStyle.LINE_COMMENT_AT_FIRST_COLUMN,
            StandardCodeStyle.LINE_COMMENT_ADD_SPACE,
            StandardCodeStyle.BLOCK_COMMENT_AT_FIRST_COLUMN
        );

        describeOther(description);
    }

    private static void describeSpaces(CodeStyleDescription description) {
        description.page(StandardCodeStylePages.SPACES)
            .sample(KotlinCodeStyleLocalize.codestyleGeneral(), KotlinFileType.INSTANCE)
            .add(
                StandardCodeStyle.SPACE_BEFORE_IF_PARENTHESES,
                StandardCodeStyle.SPACE_BEFORE_WHILE_PARENTHESES,
                StandardCodeStyle.SPACE_BEFORE_FOR_PARENTHESES,
                StandardCodeStyle.SPACE_BEFORE_CATCH_PARENTHESES,
                KotlinCodeStyle.SPACE_BEFORE_WHEN_PARENTHESES,
                StandardCodeStyle.SPACE_AROUND_ASSIGNMENT_OPERATORS,
                StandardCodeStyle.SPACE_AROUND_LOGICAL_OPERATORS,
                StandardCodeStyle.SPACE_AROUND_EQUALITY_OPERATORS,
                StandardCodeStyle.SPACE_AROUND_RELATIONAL_OPERATORS,
                StandardCodeStyle.SPACE_AROUND_ADDITIVE_OPERATORS,
                StandardCodeStyle.SPACE_AROUND_MULTIPLICATIVE_OPERATORS,
                StandardCodeStyle.SPACE_AROUND_UNARY_OPERATOR,
                KotlinCodeStyle.SPACE_AROUND_RANGE,
                KotlinCodeStyle.SPACE_AROUND_ELVIS,
                StandardCodeStyle.SPACE_BEFORE_COMMA,
                StandardCodeStyle.SPACE_AFTER_COMMA,
                KotlinCodeStyle.SPACE_BEFORE_TYPE_COLON,
                KotlinCodeStyle.SPACE_AFTER_TYPE_COLON,
                KotlinCodeStyle.SPACE_BEFORE_EXTEND_COLON,
                KotlinCodeStyle.SPACE_AFTER_EXTEND_COLON,
                KotlinCodeStyle.INSERT_WHITESPACES_IN_SIMPLE_ONE_LINE_METHOD,
                KotlinCodeStyle.SPACE_AROUND_FUNCTION_TYPE_ARROW,
                KotlinCodeStyle.SPACE_AROUND_WHEN_ARROW,
                KotlinCodeStyle.SPACE_BEFORE_LAMBDA_ARROW,
                KotlinCodeStyle.SPACE_AFTER_CONTEXT_PARAMETER_LIST_IN_FUNCTION_TYPE
            );
    }

    private static void describeWrapping(CodeStyleDescription description) {
        CodeStylePage page = description.page(StandardCodeStylePages.WRAPPING)
            .sample(KotlinCodeStyleLocalize.codestyleWrapping(), KotlinFileType.INSTANCE)
            .add(
                StandardCodeStyle.RIGHT_MARGIN,
                StandardCodeStyle.WRAP_ON_TYPING,
                StandardCodeStyle.KEEP_LINE_BREAKS,
                StandardCodeStyle.KEEP_FIRST_COLUMN_COMMENT,
                KotlinCodeStyle.LBRACE_ON_NEXT_LINE,
                StandardCodeStyle.EXTENDS_LIST_WRAP,
                StandardCodeStyle.ALIGN_MULTILINE_EXTENDS_LIST,
                KotlinCodeStyle.CONTINUATION_INDENT_IN_SUPERTYPE_LISTS
            );

        LocalizeValue parameters = KotlinCodeStyleLocalize.sectionFunctionDeclarationParameters();
        page.section(parameters)
            .add(StandardCodeStyle.METHOD_PARAMETERS_WRAP, parameters)
            .add(StandardCodeStyle.ALIGN_MULTILINE_PARAMETERS)
            .add(StandardCodeStyle.METHOD_PARAMETERS_LPAREN_ON_NEXT_LINE)
            .add(StandardCodeStyle.METHOD_PARAMETERS_RPAREN_ON_NEXT_LINE)
            .add(KotlinCodeStyle.CONTINUATION_INDENT_IN_PARAMETER_LISTS)
            .add(KotlinCodeStyle.CONTINUATION_INDENT_IN_CONTEXT_PARAMETER_LISTS);

        LocalizeValue arguments = KotlinCodeStyleLocalize.sectionFunctionCallArguments();
        page.section(arguments)
            .add(StandardCodeStyle.CALL_PARAMETERS_WRAP, arguments)
            .add(StandardCodeStyle.ALIGN_MULTILINE_PARAMETERS_IN_CALLS)
            .add(StandardCodeStyle.CALL_PARAMETERS_LPAREN_ON_NEXT_LINE)
            .add(StandardCodeStyle.CALL_PARAMETERS_RPAREN_ON_NEXT_LINE)
            .add(KotlinCodeStyle.CONTINUATION_INDENT_IN_ARGUMENT_LISTS);

        page.section(KotlinCodeStyleLocalize.sectionFunctionParentheses())
            .add(StandardCodeStyle.ALIGN_MULTILINE_METHOD_BRACKETS);

        LocalizeValue calls = KotlinCodeStyleLocalize.sectionChainedFunctionCalls();
        page.section(calls)
            .add(StandardCodeStyle.METHOD_CALL_CHAIN_WRAP, calls)
            .add(StandardCodeStyle.WRAP_FIRST_METHOD_IN_CALL_CHAIN)
            .add(KotlinCodeStyle.CONTINUATION_INDENT_FOR_CHAINED_CALLS);

        page.add(
            StandardCodeStyle.ELSE_ON_NEW_LINE,
            KotlinCodeStyle.IF_RPAREN_ON_NEW_LINE,
            KotlinCodeStyle.CONTINUATION_INDENT_IN_IF_CONDITIONS,
            StandardCodeStyle.WHILE_ON_NEW_LINE,
            KotlinCodeStyle.ALIGN_IN_COLUMNS_CASE_BRANCH,
            KotlinCodeStyle.LINE_BREAK_AFTER_MULTILINE_WHEN_ENTRY,
            KotlinCodeStyle.INDENT_BEFORE_ARROW_ON_NEW_LINE,
            StandardCodeStyle.CATCH_ON_NEW_LINE,
            StandardCodeStyle.FINALLY_ON_NEW_LINE,
            StandardCodeStyle.ALIGN_MULTILINE_BINARY_OPERATION,
            StandardCodeStyle.ASSIGNMENT_WRAP,
            StandardCodeStyle.ENUM_CONSTANTS_WRAP,
            KotlinCodeStyle.WRAP_EXPRESSION_BODY_FUNCTIONS,
            KotlinCodeStyle.CONTINUATION_INDENT_FOR_EXPRESSION_BODIES,
            KotlinCodeStyle.WRAP_ELVIS_EXPRESSIONS,
            KotlinCodeStyle.CONTINUATION_INDENT_IN_ELVIS,
            StandardCodeStyle.CLASS_ANNOTATION_WRAP
        );

        LocalizeValue functionAnnotations = KotlinCodeStyleLocalize.sectionFunctionAnnotations();
        page.section(functionAnnotations).add(StandardCodeStyle.METHOD_ANNOTATION_WRAP, functionAnnotations);
        LocalizeValue propertyAnnotations = KotlinCodeStyleLocalize.sectionPropertyAnnotations();
        page.section(propertyAnnotations).add(StandardCodeStyle.FIELD_ANNOTATION_WRAP, propertyAnnotations);
        page.add(
            StandardCodeStyle.PARAMETER_ANNOTATION_WRAP,
            StandardCodeStyle.VARIABLE_ANNOTATION_WRAP,
            KotlinCodeStyle.PROPERTY_CONTEXT_PARAMETERS_WRAP,
            KotlinCodeStyle.FUNCTION_CONTEXT_PARAMETERS_WRAP
        );
    }

    private static void describeBlankLines(CodeStyleDescription description) {
        description.page(StandardCodeStylePages.BLANK_LINES)
            .sample(KotlinCodeStyleLocalize.codestyleBlanklines(), KotlinFileType.INSTANCE)
            .add(
                StandardCodeStyle.KEEP_BLANK_LINES_IN_DECLARATIONS,
                StandardCodeStyle.KEEP_BLANK_LINES_IN_CODE,
                StandardCodeStyle.KEEP_BLANK_LINES_BEFORE_RBRACE,
                StandardCodeStyle.BLANK_LINES_AFTER_CLASS_HEADER,
                KotlinCodeStyle.BLANK_LINES_AROUND_BLOCK_WHEN_BRANCHES,
                KotlinCodeStyle.BLANK_LINES_BEFORE_DECLARATION_WITH_COMMENT_OR_ANNOTATION_ON_SEPARATE_LINE
            );
    }

    private static void describeImports(CodeStyleDescription description) {
        CodeStylePage page = description.page(KotlinCodeStyle.IMPORTS).add(
            KotlinCodeStyle.NAME_COUNT_TO_USE_STAR_IMPORT,
            KotlinCodeStyle.NAME_COUNT_TO_USE_STAR_IMPORT_FOR_MEMBERS,
            KotlinCodeStyle.IMPORT_NESTED_CLASSES
        );
        page.section(KotlinCodeStyle.IMPORT_NESTED_CLASSES.getSection())
            .add(
                KotlinCodeStyle.PACKAGES_TO_USE_STAR_IMPORTS,
                onChange -> new KotlinImportListField(KotlinCodeStyle.PACKAGES_TO_USE_STAR_IMPORTS.getTitle(), false, onChange)
            )
            .add(
                KotlinCodeStyle.PACKAGES_IMPORT_LAYOUT,
                onChange -> new KotlinImportListField(KotlinCodeStyle.PACKAGES_IMPORT_LAYOUT.getTitle(), true, onChange)
            );
    }

    private static void describeKDoc(CodeStyleDescription description) {
        description.page(KotlinCodeStyle.KDOC)
            .sample(KotlinCodeStyleLocalize.codestyleKdoc(), KotlinFileType.INSTANCE)
            .sampleRightMargin(47)
            .section(LocalizeValue.empty())
            .add(KotlinCodeStyle.ENABLE_KDOC_FORMATTING)
            .add(StandardCodeStyle.WRAP_COMMENTS, KotlinCodeStyleLocalize.optionWrapComments())
            .add(KotlinCodeStyle.KDOC_PRESERVE_LINE_FEEDS);
    }

    private static void describeOther(CodeStyleDescription description) {
        description.page(KotlinCodeStyle.OTHER)
            .section(KotlinCodeStyleLocalize.sectionTrailingComma())
            .add(KotlinCodeStyle.ALLOW_TRAILING_COMMA)
            .child(KotlinCodeStyle.ALLOW_TRAILING_COMMA_TYPE_PARAMETER_LIST)
            .child(KotlinCodeStyle.ALLOW_TRAILING_COMMA_DESTRUCTURING_DECLARATION)
            .child(KotlinCodeStyle.ALLOW_TRAILING_COMMA_WHEN_ENTRY)
            .child(KotlinCodeStyle.ALLOW_TRAILING_COMMA_FUNCTION_LITERAL)
            .child(KotlinCodeStyle.ALLOW_TRAILING_COMMA_VALUE_PARAMETER_LIST)
            .child(KotlinCodeStyle.ALLOW_TRAILING_COMMA_CONTEXT_RECEIVER_LIST)
            .child(KotlinCodeStyle.ALLOW_TRAILING_COMMA_COLLECTION_LITERAL_EXPRESSION)
            .child(KotlinCodeStyle.ALLOW_TRAILING_COMMA_TYPE_ARGUMENT_LIST)
            .child(KotlinCodeStyle.ALLOW_TRAILING_COMMA_INDICES)
            .child(KotlinCodeStyle.ALLOW_TRAILING_COMMA_VALUE_ARGUMENT_LIST);
    }
}
