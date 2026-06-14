package io.bidmachine.media3.extractor.ts;

import androidx.core.view.ViewCompat;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.OpusUtil;
import com.google.android.material.internal.ViewUtils;
import com.google.common.math.IntMath;
import com.google.common.math.LongMath;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes9.dex */
final class MpeghUtil {

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f62480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f62481c;
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f62482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f62483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f62484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f62485d;

        private c(int i10, int i11, int i12, byte[] bArr) {
            this.f62482a = i10;
            this.f62483b = i11;
            this.f62484c = i12;
            this.f62485d = bArr;
        }
    }

    private static int a(int i10) throws ParserException {
        if (i10 == 0) {
            return ViewUtils.EDGE_TO_EDGE_FLAGS;
        }
        if (i10 == 1) {
            return 1024;
        }
        if (i10 == 2 || i10 == 3) {
            return 2048;
        }
        if (i10 == 4) {
            return 4096;
        }
        throw ParserException.createForUnsupportedContainerFeature("Unsupported coreSbrFrameLengthIndex " + i10);
    }

    private static double b(int i10) throws ParserException {
        switch (i10) {
            case 14700:
            case AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND /* 16000 */:
                return 3.0d;
            case 22050:
            case 24000:
                return 2.0d;
            case 29400:
            case 32000:
            case 58800:
            case 64000:
                return 1.5d;
            case 44100:
            case OpusUtil.SAMPLE_RATE /* 48000 */:
            case 88200:
            case 96000:
                return 1.0d;
            default:
                throw ParserException.createForUnsupportedContainerFeature("Unsupported sampling rate " + i10);
        }
    }

    private static int c(int i10) throws ParserException {
        switch (i10) {
            case 0:
                return 96000;
            case 1:
                return 88200;
            case 2:
                return 64000;
            case 3:
                return OpusUtil.SAMPLE_RATE;
            case 4:
                return 44100;
            case 5:
                return 32000;
            case 6:
                return 24000;
            case 7:
                return 22050;
            case 8:
                return AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
            case 9:
                return 12000;
            case 10:
                return 11025;
            case 11:
                return 8000;
            case 12:
                return 7350;
            case 13:
            case 14:
            default:
                throw ParserException.createForUnsupportedContainerFeature("Unsupported sampling rate index " + i10);
            case 15:
                return 57600;
            case 16:
                return 51200;
            case 17:
                return MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND;
            case 18:
                return 38400;
            case 19:
                return 34150;
            case 20:
                return 28800;
            case 21:
                return 25600;
            case 22:
                return 20000;
            case 23:
                return 19200;
            case 24:
                return 17075;
            case 25:
                return 14400;
            case 26:
                return 12800;
            case 27:
                return 9600;
        }
    }

    private static int d(int i10) throws ParserException {
        if (i10 == 0 || i10 == 1) {
            return 0;
        }
        int i11 = 2;
        if (i10 != 2) {
            i11 = 3;
            if (i10 != 3) {
                if (i10 == 4) {
                    return 1;
                }
                throw ParserException.createForUnsupportedContainerFeature("Unsupported coreSbrFrameLengthIndex " + i10);
            }
        }
        return i11;
    }

    private static boolean e(io.bidmachine.media3.common.util.u uVar) {
        uVar.skipBits(3);
        boolean bit = uVar.readBit();
        if (bit) {
            uVar.skipBits(13);
        }
        return bit;
    }

    private static int f(io.bidmachine.media3.common.util.u uVar) {
        int bits = uVar.readBits(5);
        int iG = 0;
        for (int i10 = 0; i10 < bits + 1; i10++) {
            int bits2 = uVar.readBits(3);
            iG += g(uVar, 5, 8, 16) + 1;
            if ((bits2 == 0 || bits2 == 2) && uVar.readBit()) {
                l(uVar);
            }
        }
        return iG;
    }

    private static int g(io.bidmachine.media3.common.util.u uVar, int i10, int i11, int i12) {
        Assertions.checkArgument(Math.max(Math.max(i10, i11), i12) <= 31);
        int i13 = (1 << i10) - 1;
        int i14 = (1 << i11) - 1;
        IntMath.checkedAdd(IntMath.checkedAdd(i13, i14), 1 << i12);
        if (uVar.bitsLeft() < i10) {
            return -1;
        }
        int bits = uVar.readBits(i10);
        if (bits != i13) {
            return bits;
        }
        if (uVar.bitsLeft() < i11) {
            return -1;
        }
        int bits2 = uVar.readBits(i11);
        int i15 = bits + bits2;
        if (bits2 != i14) {
            return i15;
        }
        if (uVar.bitsLeft() < i12) {
            return -1;
        }
        return i15 + uVar.readBits(i12);
    }

    private static long h(io.bidmachine.media3.common.util.u uVar, int i10, int i11, int i12) {
        Assertions.checkArgument(Math.max(Math.max(i10, i11), i12) <= 63);
        long j10 = (1 << i10) - 1;
        long j11 = (1 << i11) - 1;
        LongMath.checkedAdd(LongMath.checkedAdd(j10, j11), 1 << i12);
        if (uVar.bitsLeft() < i10) {
            return -1L;
        }
        long bitsToLong = uVar.readBitsToLong(i10);
        if (bitsToLong != j10) {
            return bitsToLong;
        }
        if (uVar.bitsLeft() < i11) {
            return -1L;
        }
        long bitsToLong2 = uVar.readBitsToLong(i11);
        long j12 = bitsToLong + bitsToLong2;
        if (bitsToLong2 != j11) {
            return j12;
        }
        if (uVar.bitsLeft() < i12) {
            return -1L;
        }
        return j12 + uVar.readBitsToLong(i12);
    }

    private static void i(io.bidmachine.media3.common.util.u uVar, int i10, int i11) {
        int bits;
        int iG = g(uVar, 4, 8, 16) + 1;
        uVar.skipBit();
        for (int i12 = 0; i12 < iG; i12++) {
            int bits2 = uVar.readBits(2);
            if (bits2 == 0) {
                e(uVar);
                if (i11 > 0) {
                    k(uVar);
                }
            } else if (bits2 == 1) {
                if (e(uVar)) {
                    uVar.skipBit();
                }
                if (i11 > 0) {
                    k(uVar);
                    bits = uVar.readBits(2);
                } else {
                    bits = 0;
                }
                if (bits > 0) {
                    uVar.skipBits(6);
                    int bits3 = uVar.readBits(2);
                    uVar.skipBits(4);
                    if (uVar.readBit()) {
                        uVar.skipBits(5);
                    }
                    if (bits == 2 || bits == 3) {
                        uVar.skipBits(6);
                    }
                    if (bits3 == 2) {
                        uVar.skipBit();
                    }
                }
                int iFloor = ((int) Math.floor(Math.log(i10 - 1) / Math.log(2.0d))) + 1;
                int bits4 = uVar.readBits(2);
                if (bits4 > 0 && uVar.readBit()) {
                    uVar.skipBits(iFloor);
                }
                if (uVar.readBit()) {
                    uVar.skipBits(iFloor);
                }
                if (i11 == 0 && bits4 == 0) {
                    uVar.skipBit();
                }
            } else if (bits2 == 3) {
                g(uVar, 4, 8, 16);
                int iG2 = g(uVar, 4, 8, 16);
                if (uVar.readBit()) {
                    g(uVar, 8, 16, 0);
                }
                uVar.skipBit();
                if (iG2 > 0) {
                    uVar.skipBits(iG2 * 8);
                }
            }
        }
    }

    public static boolean isSyncWord(int i10) {
        return (i10 & ViewCompat.MEASURED_SIZE_MASK) == 12583333;
    }

    private static void j(io.bidmachine.media3.common.util.u uVar, int i10) {
        int bits;
        boolean bit = uVar.readBit();
        int i11 = bit ? 1 : 5;
        int i12 = bit ? 7 : 5;
        int i13 = bit ? 8 : 6;
        int i14 = 0;
        while (i14 < i10) {
            if (uVar.readBit()) {
                uVar.skipBits(7);
                bits = 0;
            } else {
                if (uVar.readBits(2) == 3 && uVar.readBits(i12) * i11 != 0) {
                    uVar.skipBit();
                }
                bits = uVar.readBits(i13) * i11;
                if (bits != 0 && bits != 180) {
                    uVar.skipBit();
                }
                uVar.skipBit();
            }
            if (bits != 0 && bits != 180 && uVar.readBit()) {
                i14++;
            }
            i14++;
        }
    }

    private static void k(io.bidmachine.media3.common.util.u uVar) {
        uVar.skipBits(3);
        uVar.skipBits(8);
        boolean bit = uVar.readBit();
        boolean bit2 = uVar.readBit();
        if (bit) {
            uVar.skipBits(5);
        }
        if (bit2) {
            uVar.skipBits(6);
        }
    }

    private static void l(io.bidmachine.media3.common.util.u uVar) {
        int bits = uVar.readBits(2);
        if (bits == 0) {
            uVar.skipBits(6);
            return;
        }
        int iG = g(uVar, 5, 8, 16) + 1;
        if (bits == 1) {
            uVar.skipBits(iG * 7);
        } else if (bits == 2) {
            j(uVar, iG);
        }
    }

    public static int parseAudioTruncationInfo(io.bidmachine.media3.common.util.u uVar) {
        if (!uVar.readBit()) {
            return 0;
        }
        uVar.skipBits(2);
        return uVar.readBits(13);
    }

    public static boolean parseMhasPacketHeader(io.bidmachine.media3.common.util.u uVar, b bVar) throws ParserException {
        uVar.getBytePosition();
        int iG = g(uVar, 3, 8, 8);
        bVar.f62479a = iG;
        if (iG == -1) {
            return false;
        }
        long jH = h(uVar, 2, 8, 32);
        bVar.f62480b = jH;
        if (jH == -1) {
            return false;
        }
        if (jH > 16) {
            throw ParserException.createForUnsupportedContainerFeature("Contains sub-stream with an invalid packet label " + bVar.f62480b);
        }
        if (jH == 0) {
            int i10 = bVar.f62479a;
            if (i10 == 1) {
                throw ParserException.createForMalformedContainer("Mpegh3daConfig packet with invalid packet label 0", null);
            }
            if (i10 == 2) {
                throw ParserException.createForMalformedContainer("Mpegh3daFrame packet with invalid packet label 0", null);
            }
            if (i10 == 17) {
                throw ParserException.createForMalformedContainer("AudioTruncation packet with invalid packet label 0", null);
            }
        }
        int iG2 = g(uVar, 11, 24, 24);
        bVar.f62481c = iG2;
        return iG2 != -1;
    }

    public static c parseMpegh3daConfig(io.bidmachine.media3.common.util.u uVar) throws ParserException {
        int bits = uVar.readBits(8);
        int bits2 = uVar.readBits(5);
        int bits3 = bits2 == 31 ? uVar.readBits(24) : c(bits2);
        int bits4 = uVar.readBits(3);
        int iA = a(bits4);
        int iD = d(bits4);
        uVar.skipBits(2);
        l(uVar);
        i(uVar, f(uVar), iD);
        byte[] bArr = null;
        if (uVar.readBit()) {
            int iG = g(uVar, 2, 4, 8) + 1;
            for (int i10 = 0; i10 < iG; i10++) {
                int iG2 = g(uVar, 4, 8, 16);
                int iG3 = g(uVar, 4, 8, 16);
                if (iG2 == 7) {
                    int bits5 = uVar.readBits(4) + 1;
                    uVar.skipBits(4);
                    byte[] bArr2 = new byte[bits5];
                    for (int i11 = 0; i11 < bits5; i11++) {
                        bArr2[i11] = (byte) uVar.readBits(8);
                    }
                    bArr = bArr2;
                } else {
                    uVar.skipBits(iG3 * 8);
                }
            }
        }
        byte[] bArr3 = bArr;
        double dB = b(bits3);
        return new c(bits, (int) (((double) bits3) * dB), (int) (((double) iA) * dB), bArr3);
    }
}
