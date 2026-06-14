package kotlin.ranges;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.OpenEndRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
class e implements OpenEndRange {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparable f77992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Comparable f77993b;

    public e(@NotNull Comparable<Object> start, @NotNull Comparable<Object> endExclusive) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(endExclusive, "endExclusive");
        this.f77992a = start;
        this.f77993b = endExclusive;
    }

    @Override // kotlin.ranges.OpenEndRange
    public boolean contains(@NotNull Comparable<Object> comparable) {
        return OpenEndRange.DefaultImpls.contains(this, comparable);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof e) {
            if (!isEmpty() || !((e) obj).isEmpty()) {
                e eVar = (e) obj;
                if (!Intrinsics.areEqual(getStart(), eVar.getStart()) || !Intrinsics.areEqual(getEndExclusive(), eVar.getEndExclusive())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlin.ranges.OpenEndRange
    @NotNull
    public Comparable<Object> getEndExclusive() {
        return this.f77993b;
    }

    @Override // kotlin.ranges.OpenEndRange
    @NotNull
    public Comparable<Object> getStart() {
        return this.f77992a;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (getStart().hashCode() * 31) + getEndExclusive().hashCode();
    }

    @Override // kotlin.ranges.OpenEndRange
    public boolean isEmpty() {
        return OpenEndRange.DefaultImpls.isEmpty(this);
    }

    @NotNull
    public String toString() {
        return getStart() + "..<" + getEndExclusive();
    }
}
