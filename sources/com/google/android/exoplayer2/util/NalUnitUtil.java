package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class NalUnitUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f25237a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f25238b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f25239c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int[] f25240d = new int[10];

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f25242b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f25243c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f25244d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f25245e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f25246f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f25247g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f25248h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f25249i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final float f25250j;

        public a(int i10, boolean z10, int i11, int i12, int[] iArr, int i13, int i14, int i15, int i16, float f10) {
            this.f25241a = i10;
            this.f25242b = z10;
            this.f25243c = i11;
            this.f25244d = i12;
            this.f25245e = iArr;
            this.f25246f = i13;
            this.f25247g = i14;
            this.f25248h = i15;
            this.f25249i = i16;
            this.f25250j = f10;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f25253c;

        public b(int i10, int i11, boolean z10) {
            this.f25251a = i10;
            this.f25252b = i11;
            this.f25253c = z10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25255b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f25256c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f25257d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f25258e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f25259f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f25260g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f25261h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f25262i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f25263j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f25264k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f25265l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f25266m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final boolean f25267n;

        public c(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f10, boolean z10, boolean z11, int i17, int i18, int i19, boolean z12) {
            this.f25254a = i10;
            this.f25255b = i11;
            this.f25256c = i12;
            this.f25257d = i13;
            this.f25258e = i14;
            this.f25259f = i15;
            this.f25260g = i16;
            this.f25261h = f10;
            this.f25262i = z10;
            this.f25263j = z11;
            this.f25264k = i17;
            this.f25265l = i18;
            this.f25266m = i19;
            this.f25267n = z12;
        }
    }

    private static int a(byte[] bArr, int i10, int i11) {
        while (i10 < i11 - 2) {
            if (bArr[i10] == 0 && bArr[i10 + 1] == 0 && bArr[i10 + 2] == 3) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    private static void b(r rVar) {
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = 0;
            while (i11 < 6) {
                int i12 = 1;
                if (rVar.readBit()) {
                    int iMin = Math.min(64, 1 << ((i10 << 1) + 4));
                    if (i10 > 1) {
                        rVar.readSignedExpGolombCodedInt();
                    }
                    for (int i13 = 0; i13 < iMin; i13++) {
                        rVar.readSignedExpGolombCodedInt();
                    }
                } else {
                    rVar.readUnsignedExpGolombCodedInt();
                }
                if (i10 == 3) {
                    i12 = 3;
                }
                i11 += i12;
            }
        }
    }

    private static void c(r rVar, int i10) {
        int signedExpGolombCodedInt = 8;
        int i11 = 8;
        for (int i12 = 0; i12 < i10; i12++) {
            if (signedExpGolombCodedInt != 0) {
                signedExpGolombCodedInt = ((rVar.readSignedExpGolombCodedInt() + i11) + 256) % 256;
            }
            if (signedExpGolombCodedInt != 0) {
                i11 = signedExpGolombCodedInt;
            }
        }
    }

    public static void clearPrefixFlags(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    private static void d(r rVar) {
        int unsignedExpGolombCodedInt = rVar.readUnsignedExpGolombCodedInt();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i10 = -1;
        int i11 = -1;
        for (int i12 = 0; i12 < unsignedExpGolombCodedInt; i12++) {
            if (i12 == 0 || !rVar.readBit()) {
                int unsignedExpGolombCodedInt2 = rVar.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt3 = rVar.readUnsignedExpGolombCodedInt();
                int[] iArr2 = new int[unsignedExpGolombCodedInt2];
                for (int i13 = 0; i13 < unsignedExpGolombCodedInt2; i13++) {
                    iArr2[i13] = rVar.readUnsignedExpGolombCodedInt() + 1;
                    rVar.skipBit();
                }
                int[] iArr3 = new int[unsignedExpGolombCodedInt3];
                for (int i14 = 0; i14 < unsignedExpGolombCodedInt3; i14++) {
                    iArr3[i14] = rVar.readUnsignedExpGolombCodedInt() + 1;
                    rVar.skipBit();
                }
                i10 = unsignedExpGolombCodedInt2;
                iArr = iArr2;
                i11 = unsignedExpGolombCodedInt3;
                iArrCopyOf = iArr3;
            } else {
                int i15 = i10 + i11;
                int unsignedExpGolombCodedInt4 = (1 - ((rVar.readBit() ? 1 : 0) * 2)) * (rVar.readUnsignedExpGolombCodedInt() + 1);
                int i16 = i15 + 1;
                boolean[] zArr = new boolean[i16];
                for (int i17 = 0; i17 <= i15; i17++) {
                    if (rVar.readBit()) {
                        zArr[i17] = true;
                    } else {
                        zArr[i17] = rVar.readBit();
                    }
                }
                int[] iArr4 = new int[i16];
                int[] iArr5 = new int[i16];
                int i18 = 0;
                for (int i19 = i11 - 1; i19 >= 0; i19--) {
                    int i20 = iArrCopyOf[i19] + unsignedExpGolombCodedInt4;
                    if (i20 < 0 && zArr[i10 + i19]) {
                        iArr4[i18] = i20;
                        i18++;
                    }
                }
                if (unsignedExpGolombCodedInt4 < 0 && zArr[i15]) {
                    iArr4[i18] = unsignedExpGolombCodedInt4;
                    i18++;
                }
                for (int i21 = 0; i21 < i10; i21++) {
                    int i22 = iArr[i21] + unsignedExpGolombCodedInt4;
                    if (i22 < 0 && zArr[i21]) {
                        iArr4[i18] = i22;
                        i18++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i18);
                int i23 = 0;
                for (int i24 = i10 - 1; i24 >= 0; i24--) {
                    int i25 = iArr[i24] + unsignedExpGolombCodedInt4;
                    if (i25 > 0 && zArr[i24]) {
                        iArr5[i23] = i25;
                        i23++;
                    }
                }
                if (unsignedExpGolombCodedInt4 > 0 && zArr[i15]) {
                    iArr5[i23] = unsignedExpGolombCodedInt4;
                    i23++;
                }
                for (int i26 = 0; i26 < i11; i26++) {
                    int i27 = iArrCopyOf[i26] + unsignedExpGolombCodedInt4;
                    if (i27 > 0 && zArr[i10 + i26]) {
                        iArr5[i23] = i27;
                        i23++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i23);
                iArr = iArrCopyOf2;
                i10 = i18;
                i11 = i23;
            }
        }
    }

    public static void discardToSps(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = i10 + 1;
            if (i12 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i13 = byteBuffer.get(i10) & 255;
            if (i11 == 3) {
                if (i13 == 1 && (byteBuffer.get(i12) & 31) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i10 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i13 == 0) {
                i11++;
            }
            if (i13 != 0) {
                i11 = 0;
            }
            i10 = i12;
        }
    }

    public static int findNalUnit(byte[] bArr, int i10, int i11, boolean[] zArr) {
        int i12 = i11 - i10;
        Assertions.checkState(i12 >= 0);
        if (i12 == 0) {
            return i11;
        }
        if (zArr[0]) {
            clearPrefixFlags(zArr);
            return i10 - 3;
        }
        if (i12 > 1 && zArr[1] && bArr[i10] == 1) {
            clearPrefixFlags(zArr);
            return i10 - 2;
        }
        if (i12 > 2 && zArr[2] && bArr[i10] == 0 && bArr[i10 + 1] == 1) {
            clearPrefixFlags(zArr);
            return i10 - 1;
        }
        int i13 = i11 - 1;
        int i14 = i10 + 2;
        while (i14 < i13) {
            byte b10 = bArr[i14];
            if ((b10 & 254) == 0) {
                int i15 = i14 - 2;
                if (bArr[i15] == 0 && bArr[i14 - 1] == 0 && b10 == 1) {
                    clearPrefixFlags(zArr);
                    return i15;
                }
                i14 -= 2;
            }
            i14 += 3;
        }
        zArr[0] = i12 <= 2 ? !(i12 != 2 ? !(zArr[1] && bArr[i13] == 1) : !(zArr[2] && bArr[i11 + (-2)] == 0 && bArr[i13] == 1)) : bArr[i11 + (-3)] == 0 && bArr[i11 + (-2)] == 0 && bArr[i13] == 1;
        zArr[1] = i12 <= 1 ? zArr[2] && bArr[i13] == 0 : bArr[i11 + (-2)] == 0 && bArr[i13] == 0;
        zArr[2] = bArr[i13] == 0;
        return i11;
    }

    public static int getH265NalUnitType(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 126) >> 1;
    }

    public static int getNalUnitType(byte[] bArr, int i10) {
        return bArr[i10 + 3] & 31;
    }

    public static boolean isNalUnitSei(@Nullable String str, byte b10) {
        if ("video/avc".equals(str) && (b10 & 31) == 6) {
            return true;
        }
        return "video/hevc".equals(str) && ((b10 & 126) >> 1) == 39;
    }

    public static a parseH265SpsNalUnit(byte[] bArr, int i10, int i11) {
        return parseH265SpsNalUnitPayload(bArr, i10 + 2, i11);
    }

    public static a parseH265SpsNalUnitPayload(byte[] bArr, int i10, int i11) {
        r rVar = new r(bArr, i10, i11);
        rVar.skipBits(4);
        int bits = rVar.readBits(3);
        rVar.skipBit();
        int bits2 = rVar.readBits(2);
        boolean bit = rVar.readBit();
        int bits3 = rVar.readBits(5);
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i13 >= 32) {
                break;
            }
            if (rVar.readBit()) {
                i12 |= 1 << i13;
            }
            i13++;
        }
        int[] iArr = new int[6];
        for (int i14 = 0; i14 < 6; i14++) {
            iArr[i14] = rVar.readBits(8);
        }
        int bits4 = rVar.readBits(8);
        int i15 = 0;
        for (int i16 = 0; i16 < bits; i16++) {
            if (rVar.readBit()) {
                i15 += 89;
            }
            if (rVar.readBit()) {
                i15 += 8;
            }
        }
        rVar.skipBits(i15);
        if (bits > 0) {
            rVar.skipBits((8 - bits) * 2);
        }
        int unsignedExpGolombCodedInt = rVar.readUnsignedExpGolombCodedInt();
        int unsignedExpGolombCodedInt2 = rVar.readUnsignedExpGolombCodedInt();
        if (unsignedExpGolombCodedInt2 == 3) {
            rVar.skipBit();
        }
        int unsignedExpGolombCodedInt3 = rVar.readUnsignedExpGolombCodedInt();
        int unsignedExpGolombCodedInt4 = rVar.readUnsignedExpGolombCodedInt();
        if (rVar.readBit()) {
            int unsignedExpGolombCodedInt5 = rVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt6 = rVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt7 = rVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt8 = rVar.readUnsignedExpGolombCodedInt();
            unsignedExpGolombCodedInt3 -= ((unsignedExpGolombCodedInt2 == 1 || unsignedExpGolombCodedInt2 == 2) ? 2 : 1) * (unsignedExpGolombCodedInt5 + unsignedExpGolombCodedInt6);
            unsignedExpGolombCodedInt4 -= (unsignedExpGolombCodedInt2 == 1 ? 2 : 1) * (unsignedExpGolombCodedInt7 + unsignedExpGolombCodedInt8);
        }
        int i17 = unsignedExpGolombCodedInt3;
        rVar.readUnsignedExpGolombCodedInt();
        rVar.readUnsignedExpGolombCodedInt();
        int unsignedExpGolombCodedInt9 = rVar.readUnsignedExpGolombCodedInt();
        for (int i18 = rVar.readBit() ? 0 : bits; i18 <= bits; i18++) {
            rVar.readUnsignedExpGolombCodedInt();
            rVar.readUnsignedExpGolombCodedInt();
            rVar.readUnsignedExpGolombCodedInt();
        }
        rVar.readUnsignedExpGolombCodedInt();
        rVar.readUnsignedExpGolombCodedInt();
        rVar.readUnsignedExpGolombCodedInt();
        rVar.readUnsignedExpGolombCodedInt();
        rVar.readUnsignedExpGolombCodedInt();
        rVar.readUnsignedExpGolombCodedInt();
        if (rVar.readBit() && rVar.readBit()) {
            b(rVar);
        }
        rVar.skipBits(2);
        if (rVar.readBit()) {
            rVar.skipBits(8);
            rVar.readUnsignedExpGolombCodedInt();
            rVar.readUnsignedExpGolombCodedInt();
            rVar.skipBit();
        }
        d(rVar);
        if (rVar.readBit()) {
            for (int i19 = 0; i19 < rVar.readUnsignedExpGolombCodedInt(); i19++) {
                rVar.skipBits(unsignedExpGolombCodedInt9 + 5);
            }
        }
        rVar.skipBits(2);
        float f10 = 1.0f;
        if (rVar.readBit()) {
            if (rVar.readBit()) {
                int bits5 = rVar.readBits(8);
                if (bits5 == 255) {
                    int bits6 = rVar.readBits(16);
                    int bits7 = rVar.readBits(16);
                    if (bits6 != 0 && bits7 != 0) {
                        f10 = bits6 / bits7;
                    }
                } else {
                    float[] fArr = f25238b;
                    if (bits5 < fArr.length) {
                        f10 = fArr[bits5];
                    } else {
                        Log.w("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + bits5);
                    }
                }
            }
            if (rVar.readBit()) {
                rVar.skipBit();
            }
            if (rVar.readBit()) {
                rVar.skipBits(4);
                if (rVar.readBit()) {
                    rVar.skipBits(24);
                }
            }
            if (rVar.readBit()) {
                rVar.readUnsignedExpGolombCodedInt();
                rVar.readUnsignedExpGolombCodedInt();
            }
            rVar.skipBit();
            if (rVar.readBit()) {
                unsignedExpGolombCodedInt4 *= 2;
            }
        }
        return new a(bits2, bit, bits3, i12, iArr, bits4, unsignedExpGolombCodedInt, i17, unsignedExpGolombCodedInt4, f10);
    }

    public static b parsePpsNalUnit(byte[] bArr, int i10, int i11) {
        return parsePpsNalUnitPayload(bArr, i10 + 1, i11);
    }

    public static b parsePpsNalUnitPayload(byte[] bArr, int i10, int i11) {
        r rVar = new r(bArr, i10, i11);
        int unsignedExpGolombCodedInt = rVar.readUnsignedExpGolombCodedInt();
        int unsignedExpGolombCodedInt2 = rVar.readUnsignedExpGolombCodedInt();
        rVar.skipBit();
        return new b(unsignedExpGolombCodedInt, unsignedExpGolombCodedInt2, rVar.readBit());
    }

    public static c parseSpsNalUnit(byte[] bArr, int i10, int i11) {
        return parseSpsNalUnitPayload(bArr, i10 + 1, i11);
    }

    public static c parseSpsNalUnitPayload(byte[] bArr, int i10, int i11) {
        int unsignedExpGolombCodedInt;
        boolean bit;
        int i12;
        boolean z10;
        boolean z11;
        int unsignedExpGolombCodedInt2;
        float f10;
        int i13;
        r rVar = new r(bArr, i10, i11);
        int bits = rVar.readBits(8);
        int bits2 = rVar.readBits(8);
        int bits3 = rVar.readBits(8);
        int unsignedExpGolombCodedInt3 = rVar.readUnsignedExpGolombCodedInt();
        if (bits == 100 || bits == 110 || bits == 122 || bits == 244 || bits == 44 || bits == 83 || bits == 86 || bits == 118 || bits == 128 || bits == 138) {
            unsignedExpGolombCodedInt = rVar.readUnsignedExpGolombCodedInt();
            bit = unsignedExpGolombCodedInt == 3 ? rVar.readBit() : false;
            rVar.readUnsignedExpGolombCodedInt();
            rVar.readUnsignedExpGolombCodedInt();
            rVar.skipBit();
            if (rVar.readBit()) {
                int i14 = unsignedExpGolombCodedInt != 3 ? 8 : 12;
                int i15 = 0;
                while (i15 < i14) {
                    if (rVar.readBit()) {
                        c(rVar, i15 < 6 ? 16 : 64);
                    }
                    i15++;
                }
            }
        } else {
            unsignedExpGolombCodedInt = 1;
            bit = false;
        }
        int unsignedExpGolombCodedInt4 = rVar.readUnsignedExpGolombCodedInt() + 4;
        int unsignedExpGolombCodedInt5 = rVar.readUnsignedExpGolombCodedInt();
        if (unsignedExpGolombCodedInt5 == 0) {
            i12 = unsignedExpGolombCodedInt;
            z10 = bit;
            unsignedExpGolombCodedInt2 = rVar.readUnsignedExpGolombCodedInt() + 4;
            z11 = false;
        } else {
            if (unsignedExpGolombCodedInt5 == 1) {
                boolean bit2 = rVar.readBit();
                rVar.readSignedExpGolombCodedInt();
                rVar.readSignedExpGolombCodedInt();
                z10 = bit;
                long unsignedExpGolombCodedInt6 = rVar.readUnsignedExpGolombCodedInt();
                i12 = unsignedExpGolombCodedInt;
                for (int i16 = 0; i16 < unsignedExpGolombCodedInt6; i16++) {
                    rVar.readUnsignedExpGolombCodedInt();
                }
                z11 = bit2;
            } else {
                i12 = unsignedExpGolombCodedInt;
                z10 = bit;
                z11 = false;
            }
            unsignedExpGolombCodedInt2 = 0;
        }
        int unsignedExpGolombCodedInt7 = rVar.readUnsignedExpGolombCodedInt();
        rVar.skipBit();
        int unsignedExpGolombCodedInt8 = rVar.readUnsignedExpGolombCodedInt() + 1;
        int unsignedExpGolombCodedInt9 = rVar.readUnsignedExpGolombCodedInt() + 1;
        boolean bit3 = rVar.readBit();
        int i17 = (2 - (bit3 ? 1 : 0)) * unsignedExpGolombCodedInt9;
        if (!bit3) {
            rVar.skipBit();
        }
        rVar.skipBit();
        int i18 = unsignedExpGolombCodedInt8 * 16;
        int i19 = i17 * 16;
        if (rVar.readBit()) {
            int unsignedExpGolombCodedInt10 = rVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt11 = rVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt12 = rVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt13 = rVar.readUnsignedExpGolombCodedInt();
            if (i12 == 0) {
                i13 = 2 - (bit3 ? 1 : 0);
            } else {
                int i20 = i12;
                i = i20 == 3 ? 1 : 2;
                i13 = (2 - (bit3 ? 1 : 0)) * (i20 == 1 ? 2 : 1);
            }
            i18 -= (unsignedExpGolombCodedInt10 + unsignedExpGolombCodedInt11) * i;
            i19 -= (unsignedExpGolombCodedInt12 + unsignedExpGolombCodedInt13) * i13;
        }
        int i21 = i18;
        int i22 = i19;
        float f11 = 1.0f;
        if (rVar.readBit() && rVar.readBit()) {
            int bits4 = rVar.readBits(8);
            if (bits4 == 255) {
                int bits5 = rVar.readBits(16);
                int bits6 = rVar.readBits(16);
                if (bits5 != 0 && bits6 != 0) {
                    f11 = bits5 / bits6;
                }
            } else {
                float[] fArr = f25238b;
                if (bits4 < fArr.length) {
                    f10 = fArr[bits4];
                } else {
                    Log.w("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + bits4);
                }
            }
            f10 = f11;
        } else {
            f10 = f11;
        }
        return new c(bits, bits2, bits3, unsignedExpGolombCodedInt3, unsignedExpGolombCodedInt7, i21, i22, f10, z10, bit3, unsignedExpGolombCodedInt4, unsignedExpGolombCodedInt5, unsignedExpGolombCodedInt2, z11);
    }

    public static int unescapeStream(byte[] bArr, int i10) {
        int i11;
        synchronized (f25239c) {
            int iA = 0;
            int i12 = 0;
            while (iA < i10) {
                try {
                    iA = a(bArr, iA, i10);
                    if (iA < i10) {
                        int[] iArr = f25240d;
                        if (iArr.length <= i12) {
                            f25240d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f25240d[i12] = iA;
                        iA += 3;
                        i12++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i11 = i10 - i12;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < i12; i15++) {
                int i16 = f25240d[i15] - i14;
                System.arraycopy(bArr, i14, bArr, i13, i16);
                int i17 = i13 + i16;
                int i18 = i17 + 1;
                bArr[i17] = 0;
                i13 = i17 + 2;
                bArr[i18] = 0;
                i14 += i16 + 3;
            }
            System.arraycopy(bArr, i14, bArr, i13, i11 - i13);
        }
        return i11;
    }
}
