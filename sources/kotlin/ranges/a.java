package kotlin.ranges;

import kotlin.collections.a0;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class a implements Iterable, pc.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C1068a f77980e = new C1068a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f77981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f77982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f77983c;

    /* JADX INFO: renamed from: kotlin.ranges.a$a, reason: collision with other inner class name */
    public static final class C1068a {
        public /* synthetic */ C1068a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final a fromClosedRange(char c10, char c11, int i10) {
            return new a(c10, c11, i10);
        }

        private C1068a() {
        }
    }

    public a(char c10, char c11, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i10 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f77981a = c10;
        this.f77982b = (char) ProgressionUtilKt.getProgressionLastElement((int) c10, (int) c11, i10);
        this.f77983c = i10;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof a) {
            if (!isEmpty() || !((a) obj).isEmpty()) {
                a aVar = (a) obj;
                if (this.f77981a != aVar.f77981a || this.f77982b != aVar.f77982b || this.f77983c != aVar.f77983c) {
                }
            }
            return true;
        }
        return false;
    }

    public final char getFirst() {
        return this.f77981a;
    }

    public final char getLast() {
        return this.f77982b;
    }

    public final int getStep() {
        return this.f77983c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f77981a * 31) + this.f77982b) * 31) + this.f77983c;
    }

    public boolean isEmpty() {
        if (this.f77983c > 0) {
            if (Intrinsics.compare((int) this.f77981a, (int) this.f77982b) <= 0) {
                return false;
            }
        } else if (Intrinsics.compare((int) this.f77981a, (int) this.f77982b) >= 0) {
            return false;
        }
        return true;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2;
        int i10;
        if (this.f77983c > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f77981a);
            sb2.append("..");
            sb2.append(this.f77982b);
            sb2.append(" step ");
            i10 = this.f77983c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f77981a);
            sb2.append(" downTo ");
            sb2.append(this.f77982b);
            sb2.append(" step ");
            i10 = -this.f77983c;
        }
        sb2.append(i10);
        return sb2.toString();
    }

    @Override // java.lang.Iterable
    @NotNull
    public a0 iterator() {
        return new b(this.f77981a, this.f77982b, this.f77983c);
    }
}
