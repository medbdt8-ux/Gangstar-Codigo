package io.bidmachine.media3.extractor;

import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.v;

/* JADX INFO: loaded from: classes9.dex */
public final class CeaUtil {
    private static int a(v vVar) {
        int i10 = 0;
        while (vVar.bytesLeft() != 0) {
            int unsignedByte = vVar.readUnsignedByte();
            i10 += unsignedByte;
            if (unsignedByte != 255) {
                return i10;
            }
        }
        return -1;
    }

    public static void consume(long j10, v vVar, k[] kVarArr) {
        while (true) {
            if (vVar.bytesLeft() <= 1) {
                return;
            }
            int iA = a(vVar);
            int iA2 = a(vVar);
            int position = vVar.getPosition() + iA2;
            if (iA2 == -1 || iA2 > vVar.bytesLeft()) {
                Log.w("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                position = vVar.limit();
            } else if (iA == 4 && iA2 >= 8) {
                int unsignedByte = vVar.readUnsignedByte();
                int unsignedShort = vVar.readUnsignedShort();
                int i10 = unsignedShort == 49 ? vVar.readInt() : 0;
                int unsignedByte2 = vVar.readUnsignedByte();
                if (unsignedShort == 47) {
                    vVar.skipBytes(1);
                }
                boolean z10 = unsignedByte == 181 && (unsignedShort == 49 || unsignedShort == 47) && unsignedByte2 == 3;
                if (unsignedShort == 49) {
                    z10 &= i10 == 1195456820;
                }
                if (z10) {
                    consumeCcData(j10, vVar, kVarArr);
                }
            }
            vVar.setPosition(position);
        }
    }

    public static void consumeCcData(long j10, v vVar, k[] kVarArr) {
        int unsignedByte = vVar.readUnsignedByte();
        if ((unsignedByte & 64) != 0) {
            vVar.skipBytes(1);
            int i10 = (unsignedByte & 31) * 3;
            int position = vVar.getPosition();
            for (k kVar : kVarArr) {
                vVar.setPosition(position);
                kVar.sampleData(vVar, i10);
                Assertions.checkState(j10 != -9223372036854775807L);
                kVar.sampleMetadata(j10, 1, i10, 0, null);
            }
        }
    }
}
