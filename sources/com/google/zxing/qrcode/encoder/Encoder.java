package com.google.zxing.qrcode.encoder;

import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.StringUtils;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.decoder.Version;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class Encoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f30848a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f30849b = StandardCharsets.ISO_8859_1;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f30850a;

        static {
            int[] iArr = new int[Mode.values().length];
            f30850a = iArr;
            try {
                iArr[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30850a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30850a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30850a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static void a(String str, r3.a aVar, Charset charset) {
        for (byte b10 : str.getBytes(charset)) {
            aVar.appendBits(b10, 8);
        }
    }

    static void b(CharSequence charSequence, r3.a aVar) throws WriterException {
        int length = charSequence.length();
        int i10 = 0;
        while (i10 < length) {
            int iO = o(charSequence.charAt(i10));
            if (iO == -1) {
                throw new WriterException();
            }
            int i11 = i10 + 1;
            if (i11 < length) {
                int iO2 = o(charSequence.charAt(i11));
                if (iO2 == -1) {
                    throw new WriterException();
                }
                aVar.appendBits((iO * 45) + iO2, 11);
                i10 += 2;
            } else {
                aVar.appendBits(iO, 6);
                i10 = i11;
            }
        }
    }

    static void c(String str, Mode mode, r3.a aVar, Charset charset) {
        int i10 = a.f30850a[mode.ordinal()];
        if (i10 == 1) {
            h(str, aVar);
            return;
        }
        if (i10 == 2) {
            b(str, aVar);
            return;
        }
        if (i10 == 3) {
            a(str, aVar, charset);
        } else {
            if (i10 == 4) {
                e(str, aVar);
                return;
            }
            throw new WriterException("Invalid mode: " + mode);
        }
    }

    public static Mode chooseMode(String str) {
        return l(str, null);
    }

    private static void d(CharacterSetECI characterSetECI, r3.a aVar) {
        aVar.appendBits(Mode.ECI.getBits(), 4);
        aVar.appendBits(characterSetECI.getValue(), 8);
    }

    static void e(String str, r3.a aVar) throws WriterException {
        int i10;
        Charset charset = StringUtils.f30557b;
        if (charset == null) {
            throw new WriterException("SJIS Charset not supported on this platform");
        }
        byte[] bytes = str.getBytes(charset);
        if (bytes.length % 2 != 0) {
            throw new WriterException("Kanji byte size not even");
        }
        int length = bytes.length - 1;
        for (int i11 = 0; i11 < length; i11 += 2) {
            int i12 = ((bytes[i11] & 255) << 8) | (bytes[i11 + 1] & 255);
            int i13 = 33088;
            if (i12 >= 33088 && i12 <= 40956) {
                i10 = i12 - i13;
            } else if (i12 < 57408 || i12 > 60351) {
                i10 = -1;
            } else {
                i13 = 49472;
                i10 = i12 - i13;
            }
            if (i10 == -1) {
                throw new WriterException("Invalid byte sequence");
            }
            aVar.appendBits(((i10 >> 8) * 192) + (i10 & 255), 13);
        }
    }

    public static QRCode encode(String str, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        return encode(str, errorCorrectionLevel, null);
    }

    static void f(int i10, Version version, Mode mode, r3.a aVar) throws WriterException {
        int characterCountBits = mode.getCharacterCountBits(version);
        int i11 = 1 << characterCountBits;
        if (i10 < i11) {
            aVar.appendBits(i10, characterCountBits);
            return;
        }
        throw new WriterException(i10 + " is bigger than " + (i11 - 1));
    }

    static void g(Mode mode, r3.a aVar) {
        aVar.appendBits(mode.getBits(), 4);
    }

    static void h(CharSequence charSequence, r3.a aVar) {
        int length = charSequence.length();
        int i10 = 0;
        while (i10 < length) {
            int iCharAt = charSequence.charAt(i10) - '0';
            int i11 = i10 + 2;
            if (i11 < length) {
                aVar.appendBits((iCharAt * 100) + ((charSequence.charAt(i10 + 1) - '0') * 10) + (charSequence.charAt(i11) - '0'), 10);
                i10 += 3;
            } else {
                i10++;
                if (i10 < length) {
                    aVar.appendBits((iCharAt * 10) + (charSequence.charAt(i10) - '0'), 7);
                    i10 = i11;
                } else {
                    aVar.appendBits(iCharAt, 4);
                }
            }
        }
    }

    private static int i(Mode mode, r3.a aVar, r3.a aVar2, Version version) {
        return aVar.getSize() + mode.getCharacterCountBits(version) + aVar2.getSize();
    }

    private static int j(b bVar) {
        return c.a(bVar) + c.c(bVar) + c.d(bVar) + c.e(bVar);
    }

    private static int k(r3.a aVar, ErrorCorrectionLevel errorCorrectionLevel, Version version, b bVar) throws WriterException {
        int i10 = Integer.MAX_VALUE;
        int i11 = -1;
        for (int i12 = 0; i12 < 8; i12++) {
            d.a(aVar, errorCorrectionLevel, version, i12, bVar);
            int iJ = j(bVar);
            if (iJ < i10) {
                i11 = i12;
                i10 = iJ;
            }
        }
        return i11;
    }

    private static Mode l(String str, Charset charset) {
        Charset charset2 = StringUtils.f30557b;
        if (charset2 != null && charset2.equals(charset) && r(str)) {
            return Mode.KANJI;
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z11 = true;
            } else {
                if (o(cCharAt) == -1) {
                    return Mode.BYTE;
                }
                z10 = true;
            }
        }
        return z10 ? Mode.ALPHANUMERIC : z11 ? Mode.NUMERIC : Mode.BYTE;
    }

    private static Version m(int i10, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        for (int i11 = 1; i11 <= 40; i11++) {
            Version versionForNumber = Version.getVersionForNumber(i11);
            if (u(i10, versionForNumber, errorCorrectionLevel)) {
                return versionForNumber;
            }
        }
        throw new WriterException("Data too big");
    }

    static byte[] n(byte[] bArr, int i10) {
        int length = bArr.length;
        int[] iArr = new int[length + i10];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = bArr[i11] & 255;
        }
        new s3.d(s3.a.f82399l).encode(iArr, i10);
        byte[] bArr2 = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr2[i12] = (byte) iArr[length + i12];
        }
        return bArr2;
    }

    static int o(int i10) {
        int[] iArr = f30848a;
        if (i10 < iArr.length) {
            return iArr[i10];
        }
        return -1;
    }

    static void p(int i10, int i11, int i12, int i13, int[] iArr, int[] iArr2) throws WriterException {
        if (i13 >= i12) {
            throw new WriterException("Block ID too large");
        }
        int i14 = i10 % i12;
        int i15 = i12 - i14;
        int i16 = i10 / i12;
        int i17 = i16 + 1;
        int i18 = i11 / i12;
        int i19 = i18 + 1;
        int i20 = i16 - i18;
        int i21 = i17 - i19;
        if (i20 != i21) {
            throw new WriterException("EC bytes mismatch");
        }
        if (i12 != i15 + i14) {
            throw new WriterException("RS blocks mismatch");
        }
        if (i10 != ((i18 + i20) * i15) + ((i19 + i21) * i14)) {
            throw new WriterException("Total bytes mismatch");
        }
        if (i13 < i15) {
            iArr[0] = i18;
            iArr2[0] = i20;
        } else {
            iArr[0] = i19;
            iArr2[0] = i21;
        }
    }

    static r3.a q(r3.a aVar, int i10, int i11, int i12) throws WriterException {
        if (aVar.getSizeInBytes() != i11) {
            throw new WriterException("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i12);
        int i13 = 0;
        int iMax = 0;
        int iMax2 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            p(i10, i11, i12, i14, iArr, iArr2);
            int i15 = iArr[0];
            byte[] bArr = new byte[i15];
            aVar.toBytes(i13 * 8, bArr, 0, i15);
            byte[] bArrN = n(bArr, iArr2[0]);
            arrayList.add(new com.google.zxing.qrcode.encoder.a(bArr, bArrN));
            iMax = Math.max(iMax, i15);
            iMax2 = Math.max(iMax2, bArrN.length);
            i13 += iArr[0];
        }
        if (i11 != i13) {
            throw new WriterException("Data bytes does not match offset");
        }
        r3.a aVar2 = new r3.a();
        for (int i16 = 0; i16 < iMax; i16++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] dataBytes = ((com.google.zxing.qrcode.encoder.a) it.next()).getDataBytes();
                if (i16 < dataBytes.length) {
                    aVar2.appendBits(dataBytes[i16], 8);
                }
            }
        }
        for (int i17 = 0; i17 < iMax2; i17++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] errorCorrectionBytes = ((com.google.zxing.qrcode.encoder.a) it2.next()).getErrorCorrectionBytes();
                if (i17 < errorCorrectionBytes.length) {
                    aVar2.appendBits(errorCorrectionBytes[i17], 8);
                }
            }
        }
        if (i10 == aVar2.getSizeInBytes()) {
            return aVar2;
        }
        throw new WriterException("Interleaving error: " + i10 + " and " + aVar2.getSizeInBytes() + " differ.");
    }

    static boolean r(String str) {
        byte[] bytes = str.getBytes(StringUtils.f30557b);
        int length = bytes.length;
        if (length % 2 != 0) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10 += 2) {
            int i11 = bytes[i10] & 255;
            if ((i11 < 129 || i11 > 159) && (i11 < 224 || i11 > 235)) {
                return false;
            }
        }
        return true;
    }

    private static Version s(ErrorCorrectionLevel errorCorrectionLevel, Mode mode, r3.a aVar, r3.a aVar2) {
        return m(i(mode, aVar, aVar2, m(i(mode, aVar, aVar2, Version.getVersionForNumber(1)), errorCorrectionLevel)), errorCorrectionLevel);
    }

    static void t(int i10, r3.a aVar) throws WriterException {
        int i11 = i10 * 8;
        if (aVar.getSize() > i11) {
            throw new WriterException("data bits cannot fit in the QR Code" + aVar.getSize() + " > " + i11);
        }
        for (int i12 = 0; i12 < 4 && aVar.getSize() < i11; i12++) {
            aVar.appendBit(false);
        }
        int size = aVar.getSize() & 7;
        if (size > 0) {
            while (size < 8) {
                aVar.appendBit(false);
                size++;
            }
        }
        int sizeInBytes = i10 - aVar.getSizeInBytes();
        for (int i13 = 0; i13 < sizeInBytes; i13++) {
            aVar.appendBits((i13 & 1) == 0 ? 236 : 17, 8);
        }
        if (aVar.getSize() != i11) {
            throw new WriterException("Bits size does not equal capacity");
        }
    }

    static boolean u(int i10, Version version, ErrorCorrectionLevel errorCorrectionLevel) {
        return version.getTotalCodewords() - version.getECBlocksForLevel(errorCorrectionLevel).getTotalECCodewords() >= (i10 + 7) / 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.zxing.qrcode.encoder.QRCode encode(java.lang.String r6, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r7, java.util.Map<com.google.zxing.EncodeHintType, ?> r8) throws com.google.zxing.WriterException {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.Encoder.encode(java.lang.String, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel, java.util.Map):com.google.zxing.qrcode.encoder.QRCode");
    }
}
