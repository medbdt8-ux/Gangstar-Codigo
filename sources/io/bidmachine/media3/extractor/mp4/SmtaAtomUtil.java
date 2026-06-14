package io.bidmachine.media3.extractor.mp4;

import androidx.annotation.Nullable;
import androidx.compose.material.MenuKt;
import androidx.media3.common.C;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.v;

/* JADX INFO: loaded from: classes9.dex */
public final class SmtaAtomUtil {
    private static int a(int i10, v vVar, int i11) {
        if (i10 == 12) {
            return 240;
        }
        if (i10 == 13) {
            return MenuKt.InTransitionDuration;
        }
        if (i10 == 21 && vVar.bytesLeft() >= 8 && vVar.getPosition() + 8 <= i11) {
            int i12 = vVar.readInt();
            int i13 = vVar.readInt();
            if (i12 >= 12 && i13 == 1936877170) {
                return vVar.readUnsignedFixedPoint1616();
            }
        }
        return C.RATE_UNSET_INT;
    }

    @Nullable
    public static r parseSmta(v vVar, int i10) {
        vVar.skipBytes(12);
        while (vVar.getPosition() < i10) {
            int position = vVar.getPosition();
            int i11 = vVar.readInt();
            if (vVar.readInt() == 1935766900) {
                if (i11 < 16) {
                    return null;
                }
                vVar.skipBytes(4);
                int i12 = -1;
                int i13 = 0;
                for (int i14 = 0; i14 < 2; i14++) {
                    int unsignedByte = vVar.readUnsignedByte();
                    int unsignedByte2 = vVar.readUnsignedByte();
                    if (unsignedByte == 0) {
                        i12 = unsignedByte2;
                    } else if (unsignedByte == 1) {
                        i13 = unsignedByte2;
                    }
                }
                int iA = a(i12, vVar, i10);
                if (iA == -2147483647) {
                    return null;
                }
                return new r(new r8.d(iA, i13));
            }
            vVar.setPosition(position + i11);
        }
        return null;
    }
}
