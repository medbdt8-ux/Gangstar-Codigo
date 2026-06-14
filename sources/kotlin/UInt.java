package kotlin;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class UInt implements Comparable<UInt> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f77521b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f77522a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ UInt(int i10) {
        this.f77522a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UInt m8265boximpl(int i10) {
        return new UInt(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m8266constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m8267equalsimpl(int i10, Object obj) {
        return (obj instanceof UInt) && i10 == ((UInt) obj).m8271unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m8268equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m8269hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m8270toStringimpl(int i10) {
        return String.valueOf(((long) i10) & 4294967295L);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UInt uInt) {
        return UnsignedKt.uintCompare(m8271unboximpl(), uInt.m8271unboximpl());
    }

    public boolean equals(Object obj) {
        return m8267equalsimpl(this.f77522a, obj);
    }

    public int hashCode() {
        return m8269hashCodeimpl(this.f77522a);
    }

    @NotNull
    public String toString() {
        return m8270toStringimpl(this.f77522a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m8271unboximpl() {
        return this.f77522a;
    }
}
