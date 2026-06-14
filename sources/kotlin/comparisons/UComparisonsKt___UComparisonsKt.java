package kotlin.comparisons;

import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class UComparisonsKt___UComparisonsKt {
    /* JADX INFO: renamed from: maxOf-5PvTz6A, reason: not valid java name */
    public static final short m8601maxOf5PvTz6A(short s10, short s11) {
        return Intrinsics.compare(s10 & 65535, 65535 & s11) >= 0 ? s10 : s11;
    }

    /* JADX INFO: renamed from: maxOf-J1ME1BU, reason: not valid java name */
    public static final int m8602maxOfJ1ME1BU(int i10, int i11) {
        return Integer.compare(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE) >= 0 ? i10 : i11;
    }

    /* JADX INFO: renamed from: maxOf-Kr8caGY, reason: not valid java name */
    public static final byte m8603maxOfKr8caGY(byte b10, byte b11) {
        return Intrinsics.compare(b10 & 255, b11 & 255) >= 0 ? b10 : b11;
    }

    /* JADX INFO: renamed from: maxOf-Md2H83M, reason: not valid java name */
    public static final int m8604maxOfMd2H83M(int i10, @NotNull int... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM8280getSizeimpl = UIntArray.m8280getSizeimpl(other);
        for (int i11 = 0; i11 < iM8280getSizeimpl; i11++) {
            i10 = m8602maxOfJ1ME1BU(i10, UIntArray.m8279getpVg5ArA(other, i11));
        }
        return i10;
    }

    /* JADX INFO: renamed from: maxOf-R03FKyM, reason: not valid java name */
    public static final long m8605maxOfR03FKyM(long j10, @NotNull long... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM8305getSizeimpl = ULongArray.m8305getSizeimpl(other);
        for (int i10 = 0; i10 < iM8305getSizeimpl; i10++) {
            j10 = m8607maxOfeb3DHEI(j10, ULongArray.m8304getsVKNKU(other, i10));
        }
        return j10;
    }

    /* JADX INFO: renamed from: maxOf-Wr6uiD8, reason: not valid java name */
    public static final byte m8606maxOfWr6uiD8(byte b10, @NotNull byte... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM8255getSizeimpl = UByteArray.m8255getSizeimpl(other);
        for (int i10 = 0; i10 < iM8255getSizeimpl; i10++) {
            b10 = m8603maxOfKr8caGY(b10, UByteArray.m8254getw2LRezQ(other, i10));
        }
        return b10;
    }

    /* JADX INFO: renamed from: maxOf-eb3DHEI, reason: not valid java name */
    public static final long m8607maxOfeb3DHEI(long j10, long j11) {
        return Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) >= 0 ? j10 : j11;
    }

    /* JADX INFO: renamed from: maxOf-t1qELG4, reason: not valid java name */
    public static final short m8608maxOft1qELG4(short s10, @NotNull short... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM8330getSizeimpl = UShortArray.m8330getSizeimpl(other);
        for (int i10 = 0; i10 < iM8330getSizeimpl; i10++) {
            s10 = m8601maxOf5PvTz6A(s10, UShortArray.m8329getMh2AYeg(other, i10));
        }
        return s10;
    }

    /* JADX INFO: renamed from: minOf-5PvTz6A, reason: not valid java name */
    public static final short m8609minOf5PvTz6A(short s10, short s11) {
        return Intrinsics.compare(s10 & 65535, 65535 & s11) <= 0 ? s10 : s11;
    }

    /* JADX INFO: renamed from: minOf-J1ME1BU, reason: not valid java name */
    public static final int m8610minOfJ1ME1BU(int i10, int i11) {
        return Integer.compare(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE) <= 0 ? i10 : i11;
    }

    /* JADX INFO: renamed from: minOf-Kr8caGY, reason: not valid java name */
    public static final byte m8611minOfKr8caGY(byte b10, byte b11) {
        return Intrinsics.compare(b10 & 255, b11 & 255) <= 0 ? b10 : b11;
    }

    /* JADX INFO: renamed from: minOf-Md2H83M, reason: not valid java name */
    public static final int m8612minOfMd2H83M(int i10, @NotNull int... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM8280getSizeimpl = UIntArray.m8280getSizeimpl(other);
        for (int i11 = 0; i11 < iM8280getSizeimpl; i11++) {
            i10 = m8610minOfJ1ME1BU(i10, UIntArray.m8279getpVg5ArA(other, i11));
        }
        return i10;
    }

    /* JADX INFO: renamed from: minOf-R03FKyM, reason: not valid java name */
    public static final long m8613minOfR03FKyM(long j10, @NotNull long... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM8305getSizeimpl = ULongArray.m8305getSizeimpl(other);
        for (int i10 = 0; i10 < iM8305getSizeimpl; i10++) {
            j10 = m8615minOfeb3DHEI(j10, ULongArray.m8304getsVKNKU(other, i10));
        }
        return j10;
    }

    /* JADX INFO: renamed from: minOf-Wr6uiD8, reason: not valid java name */
    public static final byte m8614minOfWr6uiD8(byte b10, @NotNull byte... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM8255getSizeimpl = UByteArray.m8255getSizeimpl(other);
        for (int i10 = 0; i10 < iM8255getSizeimpl; i10++) {
            b10 = m8611minOfKr8caGY(b10, UByteArray.m8254getw2LRezQ(other, i10));
        }
        return b10;
    }

    /* JADX INFO: renamed from: minOf-eb3DHEI, reason: not valid java name */
    public static final long m8615minOfeb3DHEI(long j10, long j11) {
        return Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) <= 0 ? j10 : j11;
    }

    /* JADX INFO: renamed from: minOf-t1qELG4, reason: not valid java name */
    public static final short m8616minOft1qELG4(short s10, @NotNull short... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM8330getSizeimpl = UShortArray.m8330getSizeimpl(other);
        for (int i10 = 0; i10 < iM8330getSizeimpl; i10++) {
            s10 = m8609minOf5PvTz6A(s10, UShortArray.m8329getMh2AYeg(other, i10));
        }
        return s10;
    }
}
