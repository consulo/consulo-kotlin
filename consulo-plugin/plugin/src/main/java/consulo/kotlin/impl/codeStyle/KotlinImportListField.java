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

import consulo.kotlin.codeStyle.KotlinImportEntry;
import consulo.kotlin.localize.KotlinCodeStyleLocalize;
import consulo.language.codeStyle.property.CodeStyleField;
import consulo.localize.LocalizeValue;
import consulo.platform.base.icon.PlatformIconGroup;
import consulo.ui.Component;
import consulo.ui.InputBoxBuilder;
import consulo.ui.ListBox;
import consulo.ui.annotation.RequiredUIAccess;
import consulo.ui.ex.action.AnActionEvent;
import consulo.ui.ex.action.DumbAwareAction;
import consulo.ui.ex.toolbar.AddAction;
import consulo.ui.ex.toolbar.DownMoveAction;
import consulo.ui.ex.toolbar.EditAction;
import consulo.ui.ex.toolbar.RemoveAction;
import consulo.ui.ex.toolbar.ToolbarDecoratorBuilder;
import consulo.ui.ex.toolbar.ToolbarDecoratorBuilderFactory;
import consulo.ui.ex.toolbar.UpMoveAction;
import consulo.ui.layout.LabeledLayout;
import consulo.ui.layout.LabeledLayoutStyle;
import consulo.ui.model.FlatDataModel;
import consulo.ui.model.MutableFlatDataModel;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Edits the packages of the imports. A package is entered as in {@code .editorconfig}. Every one is there only once.
 *
 * @author VISTALL
 * @since 2026-12-30
 */
final class KotlinImportListField implements CodeStyleField<List<KotlinImportEntry>> {
    private final Consumer<List<KotlinImportEntry>> myOnChange;
    private final MutableFlatDataModel<KotlinImportEntry> myEntries = FlatDataModel.of(List.of());
    private final ListBox<KotlinImportEntry> myListBox;
    private final Component myComponent;

    /**
     * @param isLayout whether the order counts
     */
    @RequiredUIAccess
    KotlinImportListField(LocalizeValue title, boolean isLayout, Consumer<List<KotlinImportEntry>> onChange) {
        myOnChange = onChange;

        myListBox = ListBox.create(myEntries);
        myListBox.setVisibleRowCount(isLayout ? 8 : 5);
        myListBox.setRenderer((presentation, item) -> {
            KotlinImportEntry entry = item.getValue();
            if (entry != null) {
                presentation.append(getText(entry));
            }
        });
        myListBox.addDoubleClickListener(event -> {
            KotlinImportEntry entry = myListBox.getValue();
            if (entry != null) {
                edit(entry);
            }
        });

        ToolbarDecoratorBuilder<KotlinImportEntry> builder = ToolbarDecoratorBuilderFactory.getInstance()
            .create(myListBox)
            .addOrReplaceAction(new AddAction<KotlinImportEntry>() {
                @Override
                @RequiredUIAccess
                protected void doAdd(AnActionEvent e) {
                    enterPackage("", KotlinImportListField.this::insert);
                }
            })
            .addOrReplaceAction(new RemoveAction<KotlinImportEntry>() {
                @Override
                @RequiredUIAccess
                protected void doRemove(KotlinImportEntry entry, AnActionEvent e) {
                    // an import which fits nowhere else has to go somewhere; one with an alias goes there too then
                    if (!KotlinImportEntry.ALL_OTHER.equals(entry)) {
                        myEntries.remove(entry);
                        fireChanged();
                    }
                }
            })
            .addOrReplaceAction(new EditAction<KotlinImportEntry>() {
                @Override
                @RequiredUIAccess
                protected void doEdit(KotlinImportEntry entry, AnActionEvent e) {
                    edit(entry);
                }
            });
        if (isLayout) {
            builder.addOrReplaceAction(new UpMoveAction<KotlinImportEntry>() {
                    @Override
                    @RequiredUIAccess
                    protected void doUp(KotlinImportEntry entry, AnActionEvent e) {
                        move(entry, -1);
                    }
                })
                .addOrReplaceAction(new DownMoveAction<KotlinImportEntry>() {
                    @Override
                    @RequiredUIAccess
                    protected void doDown(KotlinImportEntry entry, AnActionEvent e) {
                        move(entry, 1);
                    }
                })
                .addExtraAction(DumbAwareAction.create(
                    KotlinCodeStyleLocalize.actionAddAliasImports(),
                    LocalizeValue.empty(),
                    PlatformIconGroup.nodesTypealias(),
                    event -> insert(KotlinImportEntry.ALL_OTHER_ALIASES)
                ));
        }
        else {
            builder.disableAction(UpMoveAction.class).disableAction(DownMoveAction.class);
        }
        myComponent = LabeledLayout.create(title, builder.build(), LabeledLayoutStyle.NO_INDENT);
    }

