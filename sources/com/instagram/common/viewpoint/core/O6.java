package com.instagram.common.viewpoint.core;

import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class O6 {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 102);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{10, 76, 80, 73, 72, 121, 126, 100, 117, 98, 99, 100, 121, 100, 121, 113, 124, 101, 114, 96, 118, 101, 115, 114, 115, 72, 97, 126, 115, 114, 120};
    }

    /* JADX WARN: Incorrect condition in loop: B:11:0x00da */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void A02(com.instagram.common.viewpoint.core.C2763gi r11, com.instagram.common.viewpoint.core.C2169Sx r12, com.instagram.common.viewpoint.core.C16387l r13) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.instagram.common.viewpoint.core.O6.A02(com.facebook.ads.redexgen.X.gi, com.facebook.ads.redexgen.X.Sx, com.facebook.ads.redexgen.X.7l):void");
    }

    public static void A03(C2763gi c2763gi, C2169Sx c2169Sx, C16387l c16387l) {
        int i10 = 0;
        for (NR nr : c16387l.A2G()) {
            C2167Sv c2167Sv = new C2167Sv(nr.A0H().A08(), O1.A00(nr.A0H()), O1.A01(nr.A0H()), c16387l.A1D(), A00(5, 12, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE));
            if (i10 == 0) {
                c2169Sx.A0c(c2167Sv);
            } else {
                c2169Sx.A0d(c2167Sv);
            }
            O0.A00(c16387l, c2169Sx, A00(17, 14, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE));
            Iterator<String> it = nr.A0K().A02().iterator();
            while (it.hasNext()) {
                c2169Sx.A0d(new C2167Sv(it.next(), -1, -1, c16387l.A1D(), A00(5, 12, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE)));
            }
            if (!TextUtils.isEmpty(nr.A0H().A09())) {
                new C2165St(nr.A0H().A09(), c16387l.A1D(), A00(5, 12, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), nr.A0H().A06()).A04 = false;
            }
            i10++;
        }
    }
}
