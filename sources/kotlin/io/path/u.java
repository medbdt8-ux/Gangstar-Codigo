package kotlin.io.path;

import java.nio.file.FileVisitOption;
import java.nio.file.LinkOption;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f77885a = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final LinkOption[] f77886b = {LinkOption.NOFOLLOW_LINKS};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final LinkOption[] f77887c = new LinkOption[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f77888d = kotlin.collections.s0.emptySet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f77889e = kotlin.collections.s0.setOf(FileVisitOption.FOLLOW_LINKS);

    private u() {
    }

    @NotNull
    public final LinkOption[] toLinkOptions(boolean z10) {
        return z10 ? f77887c : f77886b;
    }

    @NotNull
    public final Set<FileVisitOption> toVisitOptions(boolean z10) {
        return z10 ? f77889e : f77888d;
    }
}
