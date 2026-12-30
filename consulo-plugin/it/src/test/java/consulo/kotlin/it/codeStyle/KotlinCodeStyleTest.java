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
package consulo.kotlin.it.codeStyle;

import consulo.application.ReadAction;
import consulo.application.WriteAction;
import consulo.application.internal.TransferredWriteActionService;
import consulo.it.CodeInsightTestFixture;
import consulo.it.HeadlessProjectExtension;
import consulo.kotlin.codeStyle.KotlinCodeStyle;
import consulo.kotlin.codeStyle.KotlinImportEntry;
import consulo.kotlin.compiler.idea.KotlinLanguage;
import consulo.language.codeStyle.CodeStyleManager;
import consulo.language.codeStyle.CodeStyleSettings;
import consulo.language.codeStyle.CodeStyleSettingsManager;
import consulo.language.codeStyle.DocCommentSettings;
import consulo.language.codeStyle.WrapType;
import consulo.language.codeStyle.internal.state.CodeStyleSchemeState;
import consulo.language.codeStyle.internal.state.CodeStyleXml;
import consulo.language.codeStyle.property.CodeStyleDescription;
import consulo.language.codeStyle.property.CodeStylePage;
import consulo.language.codeStyle.property.CodeStyleProperty;
import consulo.language.codeStyle.property.CodeStyleValues;
import consulo.language.codeStyle.property.StandardCodeStyle;
import consulo.language.psi.PsiDocumentManager;
import consulo.language.psi.PsiFile;
import consulo.project.Project;
import consulo.undoRedo.CommandProcessor;
import consulo.util.jdom.JDOMUtil;
import org.jetbrains.kotlin.psi.KtFile;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The code style of Kotlin, from the saved state to the formatted text. The expected texts were made by the settings before the
 * properties.
 *
 * @author VISTALL
 * @since 2026-12-30
 */
@ExtendWith(HeadlessProjectExtension.class)
public class KotlinCodeStyleTest {
    private static final List<String> SAMPLES = List.of("general", "wrapping", "blankLines", "kdoc");

    /**
     * As the versions before the properties have written it.
     */
    private static final String OLD_XML = """
        <value version="173">
          <JetCodeStyleSettings>
            <option name="PACKAGES_TO_USE_STAR_IMPORTS">
              <value />
            </option>
            <option name="PACKAGES_IMPORT_LAYOUT">
              <value>
                <package name="java" alias="false" withSubpackages="false" />
                <package name="" alias="false" withSubpackages="true" />
                <package name="com.example" alias="false" withSubpackages="true" />
                <package name="" alias="true" withSubpackages="true" />
              </value>
            </option>
            <option name="SPACE_AROUND_RANGE" value="true" />
            <option name="NAME_COUNT_TO_USE_STAR_IMPORT" value="2147483647" />
            <option name="NAME_COUNT_TO_USE_STAR_IMPORT_FOR_MEMBERS" value="7" />
            <option name="WRAP_ELVIS_EXPRESSIONS" value="0" />
            <option name="PROPERTY_CONTEXT_PARAMETERS_WRAP" value="5" />
            <option name="ALLOW_TRAILING_COMMA" value="true" />
            <option name="OF_A_NEWER_VERSION" value="x" />
          </JetCodeStyleSettings>
          <codeStyleSettings language="kotlin">
            <option name="KEEP_BLANK_LINES_IN_CODE" value="1" />
            <option name="CALL_PARAMETERS_WRAP" value="0" />
            <indentOptions>
              <option name="INDENT_SIZE" value="2" />
            </indentOptions>
          </codeStyleSettings>
        </value>
        """;

