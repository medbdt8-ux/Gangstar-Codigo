package kotlin.ranges;

import kotlin.UInt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class UIntRange extends n implements ClosedRange, OpenEndRange {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f77976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final UIntRange f77977g;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final UIntRange getEMPTY() {
            return UIntRange.f77977g;
        }

        private a() {
        }
    }

    static {
        kotlin.jvm.internal.l lVar = null;
        f77976f = new a(lVar);
        f77977g = new UIntRange(-1, 0, lVar);
    }

    public /* synthetic */ UIntRange(int i10, int i11, kotlin.jvm.internal.l lVar) {
        this(i10, i11);
    }

    /* JADX INFO: renamed from: getEndExclusive-pVg5ArA$annotations, reason: not valid java name */
    public static /* synthetic */ void m8629getEndExclusivepVg5ArA$annotations() {
    }

    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m8630containsWZ4Q5Ns(((UInt) comparable).m8271unboximpl());
    }

    /* JADX INFO: renamed from: contains-WZ4Q5Ns, reason: not valid java name */
    public boolean m8630containsWZ4Q5Ns(int i10) {
        return Integer.compare(m8667getFirstpVg5ArA() ^ Integer.MIN_VALUE, i10 ^ Integer.MIN_VALUE) <= 0 && Integer.compare(i10 ^ Integer.MIN_VALUE, m8668getLastpVg5ArA() ^ Integer.MIN_VALUE) <= 0;
    }

    @Override // kotlin.ranges.n
    public boolean equals(@Nullable Object obj) {
        if (obj instanceof UIntRange) {
            if (!isEmpty() || !((UIntRange) obj).isEmpty()) {
                UIntRange uIntRange = (UIntRange) obj;
                if (m8667getFirstpVg5ArA() != uIntRange.m8667getFirstpVg5ArA() || m8668getLastpVg5ArA() != uIntRange.m8668getLastpVg5ArA()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlin.ranges.OpenEndRange
    public /* bridge */ /* synthetic */ Comparable getEndExclusive() {
        return UInt.m8265boximpl(m8631getEndExclusivepVg5ArA());
    }

    /* JADX INFO: renamed from: getEndExclusive-pVg5ArA, reason: not valid java name */
    public int m8631getEndExclusivepVg5ArA() {
        if (m8668getLastpVg5ArA() != -1) {
            return UInt.m8266constructorimpl(m8668getLastpVg5ArA() + 1);
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
    }

    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ /* synthetic */ Comparable getEndInclusive() {
        return UInt.m8265boximpl(m8632getEndInclusivepVg5ArA());
    }

    /* JADX INFO: renamed from: getEndInclusive-pVg5ArA, reason: not valid java name */
    public int m8632getEndInclusivepVg5ArA() {
        return m8668getLastpVg5ArA();
    }

    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ /* synthetic */ Comparable getStart() {
        return UInt.m8265boximpl(m8633getStartpVg5ArA());
    }

    /* JADX INFO: renamed from: getStart-pVg5ArA, reason: not valid java name */
    public int m8633getStartpVg5ArA() {
        return m8667getFirstpVg5ArA();
    }

    @Override // kotlin.ranges.n
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (m8667getFirstpVg5ArA() * 31) + m8668getLastpVg5ArA();
    }

    @Override // kotlin.ranges.n, kotlin.ranges.ClosedRange
    public boolean isEmpty() {
        return Integer.compare(m8667getFirstpVg5ArA() ^ Integer.MIN_VALUE, m8668getLastpVg5ArA() ^ Integer.MIN_VALUE) > 0;
    }

    @Override // kotlin.ranges.n
    @NotNull
    public String toString() {
        return ((Object) UInt.m8270toStringimpl(m8667getFirstpVg5ArA())) + ".." + ((Object) UInt.m8270toStringimpl(m8668getLastpVg5ArA()));
    }

    private UIntRange(int i10, int i11) {
        super(i10, i11, 1, null);
    }
}
