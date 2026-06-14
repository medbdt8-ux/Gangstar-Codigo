package io.bidmachine.media3.extractor.ts;

/* JADX INFO: loaded from: classes9.dex */
public final class TsUtil {
    private static long a(byte[] bArr) {
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((255 & ((long) bArr[4])) >> 7);
    }

    public static int findSyncBytePosition(byte[] bArr, int i10, int i11) {
        while (i10 < i11 && bArr[i10] != 71) {
            i10++;
        }
        return i10;
    }

    public static boolean isStartOfTsPacket(byte[] bArr, int i10, int i11, int i12) {
        int i13 = 0;
        for (int i14 = -4; i14 <= 4; i14++) {
            int i15 = (i14 * androidx.media3.extractor.ts.TsExtractor.TS_PACKET_SIZE) + i12;
            if (i15 < i10 || i15 >= i11 || bArr[i15] != 71) {
                i13 = 0;
            } else {
                i13++;
                if (i13 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long readPcrFromPacket(io.bidmachine.media3.common.util.v vVar, int i10, int i11) {
        vVar.setPosition(i10);
        if (vVar.bytesLeft() < 5) {
            return -9223372036854775807L;
        }
        int i12 = vVar.readInt();
        if ((8388608 & i12) != 0 || ((2096896 & i12) >> 8) != i11 || (i12 & 32) == 0 || vVar.readUnsignedByte() < 7 || vVar.bytesLeft() < 7 || (vVar.readUnsignedByte() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        vVar.readBytes(bArr, 0, 6);
        return a(bArr);
    }
}