    @Test
    public void oldSettingsAreRead() throws Exception {
        CodeStyleSettings settings = load(OLD_XML);
        CodeStyleValues values = values(settings);
        assertThat(values.get(KotlinCodeStyle.PACKAGES_TO_USE_STAR_IMPORTS)).as("made empty").isEmpty();
        assertThat(values.get(KotlinCodeStyle.PACKAGES_IMPORT_LAYOUT)).containsExactly(
            new KotlinImportEntry("java", false),
            KotlinImportEntry.ALL_OTHER,
            new KotlinImportEntry("com.example", true),
            KotlinImportEntry.ALL_OTHER_ALIASES
        );
        assertThat(values.get(KotlinCodeStyle.SPACE_AROUND_RANGE)).isTrue();
        assertThat(values.get(KotlinCodeStyle.NAME_COUNT_TO_USE_STAR_IMPORT)).as("never").isEqualTo(999);
        assertThat(values.get(KotlinCodeStyle.NAME_COUNT_TO_USE_STAR_IMPORT_FOR_MEMBERS)).isEqualTo(7);
        assertThat(values.get(KotlinCodeStyle.WRAP_ELVIS_EXPRESSIONS)).isEqualTo(WrapType.NONE);
        assertThat(values.get(KotlinCodeStyle.PROPERTY_CONTEXT_PARAMETERS_WRAP)).isEqualTo(WrapType.CHOP_DOWN_IF_LONG);
        assertThat(values.get(KotlinCodeStyle.ALLOW_TRAILING_COMMA_WHEN_ENTRY)).isTrue();
        assertThat(values.get(StandardCodeStyle.KEEP_BLANK_LINES_IN_CODE)).isEqualTo(1);
        assertThat(values.get(StandardCodeStyle.CALL_PARAMETERS_WRAP)).isEqualTo(WrapType.NONE);
        assertThat(values.get(StandardCodeStyle.INDENT_SIZE)).isEqualTo(2);
        assertThat(settings.getCommonSettings(KotlinLanguage.INSTANCE).CALL_PARAMETERS_WRAP).isZero();
    }

    @Test
    public void stateIsReadBack() throws Exception {
        CodeStyleSettings settings = load(OLD_XML);
        CodeStyleSchemeState state = settings.getState();
        assertThat(state.getGroup("JetCodeStyleSettings"))
            .containsEntry("PACKAGES_TO_USE_STAR_IMPORTS", "")
            .containsEntry("PACKAGES_IMPORT_LAYOUT", "java.*,*,com.example.**,^")
            .containsEntry("OF_A_NEWER_VERSION", "x");
        assertThat(state.xml).as("nothing is left as xml").isNull();

        CodeStyleSettings again = new CodeStyleSettings();
        again.loadState(state);
        assertThat(again.getState()).isEqualTo(state);
        assertThat(again).isEqualTo(settings);
    }

    @Test
    public void nothingIsWrittenForDefaults() {
        CodeStyleSchemeState state = new CodeStyleSettings().getState();
        assertThat(state.getGroup("JetCodeStyleSettings")).isNull();
        assertThat(state.getLanguage(KotlinLanguage.INSTANCE.getID())).isNull();
    }

    /**
     * A project shared with IntelliJ IDEA has these in its {@code .editorconfig}.
     */
    @Test
    public void namesOfIntellijIdea() {
        CodeStyleDescription description = CodeStyleDescription.forLanguage(KotlinLanguage.INSTANCE);
        assertThat(description.getExternalId()).isEqualTo("kotlin");
        assertExternalName(description, "imports_layout", KotlinCodeStyle.PACKAGES_IMPORT_LAYOUT);
        assertExternalName(description, "packages_to_use_import_on_demand", KotlinCodeStyle.PACKAGES_TO_USE_STAR_IMPORTS);
        assertExternalName(description, "name_count_to_use_star_import", KotlinCodeStyle.NAME_COUNT_TO_USE_STAR_IMPORT);
        assertExternalName(description, "spaces_around_elvis", KotlinCodeStyle.SPACE_AROUND_ELVIS);
        assertExternalName(description, "allow_trailing_comma_on_call_site", KotlinCodeStyle.ALLOW_TRAILING_COMMA_ON_CALL_SITE);

        CodeStyleProperty<List<KotlinImportEntry>> layout = KotlinCodeStyle.PACKAGES_IMPORT_LAYOUT;
        assertThat(layout.toText(layout.getDefaultValue())).isEqualTo("*,java.**,javax.**,kotlin.**,^");
        assertThat(layout.fromText("*, java.**,javax.**,kotlin.**,^")).isEqualTo(layout.getDefaultValue());
    }

