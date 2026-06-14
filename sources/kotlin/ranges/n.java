package kotlin.ranges;

import java.util.Iterator;
import kotlin.UInt;
import kotlin.internal.UProgressionUtilKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class n implements Iterable, pc.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f78016e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f78017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f78018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f78019c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: fromClosedRange-Nkh28Cs, reason: not valid java name */
        public final n m8669fromClosedRangeNkh28Cs(int i10, int i11, int i12) {
            return new n(i10, i11, i12, null);
        }

        private a() {
        }
    }

    public /* synthetic */ n(int i10, int i11, int i12, kotlin.jvm.internal.l lVar) {
        this(i10, i11, i12);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof n) {
            if (!isEmpty() || !((n) obj).isEmpty()) {
                n nVar = (n) obj;
                if (this.f78017a != nVar.f78017a || this.f78018b != nVar.f78018b || this.f78019c != nVar.f78019c) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: getFirst-pVg5ArA, reason: not valid java name */
    public final int m8667getFirstpVg5ArA() {
        return this.f78017a;
    }

    /* JADX INFO: renamed from: getLast-pVg5ArA, reason: not valid java name */
    public final int m8668getLastpVg5ArA() {
        return this.f78018b;
    }

    public final int getStep() {
        return this.f78019c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f78017a * 31) + this.f78018b) * 31) + this.f78019c;
    }

    public boolean isEmpty() {
        if (this.f78019c > 0) {
            if (Integer.compare(this.f78017a ^ Integer.MIN_VALUE, this.f78018b ^ Integer.MIN_VALUE) <= 0) {
                return false;
            }
        } else if (Integer.compare(this.f78017a ^ Integer.MIN_VALUE, this.f78018b ^ Integer.MIN_VALUE) >= 0) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<UInt> iterator() {
        return new o(this.f78017a, this.f78018b, this.f78019c, null);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2;
        int i10;
        if (this.f78019c > 0) {
            sb2 = new StringBuilder();
            sb2.append((Object) UInt.m8270toStringimpl(this.f78017a));
            sb2.append("..");
            sb2.append((Object) UInt.m8270toStringimpl(this.f78018b));
            sb2.append(" step ");
            i10 = this.f78019c;
        } else {
            sb2 = new StringBuilder();
            sb2.append((Object) UInt.m8270toStringimpl(this.f78017a));
            sb2.append(" downTo ");
            sb2.append((Object) UInt.m8270toStringimpl(this.f78018b));
            sb2.append(" step ");
            i10 = -this.f78019c;
        }
        sb2.append(i10);
        return sb2.toString();
    }

    private n(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i12 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f78017a = i10;
        this.f78018b = UProgressionUtilKt.m8619getProgressionLastElementNkh28Cs(i10, i11, i12);
        this.f78019c = i12;
    }
}
