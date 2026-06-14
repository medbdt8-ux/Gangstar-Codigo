package ad;

import java.util.Collection;
import kotlinx.io.files.FileSystem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class d implements FileSystem {
    @Override // kotlinx.io.files.FileSystem
    public abstract /* synthetic */ void atomicMove(@NotNull c cVar, @NotNull c cVar2);

    @Override // kotlinx.io.files.FileSystem
    public abstract /* synthetic */ void createDirectories(@NotNull c cVar, boolean z10);

    @Override // kotlinx.io.files.FileSystem
    public abstract /* synthetic */ void delete(@NotNull c cVar, boolean z10);

    @Override // kotlinx.io.files.FileSystem
    public abstract /* synthetic */ boolean exists(@NotNull c cVar);

    @Override // kotlinx.io.files.FileSystem
    @NotNull
    public abstract /* synthetic */ Collection list(@NotNull c cVar);

    @Override // kotlinx.io.files.FileSystem
    @Nullable
    public abstract /* synthetic */ a metadataOrNull(@NotNull c cVar);

    @Override // kotlinx.io.files.FileSystem
    @NotNull
    public abstract /* synthetic */ c resolve(@NotNull c cVar);

    @Override // kotlinx.io.files.FileSystem
    @NotNull
    public abstract /* synthetic */ yc.c sink(@NotNull c cVar, boolean z10);

    @Override // kotlinx.io.files.FileSystem
    @NotNull
    public abstract /* synthetic */ yc.d source(@NotNull c cVar);
}
