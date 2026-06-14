package kotlin.io.path;

import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class PathTreeWalk implements kotlin.sequences.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f77840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PathWalkOption[] f77841b;

    public PathTreeWalk(@NotNull Path start, @NotNull PathWalkOption[] options) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(options, "options");
        this.f77840a = start;
        this.f77841b = options;
    }

    private final Iterator a() {
        return kotlin.sequences.i.iterator(new PathTreeWalk$bfsIterator$1(this, null));
    }

    private final Iterator b() {
        return kotlin.sequences.i.iterator(new PathTreeWalk$dfsIterator$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean c() {
        return kotlin.collections.n.contains(this.f77841b, PathWalkOption.f77844c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d() {
        return kotlin.collections.n.contains(this.f77841b, PathWalkOption.f77842a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinkOption[] e() {
        return u.f77885a.toLinkOptions(c());
    }

    private final boolean f() {
        return kotlin.collections.n.contains(this.f77841b, PathWalkOption.f77843b);
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<Path> iterator() {
        return f() ? a() : b();
    }
}
