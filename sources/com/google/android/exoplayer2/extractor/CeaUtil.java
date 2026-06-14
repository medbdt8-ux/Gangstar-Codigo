package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.q;

/* JADX INFO: loaded from: classes5.dex */
public final class CeaUtil {
    private static int a(q qVar) {
        int i10 = 0;
        while (qVar.bytesLeft() != 0) {
            int unsignedByte = qVar.readUnsignedByte();
            i10 += unsignedByte;
            if (unsignedByte != 255) {
                return i10;
            }
        }
        return -1;
    }

    public static void consume(long j10, q qVar, h[] hVarArr) {
        while (true) {
            if (qVar.bytesLeft() <= 1) {
                return;
            }
            int iA = a(qVar);
            int iA2 = a(qVar);
            int position = qVar.getPosition() + iA2;
            if (iA2 == -1 || iA2 > qVar.bytesLeft()) {
                Log.w("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                position = qVar.limit();
            } else if (iA == 4 && iA2 >= 8) {
                int unsignedByte = qVar.readUnsignedByte();
                int unsignedShort = qVar.readUnsignedShort();
                int i10 = unsignedShort == 49 ? qVar.readInt() : 0;
                int unsignedByte2 = qVar.readUnsignedByte();
                if (unsignedShort == 47) {
                    qVar.skipBytes(1);
                }
                boolean z10 = unsignedByte == 181 && (unsignedShort == 49 || unsignedShort == 47) && unsignedByte2 == 3;
                if (unsignedShort == 49) {
                    z10 &= i10 == 1195456820;
                }
                if (z10) {
                    consumeCcData(j10, qVar, hVarArr);
                }
            }
            qVar.setPosition(position);
        }
    }

    public static void consumeCcData(long j10, q qVar, h[] hVarArr) {
        int unsignedByte = qVar.readUnsignedByte();
        if ((unsignedByte & 64) != 0) {
            qVar.skipBytes(1);
            int i10 = (unsignedByte & 31) * 3;
            int position = qVar.getPosition();
            for (h hVar : hVarArr) {
                qVar.setPosition(position);
                hVar.sampleData(qVar, i10);
                if (j10 != -9223372036854775807L) {
                    hVar.sampleMetadata(j10, 1, i10, 0, null);
                }
            }
        }
    }
}
