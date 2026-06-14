package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class k implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparator f77705a;

    public k(@NotNull Comparator<Object> comparator) {
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        this.f77705a = comparator;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f77705a.compare(obj2, obj);
    }

    @NotNull
    public final Comparator<Object> getComparator() {
        return this.f77705a;
    }

    @Override // java.util.Comparator
    @NotNull
    public final Comparator<Object> reversed() {
        return this.f77705a;
    }
}
