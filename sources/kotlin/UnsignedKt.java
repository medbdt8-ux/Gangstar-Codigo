package kotlin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class UnsignedKt {
    public static final int doubleToUInt(double d10) {
        if (Double.isNaN(d10) || d10 <= uintToDouble(0)) {
            return 0;
        }
        if (d10 >= uintToDouble(-1)) {
            return -1;
        }
        return d10 <= 2.147483647E9d ? UInt.m8266constructorimpl((int) d10) : UInt.m8266constructorimpl(UInt.m8266constructorimpl((int) (d10 - ((double) Integer.MAX_VALUE))) + UInt.m8266constructorimpl(Integer.MAX_VALUE));
    }

    public static final long doubleToULong(double d10) {
        if (Double.isNaN(d10) || d10 <= ulongToDouble(0L)) {
            return 0L;
        }
        if (d10 >= ulongToDouble(-1L)) {
            return -1L;
        }
        return d10 < 9.223372036854776E18d ? ULong.m8291constructorimpl((long) d10) : ULong.m8291constructorimpl(ULong.m8291constructorimpl((long) (d10 - 9.223372036854776E18d)) - Long.MIN_VALUE);
    }

    public static final int uintCompare(int i10, int i11) {
        return Intrinsics.compare(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: uintDivide-J1ME1BU, reason: not valid java name */
    public static final int m8340uintDivideJ1ME1BU(int i10, int i11) {
        return UInt.m8266constructorimpl((int) ((((long) i10) & 4294967295L) / (((long) i11) & 4294967295L)));
    }

    /* JADX INFO: renamed from: uintRemainder-J1ME1BU, reason: not valid java name */
    public static final int m8341uintRemainderJ1ME1BU(int i10, int i11) {
        return UInt.m8266constructorimpl((int) ((((long) i10) & 4294967295L) % (((long) i11) & 4294967295L)));
    }

    public static final double uintToDouble(int i10) {
        return ((double) (Integer.MAX_VALUE & i10)) + (((double) ((i10 >>> 31) << 30)) * ((double) 2));
    }

    public static final int ulongCompare(long j10, long j11) {
        return Intrinsics.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: ulongDivide-eb3DHEI, reason: not valid java name */
    public static final long m8342ulongDivideeb3DHEI(long j10, long j11) {
        if (j11 < 0) {
            return Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) < 0 ? ULong.m8291constructorimpl(0L) : ULong.m8291constructorimpl(1L);
        }
        if (j10 >= 0) {
            return ULong.m8291constructorimpl(j10 / j11);
        }
        long j12 = ((j10 >>> 1) / j11) << 1;
        return ULong.m8291constructorimpl(j12 + ((long) (Long.compare(ULong.m8291constructorimpl(j10 - (j12 * j11)) ^ Long.MIN_VALUE, ULong.m8291constructorimpl(j11) ^ Long.MIN_VALUE) < 0 ? 0 : 1)));
    }

    /* JADX INFO: renamed from: ulongRemainder-eb3DHEI, reason: not valid java name */
    public static final long m8343ulongRemaindereb3DHEI(long j10, long j11) {
        if (j11 < 0) {
            return Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) < 0 ? j10 : ULong.m8291constructorimpl(j10 - j11);
        }
        if (j10 >= 0) {
            return ULong.m8291constructorimpl(j10 % j11);
        }
        long j12 = j10 - ((((j10 >>> 1) / j11) << 1) * j11);
        if (Long.compare(ULong.m8291constructorimpl(j12) ^ Long.MIN_VALUE, ULong.m8291constructorimpl(j11) ^ Long.MIN_VALUE) < 0) {
            j11 = 0;
        }
        return ULong.m8291constructorimpl(j12 - j11);
    }

    public static final double ulongToDouble(long j10) {
        return ((j10 >>> 11) * ((double) 2048)) + (j10 & 2047);
    }

    @NotNull
    public static final String ulongToString(long j10, int i10) {
        if (j10 >= 0) {
            String string = Long.toString(j10, kotlin.text.b.checkRadix(i10));
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        long j11 = i10;
        long j12 = ((j10 >>> 1) / j11) << 1;
        long j13 = j10 - (j12 * j11);
        if (j13 >= j11) {
            j13 -= j11;
            j12++;
        }
        StringBuilder sb2 = new StringBuilder();
        String string2 = Long.toString(j12, kotlin.text.b.checkRadix(i10));
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        sb2.append(string2);
        String string3 = Long.toString(j13, kotlin.text.b.checkRadix(i10));
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        sb2.append(string3);
        return sb2.toString();
    }
}
