package kotlin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class UShort implements Comparable<UShort> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f77531b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final short f77532a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ UShort(short s10) {
        this.f77532a = s10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UShort m8315boximpl(short s10) {
        return new UShort(s10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static short m8316constructorimpl(short s10) {
        return s10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m8317equalsimpl(short s10, Object obj) {
        return (obj instanceof UShort) && s10 == ((UShort) obj).m8321unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m8318equalsimpl0(short s10, short s11) {
        return s10 == s11;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m8319hashCodeimpl(short s10) {
        return Short.hashCode(s10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m8320toStringimpl(short s10) {
        return String.valueOf(s10 & 65535);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UShort uShort) {
        return Intrinsics.compare(m8321unboximpl() & 65535, uShort.m8321unboximpl() & 65535);
    }

    public boolean equals(Object obj) {
        return m8317equalsimpl(this.f77532a, obj);
    }

    public int hashCode() {
        return m8319hashCodeimpl(this.f77532a);
    }

    @NotNull
    public String toString() {
        return m8320toStringimpl(this.f77532a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ short m8321unboximpl() {
        return this.f77532a;
    }
}
