package kotlin;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ULong implements Comparable<ULong> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f77526b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f77527a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ ULong(long j10) {
        this.f77527a = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ULong m8290boximpl(long j10) {
        return new ULong(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m8291constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m8292equalsimpl(long j10, Object obj) {
        return (obj instanceof ULong) && j10 == ((ULong) obj).m8296unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m8293equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m8294hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m8295toStringimpl(long j10) {
        return UnsignedKt.ulongToString(j10, 10);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(ULong uLong) {
        return UnsignedKt.ulongCompare(m8296unboximpl(), uLong.m8296unboximpl());
    }

    public boolean equals(Object obj) {
        return m8292equalsimpl(this.f77527a, obj);
    }

    public int hashCode() {
        return m8294hashCodeimpl(this.f77527a);
    }

    @NotNull
    public String toString() {
        return m8295toStringimpl(this.f77527a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m8296unboximpl() {
        return this.f77527a;
    }
}
