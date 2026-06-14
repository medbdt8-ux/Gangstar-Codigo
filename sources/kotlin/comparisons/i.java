package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class i implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f77703a = new i();

    private i() {
    }

    @Override // java.util.Comparator
    @NotNull
    public final Comparator<Comparable<Object>> reversed() {
        return j.f77704a;
    }

    @Override // java.util.Comparator
    public int compare(@NotNull Comparable<Object> a10, @NotNull Comparable<Object> b10) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        return a10.compareTo(b10);
    }
}
