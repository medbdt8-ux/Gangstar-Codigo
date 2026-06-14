package kotlinx.io.files;

import ad.c;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yc.d;

/* JADX INFO: loaded from: classes10.dex */
public interface FileSystem {
    static /* synthetic */ void createDirectories$default(FileSystem fileSystem, c cVar, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectories");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        fileSystem.createDirectories(cVar, z10);
    }

    static /* synthetic */ void delete$default(FileSystem fileSystem, c cVar, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        fileSystem.delete(cVar, z10);
    }

    static /* synthetic */ yc.c sink$default(FileSystem fileSystem, c cVar, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return fileSystem.sink(cVar, z10);
    }

    void atomicMove(@NotNull c cVar, @NotNull c cVar2);

    void createDirectories(@NotNull c cVar, boolean z10);

    void delete(@NotNull c cVar, boolean z10);

    boolean exists(@NotNull c cVar);

    @NotNull
    Collection<c> list(@NotNull c cVar);

    @Nullable
    ad.a metadataOrNull(@NotNull c cVar);

    @NotNull
    c resolve(@NotNull c cVar);

    @NotNull
    yc.c sink(@NotNull c cVar, boolean z10);

    @NotNull
    d source(@NotNull c cVar);
}
