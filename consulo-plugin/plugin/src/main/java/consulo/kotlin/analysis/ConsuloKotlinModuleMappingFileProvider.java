package consulo.kotlin.analysis;

import consulo.annotation.component.ServiceImpl;
import consulo.language.psi.scope.GlobalSearchScope;
import consulo.module.content.layer.OrderEnumerator;
import consulo.project.Project;
import consulo.virtualFileSystem.VirtualFile;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import org.jetbrains.kotlin.analysis.api.platform.packages.KotlinModuleMappingFileProvider;
import org.jetbrains.kotlin.metadata.jvm.deserialization.ModuleMapping;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * The {@code .kotlin_module} files of the binary roots in a scope. Libraries are analyzed from their class files
 * (see {@link ConsuloKotlinPlatformSettings}), whose top-level callables are found through these package mappings.
 */
@Singleton
@ServiceImpl
public class ConsuloKotlinModuleMappingFileProvider implements KotlinModuleMappingFileProvider {
    private final Project myProject;

    @Inject
    public ConsuloKotlinModuleMappingFileProvider(Project project) {
        myProject = project;
    }

    @Override
    public Collection<VirtualFile> findModuleMappingFiles(GlobalSearchScope scope) {
        Set<VirtualFile> roots = new LinkedHashSet<>(List.of(OrderEnumerator.orderEntries(myProject).librariesOnly().getClassesRoots()));
        VirtualFile bundledStdlib = KotlinBundledStdlib.root();
        if (bundledStdlib != null) {
            roots.add(bundledStdlib);
        }

        List<VirtualFile> result = new ArrayList<>();
        for (VirtualFile root : roots) {
            if (!root.isValid() || !scope.contains(root)) {
                continue;
            }
            VirtualFile metaInf = root.findChild("META-INF");
            if (metaInf == null) {
                continue;
            }
            for (VirtualFile file : metaInf.getChildren()) {
                if (file.getName().endsWith(ModuleMapping.MAPPING_FILE_EXT)) {
                    result.add(file);
                }
            }
        }
        return result;
    }
}
