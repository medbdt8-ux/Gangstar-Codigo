package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class j implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f77704a = new j();

    private j() {
    }

    @Override // java.util.Comparator
    @NotNull
    public final Comparator<Comparable<Object>> reversed() {
        return i.f77703a;
    }

    @Override // java.util.Comparator
    public int compare(@NotNull Comparable<Object> a10, @NotNull Comparable<Object> b10) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        return b10.compareTo(a10);
    }
}
