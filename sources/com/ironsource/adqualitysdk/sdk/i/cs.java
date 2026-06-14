package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class cs extends cy {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f1516 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f1517 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1518 = 94;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1519 = 90194277;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static short[] f1520 = null;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f1521 = -272696306;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static byte[] f1522 = {-82, 7, -15, -38, 5, 11, -3, 11, -20, 36, -19, 35};

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static JSONObject m6335() {
        f1516 = (f1517 + 33) % 128;
        JSONObject jSONObjectM5130 = ap.m5057().mo5071().m5130();
        f1517 = (f1516 + 11) % 128;
        return jSONObjectM5130;
    }

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private static ih m6336() {
        int i10 = f1517 + 41;
        f1516 = i10 % 128;
        if (i10 % 2 == 0) {
            jj.m7258().m7271();
            throw null;
        }
        ih ihVarM7271 = jj.m7258().m7271();
        f1516 = (f1517 + 57) % 128;
        return ihVarM7271;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static String m6337() {
        int i10 = f1516 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f1517 = i10 % 128;
        if (i10 % 2 != 0) {
            ap.m5057().mo5071().m5129();
            throw null;
        }
        String strM5129 = ap.m5057().mo5071().m5129();
        f1516 = (f1517 + 69) % 128;
        return strM5129;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static JSONObject m6338() {
        int i10 = f1516 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f1517 = i10 % 128;
        if (i10 % 2 == 0) {
            return ap.m5057().mo5071().m5092();
        }
        ap.m5057().mo5071().m5092();
        throw null;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static double m6339() {
        f1516 = (f1517 + 35) % 128;
        double dMo5077 = ap.m5057().mo5077();
        int i10 = f1517 + 51;
        f1516 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 40 / 0;
        }
        return dMo5077;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static boolean m6340() {
        f1517 = (f1516 + 87) % 128;
        boolean zMo5075 = ap.m5057().mo5075();
        int i10 = f1517 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1516 = i10 % 128;
        if (i10 % 2 != 0) {
            return zMo5075;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static boolean m6341() {
        f1517 = (f1516 + 69) % 128;
        boolean zMo5088 = ap.m5057().mo5088();
        f1517 = (f1516 + 17) % 128;
        return zMo5088;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static dh m6342() {
        dh dhVar = new dh();
        int i10 = f1517 + 63;
        f1516 = i10 % 128;
        if (i10 % 2 != 0) {
            return dhVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static dj m6344() {
        dj djVar = new dj();
        f1517 = (f1516 + 51) % 128;
        return djVar;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static JSONObject m6346() {
        f1516 = (f1517 + 81) % 128;
        JSONObject jSONObjectM7436 = kb.m7436(ap.m5057().m5092());
        f1516 = (f1517 + 35) % 128;
        return jSONObjectM7436;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static dk m6347() {
        dk dkVar = new dk();
        f1516 = (f1517 + 19) % 128;
        return dkVar;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static String m6348() {
        f1517 = (f1516 + 63) % 128;
        String sDKVersion = IronSourceAdQuality.getSDKVersion();
        int i10 = f1517 + 61;
        f1516 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 89 / 0;
        }
        return sDKVersion;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static dg m6350() {
        dg dgVar = new dg();
        int i10 = f1516 + 9;
        f1517 = i10 % 128;
        if (i10 % 2 == 0) {
            return dgVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static long m6353() {
        int i10 = f1517 + 87;
        f1516 = i10 % 128;
        if (i10 % 2 == 0) {
            m6336().m7079();
            throw null;
        }
        long jM7079 = m6336().m7079();
        int i11 = f1517 + 109;
        f1516 = i11 % 128;
        if (i11 % 2 != 0) {
            return jM7079;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static Object m6361(cq cqVar, List<Object> list) {
        f1516 = (f1517 + 33) % 128;
        cqVar.m6284((String) cy.m6435(list, 0, String.class), (JSONObject) cy.m6435(list, 1, JSONObject.class));
        int i10 = f1516 + 55;
        f1517 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 33 / 0;
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Object m6364(cq cqVar) {
        f1517 = (f1516 + 21) % 128;
        cn cnVarM6277 = cqVar.m6277();
        f1516 = (f1517 + 23) % 128;
        return cnVarM6277;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Object m6365(final cq cqVar, List<Object> list, final ds dsVar) {
        final du duVar;
        int i10 = f1517 + 73;
        f1516 = i10 % 128;
        if (i10 % 2 == 0) {
            duVar = (du) cy.m6435(list, 0, du.class);
            if (duVar == null) {
                return null;
            }
        } else {
            duVar = (du) cy.m6435(list, 0, du.class);
            if (duVar == null) {
                return null;
            }
        }
        cqVar.m6278(new in() { // from class: com.ironsource.adqualitysdk.sdk.i.cs.3
            @Override // com.ironsource.adqualitysdk.sdk.i.in
            /* JADX INFO: renamed from: ｋ */
            public final JSONObject mo5228(String str, JSONObject jSONObject) {
                return (JSONObject) duVar.m6699(dsVar, cqVar, Arrays.asList(str, jSONObject)).m6629();
            }
        });
        f1516 = (f1517 + 57) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static String m6343(cq cqVar) {
        f1516 = (f1517 + 29) % 128;
        String strM6902 = cqVar.m6279().m6902();
        int i10 = f1517 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f1516 = i10 % 128;
        if (i10 % 2 != 0) {
            return strM6902;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static String m6345(cq cqVar) {
        int i10 = f1516 + 49;
        f1517 = i10 % 128;
        int i11 = i10 % 2;
        String strM6208 = cqVar.m6277().m6208();
        if (i11 != 0) {
            int i12 = 81 / 0;
        }
        f1517 = (f1516 + 47) % 128;
        return strM6208;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static String m6349(cq cqVar) {
        f1517 = (f1516 + 25) % 128;
        String strM6207 = cqVar.m6277().m6207();
        int i10 = f1517 + 43;
        f1516 = i10 % 128;
        if (i10 % 2 != 0) {
            return strM6207;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static JSONObject m6352(cq cqVar) {
        f1517 = (f1516 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        JSONObject jSONObjectM6273 = cqVar.m6273();
        int i10 = f1516 + 23;
        f1517 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 47 / 0;
        }
        return jSONObjectM6273;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static long m6363() {
        f1517 = (f1516 + 77) % 128;
        long jM7376 = jy.m7376();
        f1517 = (f1516 + 73) % 128;
        return jM7376;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static Object m6351(List<Object> list) {
        f1517 = (f1516 + 9) % 128;
        Object objM5128 = ap.m5057().mo5071().m5128((String) cy.m6435(list, 0, String.class));
        int i10 = f1516 + 111;
        f1517 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 17 / 0;
        }
        return objM5128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static String m6355(cq cqVar) {
        f1517 = (f1516 + 111) % 128;
        String strM6204 = cqVar.m6277().m6204();
        f1516 = (f1517 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        return strM6204;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static JSONObject m6358() {
        int i10 = f1516 + 109;
        f1517 = i10 % 128;
        if (i10 % 2 == 0) {
            ih ihVarM6336 = m6336();
            JSONObject jSONObjectM7430 = kb.m7430(ihVarM6336.m7081(), ihVarM6336.m7078(), ihVarM6336.m7079(), ihVarM6336.m7080());
            int i11 = f1517 + 67;
            f1516 = i11 % 128;
            if (i11 % 2 != 0) {
                return jSONObjectM7430;
            }
            throw null;
        }
        ih ihVarM63362 = m6336();
        kb.m7430(ihVarM63362.m7081(), ihVarM63362.m7078(), ihVarM63362.m7079(), ihVarM63362.m7080());
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static Object m6360(cq cqVar) {
        int i10 = f1516 + 23;
        f1517 = i10 % 128;
        int i11 = i10 % 2;
        Context contextM6280 = cqVar.m6280();
        if (i11 != 0) {
            int i12 = 62 / 0;
        }
        return contextM6280;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static Object m6354(List<Object> list) {
        f1516 = (f1517 + 9) % 128;
        k.m7394(m6362(TextUtils.indexOf("", "") + 272696306, (short) Color.alpha(0), (-90194212) - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (byte) (Process.getGidForName("") + 1), View.combineMeasuredStates(0, 0) - 95).intern(), (String) cy.m6435(list, 0, String.class));
        int i10 = f1516 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f1517 = i10 % 128;
        if (i10 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static Activity m6359() {
        f1516 = (f1517 + 103) % 128;
        Activity activityMo7246 = jg.m7241().mo7246();
        f1517 = (f1516 + 47) % 128;
        return activityMo7246;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0039 A[PHI: r0 r1 r5
      0x0039: PHI (r0v5 java.lang.String) = (r0v4 java.lang.String), (r0v9 java.lang.String) binds: [B:8:0x0037, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r1v4 com.ironsource.adqualitysdk.sdk.i.at) = (r1v3 com.ironsource.adqualitysdk.sdk.i.at), (r1v6 com.ironsource.adqualitysdk.sdk.i.at) binds: [B:8:0x0037, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0039: PHI (r5v2 java.util.List<java.lang.Object>) = (r5v1 java.util.List<java.lang.Object>), (r5v6 java.util.List<java.lang.Object>) binds: [B:8:0x0037, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m6366(java.util.List<java.lang.Object> r5) {
        /*
            r4 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.cs.f1517
            int r0 = r0 + 43
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.cs.f1516 = r1
            int r0 = r0 % 2
            r1 = 1
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            r3 = 0
            if (r0 != 0) goto L25
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r5, r3, r2)
            java.lang.String r0 = (java.lang.String) r0
            java.util.List r5 = com.ironsource.adqualitysdk.sdk.i.cy.m6433(r5, r1)
            com.ironsource.adqualitysdk.sdk.i.s r1 = com.ironsource.adqualitysdk.sdk.i.s.m7541()
            com.ironsource.adqualitysdk.sdk.i.at r1 = r1.m7564()
            if (r1 == 0) goto L3c
            goto L39
        L25:
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r5, r3, r2)
            java.lang.String r0 = (java.lang.String) r0
            java.util.List r5 = com.ironsource.adqualitysdk.sdk.i.cy.m6433(r5, r1)
            com.ironsource.adqualitysdk.sdk.i.s r1 = com.ironsource.adqualitysdk.sdk.i.s.m7541()
            com.ironsource.adqualitysdk.sdk.i.at r1 = r1.m7564()
            if (r1 == 0) goto L3c
        L39:
            r1.m5218(r0, r5)
        L3c:
            int r5 = com.ironsource.adqualitysdk.sdk.i.cs.f1517
            int r5 = r5 + 101
            int r0 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.cs.f1516 = r0
            int r5 = r5 % 2
            r0 = 0
            if (r5 == 0) goto L4a
            return r0
        L4a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cs.m6366(java.util.List):java.lang.Object");
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static String m6356(cq cqVar) {
        int i10 = f1517 + 27;
        f1516 = i10 % 128;
        int i11 = i10 % 2;
        cn cnVarM6277 = cqVar.m6277();
        if (i11 == 0) {
            cnVarM6277.m6201();
            throw null;
        }
        String strM6201 = cnVarM6277.m6201();
        f1517 = (f1516 + 47) % 128;
        return strM6201;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static String m6357(List<Object> list) {
        int i10 = f1517 + 111;
        f1516 = i10 % 128;
        return ISAdQualityAdType.fromInt(((Integer) cy.m6435(list, i10 % 2 == 0 ? 1 : 0, Integer.class)).intValue()).name().toLowerCase();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6362(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f1518;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f1522;
                    if (bArr != null) {
                        i14 = (byte) (bArr[f1521 + i10] + i13);
                    } else {
                        i14 = (short) (f1520[f1521 + i10] + i13);
                    }
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f1521 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f1519);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f1522;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f1520;
                            int i17 = o.f2975;
                            o.f2975 = i17 - 1;
                            o.f2976 = (char) (o.f2978 + (((short) (sArr[i17] + s10)) ^ o.f2977));
                        }
                        sb2.append(o.f2976);
                        o.f2978 = o.f2976;
                        o.f2974++;
                    }
                }
                string = sb2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }
}
