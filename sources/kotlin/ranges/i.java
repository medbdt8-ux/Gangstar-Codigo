package kotlin.ranges;

import kotlin.collections.l0;
import kotlin.internal.ProgressionUtilKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class i implements Iterable, pc.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f78004e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f78005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f78006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f78007c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final i fromClosedRange(long j10, long j11, long j12) {
            return new i(j10, j11, j12);
        }

        private a() {
        }
    }

    public i(long j10, long j11, long j12) {
        if (j12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j12 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.f78005a = j10;
        this.f78006b = ProgressionUtilKt.getProgressionLastElement(j10, j11, j12);
        this.f78007c = j12;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof i) {
            if (!isEmpty() || !((i) obj).isEmpty()) {
                i iVar = (i) obj;
                if (this.f78005a != iVar.f78005a || this.f78006b != iVar.f78006b || this.f78007c != iVar.f78007c) {
                }
            }
            return true;
        }
        return false;
    }

    public final long getFirst() {
        return this.f78005a;
    }

    public final long getLast() {
        return this.f78006b;
    }

    public final long getStep() {
        return this.f78007c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j10 = 31;
        long j11 = this.f78005a;
        long j12 = this.f78006b;
        long j13 = j10 * (((j11 ^ (j11 >>> 32)) * j10) + (j12 ^ (j12 >>> 32)));
        long j14 = this.f78007c;
        return (int) (j13 + (j14 ^ (j14 >>> 32)));
    }

    public boolean isEmpty() {
        long j10 = this.f78007c;
        long j11 = this.f78005a;
        long j12 = this.f78006b;
        if (j10 > 0) {
            if (j11 <= j12) {
                return false;
            }
        } else if (j11 >= j12) {
            return false;
        }
        return true;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2;
        long j10;
        if (this.f78007c > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f78005a);
            sb2.append("..");
            sb2.append(this.f78006b);
            sb2.append(" step ");
            j10 = this.f78007c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f78005a);
            sb2.append(" downTo ");
            sb2.append(this.f78006b);
            sb2.append(" step ");
            j10 = -this.f78007c;
        }
        sb2.append(j10);
        return sb2.toString();
    }

    @Override // java.lang.Iterable
    @NotNull
    public l0 iterator() {
        return new j(this.f78005a, this.f78006b, this.f78007c);
    }
}
