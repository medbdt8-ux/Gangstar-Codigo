package com.google.zxing.qrcode.encoder;

import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Version;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[][] f30885a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[][] f30886b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[][] f30887c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, -1, -1}, new int[]{6, 34, 62, 90, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, -1, -1}, new int[]{6, 26, 50, 74, 98, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 142, -1}, new int[]{6, 34, 62, 90, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 158}, new int[]{6, 32, 58, 84, 110, Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 142, 170}};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[][] f30888d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    static void a(r3.a aVar, ErrorCorrectionLevel errorCorrectionLevel, Version version, int i10, b bVar) throws WriterException {
        c(bVar);
        d(version, bVar);
        l(errorCorrectionLevel, i10, bVar);
        s(version, bVar);
        f(aVar, i10, bVar);
    }

    static int b(int i10, int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iN = n(i11);
        int iN2 = i10 << (iN - 1);
        while (n(iN2) >= iN) {
            iN2 ^= i11 << (n(iN2) - iN);
        }
        return iN2;
    }

    static void c(b bVar) {
        bVar.clear((byte) -1);
    }

    static void d(Version version, b bVar) throws WriterException {
        j(bVar);
        e(bVar);
        r(version, bVar);
        k(bVar);
    }

    private static void e(b bVar) throws WriterException {
        if (bVar.get(8, bVar.getHeight() - 8) == 0) {
            throw new WriterException();
        }
        bVar.set(8, bVar.getHeight() - 8, 1);
    }

    static void f(r3.a aVar, int i10, b bVar) throws WriterException {
        boolean z10;
        int width = bVar.getWidth() - 1;
        int height = bVar.getHeight() - 1;
        int i11 = 0;
        int i12 = -1;
        while (width > 0) {
            if (width == 6) {
                width--;
            }
            while (height >= 0 && height < bVar.getHeight()) {
                for (int i13 = 0; i13 < 2; i13++) {
                    int i14 = width - i13;
                    if (o(bVar.get(i14, height))) {
                        if (i11 < aVar.getSize()) {
                            z10 = aVar.get(i11);
                            i11++;
                        } else {
                            z10 = false;
                        }
                        if (i10 != -1 && c.f(i10, i14, height)) {
                            z10 = !z10;
                        }
                        bVar.set(i14, height, z10);
                    }
                }
                height += i12;
            }
            i12 = -i12;
            height += i12;
            width -= 2;
        }
        if (i11 == aVar.getSize()) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i11 + '/' + aVar.getSize());
    }

    private static void g(int i10, int i11, b bVar) throws WriterException {
        for (int i12 = 0; i12 < 8; i12++) {
            int i13 = i10 + i12;
            if (!o(bVar.get(i13, i11))) {
                throw new WriterException();
            }
            bVar.set(i13, i11, 0);
        }
    }

    private static void h(int i10, int i11, b bVar) {
        for (int i12 = 0; i12 < 5; i12++) {
            int[] iArr = f30886b[i12];
            for (int i13 = 0; i13 < 5; i13++) {
                bVar.set(i10 + i13, i11 + i12, iArr[i13]);
            }
        }
    }

    private static void i(int i10, int i11, b bVar) {
        for (int i12 = 0; i12 < 7; i12++) {
            int[] iArr = f30885a[i12];
            for (int i13 = 0; i13 < 7; i13++) {
                bVar.set(i10 + i13, i11 + i12, iArr[i13]);
            }
        }
    }

    private static void j(b bVar) throws WriterException {
        int length = f30885a[0].length;
        i(0, 0, bVar);
        i(bVar.getWidth() - length, 0, bVar);
        i(0, bVar.getWidth() - length, bVar);
        g(0, 7, bVar);
        g(bVar.getWidth() - 8, 7, bVar);
        g(0, bVar.getWidth() - 8, bVar);
        m(7, 0, bVar);
        m(bVar.getHeight() - 8, 0, bVar);
        m(7, bVar.getHeight() - 7, bVar);
    }

    private static void k(b bVar) {
        int i10 = 8;
        while (i10 < bVar.getWidth() - 8) {
            int i11 = i10 + 1;
            int i12 = i11 % 2;
            if (o(bVar.get(i10, 6))) {
                bVar.set(i10, 6, i12);
            }
            if (o(bVar.get(6, i10))) {
                bVar.set(6, i10, i12);
            }
            i10 = i11;
        }
    }

    static void l(ErrorCorrectionLevel errorCorrectionLevel, int i10, b bVar) throws WriterException {
        int height;
        r3.a aVar = new r3.a();
        p(errorCorrectionLevel, i10, aVar);
        for (int i11 = 0; i11 < aVar.getSize(); i11++) {
            boolean z10 = aVar.get((aVar.getSize() - 1) - i11);
            int[] iArr = f30888d[i11];
            bVar.set(iArr[0], iArr[1], z10);
            int width = 8;
            if (i11 < 8) {
                height = 8;
                width = (bVar.getWidth() - i11) - 1;
            } else {
                height = (bVar.getHeight() - 7) + (i11 - 8);
            }
            bVar.set(width, height, z10);
        }
    }

    private static void m(int i10, int i11, b bVar) throws WriterException {
        for (int i12 = 0; i12 < 7; i12++) {
            int i13 = i11 + i12;
            if (!o(bVar.get(i10, i13))) {
                throw new WriterException();
            }
            bVar.set(i10, i13, 0);
        }
    }

    static int n(int i10) {
        return 32 - Integer.numberOfLeadingZeros(i10);
    }

    private static boolean o(int i10) {
        return i10 == -1;
    }

    static void p(ErrorCorrectionLevel errorCorrectionLevel, int i10, r3.a aVar) throws WriterException {
        if (!QRCode.isValidMaskPattern(i10)) {
            throw new WriterException("Invalid mask pattern");
        }
        int bits = (errorCorrectionLevel.getBits() << 3) | i10;
        aVar.appendBits(bits, 5);
        aVar.appendBits(b(bits, 1335), 10);
        r3.a aVar2 = new r3.a();
        aVar2.appendBits(21522, 15);
        aVar.xor(aVar2);
        if (aVar.getSize() == 15) {
            return;
        }
        throw new WriterException("should not happen but we got: " + aVar.getSize());
    }

    static void q(Version version, r3.a aVar) throws WriterException {
        aVar.appendBits(version.getVersionNumber(), 6);
        aVar.appendBits(b(version.getVersionNumber(), 7973), 12);
        if (aVar.getSize() == 18) {
            return;
        }
        throw new WriterException("should not happen but we got: " + aVar.getSize());
    }

    private static void r(Version version, b bVar) {
        if (version.getVersionNumber() < 2) {
            return;
        }
        int[] iArr = f30887c[version.getVersionNumber() - 1];
        for (int i10 : iArr) {
            if (i10 >= 0) {
                for (int i11 : iArr) {
                    if (i11 >= 0 && o(bVar.get(i11, i10))) {
                        h(i11 - 2, i10 - 2, bVar);
                    }
                }
            }
        }
    }

    static void s(Version version, b bVar) throws WriterException {
        if (version.getVersionNumber() < 7) {
            return;
        }
        r3.a aVar = new r3.a();
        q(version, aVar);
        int i10 = 17;
        for (int i11 = 0; i11 < 6; i11++) {
            for (int i12 = 0; i12 < 3; i12++) {
                boolean z10 = aVar.get(i10);
                i10--;
                bVar.set(i11, (bVar.getHeight() - 11) + i12, z10);
                bVar.set((bVar.getHeight() - 11) + i12, i11, z10);
            }
        }
    }
}
