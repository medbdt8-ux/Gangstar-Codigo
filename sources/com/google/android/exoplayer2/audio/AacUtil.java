package com.google.android.exoplayer2.audio;

import androidx.compose.material.MenuKt;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public final class AacUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f21402a = {96000, 88200, 64000, androidx.media3.extractor.OpusUtil.SAMPLE_RATE, 44100, 32000, 24000, 22050, androidx.media3.extractor.AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f21403b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f21404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f21406c;

        private b(int i10, int i11, String str) {
            this.f21404a = i10;
            this.f21405b = i11;
            this.f21406c = str;
        }
    }

    private static int a(com.google.android.exoplayer2.util.p pVar) {
        int bits = pVar.readBits(5);
        return bits == 31 ? pVar.readBits(6) + 32 : bits;
    }

    private static int b(com.google.android.exoplayer2.util.p pVar) throws ParserException {
        int bits = pVar.readBits(4);
        if (bits == 15) {
            return pVar.readBits(24);
        }
        if (bits < 13) {
            return f21402a[bits];
        }
        throw ParserException.createForMalformedContainer(null, null);
    }

    public static byte[] buildAacLcAudioSpecificConfig(int i10, int i11) {
        int i12 = 0;
        int i13 = -1;
        int i14 = 0;
        while (true) {
            int[] iArr = f21402a;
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
            int[] iArr2 = f21403b;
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

    private static void c(com.google.android.exoplayer2.util.p pVar, int i10, int i11) {
        if (pVar.readBit()) {
            Log.w("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (pVar.readBit()) {
            pVar.skipBits(14);
        }
        boolean bit = pVar.readBit();
        if (i11 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i10 == 6 || i10 == 20) {
            pVar.skipBits(3);
        }
        if (bit) {
            if (i10 == 22) {
                pVar.skipBits(16);
            }
            if (i10 == 17 || i10 == 19 || i10 == 20 || i10 == 23) {
                pVar.skipBits(3);
            }
            pVar.skipBits(1);
        }
    }

    public static b parseAudioSpecificConfig(byte[] bArr) throws ParserException {
        return parseAudioSpecificConfig(new com.google.android.exoplayer2.util.p(bArr), false);
    }

    public static b parseAudioSpecificConfig(com.google.android.exoplayer2.util.p pVar, boolean z10) throws ParserException {
        int iA = a(pVar);
        int iB = b(pVar);
        int bits = pVar.readBits(4);
        String str = "mp4a.40." + iA;
        if (iA == 5 || iA == 29) {
            iB = b(pVar);
            iA = a(pVar);
            if (iA == 22) {
                bits = pVar.readBits(4);
            }
        }
        if (z10) {
            if (iA != 1 && iA != 2 && iA != 3 && iA != 4 && iA != 6 && iA != 7 && iA != 17) {
                switch (iA) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ParserException.createForUnsupportedContainerFeature("Unsupported audio object type: " + iA);
                }
            }
            c(pVar, iA, bits);
            switch (iA) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int bits2 = pVar.readBits(2);
                    if (bits2 == 2 || bits2 == 3) {
                        throw ParserException.createForUnsupportedContainerFeature("Unsupported epConfig: " + bits2);
                    }
                    break;
            }
        }
        int i10 = f21403b[bits];
        if (i10 != -1) {
            return new b(iB, i10, str);
        }
        throw ParserException.createForMalformedContainer(null, null);
    }
}
