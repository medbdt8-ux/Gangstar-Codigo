package io.odeeo.internal.f;

import androidx.compose.material.MenuKt;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;
import io.odeeo.internal.d.g0;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f71642a = {96000, 88200, 64000, OpusUtil.SAMPLE_RATE, 44100, 32000, 24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f71643b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f71644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f71645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f71646c;

        public b(int i10, int i11, String str) {
            this.f71644a = i10;
            this.f71645b = i11;
            this.f71646c = str;
        }
    }

    public static int a(io.odeeo.internal.s0.w wVar) {
        int bits = wVar.readBits(5);
        return bits == 31 ? wVar.readBits(6) + 32 : bits;
    }

    public static int b(io.odeeo.internal.s0.w wVar) throws g0 {
        int bits = wVar.readBits(4);
        if (bits == 15) {
            return wVar.readBits(24);
        }
        if (bits < 13) {
            return f71642a[bits];
        }
        throw g0.createForMalformedContainer(null, null);
    }

    public static byte[] buildAacLcAudioSpecificConfig(int i10, int i11) {
        int i12 = 0;
        int i13 = -1;
        int i14 = 0;
        while (true) {
            int[] iArr = f71642a;
            if (i14 >= iArr.length) {
                break;
            }
            if (i10 == iArr[i14]) {
                i13 = i14;
            }
            i14++;
        }
        int i15 = -1;
        while (true) {
            int[] iArr2 = f71643b;
            if (i12 >= iArr2.length) {
                break;
            }
            if (i11 == iArr2[i12]) {
                i15 = i12;
            }
            i12++;
        }
        if (i10 != -1 && i15 != -1) {
            return buildAudioSpecificConfig(2, i13, i15);
        }
        throw new IllegalArgumentException("Invalid sample rate or number of channels: " + i10 + ", " + i11);
    }

    public static byte[] buildAudioSpecificConfig(int i10, int i11, int i12) {
        return new byte[]{(byte) (((i10 << 3) & 248) | ((i11 >> 1) & 7)), (byte) (((i11 << 7) & 128) | ((i12 << 3) & MenuKt.InTransitionDuration))};
    }

    public static b parseAudioSpecificConfig(byte[] bArr) throws g0 {
        return parseAudioSpecificConfig(new io.odeeo.internal.s0.w(bArr), false);
    }

    public static b parseAudioSpecificConfig(io.odeeo.internal.s0.w wVar, boolean z10) throws g0 {
        int iA = a(wVar);
        int iB = b(wVar);
        int bits = wVar.readBits(4);
        String str = "mp4a.40." + iA;
        if (iA == 5 || iA == 29) {
            iB = b(wVar);
            iA = a(wVar);
            if (iA == 22) {
                bits = wVar.readBits(4);
            }
        }
        if (z10) {
            if (iA != 6 && iA != 7 && iA != 17 && iA != 1 && iA != 2 && iA != 3 && iA != 4) {
                switch (iA) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw g0.createForUnsupportedContainerFeature("Unsupported audio object type: " + iA);
                }
            }
            a(wVar, iA, bits);
            switch (iA) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int bits2 = wVar.readBits(2);
                    if (bits2 == 2 || bits2 == 3) {
                        throw g0.createForUnsupportedContainerFeature("Unsupported epConfig: " + bits2);
                    }
                    break;
            }
        }
        int i10 = f71643b[bits];
        if (i10 != -1) {
            return new b(iB, i10, str);
        }
        throw g0.createForMalformedContainer(null, null);
    }

    public static void a(io.odeeo.internal.s0.w wVar, int i10, int i11) {
        if (wVar.readBit()) {
            io.odeeo.internal.s0.p.w("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (wVar.readBit()) {
            wVar.skipBits(14);
        }
        boolean bit = wVar.readBit();
        if (i11 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i10 == 6 || i10 == 20) {
            wVar.skipBits(3);
        }
        if (bit) {
            if (i10 == 22) {
                wVar.skipBits(16);
            }
            if (i10 == 17 || i10 == 19 || i10 == 20 || i10 == 23) {
                wVar.skipBits(3);
            }
            wVar.skipBits(1);
        }
    }
}
