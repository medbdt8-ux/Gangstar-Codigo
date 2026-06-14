package kotlin.ranges;

import kotlin.ULong;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ULongRange extends p implements ClosedRange, OpenEndRange {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f77978f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ULongRange f77979g = new ULongRange(-1, 0, null);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final ULongRange getEMPTY() {
            return ULongRange.f77979g;
        }

        private a() {
        }
    }

    public /* synthetic */ ULongRange(long j10, long j11, kotlin.jvm.internal.l lVar) {
        this(j10, j11);
    }

    /* JADX INFO: renamed from: getEndExclusive-s-VKNKU$annotations, reason: not valid java name */
    public static /* synthetic */ void m8634getEndExclusivesVKNKU$annotations() {
    }

    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m8635containsVKZWuLQ(((ULong) comparable).m8296unboximpl());
    }

    /* JADX INFO: renamed from: contains-VKZWuLQ, reason: not valid java name */
    public boolean m8635containsVKZWuLQ(long j10) {
        return Long.compare(m8671getFirstsVKNKU() ^ Long.MIN_VALUE, j10 ^ Long.MIN_VALUE) <= 0 && Long.compare(j10 ^ Long.MIN_VALUE, m8672getLastsVKNKU() ^ Long.MIN_VALUE) <= 0;
    }

    @Override // kotlin.ranges.p
    public boolean equals(@Nullable Object obj) {
        if (obj instanceof ULongRange) {
            if (!isEmpty() || !((ULongRange) obj).isEmpty()) {
                ULongRange uLongRange = (ULongRange) obj;
                if (m8671getFirstsVKNKU() != uLongRange.m8671getFirstsVKNKU() || m8672getLastsVKNKU() != uLongRange.m8672getLastsVKNKU()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlin.ranges.OpenEndRange
    public /* bridge */ /* synthetic */ Comparable getEndExclusive() {
        return ULong.m8290boximpl(m8636getEndExclusivesVKNKU());
    }

    /* JADX INFO: renamed from: getEndExclusive-s-VKNKU, reason: not valid java name */
    public long m8636getEndExclusivesVKNKU() {
        if (m8672getLastsVKNKU() != -1) {
            return ULong.m8291constructorimpl(m8672getLastsVKNKU() + ULong.m8291constructorimpl(((long) 1) & 4294967295L));
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
    }

    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ /* synthetic */ Comparable getEndInclusive() {
        return ULong.m8290boximpl(m8637getEndInclusivesVKNKU());
    }

    /* JADX INFO: renamed from: getEndInclusive-s-VKNKU, reason: not valid java name */
    public long m8637getEndInclusivesVKNKU() {
        return m8672getLastsVKNKU();
    }

    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ /* synthetic */ Comparable getStart() {
        return ULong.m8290boximpl(m8638getStartsVKNKU());
    }

    /* JADX INFO: renamed from: getStart-s-VKNKU, reason: not valid java name */
    public long m8638getStartsVKNKU() {
        return m8671getFirstsVKNKU();
    }

    @Override // kotlin.ranges.p
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((int) ULong.m8291constructorimpl(m8671getFirstsVKNKU() ^ ULong.m8291constructorimpl(m8671getFirstsVKNKU() >>> 32))) * 31) + ((int) ULong.m8291constructorimpl(m8672getLastsVKNKU() ^ ULong.m8291constructorimpl(m8672getLastsVKNKU() >>> 32)));
    }

    @Override // kotlin.ranges.p, kotlin.ranges.ClosedRange
    public boolean isEmpty() {
        return Long.compare(m8671getFirstsVKNKU() ^ Long.MIN_VALUE, m8672getLastsVKNKU() ^ Long.MIN_VALUE) > 0;
    }

    @Override // kotlin.ranges.p
    @NotNull
    public String toString() {
        return ((Object) ULong.m8295toStringimpl(m8671getFirstsVKNKU())) + ".." + ((Object) ULong.m8295toStringimpl(m8672getLastsVKNKU()));
    }

    private ULongRange(long j10, long j11) {
        super(j10, j11, 1L, null);
    }
}