    private static void assertExternalName(CodeStyleDescription description, String name, CodeStyleProperty<?> property) {
        assertThat(description.findByExternalName(name)).as(name).isSameAs(property);
    }

    /**
     * Every option is on one page, and has a text there.
     */
    @Test
    public void pagesAreComplete() {
        CodeStyleDescription description = CodeStyleDescription.forLanguage(KotlinLanguage.INSTANCE);
        Set<CodeStyleProperty<?>> shown = new HashSet<>();
        for (CodeStylePage page : description.getPages()) {
            for (CodeStylePage.Section section : page.getSections()) {
                for (CodeStylePage.Row<?> row : section.getRows()) {
                    assertThat(shown.add(row.property())).as(row.property().toString()).isTrue();
                    assertThat(row.title().get()).as(row.property().toString()).isNotBlank();
                }
            }
        }
        assertThat(KotlinCodeStyle.GROUP.getProperties()).filteredOn(property -> !shown.contains(property))
            .containsExactlyInAnyOrder(KotlinCodeStyle.KDOC_LEADING_ASTERISKS, KotlinCodeStyle.ALLOW_TRAILING_COMMA_ON_CALL_SITE);
    }

    @Test
    public void docComments() {
        CodeStyleSettings settings = new CodeStyleSettings();
        CodeStyleValues values = values(settings);
        DocCommentSettings docComments = CodeStyleDescription.forLanguage(KotlinLanguage.INSTANCE).getDocCommentSettings(values);
        assertThat(docComments.isDocFormattingEnabled()).isTrue();
        assertThat(docComments.isLeadingAsteriskEnabled()).isTrue();
        assertThat(docComments.isRemoveEmptyTags()).isFalse();
        values.set(KotlinCodeStyle.ENABLE_KDOC_FORMATTING, false);
        assertThat(docComments.isDocFormattingEnabled()).isFalse();
    }

    @Test
    public void officialStyleIsTheDefault(CodeInsightTestFixture fixture) throws Exception {
        for (String sample : SAMPLES) {
            assertFormatted(fixture, sample, "official", settings -> {
            });
        }
    }

    @Test
    public void rightMargin(CodeInsightTestFixture fixture) throws Exception {
        for (String sample : SAMPLES) {
            assertFormatted(fixture, sample, "narrow", values -> values.set(StandardCodeStyle.RIGHT_MARGIN, 47));
        }
    }

    /**
     * The old style guide of the IDE, all of it differs from the defaults.
     */
    @Test
    public void ownOptionsReachTheFormatter(CodeInsightTestFixture fixture) throws Exception {
        for (String sample : SAMPLES) {
            assertFormatted(fixture, sample, "obsolete", values -> {
                values.set(KotlinCodeStyle.CONTINUATION_INDENT_IN_PARAMETER_LISTS, true);
                values.set(KotlinCodeStyle.CONTINUATION_INDENT_IN_ARGUMENT_LISTS, true);
                values.set(KotlinCodeStyle.CONTINUATION_INDENT_FOR_EXPRESSION_BODIES, true);
                values.set(KotlinCodeStyle.CONTINUATION_INDENT_FOR_CHAINED_CALLS, true);
                values.set(KotlinCodeStyle.CONTINUATION_INDENT_IN_SUPERTYPE_LISTS, true);
                values.set(KotlinCodeStyle.CONTINUATION_INDENT_IN_IF_CONDITIONS, true);
                values.set(KotlinCodeStyle.CONTINUATION_INDENT_IN_ELVIS, true);
                values.set(KotlinCodeStyle.WRAP_EXPRESSION_BODY_FUNCTIONS, WrapType.NONE);
                values.set(KotlinCodeStyle.IF_RPAREN_ON_NEW_LINE, false);
                values.set(StandardCodeStyle.CALL_PARAMETERS_WRAP, WrapType.NONE);
                values.set(StandardCodeStyle.CALL_PARAMETERS_LPAREN_ON_NEXT_LINE, false);
                values.set(StandardCodeStyle.CALL_PARAMETERS_RPAREN_ON_NEXT_LINE, false);
                values.set(StandardCodeStyle.METHOD_PARAMETERS_WRAP, WrapType.NONE);
                values.set(StandardCodeStyle.METHOD_PARAMETERS_LPAREN_ON_NEXT_LINE, false);
                values.set(StandardCodeStyle.METHOD_PARAMETERS_RPAREN_ON_NEXT_LINE, false);
                values.set(StandardCodeStyle.EXTENDS_LIST_WRAP, WrapType.NONE);
                values.set(StandardCodeStyle.METHOD_CALL_CHAIN_WRAP, WrapType.NONE);
                values.set(StandardCodeStyle.ASSIGNMENT_WRAP, WrapType.NONE);
            });
        }
    }

