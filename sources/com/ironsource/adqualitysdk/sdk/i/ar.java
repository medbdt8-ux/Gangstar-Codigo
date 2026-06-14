package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;
import com.ironsource.adqualitysdk.sdk.ISAdQualityDeviceIdType;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class ar {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static int f411 = 1;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static long f412 = 8906481465441162910L;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f413;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private ISAdQualityDeviceIdType f415;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f417 = "";

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f420 = m5131("䤌䥂汊䵢㖍瀞怊ጧ\uf608ை\ue7ea", View.MeasureSpec.makeMeasureSpec(0, 0)).intern();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean f421 = true;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f418 = "";

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private boolean f419 = false;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private Map<String, String> f414 = new HashMap();

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private boolean f416 = false;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final Map<String, String> m5132() {
        int i10 = (f413 + 27) % 128;
        f411 = i10;
        Map<String, String> map = this.f414;
        f413 = (i10 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final ISAdQualityDeviceIdType m5133() {
        int i10 = f411 + 29;
        f413 = i10 % 128;
        if (i10 % 2 == 0) {
            return this.f415;
        }
        int i11 = 39 / 0;
        return this.f415;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final void m5134() {
        int i10 = f411 + 69;
        int i11 = i10 % 128;
        f413 = i11;
        int i12 = i10 % 2;
        this.f416 = true;
        f411 = (i11 + 109) % 128;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final boolean m5135() {
        int i10 = f413;
        int i11 = i10 + 29;
        f411 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        boolean z10 = this.f416;
        int i12 = i10 + 11;
        f411 = i12 % 128;
        if (i12 % 2 != 0) {
            return z10;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final synchronized void m5136(String str) {
        int i10 = (f413 + 69) % 128;
        f411 = i10;
        this.f420 = str;
        int i11 = i10 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f413 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m5139(String str) {
        int i10 = f411 + 35;
        f413 = i10 % 128;
        int i11 = i10 % 2;
        this.f417 = str;
        if (i11 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m5141() {
        int i10 = f413 + 85;
        f411 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f418;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized String m5145() {
        int i10 = f413 + 89;
        f411 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        return this.f420;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m5146() {
        int i10 = f413 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        int i11 = i10 % 128;
        f411 = i11;
        if (i10 % 2 == 0) {
            throw null;
        }
        String str = this.f417;
        int i12 = i11 + 39;
        f413 = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 56 / 0;
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m5137(boolean z10) {
        int i10 = f413;
        int i11 = i10 + 13;
        f411 = i11 % 128;
        int i12 = i11 % 2;
        this.f421 = z10;
        if (i12 == 0) {
            int i13 = 21 / 0;
        }
        int i14 = i10 + 91;
        f411 = i14 % 128;
        if (i14 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final boolean m5140() {
        int i10 = f411;
        boolean z10 = this.f421;
        f413 = (i10 + 71) % 128;
        return z10;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m5143(String str) {
        int i10 = (f413 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        f411 = i10;
        this.f418 = str;
        int i11 = i10 + 111;
        f413 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m5147(Map<String, String> map) {
        int i10 = f413 + 5;
        f411 = i10 % 128;
        int i11 = i10 % 2;
        this.f414 = map;
        if (i11 == 0) {
            int i12 = 94 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5131(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f412, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f412));
                        h.f2262++;
                    } else {
                        str2 = new String(cArrM6828, 4, cArrM6828.length - 4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final boolean m5138() {
        int i10 = (f413 + 53) % 128;
        f411 = i10;
        boolean z10 = this.f419;
        f413 = (i10 + 87) % 128;
        return z10;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m5144(boolean z10) {
        int i10 = f411;
        this.f419 = z10;
        int i11 = i10 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f413 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m5142(ISAdQualityDeviceIdType iSAdQualityDeviceIdType) {
        int i10 = f411;
        this.f415 = iSAdQualityDeviceIdType;
        f413 = (i10 + 81) % 128;
    }
}
