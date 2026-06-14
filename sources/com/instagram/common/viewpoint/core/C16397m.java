package com.instagram.common.viewpoint.core;

import com.applovin.shadow.okio.Utf8;
import io.bidmachine.protobuf.ErrorReason;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C16397m extends AbstractC2928jd {
    public static byte[] A00 = null;
    public static final long serialVersionUID = 5751287062553772012L;

    static {
        A02();
    }

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 49);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{52, 59, 46, 51, 44, Utf8.REPLACEMENT_BYTE};
    }

    public C16397m(List<NR> list) {
        super(list);
    }

    public static C16397m A00(JSONObject jSONObject, C2763gi c2763gi) {
        C16397m c16397m = new C16397m(AbstractC2928jd.A08(jSONObject, c2763gi, new C2920jR()));
        c16397m.A2I(jSONObject);
        c16397m.A1N(A01(0, 6, ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE));
        return c16397m;
    }

    @Override // com.instagram.common.viewpoint.core.NQ
    public final int A0o() {
        return 0;
    }

    @Override // com.instagram.common.viewpoint.core.NQ
    public final int A0p() {
        return 0;
    }
}
