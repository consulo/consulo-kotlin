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

import consulo.language.codeStyle.property.CodeStyleProperty;
import consulo.language.codeStyle.property.CodeStylePropertyGroup;
import org.jdom.Element;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * A place in the layout of the imports, or a package whose names are imported with {@code *}. The text form is the one of
 * {@code .editorconfig}: {@code *,java.**,javax.**,kotlin.**,^}.
 *
 * @param packageName empty for {@link #ALL_OTHER} and {@link #ALL_OTHER_ALIASES}
 * @author VISTALL
 * @since 2026-12-30
 */
public record KotlinImportEntry(String packageName, boolean withSubpackages) {
    /**
     * All imports which fit no other place.
     */
    public static final KotlinImportEntry ALL_OTHER = new KotlinImportEntry("", true);

    /**
     * All imports with an alias.
     */
    public static final KotlinImportEntry ALL_OTHER_ALIASES = new KotlinImportEntry("", false);

    static final List<KotlinImportEntry> DEFAULT_STAR_IMPORTS = List.of(
        new KotlinImportEntry("java.util", false),
        new KotlinImportEntry("kotlinx.android.synthetic", true),
        new KotlinImportEntry("io.ktor", true)
    );

    static final List<KotlinImportEntry> DEFAULT_LAYOUT = List.of(
        ALL_OTHER,
        new KotlinImportEntry("java", true),
        new KotlinImportEntry("javax", true),
        new KotlinImportEntry("kotlin", true),
        ALL_OTHER_ALIASES
    );

    private static final String ALL_TEXT = "*";
    private static final String ALIASES_TEXT = "^";

    static CodeStyleProperty.Builder<List<KotlinImportEntry>> list(
        CodeStylePropertyGroup group,
        String name,
        List<KotlinImportEntry> defaultValue
    ) {
        return group.value(name, defaultValue, KotlinImportEntry::parseList, KotlinImportEntry::toText)
            .oldXml(KotlinImportEntry::readOldXml);
    }

    /**
     * @return whether it is no package
     */
    public boolean isSpecial() {
        return packageName.isEmpty();
    }

    /**
     * @return {@code null} if the text is no place of an import
     */
    public static @Nullable KotlinImportEntry parse(String text) {
        if (ALL_TEXT.equals(text)) {
            return ALL_OTHER;
        }
        if (ALIASES_TEXT.equals(text)) {
            return ALL_OTHER_ALIASES;
        }

        boolean withSubpackages = text.endsWith("**");
        String name = text;
        while (name.endsWith(ALL_TEXT)) {
            name = name.substring(0, name.length() - 1);
        }
        if (name.endsWith(".")) {
            name = name.substring(0, name.length() - 1);
        }
        return name.isEmpty() ? null : new KotlinImportEntry(name, withSubpackages);
    }

    public String toText() {
        if (isSpecial()) {
            return withSubpackages ? ALL_TEXT : ALIASES_TEXT;
        }
        return packageName + (withSubpackages ? ".**" : ".*");
    }

    private static List<KotlinImportEntry> parseList(String text) {
        List<KotlinImportEntry> entries = new ArrayList<>();
        for (String part : text.split(",")) {
            KotlinImportEntry entry = parse(part.trim());
            if (entry != null) {
                entries.add(entry);
            }
        }
        return List.copyOf(entries);
    }

    private static String toText(List<KotlinImportEntry> entries) {
        return entries.stream().map(KotlinImportEntry::toText).collect(Collectors.joining(","));
    }

    private static @Nullable List<KotlinImportEntry> readOldXml(Element option) {
        Element value = option.getChild("value");
        if (value == null) {
            return null;
        }
        List<KotlinImportEntry> entries = new ArrayList<>();
        for (Element element : value.getChildren("package")) {
            String name = element.getAttributeValue("name");
            if (name == null) {
                return null;
            }
            if (name.isEmpty()) {
                entries.add(Boolean.parseBoolean(element.getAttributeValue("alias")) ? ALL_OTHER_ALIASES : ALL_OTHER);
            }
            else {
                entries.add(new KotlinImportEntry(name, Boolean.parseBoolean(element.getAttributeValue("withSubpackages"))));
            }
        }
        return List.copyOf(entries);
    }
}