    @Test
    public void changedOptions(CodeInsightTestFixture fixture) throws Exception {
        String text = """
            fun dune(o: Any?) {
                for (i in 1..2) {
                    println(o ?: i)
                }
                when (o) {
                    1 -> 2
                }
            }
            """;
        assertThat(format(fixture, text, values -> {
        })).isEqualTo(text);
        assertThat(format(fixture, text, values -> {
            values.set(KotlinCodeStyle.SPACE_AROUND_RANGE, true);
            values.set(KotlinCodeStyle.SPACE_AROUND_ELVIS, false);
            values.set(KotlinCodeStyle.SPACE_BEFORE_WHEN_PARENTHESES, false);
            values.set(KotlinCodeStyle.SPACE_AFTER_TYPE_COLON, false);
            values.set(StandardCodeStyle.INDENT_SIZE, 2);
        })).isEqualTo("fun dune(o:Any?) {\n  for (i in 1 .. 2) {\n    println(o?:i)\n  }\n  when(o) {\n    1 -> 2\n  }\n}\n");
    }

    @Test
    public void trailingCommas(CodeInsightTestFixture fixture) throws Exception {
        String text = "enum class Dune {\n    SAND,\n    WATER\n}\n\nfun dune(\n    width: Int,\n    height: Int\n) {\n}\n";
        assertThat(format(fixture, text, values -> values.set(KotlinCodeStyle.ALLOW_TRAILING_COMMA_VALUE_PARAMETER_LIST, true)))
            .as("the option for all of them is off")
            .isEqualTo(text);
    }

    private static void assertFormatted(
        CodeInsightTestFixture fixture,
        String sample,
        String style,
        Consumer<CodeStyleValues> settings
    ) throws Exception {
        assertThat(format(fixture, read(sample), settings)).as(sample + " " + style).isEqualTo(read(sample + "." + style));
    }

    private static String read(String name) throws IOException {
        try (InputStream stream = KotlinCodeStyleTest.class.getResourceAsStream("/codeStyle/" + name + ".txt")) {
            assertThat(stream).as(name).isNotNull();
            return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static CodeStyleValues values(CodeStyleSettings settings) {
        return settings.getValues(KotlinLanguage.INSTANCE);
    }

    private static CodeStyleSettings load(String xml) throws Exception {
        CodeStyleSettings settings = new CodeStyleSettings();
        settings.loadState(CodeStyleXml.readScheme(JDOMUtil.load(new StringReader(xml))));
        return settings;
    }

    private static String format(CodeInsightTestFixture fixture, String text, Consumer<CodeStyleValues> settings) throws Exception {
        PsiFile file = fixture.addFileToProject("src/Dune" + System.nanoTime() + ".kt", text);
        assertThat(file).isInstanceOf(KtFile.class);
        Project project = file.getProject();
        CodeStyleSettings temporary = new CodeStyleSettings();
        settings.accept(values(temporary));
        CodeStyleSettingsManager manager = CodeStyleSettingsManager.getInstance(project);
        manager.setTemporarySettings(temporary);
        try {
            WriteAction.run(() -> project.getApplication().getInstance(TransferredWriteActionService.class)
                .runOnEdtWithTransferredWriteActionAndWait(() -> CommandProcessor.getInstance().newCommand()
                    .project(project)
                    .run(() -> CodeStyleManager.getInstance(project).reformatText(file, 0, file.getTextLength()))));
        }
        finally {
            manager.dropTemporarySettings();
        }
        return ReadAction.compute(() -> PsiDocumentManager.getInstance(project).getDocument(file).getText());
    }
}
