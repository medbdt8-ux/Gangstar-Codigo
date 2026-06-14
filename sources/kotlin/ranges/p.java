package kotlin.ranges;

import java.util.Iterator;
import kotlin.ULong;
import kotlin.internal.UProgressionUtilKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class p implements Iterable, pc.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f78024e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f78025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f78026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f78027c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: fromClosedRange-7ftBX0g, reason: not valid java name */
        public final p m8673fromClosedRange7ftBX0g(long j10, long j11, long j12) {
            return new p(j10, j11, j12, null);
        }

        private a() {
        }
    }

    public /* synthetic */ p(long j10, long j11, long j12, kotlin.jvm.internal.l lVar) {
        this(j10, j11, j12);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof p) {
            if (!isEmpty() || !((p) obj).isEmpty()) {
                p pVar = (p) obj;
                if (this.f78025a != pVar.f78025a || this.f78026b != pVar.f78026b || this.f78027c != pVar.f78027c) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: getFirst-s-VKNKU, reason: not valid java name */
    public final long m8671getFirstsVKNKU() {
        return this.f78025a;
    }

    /* JADX INFO: renamed from: getLast-s-VKNKU, reason: not valid java name */
    public final long m8672getLastsVKNKU() {
        return this.f78026b;
    }

    public final long getStep() {
        return this.f78027c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j10 = this.f78025a;
        int iM8291constructorimpl = ((int) ULong.m8291constructorimpl(j10 ^ ULong.m8291constructorimpl(j10 >>> 32))) * 31;
        long j11 = this.f78026b;
        int iM8291constructorimpl2 = (iM8291constructorimpl + ((int) ULong.m8291constructorimpl(j11 ^ ULong.m8291constructorimpl(j11 >>> 32)))) * 31;
        long j12 = this.f78027c;
        return iM8291constructorimpl2 + ((int) ((j12 >>> 32) ^ j12));
    }

    public boolean isEmpty() {
        long j10 = this.f78027c;
        long j11 = this.f78025a;
        long j12 = this.f78026b;
        if (j10 > 0) {
            if (Long.compare(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) <= 0) {
                return false;
            }
        } else if (Long.compare(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) >= 0) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<ULong> iterator() {
        return new q(this.f78025a, this.f78026b, this.f78027c, null);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2;
        long j10;
        if (this.f78027c > 0) {
            sb2 = new StringBuilder();
            sb2.append((Object) ULong.m8295toStringimpl(this.f78025a));
            sb2.append("..");
            sb2.append((Object) ULong.m8295toStringimpl(this.f78026b));
            sb2.append(" step ");
            j10 = this.f78027c;
        } else {
            sb2 = new StringBuilder();
            sb2.append((Object) ULong.m8295toStringimpl(this.f78025a));
            sb2.append(" downTo ");
            sb2.append((Object) ULong.m8295toStringimpl(this.f78026b));
            sb2.append(" step ");
            j10 = -this.f78027c;
        }
        sb2.append(j10);
        return sb2.toString();
    }

    private p(long j10, long j11, long j12) {
        if (j12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j12 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.f78025a = j10;
        this.f78026b = UProgressionUtilKt.m8618getProgressionLastElement7ftBX0g(j10, j11, j12);
        this.f78027c = j12;
    }
}
