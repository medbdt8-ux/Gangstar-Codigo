package io.odeeo.internal.f;

import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public final class y {
    public static int getPcmEncodingForType(int i10, int i11) {
        if (i10 != 1) {
            if (i10 == 3) {
                return i11 == 32 ? 4 : 0;
            }
            if (i10 != 65534) {
                return 0;
            }
        }
        return g0.getPcmEncoding(i11);
    }

    public static int getTypeForPcmEncoding(int i10) {
        if (i10 == 2 || i10 == 3) {
            return 1;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 536870912 || i10 == 805306368) {
            return 1;
        }
        throw new IllegalArgumentException();
    }
}
