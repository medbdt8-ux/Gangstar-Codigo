package la;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f79756a;

    public b0(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.f79756a = path;
    }

    @NotNull
    public final String getPath() {
        return this.f79756a;
    }
}
