package com.google.zxing.pdf417.encoder;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.applovin.shadow.okio.Utf8;
import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import r3.f;
import r3.h;

/* JADX INFO: loaded from: classes7.dex */
abstract class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f30807c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f30805a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f30806b = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, Utf8.REPLACEMENT_BYTE, 123, 125, 39, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f30808d = new byte[128];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Charset f30809e = StandardCharsets.ISO_8859_1;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f30810a;

        static {
            int[] iArr = new int[Compaction.values().length];
            f30810a = iArr;
            try {
                iArr[Compaction.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30810a[Compaction.BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30810a[Compaction.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static final class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f30811a;

        /* synthetic */ b(String str, a aVar) {
            this(str);
        }

        @Override // r3.f
        public char charAt(int i10) {
            return this.f30811a.charAt(i10);
        }

        @Override // r3.f
        public int getECIValue(int i10) {
            return -1;
        }

        @Override // r3.f
        public boolean haveNCharacters(int i10, int i11) {
            return i10 + i11 <= this.f30811a.length();
        }

        @Override // r3.f
        public boolean isECI(int i10) {
            return false;
        }

        @Override // r3.f
        public int length() {
            return this.f30811a.length();
        }

        @Override // r3.f
        public CharSequence subSequence(int i10, int i11) {
            return this.f30811a.subSequence(i10, i11);
        }

        public String toString() {
            return this.f30811a;
        }

        private b(String str) {
            this.f30811a = str;
        }
    }

    static {
        int i10 = 0;
        byte[] bArr = new byte[128];
        f30807c = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i11 = 0;
        while (true) {
            byte[] bArr2 = f30805a;
            if (i11 >= bArr2.length) {
                break;
            }
            byte b10 = bArr2[i11];
            if (b10 > 0) {
                f30807c[b10] = (byte) i11;
            }
            i11++;
        }
        Arrays.fill(f30808d, (byte) -1);
        while (true) {
            byte[] bArr3 = f30806b;
            if (i10 >= bArr3.length) {
                return;
            }
            byte b11 = bArr3[i10];
            if (b11 > 0) {
                f30808d[b11] = (byte) i10;
            }
            i10++;
        }
    }

    protected static void a(String str, int i10, String str2) throws WriterException {
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (str.charAt(i11) > i10) {
                throw new WriterException("Non-encodable character detected: " + str.charAt(i11) + " (Unicode: " + ((int) str.charAt(i11)) + ") at position #" + i11 + " - " + str2);
            }
        }
    }

    private static int b(f fVar, int i10, Charset charset) throws WriterException {
        CharsetEncoder charsetEncoderNewEncoder = charset == null ? null : charset.newEncoder();
        int length = fVar.length();
        int i11 = i10;
        while (i11 < length) {
            int i12 = 0;
            int i13 = i11;
            while (i12 < 13 && !fVar.isECI(i13) && m(fVar.charAt(i13)) && (i13 = i11 + (i12 = i12 + 1)) < length) {
            }
            if (i12 >= 13) {
                return i11 - i10;
            }
            if (charsetEncoderNewEncoder != null && !charsetEncoderNewEncoder.canEncode(fVar.charAt(i11))) {
                char cCharAt = fVar.charAt(i11);
                throw new WriterException("Non-encodable character detected: " + cCharAt + " (Unicode: " + ((int) cCharAt) + ')');
            }
            i11++;
        }
        return i11 - i10;
    }

    private static int c(f fVar, int i10) {
        int length = fVar.length();
        int i11 = 0;
        if (i10 < length) {
            while (i10 < length && !fVar.isECI(i10) && m(fVar.charAt(i10))) {
                i11++;
                i10++;
            }
        }
        return i11;
    }

    private static int d(f fVar, int i10) {
        int length = fVar.length();
        int i11 = i10;
        while (i11 < length) {
            int i12 = 0;
            while (i12 < 13 && i11 < length && !fVar.isECI(i11) && m(fVar.charAt(i11))) {
                i12++;
                i11++;
            }
            if (i12 >= 13) {
                return (i11 - i10) - i12;
            }
            if (i12 <= 0) {
                if (fVar.isECI(i11) || !p(fVar.charAt(i11))) {
                    break;
                }
                i11++;
            }
        }
        return i11 - i10;
    }

    private static void e(byte[] bArr, int i10, int i11, int i12, StringBuilder sb2) {
        int i13;
        if (i11 == 1 && i12 == 0) {
            sb2.append((char) 913);
        } else if (i11 % 6 == 0) {
            sb2.append((char) 924);
        } else {
            sb2.append((char) 901);
        }
        if (i11 >= 6) {
            char[] cArr = new char[5];
            i13 = i10;
            while ((i10 + i11) - i13 >= 6) {
                long j10 = 0;
                for (int i14 = 0; i14 < 6; i14++) {
                    j10 = (j10 << 8) + ((long) (bArr[i13 + i14] & 255));
                }
                for (int i15 = 0; i15 < 5; i15++) {
                    cArr[i15] = (char) (j10 % 900);
                    j10 /= 900;
                }
                for (int i16 = 4; i16 >= 0; i16--) {
                    sb2.append(cArr[i16]);
                }
                i13 += 6;
            }
        } else {
            i13 = i10;
        }
        while (i13 < i10 + i11) {
            sb2.append((char) (bArr[i13] & 255));
            i13++;
        }
    }

    static String f(String str, Compaction compaction, Charset charset, boolean z10) throws WriterException {
        f bVar;
        CharacterSetECI characterSetECI;
        if (str.isEmpty()) {
            throw new WriterException("Empty message not allowed");
        }
        if (Compaction.TEXT == compaction) {
            a(str, 127, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
        }
        if (charset == null && !z10) {
            a(str, 255, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        a aVar = null;
        if (z10) {
            bVar = new h(str, charset, -1);
        } else {
            bVar = new b(str, aVar);
            if (charset == null) {
                charset = f30809e;
            } else if (!f30809e.equals(charset) && (characterSetECI = CharacterSetECI.getCharacterSetECI(charset)) != null) {
                j(characterSetECI.getValue(), sb2);
            }
        }
        int length = bVar.length();
        int i10 = a.f30810a[compaction.ordinal()];
        if (i10 == 1) {
            i(bVar, 0, length, sb2, 0);
        } else if (i10 != 2) {
            if (i10 != 3) {
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                while (i11 < length) {
                    while (i11 < length && bVar.isECI(i11)) {
                        j(bVar.getECIValue(i11), sb2);
                        i11++;
                    }
                    if (i11 >= length) {
                        break;
                    }
                    int iC = c(bVar, i11);
                    if (iC >= 13) {
                        sb2.append((char) 902);
                        h(bVar, i11, iC, sb2);
                        i11 += iC;
                        i12 = 0;
                        i13 = 2;
                    } else {
                        int iD = d(bVar, i11);
                        if (iD >= 5 || iC == length) {
                            if (i13 != 0) {
                                sb2.append((char) 900);
                                i12 = 0;
                                i13 = 0;
                            }
                            i12 = i(bVar, i11, iD, sb2, i12);
                            i11 += iD;
                        } else {
                            int iB = b(bVar, i11, z10 ? null : charset);
                            if (iB == 0) {
                                iB = 1;
                            }
                            byte[] bytes = z10 ? null : bVar.subSequence(i11, i11 + iB).toString().getBytes(charset);
                            if ((!(bytes == null && iB == 1) && (bytes == null || bytes.length != 1)) || i13 != 0) {
                                if (z10) {
                                    g(bVar, i11, i11 + iB, i13, sb2);
                                } else {
                                    e(bytes, 0, bytes.length, i13, sb2);
                                }
                                i13 = 1;
                                i12 = 0;
                            } else if (z10) {
                                g(bVar, i11, 1, 0, sb2);
                            } else {
                                e(bytes, 0, 1, 0, sb2);
                            }
                            i11 += iB;
                        }
                    }
                }
            } else {
                sb2.append((char) 902);
                h(bVar, 0, length, sb2);
            }
        } else if (z10) {
            g(bVar, 0, bVar.length(), 0, sb2);
        } else {
            byte[] bytes2 = bVar.toString().getBytes(charset);
            e(bytes2, 0, bytes2.length, 1, sb2);
        }
        return sb2.toString();
    }

    private static void g(f fVar, int i10, int i11, int i12, StringBuilder sb2) throws WriterException {
        int iMin = Math.min(i11 + i10, fVar.length());
        int i13 = i10;
        while (true) {
            if (i13 >= iMin || !fVar.isECI(i13)) {
                int i14 = i13;
                while (i14 < iMin && !fVar.isECI(i14)) {
                    i14++;
                }
                int i15 = i14 - i13;
                if (i15 <= 0) {
                    return;
                }
                e(q(fVar, i13, i14), 0, i15, i13 == i10 ? i12 : 1, sb2);
                i13 = i14;
            } else {
                j(fVar.getECIValue(i13), sb2);
                i13++;
            }
        }
    }

    private static void h(f fVar, int i10, int i11, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder((i11 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i12 = 0;
        while (i12 < i11) {
            sb3.setLength(0);
            int iMin = Math.min(44, i11 - i12);
            StringBuilder sb4 = new StringBuilder();
            sb4.append("1");
            int i13 = i10 + i12;
            sb4.append((Object) fVar.subSequence(i13, i13 + iMin));
            BigInteger bigInteger = new BigInteger(sb4.toString());
            do {
                sb3.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                bigInteger = bigInteger.divide(bigIntegerValueOf);
            } while (!bigInteger.equals(bigIntegerValueOf2));
            for (int length = sb3.length() - 1; length >= 0; length--) {
                sb2.append(sb3.charAt(length));
            }
            i12 += iMin;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x000f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010b A[EDGE_INSN: B:80:0x010b->B:60:0x010b BREAK  A[LOOP:0: B:3:0x000f->B:98:0x000f], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int i(r3.f r16, int r17, int r18, java.lang.StringBuilder r19, int r20) throws com.google.zxing.WriterException {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.encoder.e.i(r3.f, int, int, java.lang.StringBuilder, int):int");
    }

    private static void j(int i10, StringBuilder sb2) throws WriterException {
        if (i10 >= 0 && i10 < 900) {
            sb2.append((char) 927);
            sb2.append((char) i10);
            return;
        }
        if (i10 < 810900) {
            sb2.append((char) 926);
            sb2.append((char) ((i10 / TypedValues.Custom.TYPE_INT) - 1));
            sb2.append((char) (i10 % TypedValues.Custom.TYPE_INT));
        } else if (i10 < 811800) {
            sb2.append((char) 925);
            sb2.append((char) (810900 - i10));
        } else {
            throw new WriterException("ECI number not in valid range from 0..811799, but was " + i10);
        }
    }

    private static boolean k(char c10) {
        return c10 == ' ' || (c10 >= 'a' && c10 <= 'z');
    }

    private static boolean l(char c10) {
        return c10 == ' ' || (c10 >= 'A' && c10 <= 'Z');
    }

    private static boolean m(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    private static boolean n(char c10) {
        return f30807c[c10] != -1;
    }

    private static boolean o(char c10) {
        return f30808d[c10] != -1;
    }

    private static boolean p(char c10) {
        return c10 == '\t' || c10 == '\n' || c10 == '\r' || (c10 >= ' ' && c10 <= '~');
    }

    static byte[] q(f fVar, int i10, int i11) {
        byte[] bArr = new byte[i11 - i10];
        for (int i12 = i10; i12 < i11; i12++) {
            bArr[i12 - i10] = (byte) (fVar.charAt(i12) & 255);
        }
        return bArr;
    }
}
