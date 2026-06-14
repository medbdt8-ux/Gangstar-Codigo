package kotlin.io.path;

import java.nio.file.FileVisitor;
import java.nio.file.Path;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class q implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private oc.p f77876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private oc.p f77877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private oc.p f77878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private oc.p f77879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f77880e;

    private final void a() {
        if (this.f77880e) {
            throw new IllegalStateException("This builder was already built");
        }
    }

    private final void b(Object obj, String str) {
        if (obj == null) {
            return;
        }
        throw new IllegalStateException(str + " was already defined");
    }

    @NotNull
    public final FileVisitor<Path> build() {
        a();
        this.f77880e = true;
        return f.a(new s(this.f77876a, this.f77877b, this.f77878c, this.f77879d));
    }

    @Override // kotlin.io.path.p
    public void onPostVisitDirectory(@NotNull oc.p function) {
        Intrinsics.checkNotNullParameter(function, "function");
        a();
        b(this.f77879d, "onPostVisitDirectory");
        this.f77879d = function;
    }

    @Override // kotlin.io.path.p
    public void onPreVisitDirectory(@NotNull oc.p function) {
        Intrinsics.checkNotNullParameter(function, "function");
        a();
        b(this.f77876a, "onPreVisitDirectory");
        this.f77876a = function;
    }

    @Override // kotlin.io.path.p
    public void onVisitFile(@NotNull oc.p function) {
        Intrinsics.checkNotNullParameter(function, "function");
        a();
        b(this.f77877b, "onVisitFile");
        this.f77877b = function;
    }

    @Override // kotlin.io.path.p
    public void onVisitFileFailed(@NotNull oc.p function) {
        Intrinsics.checkNotNullParameter(function, "function");
        a();
        b(this.f77878c, "onVisitFileFailed");
        this.f77878c = function;
    }
}
