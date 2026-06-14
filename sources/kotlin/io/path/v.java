package kotlin.io.path;

import java.nio.file.Path;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f77890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f77891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f77892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Iterator f77893d;

    public v(@NotNull Path path, @Nullable Object obj, @Nullable v vVar) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.f77890a = path;
        this.f77891b = obj;
        this.f77892c = vVar;
    }

    @Nullable
    public final Iterator<v> getContentIterator() {
        return this.f77893d;
    }

    @Nullable
    public final Object getKey() {
        return this.f77891b;
    }

    @Nullable
    public final v getParent() {
        return this.f77892c;
    }

    @NotNull
    public final Path getPath() {
        return this.f77890a;
    }

    public final void setContentIterator(@Nullable Iterator<v> it) {
        this.f77893d = it;
    }
}
