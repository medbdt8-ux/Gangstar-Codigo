package j$.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class Base64 {
    public static Encoder getEncoder() {
        return Encoder.f77290c;
    }

    public static Decoder getDecoder() {
        return Decoder.f77285d;
    }

    public static Decoder getUrlDecoder() {
        return Decoder.f77286e;
    }

    public static class Encoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final char[] f77288a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final char[] f77289b = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '-', '_'};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final Encoder f77290c = new Encoder();

        public String encodeToString(byte[] bArr) {
            int length = ((bArr.length + 2) / 3) * 4;
            byte[] bArrCopyOf = new byte[length];
            int length2 = bArr.length;
            char[] cArr = f77288a;
            int i10 = (length2 / 3) * 3;
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int iMin = Math.min(i11 + i10, i10);
                int i13 = i11;
                int i14 = i12;
                while (i13 < iMin) {
                    int i15 = i13 + 2;
                    int i16 = ((bArr[i13 + 1] & 255) << 8) | ((bArr[i13] & 255) << 16);
                    i13 += 3;
                    int i17 = i16 | (bArr[i15] & 255);
                    bArrCopyOf[i14] = (byte) cArr[(i17 >>> 18) & 63];
                    bArrCopyOf[i14 + 1] = (byte) cArr[(i17 >>> 12) & 63];
                    int i18 = i14 + 3;
                    bArrCopyOf[i14 + 2] = (byte) cArr[(i17 >>> 6) & 63];
                    i14 += 4;
                    bArrCopyOf[i18] = (byte) cArr[i17 & 63];
                }
                int i19 = ((iMin - i11) / 3) * 4;
                i12 += i19;
                if (i19 == -1 && iMin < length2) {
                    throw null;
                }
                i11 = iMin;
            }
            if (i11 < length2) {
                int i20 = i11 + 1;
                int i21 = bArr[i11] & 255;
                int i22 = i12 + 1;
                bArrCopyOf[i12] = (byte) cArr[i21 >> 2];
                if (i20 == length2) {
                    bArrCopyOf[i22] = (byte) cArr[(i21 << 4) & 63];
                    int i23 = i12 + 3;
                    bArrCopyOf[i12 + 2] = 61;
                    i12 += 4;
                    bArrCopyOf[i23] = 61;
                } else {
                    int i24 = bArr[i20] & 255;
                    bArrCopyOf[i22] = (byte) cArr[((i21 << 4) & 63) | (i24 >> 4)];
                    int i25 = i12 + 3;
                    bArrCopyOf[i12 + 2] = (byte) cArr[(i24 << 2) & 63];
                    i12 += 4;
                    bArrCopyOf[i25] = 61;
                }
            }
            if (i12 != length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i12);
            }
            return new String(bArrCopyOf, 0, 0, bArrCopyOf.length);
        }
    }

    public static class Decoder {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int[] f77283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int[] f77284c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final Decoder f77285d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final Decoder f77286e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f77287a;

        private Decoder(boolean z10) {
            this.f77287a = z10;
        }

        static {
            int[] iArr = new int[256];
            f77283b = iArr;
            Arrays.fill(iArr, -1);
            for (int i10 = 0; i10 < 64; i10++) {
                f77283b[Encoder.f77288a[i10]] = i10;
            }
            f77283b[61] = -2;
            int[] iArr2 = new int[256];
            f77284c = iArr2;
            Arrays.fill(iArr2, -1);
            for (int i11 = 0; i11 < 64; i11++) {
                f77284c[Encoder.f77289b[i11]] = i11;
            }
            f77284c[61] = -2;
            f77285d = new Decoder(false);
            f77286e = new Decoder(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:45:0x00c4, code lost:
        
            if (r11 != 18) goto L56;
         */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00a6 A[PHI: r10 r12
          0x00a6: PHI (r10v3 int) = (r10v1 int), (r10v1 int), (r10v9 int) binds: [B:24:0x0048, B:26:0x004c, B:33:0x00a2] A[DONT_GENERATE, DONT_INLINE]
          0x00a6: PHI (r12v6 int) = (r12v1 int), (r12v1 int), (r12v9 int) binds: [B:24:0x0048, B:26:0x004c, B:33:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public byte[] decode(java.lang.String r19) {
            /*
                Method dump skipped, instruction units count: 356
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: j$.util.Base64.Decoder.decode(java.lang.String):byte[]");
        }
    }
}
