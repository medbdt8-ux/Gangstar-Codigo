package com.ironsource.adqualitysdk.sdk.i;

import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class fq extends fs {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f2081 = -8270508966234101853L;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2082 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2083 = 1;

    public fq(eb ebVar) {
        super(ebVar);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6780(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f2081, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f2081));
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

    @Override // com.ironsource.adqualitysdk.sdk.i.fs
    public final String toString() {
        f2082 = (f2083 + 103) % 128;
        if (m6784() != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m6780("\uf4eb鏄\uf499琂䣘蟪Ṵ꣨樕ᖅ\uea18", 1 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern());
            sb2.append(super.toString());
            return sb2.toString();
        }
        String strIntern = m6780("ᶆ뀽ᷴ埻胺俈酷⟫荸㙼∡", -ExpandableListView.getPackedPositionChild(0L)).intern();
        int i10 = f2082 + 5;
        f2083 = i10 % 128;
        if (i10 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.fs, com.ironsource.adqualitysdk.sdk.i.fo
    /* JADX INFO: renamed from: ﻐ */
    public final dq mo6772(ds dsVar, cq cqVar) {
        f2082 = (f2083 + 101) % 128;
        dq dqVarMo6772 = super.mo6772(dsVar, cqVar);
        dqVarMo6772.m6628(true);
        f2083 = (f2082 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
        return dqVarMo6772;
    }
}
