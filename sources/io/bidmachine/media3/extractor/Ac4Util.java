package io.bidmachine.media3.extractor;

import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.u;
import io.bidmachine.media3.common.util.v;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public final class Ac4Util {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f61480a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f61481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f61482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f61483c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f61484d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f61485e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f61486f;

        private b() {
            this.f61481a = true;
            this.f61482b = -1;
            this.f61483c = -1;
            this.f61484d = true;
            this.f61485e = 2;
            this.f61486f = 0;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f61488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f61489c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f61490d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f61491e;

        private c(int i10, int i11, int i12, int i13, int i14) {
            this.f61487a = i10;
            this.f61489c = i11;
            this.f61488b = i12;
            this.f61490d = i13;
            this.f61491e = i14;
        }
    }

    private static int a(int i10, boolean z10, int i11) {
        int iB = b(i10);
        if (i10 != 11 && i10 != 12 && i10 != 13 && i10 != 14) {
            return iB;
        }
        if (!z10) {
            iB -= 2;
        }
        return i11 != 0 ? i11 != 1 ? iB : iB - 2 : iB - 4;
    }

    private static int b(int i10) {
        switch (i10) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 5;
            case 4:
                return 6;
            case 5:
            case 7:
            case 9:
                return 7;
            case 6:
            case 8:
            case 10:
                return 8;
            case 11:
                return 11;
            case 12:
                return 12;
            case 13:
                return 13;
            case 14:
                return 14;
            case 15:
                return 24;
            default:
                return -1;
        }
    }

    private static void c(u uVar, b bVar) throws ParserException {
        int bits = uVar.readBits(5);
        uVar.skipBits(2);
        if (uVar.readBit()) {
            uVar.skipBits(5);
        }
        if (bits >= 7 && bits <= 10) {
            uVar.skipBit();
        }
        if (uVar.readBit()) {
            int bits2 = uVar.readBits(3);
            if (bVar.f61482b == -1 && bits >= 0 && bits <= 15 && (bits2 == 0 || bits2 == 1)) {
                bVar.f61482b = bits;
            }
            if (uVar.readBit()) {
                g(uVar);
            }
        }
    }

    private static void d(u uVar, b bVar) throws ParserException {
        uVar.skipBits(2);
        boolean bit = uVar.readBit();
        int bits = uVar.readBits(8);
        for (int i10 = 0; i10 < bits; i10++) {
            uVar.skipBits(2);
            if (uVar.readBit()) {
                uVar.skipBits(5);
            }
            if (bit) {
                uVar.skipBits(24);
            } else {
                if (uVar.readBit()) {
                    if (!uVar.readBit()) {
                        uVar.skipBits(4);
                    }
                    bVar.f61483c = uVar.readBits(6) + 1;
                }
                uVar.skipBits(4);
            }
        }
        if (uVar.readBit()) {
            uVar.skipBits(3);
            if (uVar.readBit()) {
                g(uVar);
            }
        }
    }

    private static int e(u uVar, int i10) {
        int i11 = 0;
        while (true) {
            int bits = i11 + uVar.readBits(i10);
            if (!uVar.readBit()) {
                return bits;
            }
            i11 = (bits + 1) << i10;
        }
    }

    private static boolean f(u uVar) {
        if (uVar.bitsLeft() < 66) {
            return false;
        }
        uVar.skipBits(66);
        return true;
    }

    private static void g(u uVar) throws ParserException {
        int bits = uVar.readBits(6);
        if (bits < 2 || bits > 42) {
            throw ParserException.createForUnsupportedContainerFeature(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(bits)));
        }
        uVar.skipBits(bits * 8);
    }

    public static void getAc4SampleHeader(int i10, v vVar) {
        vVar.reset(7);
        byte[] data = vVar.getData();
        data[0] = -84;
        data[1] = 64;
        data[2] = -1;
        data[3] = -1;
        data[4] = (byte) ((i10 >> 16) & 255);
        data[5] = (byte) ((i10 >> 8) & 255);
        data[6] = (byte) (i10 & 255);
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.bidmachine.media3.common.Format parseAc4AnnexEFormat(io.bidmachine.media3.common.util.v r18, java.lang.String r19, @androidx.annotation.Nullable java.lang.String r20, @androidx.annotation.Nullable io.bidmachine.media3.common.DrmInitData r21) throws io.bidmachine.media3.common.ParserException {
        /*
            Method dump skipped, instruction units count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.Ac4Util.parseAc4AnnexEFormat(io.bidmachine.media3.common.util.v, java.lang.String, java.lang.String, io.bidmachine.media3.common.DrmInitData):io.bidmachine.media3.common.Format");
    }

    public static int parseAc4SyncframeAudioSampleCount(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return parseAc4SyncframeInfo(new u(bArr)).f61491e;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.bidmachine.media3.extractor.Ac4Util.c parseAc4SyncframeInfo(io.bidmachine.media3.common.util.u r11) {
        /*
            r0 = 16
            int r1 = r11.readBits(r0)
            int r0 = r11.readBits(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r11.readBits(r0)
            r2 = 7
            goto L19
        L18:
            r2 = r3
        L19:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L21
            int r0 = r0 + 2
        L21:
            r8 = r0
            r0 = 2
            int r1 = r11.readBits(r0)
            r2 = 3
            if (r1 != r2) goto L2f
            int r4 = e(r11, r0)
            int r1 = r1 + r4
        L2f:
            r5 = r1
            r1 = 10
            int r1 = r11.readBits(r1)
            boolean r4 = r11.readBit()
            if (r4 == 0) goto L45
            int r4 = r11.readBits(r2)
            if (r4 <= 0) goto L45
            r11.skipBits(r0)
        L45:
            boolean r4 = r11.readBit()
            r6 = 44100(0xac44, float:6.1797E-41)
            r7 = 48000(0xbb80, float:6.7262E-41)
            if (r4 == 0) goto L53
            r9 = r7
            goto L54
        L53:
            r9 = r6
        L54:
            int r11 = r11.readBits(r3)
            if (r9 != r6) goto L63
            r4 = 13
            if (r11 != r4) goto L63
            int[] r0 = io.bidmachine.media3.extractor.Ac4Util.f61480a
            r11 = r0[r11]
            goto L91
        L63:
            if (r9 != r7) goto L90
            int[] r4 = io.bidmachine.media3.extractor.Ac4Util.f61480a
            int r6 = r4.length
            if (r11 >= r6) goto L90
            r4 = r4[r11]
            int r1 = r1 % 5
            r6 = 8
            r7 = 1
            if (r1 == r7) goto L8b
            r7 = 11
            if (r1 == r0) goto L86
            if (r1 == r2) goto L8b
            if (r1 == r3) goto L7c
            goto L84
        L7c:
            if (r11 == r2) goto L82
            if (r11 == r6) goto L82
            if (r11 != r7) goto L84
        L82:
            int r4 = r4 + 1
        L84:
            r11 = r4
            goto L91
        L86:
            if (r11 == r6) goto L82
            if (r11 != r7) goto L84
            goto L82
        L8b:
            if (r11 == r2) goto L82
            if (r11 != r6) goto L84
            goto L82
        L90:
            r11 = 0
        L91:
            io.bidmachine.media3.extractor.Ac4Util$c r0 = new io.bidmachine.media3.extractor.Ac4Util$c
            r6 = 2
            r10 = 0
            r4 = r0
            r7 = r9
            r9 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.Ac4Util.parseAc4SyncframeInfo(io.bidmachine.media3.common.util.u):io.bidmachine.media3.extractor.Ac4Util$c");
    }

    public static int parseAc4SyncframeSize(byte[] bArr, int i10) {
        int i11 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i12 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i12 == 65535) {
            i12 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i11 = 4;
        }
        if (i10 == 44097) {
            i11 += 2;
        }
        return i12 + i11;
    }
}
