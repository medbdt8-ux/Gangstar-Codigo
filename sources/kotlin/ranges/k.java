package kotlin.ranges;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class k implements OpenEndRange {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f78012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f78013b;

    public k(double d10, double d11) {
        this.f78012a = d10;
        this.f78013b = d11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.OpenEndRange
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return contains(((Number) comparable).doubleValue());
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof k) {
            if (!isEmpty() || !((k) obj).isEmpty()) {
                k kVar = (k) obj;
                if (this.f78012a != kVar.f78012a || this.f78013b != kVar.f78013b) {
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
        return (Double.hashCode(this.f78012a) * 31) + Double.hashCode(this.f78013b);
    }

    @Override // kotlin.ranges.OpenEndRange
    public boolean isEmpty() {
        return this.f78012a >= this.f78013b;
    }

    @NotNull
    public String toString() {
        return this.f78012a + "..<" + this.f78013b;
    }

    public boolean contains(double d10) {
        return d10 >= this.f78012a && d10 < this.f78013b;
    }

    @Override // kotlin.ranges.OpenEndRange
    @NotNull
    public Double getEndExclusive() {
        return Double.valueOf(this.f78013b);
    }

    @Override // kotlin.ranges.OpenEndRange
    @NotNull
    public Double getStart() {
        return Double.valueOf(this.f78012a);
    }
}
