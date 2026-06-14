package kotlin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class UByte implements Comparable<UByte> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f77516b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte f77517a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ UByte(byte b10) {
        this.f77517a = b10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UByte m8240boximpl(byte b10) {
        return new UByte(b10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static byte m8241constructorimpl(byte b10) {
        return b10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m8242equalsimpl(byte b10, Object obj) {
        return (obj instanceof UByte) && b10 == ((UByte) obj).m8246unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m8243equalsimpl0(byte b10, byte b11) {
        return b10 == b11;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m8244hashCodeimpl(byte b10) {
        return Byte.hashCode(b10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m8245toStringimpl(byte b10) {
        return String.valueOf(b10 & 255);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UByte uByte) {
        return Intrinsics.compare(m8246unboximpl() & 255, uByte.m8246unboximpl() & 255);
    }

    public boolean equals(Object obj) {
        return m8242equalsimpl(this.f77517a, obj);
    }

    public int hashCode() {
        return m8244hashCodeimpl(this.f77517a);
    }

    @NotNull
    public String toString() {
        return m8245toStringimpl(this.f77517a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ byte m8246unboximpl() {
        return this.f77517a;
    }
}
