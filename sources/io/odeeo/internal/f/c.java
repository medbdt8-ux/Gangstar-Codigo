package io.odeeo.internal.f;

import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.OpusUtil;
import io.odeeo.internal.d.t;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f71659a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f71660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f71661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f71662c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f71663d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f71664e;

        public b(int i10, int i11, int i12, int i13, int i14) {
            this.f71660a = i10;
            this.f71662c = i11;
            this.f71661b = i12;
            this.f71663d = i13;
            this.f71664e = i14;
        }
    }

    public static int a(io.odeeo.internal.s0.w wVar, int i10) {
        int i11 = 0;
        while (true) {
            int bits = i11 + wVar.readBits(i10);
            if (!wVar.readBit()) {
                return bits;
            }
            i11 = (bits + 1) << i10;
        }
    }

    public static void getAc4SampleHeader(int i10, io.odeeo.internal.s0.x xVar) {
        xVar.reset(7);
        byte[] data = xVar.getData();
        data[0] = -84;
        data[1] = 64;
        data[2] = -1;
        data[3] = -1;
        data[4] = (byte) ((i10 >> 16) & 255);
        data[5] = (byte) ((i10 >> 8) & 255);
        data[6] = (byte) (i10 & 255);
    }

    public static io.odeeo.internal.d.t parseAc4AnnexEFormat(io.odeeo.internal.s0.x xVar, String str, String str2, @Nullable io.odeeo.internal.h.e eVar) {
        xVar.skipBytes(1);
        return new t.b().setId(str).setSampleMimeType(MimeTypes.AUDIO_AC4).setChannelCount(2).setSampleRate(((xVar.readUnsignedByte() & 32) >> 5) == 1 ? OpusUtil.SAMPLE_RATE : 44100).setDrmInitData(eVar).setLanguage(str2).build();
    }

    public static int parseAc4SyncframeAudioSampleCount(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return parseAc4SyncframeInfo(new io.odeeo.internal.s0.w(bArr)).f71664e;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.odeeo.internal.f.c.b parseAc4SyncframeInfo(io.odeeo.internal.s0.w r11) {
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
            int r4 = a(r11, r0)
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
            int[] r0 = io.odeeo.internal.f.c.f71659a
            r11 = r0[r11]
            goto L93
        L63:
            if (r9 != r7) goto L92
            int[] r4 = io.odeeo.internal.f.c.f71659a
            int r6 = r4.length
            if (r11 >= r6) goto L92
            r4 = r4[r11]
            int r1 = r1 % 5
            r6 = 1
            r7 = 8
            if (r1 == r6) goto L88
            r6 = 11
            if (r1 == r0) goto L83
            if (r1 == r2) goto L88
            if (r1 == r3) goto L7c
            goto L8d
        L7c:
            if (r11 == r2) goto L8f
            if (r11 == r7) goto L8f
            if (r11 != r6) goto L8d
            goto L8f
        L83:
            if (r11 == r7) goto L8f
            if (r11 != r6) goto L8d
            goto L8f
        L88:
            if (r11 == r2) goto L8f
            if (r11 != r7) goto L8d
            goto L8f
        L8d:
            r11 = r4
            goto L93
        L8f:
            int r4 = r4 + 1
            goto L8d
        L92:
            r11 = 0
        L93:
            io.odeeo.internal.f.c$b r0 = new io.odeeo.internal.f.c$b
            r6 = 2
            r10 = 0
            r4 = r0
            r7 = r9
            r9 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.f.c.parseAc4SyncframeInfo(io.odeeo.internal.s0.w):io.odeeo.internal.f.c$b");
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
