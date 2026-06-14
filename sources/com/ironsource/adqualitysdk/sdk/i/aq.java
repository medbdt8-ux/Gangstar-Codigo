package com.ironsource.adqualitysdk.sdk.i;

import android.view.Gravity;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.ap;
import com.vungle.ads.internal.protos.Sdk;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class aq extends ap.AnonymousClass3 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f408 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f409 = 7516011020472423699L;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f410;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m5127(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.f2026) {
            try {
                f.f2028 = i10;
                char[] cArr2 = new char[cArr.length];
                f.f2027 = 0;
                while (true) {
                    int i11 = f.f2027;
                    if (i11 < cArr.length) {
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f409);
                        f.f2027++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m5129() {
        JSONObject jSONObjectM5092;
        String strM5127;
        int i10 = f410 + 111;
        f408 = i10 % 128;
        if (i10 % 2 == 0) {
            jSONObjectM5092 = m5092();
            strM5127 = m5127("ᕶꉺ筝", Gravity.getAbsoluteGravity(1, 0) + 46877);
        } else {
            jSONObjectM5092 = m5092();
            strM5127 = m5127("ᕶꉺ筝", 46877 - Gravity.getAbsoluteGravity(0, 0));
        }
        return jSONObjectM5092.optString(strM5127.intern());
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final JSONObject m5130() {
        JSONObject jSONObjectM5092;
        int packedPositionType;
        int i10 = f410 + 69;
        f408 = i10 % 128;
        if (i10 % 2 == 0) {
            jSONObjectM5092 = m5092();
            packedPositionType = ExpandableListView.getPackedPositionType(0L) * 30373;
        } else {
            jSONObjectM5092 = m5092();
            packedPositionType = 31847 - ExpandableListView.getPackedPositionType(0L);
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectM5092.optJSONObject(m5127("ᕧ椆\uedbc恏\ue4fb筣", packedPositionType).intern());
        f410 = (f408 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
        return jSONObjectOptJSONObject;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Object m5128(String str) {
        int i10 = f410 + 85;
        f408 = i10 % 128;
        if (i10 % 2 == 0) {
            m5130();
            throw null;
        }
        JSONObject jSONObjectM5130 = m5130();
        if (jSONObjectM5130 == null) {
            return null;
        }
        Object objOpt = jSONObjectM5130.opt(str);
        f408 = (f410 + 55) % 128;
        return objOpt;
    }
}
