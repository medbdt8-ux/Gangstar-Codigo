package kotlin.ranges;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class l implements OpenEndRange {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f78014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f78015b;

    public l(float f10, float f11) {
        this.f78014a = f10;
        this.f78015b = f11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.OpenEndRange
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return contains(((Number) comparable).floatValue());
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof l) {
            if (!isEmpty() || !((l) obj).isEmpty()) {
                l lVar = (l) obj;
                if (this.f78014a != lVar.f78014a || this.f78015b != lVar.f78015b) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (Float.hashCode(this.f78014a) * 31) + Float.hashCode(this.f78015b);
    }

    @Override // kotlin.ranges.OpenEndRange
    public boolean isEmpty() {
        return this.f78014a >= this.f78015b;
    }

    @NotNull
    public String toString() {
        return this.f78014a + "..<" + this.f78015b;
    }

    public boolean contains(float f10) {
        return f10 >= this.f78014a && f10 < this.f78015b;
    }

    @Override // kotlin.ranges.OpenEndRange
    @NotNull
    public Float getEndExclusive() {
        return Float.valueOf(this.f78015b);
    }

    @Override // kotlin.ranges.OpenEndRange
    @NotNull
    public Float getStart() {
        return Float.valueOf(this.f78014a);
    }
}
