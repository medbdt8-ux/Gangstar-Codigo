package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class ec extends eb {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f1928 = 0;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f1929 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean f1930 = true;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f1931 = {159, 204, 201, 'z', 205, 191, 206, 195, 200, 193, 196, 208, 187, 198, 207, 213, 134, '|', 148, 215};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static boolean f1932 = true;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f1933 = 90;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Map<String, eb> f1934;

    public ec(Map<String, eb> map, dm dmVar) {
        super(dmVar);
        this.f1934 = new HashMap();
        for (String str : map.keySet()) {
            this.f1934.put(dy.m6705(str), map.get(str));
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6734(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (m.f2969) {
            try {
                char[] cArr2 = f1931;
                int i11 = f1933;
                if (f1932) {
                    int length = bArr.length;
                    m.f2968 = length;
                    char[] cArr3 = new char[length];
                    m.f2970 = 0;
                    while (m.f2970 < m.f2968) {
                        int i12 = m.f2970;
                        int i13 = m.f2968 - 1;
                        int i14 = m.f2970;
                        cArr3[i12] = (char) (cArr2[bArr[i13 - i14] + i10] - i11);
                        m.f2970 = i14 + 1;
                    }
                    return new String(cArr3);
                }
                if (f1930) {
                    int length2 = cArr.length;
                    m.f2968 = length2;
                    char[] cArr4 = new char[length2];
                    m.f2970 = 0;
                    while (m.f2970 < m.f2968) {
                        int i15 = m.f2970;
                        int i16 = m.f2968 - 1;
                        int i17 = m.f2970;
                        cArr4[i15] = (char) (cArr2[cArr[i16 - i17] - i10] - i11);
                        m.f2970 = i17 + 1;
                    }
                    return new String(cArr4);
                }
                int length3 = iArr.length;
                m.f2968 = length3;
                char[] cArr5 = new char[length3];
                m.f2970 = 0;
                while (m.f2970 < m.f2968) {
                    int i18 = m.f2970;
                    int i19 = m.f2968 - 1;
                    int i20 = m.f2970;
                    cArr5[i18] = (char) (cArr2[iArr[i19 - i20] - i10] - i11);
                    m.f2970 = i20 + 1;
                }
                return new String(cArr5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean equals(Object obj) {
        f1929 = (f1928 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        if (this == obj) {
            return true;
        }
        if (obj == null || ec.class != obj.getClass()) {
            f1928 = (f1929 + 61) % 128;
            return false;
        }
        Map<String, eb> map = this.f1934;
        Map<String, eb> map2 = ((ec) obj).f1934;
        if (map == null) {
            return map2 == null;
        }
        boolean zEquals = map.equals(map2);
        f1929 = (f1928 + 89) % 128;
        return zEquals;
    }

    public final int hashCode() {
        Map<String, eb> map = this.f1934;
        if (map == null) {
            f1928 = (f1929 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
            return 0;
        }
        f1928 = (f1929 + 29) % 128;
        int iHashCode = map.hashCode();
        int i10 = f1928 + 53;
        f1929 = i10 % 128;
        if (i10 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6734(null, 127 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), null, "\u0090").intern());
        Iterator<String> it = this.f1934.keySet().iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            int i10 = f1929 + 97;
            f1928 = i10 % 128;
            if (i10 % 2 != 0) {
                it.next();
                throw null;
            }
            String next = it.next();
            if (!z10) {
                f1928 = (f1929 + 11) % 128;
                sb2.append(m6734(null, View.resolveSize(0, 0) + 127, null, "\u0084\u0091").intern());
                f1929 = (f1928 + 79) % 128;
            }
            sb2.append(m6734(null, TextUtils.indexOf("", "", 0, 0) + 127, null, "\u0092").intern());
            sb2.append(next);
            sb2.append(m6734(null, 127 - (ViewConfiguration.getPressedStateDuration() >> 16), null, "\u0084\u0093\u0084\u0092").intern());
            sb2.append(this.f1934.get(next));
            z10 = false;
        }
        sb2.append(m6734(null, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 128, null, "\u0094").intern());
        return sb2.toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ﾒ */
    public final dq mo6701(ds dsVar, cq cqVar) {
        JSONObject jSONObject = new JSONObject();
        for (String str : this.f1934.keySet()) {
            f1928 = (f1929 + 111) % 128;
            try {
                jSONObject.put(str, this.f1934.get(str).m6731(dsVar, cqVar).m6629());
            } catch (JSONException e10) {
                String strM6274 = cqVar.m6274();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m6734(null, 127 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), null, "\u0084\u0086\u008f\u008e\u008d\u008c\u0084\u0089\u0083\u0085\u008b\u0084\u008a\u0089\u0088\u0087\u0087\u0086\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern());
                sb2.append(m6732());
                co.m6212(strM6274, sb2.toString(), e10);
            }
        }
        dq dqVar = new dq(jSONObject);
        f1928 = (f1929 + 3) % 128;
        return dqVar;
    }
}