    private static LocalizeValue getText(KotlinImportEntry entry) {
        if (KotlinImportEntry.ALL_OTHER.equals(entry)) {
            return KotlinCodeStyleLocalize.importsAllOther();
        }
        if (KotlinImportEntry.ALL_OTHER_ALIASES.equals(entry)) {
            return KotlinCodeStyleLocalize.importsAllOtherAliases();
        }
        String packages = entry.packageName() + ".*";
        return entry.withSubpackages() ? KotlinCodeStyleLocalize.importsWithSubpackages(packages) : LocalizeValue.of(packages);
    }

    @Override
    @RequiredUIAccess
    public Component getComponent() {
        return myComponent;
    }

    @Override
    @RequiredUIAccess
    public void setValue(List<KotlinImportEntry> value) {
        if (!value.equals(getValue())) {
            myEntries.replaceAll(value);
        }
    }

    private List<KotlinImportEntry> getValue() {
        List<KotlinImportEntry> entries = new ArrayList<>();
        for (KotlinImportEntry entry : myEntries) {
            entries.add(entry);
        }
        return List.copyOf(entries);
    }

    @RequiredUIAccess
    private void edit(KotlinImportEntry entry) {
        if (!entry.isSpecial()) {
            enterPackage(entry.toText(), entered -> replace(entry, entered));
        }
    }

    @RequiredUIAccess
    private void enterPackage(String text, @RequiredUIAccess Consumer<KotlinImportEntry> onEntered) {
        InputBoxBuilder.text()
            .title(KotlinCodeStyleLocalize.titlePackage())
            .text(KotlinCodeStyleLocalize.labelPackage())
            .value(text)
            .showAsync(myListBox)
            .whenComplete((entered, error) -> {
                KotlinImportEntry entry = entered == null || entered.isBlank() ? null : KotlinImportEntry.parse(entered.trim());
                if (entry != null && !entry.isSpecial()) {
                    onEntered.accept(entry);
                }
            });
    }

    @RequiredUIAccess
    private void insert(KotlinImportEntry entry) {
        if (myEntries.indexOf(entry) < 0) {
            KotlinImportEntry selected = myListBox.getValue();
            myEntries.add(entry, selected == null ? myEntries.getSize() : myEntries.indexOf(selected) + 1);
            fireChanged();
        }
        myListBox.setValue(entry);
    }

    @RequiredUIAccess
    private void replace(KotlinImportEntry entry, KotlinImportEntry changed) {
        int index = myEntries.indexOf(entry);
        if (index >= 0 && myEntries.indexOf(changed) < 0) {
            myEntries.remove(entry);
            myEntries.add(changed, index);
            fireChanged();
        }
        myListBox.setValue(changed);
    }

    @RequiredUIAccess
    private void move(KotlinImportEntry entry, int direction) {
        int index = myEntries.indexOf(entry) + direction;
        if (index >= 0 && index < myEntries.getSize()) {
            myEntries.remove(entry);
            myEntries.add(entry, index);
            myListBox.setValue(entry);
            fireChanged();
        }
    }

    private void fireChanged() {
        myOnChange.accept(getValue());
    }
}
