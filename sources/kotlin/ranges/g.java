package kotlin.ranges;

import kotlin.collections.k0;
import kotlin.internal.ProgressionUtilKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class g implements Iterable, pc.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f77996e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f77997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f77998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f77999c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final g fromClosedRange(int i10, int i11, int i12) {
            return new g(i10, i11, i12);
        }

        private a() {
        }
    }

    public g(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i12 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f77997a = i10;
        this.f77998b = ProgressionUtilKt.getProgressionLastElement(i10, i11, i12);
        this.f77999c = i12;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof g) {
            if (!isEmpty() || !((g) obj).isEmpty()) {
                g gVar = (g) obj;
                if (this.f77997a != gVar.f77997a || this.f77998b != gVar.f77998b || this.f77999c != gVar.f77999c) {
                }
            }
            return true;
        }
        return false;
    }

    public final int getFirst() {
        return this.f77997a;
    }

    public final int getLast() {
        return this.f77998b;
    }

    public final int getStep() {
        return this.f77999c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f77997a * 31) + this.f77998b) * 31) + this.f77999c;
    }

    public boolean isEmpty() {
        if (this.f77999c > 0) {
            if (this.f77997a <= this.f77998b) {
                return false;
            }
        } else if (this.f77997a >= this.f77998b) {
            return false;
        }
        return true;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2;
        int i10;
        if (this.f77999c > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f77997a);
            sb2.append("..");
            sb2.append(this.f77998b);
            sb2.append(" step ");
            i10 = this.f77999c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f77997a);
            sb2.append(" downTo ");
            sb2.append(this.f77998b);
            sb2.append(" step ");
            i10 = -this.f77999c;
        }
        sb2.append(i10);
        return sb2.toString();
    }

    @Override // java.lang.Iterable
    @NotNull
    public k0 iterator() {
        return new h(this.f77997a, this.f77998b, this.f77999c);
    }
}
