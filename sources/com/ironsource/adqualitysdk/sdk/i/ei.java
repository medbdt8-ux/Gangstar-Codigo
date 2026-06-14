package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class ei extends ej {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f1964 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f1965 = 55995;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f1966 = 14572;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f1967 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f1968 = 54731;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f1969 = 13921;

    public ei(eb ebVar, eb ebVar2, dm dmVar) {
        super(ebVar, ebVar2, dmVar);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6746(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (n.f2972) {
            try {
                char[] cArr2 = new char[cArr.length];
                n.f2971 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i11 = n.f2971;
                    if (i11 < cArr.length) {
                        cArr3[0] = cArr[i11];
                        cArr3[1] = cArr[i11 + 1];
                        int i12 = 58224;
                        for (int i13 = 0; i13 < 16; i13++) {
                            char c10 = cArr3[1];
                            char c11 = cArr3[0];
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f1969)) ^ ((c11 >>> 5) + f1966)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f1965) ^ ((c12 + i12) ^ ((c12 << 4) + f1968))));
                            i12 -= 40503;
                        }
                        int i14 = n.f2971;
                        cArr2[i14] = cArr3[0];
                        cArr2[i14 + 1] = cArr3[1];
                        n.f2971 = i14 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ﾒ */
    public final dq mo6701(ds dsVar, cq cqVar) {
        Object objM6629;
        dq dqVarM6731 = m6748().m6731(dsVar, cqVar);
        try {
            objM6629 = m6749().m6731(dsVar, cqVar).m6629();
        } catch (Exception e10) {
            String strM6274 = cqVar.m6274();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m6746("壂Ⴌ߳ິퟩ⊠낀辡㝈쐲榘\u1ccd邊ꗥ\udb53ᮁ备䍁䕍Ｅ궏䄃ᛎᰍ흫卹伞\ud9a3⺝慛\u0e6e幻ﱏ꒨潓⍟뤱㢅洮肌֦ꐾ", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 42).intern());
            sb2.append(this);
            sb2.append(m6732());
            co.m6212(strM6274, sb2.toString(), e10);
        }
        if (objM6629 instanceof JSONObject) {
            return new dq(((JSONObject) objM6629).opt((String) dqVarM6731.m6629()));
        }
        if (objM6629 instanceof JSONArray) {
            return new dq(((JSONArray) objM6629).opt(dqVarM6731.m6632().intValue()));
        }
        if (objM6629 instanceof Map) {
            return new dq(((Map) objM6629).get(dqVarM6731.m6629()));
        }
        if (objM6629 instanceof List) {
            dq dqVar = new dq(((List) objM6629).get(dqVarM6731.m6632().intValue()));
            int i10 = f1964 + 109;
            f1967 = i10 % 128;
            if (i10 % 2 == 0) {
                return dqVar;
            }
            throw null;
        }
        if (objM6629.getClass().isArray()) {
            dq dqVar2 = new dq(((Object[]) objM6629)[dqVarM6731.m6632().intValue()]);
            f1964 = (f1967 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            return dqVar2;
        }
        String strM62742 = cqVar.m6274();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(m6746("壂Ⴌ߳ິퟩ⊠낀辡㝈쐲榘\u1ccd邊ꗥ\udb53ᮁ备䍁䕍Ｅ궏䄃ᛎᰍ흫卹伞\ud9a3⺝慛\u0e6e幻ﱏ꒨潓⍟뤱㢅洮肌֦ꐾ", TextUtils.getOffsetAfter("", 0) + 42).intern());
        sb3.append(this);
        sb3.append(m6732());
        sb3.append(m6746("皋꾐帯篷㺪\uda3c\udb53ᮁ첞ꁲ㗬\u1ad3㒽瘍몚刅\ue8e0嵋僱┰֦ꐾ鸨\uf3c0쿆䩣吤죗閹䊇狏\uf532㇚琏䚸ﾦ培轒텰ꊵ觅\uf293", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 42).intern());
        sb3.append(objM6629);
        co.m6212(strM62742, sb3.toString(), null);
        return new dq(null);
    }
}
