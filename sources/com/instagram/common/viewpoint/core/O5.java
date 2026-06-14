package com.instagram.common.viewpoint.core;

import com.facebook.ads.AdError;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class O5 {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{11, 77, 81, 72, 73, 93, 90, 64, 81, 70, 71, 64, 93, 64, 93, 85, 88};
    }

    public static void A02(C2763gi c2763gi, AbstractC2928jd abstractC2928jd, boolean z10, O3 o32) {
        if (!C2213Up.A2E(c2763gi)) {
            C2169Sx c2169Sx = new C2169Sx(c2763gi);
            C2035No c2035NoA07 = abstractC2928jd.A29().A0H().A07();
            c2169Sx.A0e(new VI(abstractC2928jd.A2E(), c2763gi.A0A()));
            if (c2035NoA07 == null) {
                o32.AFF(AdError.CACHE_ERROR);
                return;
            }
            if (c2035NoA07.A0Y()) {
                o32.AFG();
                return;
            }
            C2165St c2165St = new C2165St(c2035NoA07.A0L(), abstractC2928jd.A1D(), abstractC2928jd.A10());
            c2165St.A04 = true;
            c2165St.A03 = A00(0, 5, 86);
            switch (O2.A00[c2035NoA07.A0G().ordinal()]) {
                case 1:
                case 2:
                    c2169Sx.A0Y(c2165St);
                    break;
            }
            c2169Sx.A0c(new C2167Sv(abstractC2928jd.A2C().A01(), -1, -1, abstractC2928jd.A1D(), abstractC2928jd.A10()));
            c2169Sx.A0c(new C2167Sv(c2035NoA07.A0K(), -1, -1, abstractC2928jd.A1D(), abstractC2928jd.A10()));
            O0.A00(abstractC2928jd, c2169Sx, A00(5, 12, 71));
            c2169Sx.A0X(new C2906jA(c2763gi, o32, c2169Sx, c2035NoA07, z10), new C2162Sq(abstractC2928jd.A1D(), abstractC2928jd.A10()));
            return;
        }
        o32.AFG();
    }
}
