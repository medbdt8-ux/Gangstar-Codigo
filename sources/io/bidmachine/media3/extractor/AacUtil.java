package io.bidmachine.media3.extractor;

import androidx.compose.material.MenuKt;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.u;

/* JADX INFO: loaded from: classes9.dex */
public final class AacUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f61462a = {96000, 88200, 64000, androidx.media3.extractor.OpusUtil.SAMPLE_RATE, 44100, 32000, 24000, 22050, androidx.media3.extractor.AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f61463b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f61465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f61466c;

        private b(int i10, int i11, String str) {
            this.f61464a = i10;
            this.f61465b = i11;
            this.f61466c = str;
        }
    }

    private static int a(u uVar) {
        int bits = uVar.readBits(5);
        return bits == 31 ? uVar.readBits(6) + 32 : bits;
    }

    private static int b(u uVar) throws ParserException {
        int bits = uVar.readBits(4);
        if (bits == 15) {
            if (uVar.bitsLeft() >= 24) {
                return uVar.readBits(24);
            }
            throw ParserException.createForMalformedContainer("AAC header insufficient data", null);
        }
        if (bits < 13) {
            return f61462a[bits];
        }
        throw ParserException.createForMalformedContainer("AAC header wrong Sampling Frequency Index", null);
    }

    public static byte[] buildAacLcAudioSpecificConfig(int i10, int i11) {
        int i12 = 0;
        int i13 = -1;
        int i14 = 0;
        while (true) {
            int[] iArr = f61462a;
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
            int[] iArr2 = f61463b;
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

    private static void c(u uVar, int i10, int i11) {
        if (uVar.readBit()) {
            Log.w("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (uVar.readBit()) {
            uVar.skipBits(14);
        }
        boolean bit = uVar.readBit();
        if (i11 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i10 == 6 || i10 == 20) {
            uVar.skipBits(3);
        }
        if (bit) {
            if (i10 == 22) {
                uVar.skipBits(16);
            }
            if (i10 == 17 || i10 == 19 || i10 == 20 || i10 == 23) {
                uVar.skipBits(3);
            }
            uVar.skipBits(1);
        }
    }

    public static b parseAudioSpecificConfig(byte[] bArr) throws ParserException {
        return parseAudioSpecificConfig(new u(bArr), false);
    }

    public static b parseAudioSpecificConfig(u uVar, boolean z10) throws ParserException {
        int iA = a(uVar);
        int iB = b(uVar);
        int bits = uVar.readBits(4);
        String str = "mp4a.40." + iA;
        if (iA == 5 || iA == 29) {
            iB = b(uVar);
            iA = a(uVar);
            if (iA == 22) {
                bits = uVar.readBits(4);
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
            c(uVar, iA, bits);
            switch (iA) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int bits2 = uVar.readBits(2);
                    if (bits2 == 2 || bits2 == 3) {
                        throw ParserException.createForUnsupportedContainerFeature("Unsupported epConfig: " + bits2);
                    }
                    break;
            }
        }
        int i10 = f61463b[bits];
        if (i10 != -1) {
            return new b(iB, i10, str);
        }
        throw ParserException.createForMalformedContainer(null, null);
    }
}
