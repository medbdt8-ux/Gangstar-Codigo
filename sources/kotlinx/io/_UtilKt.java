package kotlinx.io;

import kotlin.text.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class _UtilKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f79192a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final int and(byte b10, int i10) {
        return b10 & i10;
    }

    public static final void checkBounds(int i10, int i11, int i12) {
        checkBounds(i10, i11, i12);
    }

    public static final void checkByteCount(long j10) {
        if (j10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("byteCount (" + j10 + ") < 0").toString());
    }

    public static final void checkOffsetAndCount(long j10, long j11, long j12) {
        if (j11 < 0 || j11 > j10 || j10 - j11 < j12 || j12 < 0) {
            throw new IllegalArgumentException("offset (" + j11 + ") and byteCount (" + j12 + ") are not within the range [0..size(" + j10 + "))");
        }
    }

    @NotNull
    public static final char[] getHEX_DIGIT_CHARS() {
        return f79192a;
    }

    public static final int hexNumberLength(long j10) {
        if (j10 == 0) {
            return 1;
        }
        return (67 - Long.numberOfLeadingZeros(j10)) / 4;
    }

    public static final long minOf(long j10, int i10) {
        return Math.min(j10, i10);
    }

    public static final int reverseBytesCommon(int i10) {
        return ((i10 & 255) << 24) | (((-16777216) & i10) >>> 24) | ((16711680 & i10) >>> 8) | ((65280 & i10) << 8);
    }

    public static final int shl(byte b10, int i10) {
        return b10 << i10;
    }

    public static final int shr(byte b10, int i10) {
        return b10 >> i10;
    }

    @NotNull
    public static final String toHexString(byte b10) {
        char[] cArr = f79192a;
        return j.concatToString(new char[]{cArr[(b10 >> 4) & 15], cArr[b10 & 15]});
    }

    public static final byte xor(byte b10, byte b11) {
        return (byte) (b10 ^ b11);
    }

    public static final long and(byte b10, long j10) {
        return ((long) b10) & j10;
    }

    public static final void checkBounds(long j10, long j11, long j12) {
        if (j11 < 0 || j12 > j10) {
            throw new IndexOutOfBoundsException("startIndex (" + j11 + ") and endIndex (" + j12 + ") are not within the range [0..size(" + j10 + "))");
        }
        if (j11 <= j12) {
            return;
        }
        throw new IllegalArgumentException("startIndex (" + j11 + ") > endIndex (" + j12 + ')');
    }

    public static final long minOf(int i10, long j10) {
        return Math.min(i10, j10);
    }

    public static final long reverseBytesCommon(long j10) {
        return ((j10 & 255) << 56) | (((-72057594037927936L) & j10) >>> 56) | ((71776119061217280L & j10) >>> 40) | ((280375465082880L & j10) >>> 24) | ((1095216660480L & j10) >>> 8) | ((4278190080L & j10) << 8) | ((16711680 & j10) << 24) | ((65280 & j10) << 40);
    }

    public static final long and(int i10, long j10) {
        return ((long) i10) & j10;
    }

    public static final short reverseBytesCommon(short s10) {
        return (short) (((s10 & 255) << 8) | ((65280 & s10) >>> 8));
    }

    @NotNull
    public static final String toHexString(int i10) {
        int i11 = 0;
        if (i10 == 0) {
            return "0";
        }
        char[] cArr = f79192a;
        char[] cArr2 = {cArr[(i10 >> 28) & 15], cArr[(i10 >> 24) & 15], cArr[(i10 >> 20) & 15], cArr[(i10 >> 16) & 15], cArr[(i10 >> 12) & 15], cArr[(i10 >> 8) & 15], cArr[(i10 >> 4) & 15], cArr[i10 & 15]};
        while (i11 < 8 && cArr2[i11] == '0') {
            i11++;
        }
        return j.concatToString(cArr2, i11, 8);
    }

    @NotNull
    public static final String toHexString(long j10) {
        if (j10 == 0) {
            return "0";
        }
        char[] cArr = f79192a;
        char[] cArr2 = {cArr[(int) ((j10 >> 60) & 15)], cArr[(int) ((j10 >> 56) & 15)], cArr[(int) ((j10 >> 52) & 15)], cArr[(int) ((j10 >> 48) & 15)], cArr[(int) ((j10 >> 44) & 15)], cArr[(int) ((j10 >> 40) & 15)], cArr[(int) ((j10 >> 36) & 15)], cArr[(int) ((j10 >> 32) & 15)], cArr[(int) ((j10 >> 28) & 15)], cArr[(int) ((j10 >> 24) & 15)], cArr[(int) ((j10 >> 20) & 15)], cArr[(int) ((j10 >> 16) & 15)], cArr[(int) ((j10 >> 12) & 15)], cArr[(int) ((j10 >> 8) & 15)], cArr[(int) ((j10 >> 4) & 15)], cArr[(int) (j10 & 15)]};
        int i10 = 0;
        while (i10 < 16 && cArr2[i10] == '0') {
            i10++;
        }
        return j.concatToString(cArr2, i10, 16);
    }
}
