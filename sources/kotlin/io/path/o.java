package kotlin.io.path;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f77872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f77874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Path f77875d;

    public o() {
        this(0, 1, null);
    }

    public final void collect(@NotNull Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.f77873b++;
        if (this.f77874c.size() < this.f77872a) {
            if (this.f77875d != null) {
                j.a();
                Throwable thInitCause = i.a(String.valueOf(this.f77875d)).initCause(exception);
                Intrinsics.checkNotNull(thInitCause, "null cannot be cast to non-null type java.nio.file.FileSystemException");
                exception = n.a(thInitCause);
            }
            this.f77874c.add(exception);
        }
    }

    public final void enterEntry(@NotNull Path name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Path path = this.f77875d;
        this.f77875d = path != null ? path.resolve(name) : null;
    }

    public final void exitEntry(@NotNull Path name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Path path = this.f77875d;
        if (!Intrinsics.areEqual(name, path != null ? path.getFileName() : null)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Path path2 = this.f77875d;
        this.f77875d = path2 != null ? path2.getParent() : null;
    }

    @NotNull
    public final List<Exception> getCollectedExceptions() {
        return this.f77874c;
    }

    @Nullable
    public final Path getPath() {
        return this.f77875d;
    }

    public final int getTotalExceptions() {
        return this.f77873b;
    }

    public final void setPath(@Nullable Path path) {
        this.f77875d = path;
    }

    public o(int i10) {
        this.f77872a = i10;
        this.f77874c = new ArrayList();
    }

    public /* synthetic */ o(int i10, int i11, kotlin.jvm.internal.l lVar) {
        this((i11 & 1) != 0 ? 64 : i10);
    }
}
