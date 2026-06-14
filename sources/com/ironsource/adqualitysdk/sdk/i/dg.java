package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class dg extends cy implements ck {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static int f1690 = 1;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static int f1691 = 0;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f1692 = 42;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static long f1693 = -2209947779230674584L;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private hn f1694;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private hn f1695;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final List<String> f1697 = new ArrayList();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final List<String> f1700 = new ArrayList();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private final List<String> f1699 = new ArrayList();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final List<String> f1701 = new ArrayList();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private final List<String> f1698 = new ArrayList();

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private JSONObject f1696 = new JSONObject();

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    private JSONObject m6474() {
        JSONObject jSONObject = new JSONObject();
        try {
            hn hnVar = this.f1694;
            if (hnVar != null) {
                jSONObject.put(ii.f2527, hnVar.m6856());
            }
            hn hnVar2 = this.f1695;
            if (hnVar2 != null) {
                f1691 = (f1690 + 51) % 128;
                jSONObject.put(ii.f2523, hnVar2.m6856());
            }
            if (this.f1697.size() > 0) {
                jSONObject.put(ii.f2522, new JSONArray((Collection) this.f1697));
            }
            if (this.f1700.size() > 0) {
                jSONObject.put(ii.f2519, new JSONArray((Collection) this.f1700));
            }
            if (this.f1699.size() > 0) {
                jSONObject.put(ii.f2520, new JSONArray((Collection) this.f1699));
            }
            if (this.f1701.size() > 0) {
                jSONObject.put(ii.f2524, new JSONArray((Collection) this.f1701));
            }
            if (this.f1698.size() > 0) {
                jSONObject.put(ii.f2525, new JSONArray((Collection) this.f1698));
            }
            if (this.f1696.length() > 0) {
                int i10 = f1691 + 79;
                f1690 = i10 % 128;
                if (i10 % 2 == 0) {
                    jSONObject.putOpt(ii.f2521, this.f1696.toString());
                    throw null;
                }
                jSONObject.putOpt(ii.f2521, this.f1696.toString());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private String m6475() {
        int i10 = f1691 + 103;
        f1690 = i10 % 128;
        if (i10 % 2 == 0) {
            this.f1696.optString(ii.f2520);
            throw null;
        }
        String strOptString = this.f1696.optString(ii.f2520);
        f1690 = (f1691 + 39) % 128;
        return strOptString;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private void m6477(String str) {
        int i10 = f1691 + 63;
        f1690 = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                this.f1696.put(ii.f2513, str);
                int i11 = 22 / 0;
            } else {
                this.f1696.put(ii.f2513, str);
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private JSONObject m6478() {
        int i10 = (f1691 + 27) % 128;
        f1690 = i10;
        JSONObject jSONObject = this.f1696;
        int i11 = i10 + 69;
        f1691 = i11 % 128;
        if (i11 % 2 == 0) {
            return jSONObject;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private String m6479() {
        int i10 = f1690 + 27;
        f1691 = i10 % 128;
        if (i10 % 2 != 0) {
            this.f1696.optString(ii.f2513);
            throw null;
        }
        String strOptString = this.f1696.optString(ii.f2513);
        int i11 = f1691 + 15;
        f1690 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 61 / 0;
        }
        return strOptString;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private String m6480() {
        int i10 = f1691 + 29;
        f1690 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f1696.optString(ii.f2524);
        }
        int i11 = 41 / 0;
        return this.f1696.optString(ii.f2524);
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private void m6482(String str) {
        int i10 = f1690 + 41;
        f1691 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                this.f1696.put(ii.f2522, str);
                throw null;
            }
            this.f1696.put(ii.f2522, str);
            int i11 = f1690 + 109;
            f1691 = i11 % 128;
            if (i11 % 2 != 0) {
                throw null;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private hn m6483() {
        int i10 = f1691;
        hn hnVar = this.f1694;
        int i11 = i10 + 101;
        f1690 = i11 % 128;
        if (i11 % 2 != 0) {
            return hnVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private hn m6485() {
        int i10 = (f1691 + 17) % 128;
        f1690 = i10;
        hn hnVar = this.f1695;
        f1691 = (i10 + 65) % 128;
        return hnVar;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private String m6487() {
        int i10 = f1691 + 105;
        f1690 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f1696.optString(ii.f2522);
        }
        this.f1696.optString(ii.f2522);
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private String m6489() {
        int i10 = f1690 + 17;
        f1691 = i10 % 128;
        if (i10 % 2 != 0) {
            this.f1696.optString(ii.f2519);
            throw null;
        }
        String strOptString = this.f1696.optString(ii.f2519);
        int i11 = f1690 + 33;
        f1691 = i11 % 128;
        if (i11 % 2 == 0) {
            return strOptString;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private List<String> m6492() {
        int i10 = f1691 + 71;
        f1690 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f1697;
        }
        int i11 = 24 / 0;
        return this.f1697;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private List<String> m6496() {
        int i10 = f1691 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f1690 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f1701;
        }
        int i11 = 2 / 0;
        return this.f1701;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private List<String> m6501() {
        int i10 = f1690 + 103;
        f1691 = i10 % 128;
        if (i10 % 2 == 0) {
            return this.f1699;
        }
        int i11 = 49 / 0;
        return this.f1699;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private List<String> m6505() {
        int i10 = (f1690 + 15) % 128;
        f1691 = i10;
        List<String> list = this.f1698;
        int i11 = i10 + 31;
        f1690 = i11 % 128;
        if (i11 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private List<String> m6508() {
        int i10 = f1690 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f1691 = i10 % 128;
        if (i10 % 2 == 0) {
            return this.f1700;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private void m6484(String str) {
        f1690 = (f1691 + 39) % 128;
        try {
            this.f1696.put(ii.f2525, str);
            int i10 = f1691 + 41;
            f1690 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private void m6486(String str) {
        int i10 = f1690 + 1;
        f1691 = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                this.f1696.put(ii.f2520, str);
            } else {
                this.f1696.put(ii.f2520, str);
                throw null;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private void m6488(String str) {
        int i10 = f1691 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f1690 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                this.f1696.put(ii.f2519, str);
            } else {
                this.f1696.put(ii.f2519, str);
                throw null;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private void m6490(String str) {
        int i10 = f1691 + 33;
        f1690 = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                this.f1696.put(ii.f2524, str);
                int i11 = 73 / 0;
            } else {
                this.f1696.put(ii.f2524, str);
            }
            int i12 = f1690 + 27;
            f1691 = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = 67 / 0;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m6494(String str) {
        int i10 = f1691 + 71;
        f1690 = i10 % 128;
        if (i10 % 2 == 0) {
            m6511(str, this.f1701);
            throw null;
        }
        m6511(str, this.f1701);
        f1691 = (f1690 + 23) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m6497(String str) {
        f1690 = (f1691 + 5) % 128;
        m6511(str, this.f1700);
        int i10 = f1691 + 41;
        f1690 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m6502(String str) {
        int i10 = f1691 + 77;
        f1690 = i10 % 128;
        if (i10 % 2 == 0) {
            m6511(str, this.f1697);
            int i11 = 88 / 0;
        } else {
            m6511(str, this.f1697);
        }
        f1691 = (f1690 + 47) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m6506(String str) {
        int i10 = f1690 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f1691 = i10 % 128;
        if (i10 % 2 != 0) {
            m6511(str, this.f1699);
            throw null;
        }
        m6511(str, this.f1699);
        int i11 = f1691 + 17;
        f1690 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m6512(List<String> list) {
        int i10 = f1690 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f1691 = i10 % 128;
        if (i10 % 2 == 0) {
            m6499(list, this.f1700);
        } else {
            m6499(list, this.f1700);
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m6495(List<String> list) {
        f1690 = (f1691 + 37) % 128;
        m6499(list, this.f1701);
        int i10 = f1690 + 31;
        f1691 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m6498(List<String> list) {
        int i10 = f1691 + 29;
        f1690 = i10 % 128;
        if (i10 % 2 == 0) {
            m6499(list, this.f1698);
            throw null;
        }
        m6499(list, this.f1698);
        int i11 = f1690 + 85;
        f1691 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m6503(List<String> list) {
        int i10 = f1690 + 83;
        f1691 = i10 % 128;
        if (i10 % 2 != 0) {
            m6499(list, this.f1697);
            throw null;
        }
        m6499(list, this.f1697);
        int i11 = f1691 + 27;
        f1690 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m6507(List<String> list) {
        int i10 = f1691 + 53;
        f1690 = i10 % 128;
        if (i10 % 2 != 0) {
            m6499(list, this.f1699);
        } else {
            m6499(list, this.f1699);
            int i11 = 87 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m6510(String str) {
        int i10 = f1690 + 17;
        f1691 = i10 % 128;
        if (i10 % 2 != 0) {
            m6511(str, this.f1698);
            throw null;
        }
        m6511(str, this.f1698);
        f1691 = (f1690 + 77) % 128;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m6493(com.ironsource.adqualitysdk.sdk.i.hn r3) {
        /*
            r2 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.dg.f1691
            int r0 = r0 + 51
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dg.f1690 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L13
            r0 = 13
            int r0 = r0 / 0
            if (r3 == 0) goto L17
            goto L15
        L13:
            if (r3 == 0) goto L17
        L15:
            r2.f1695 = r3
        L17:
            int r1 = r1 + 43
            int r1 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.dg.f1691 = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dg.m6493(com.ironsource.adqualitysdk.sdk.i.hn):void");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m6500(JSONObject jSONObject) {
        f1691 = (f1690 + 67) % 128;
        this.f1696 = kb.m7436(jSONObject);
        f1691 = (f1690 + 23) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6504(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f1693, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f1693));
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

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m6509(hn hnVar) {
        if (hnVar != null) {
            f1691 = (f1690 + 95) % 128;
            this.f1694 = hnVar;
        }
        int i10 = f1691 + 1;
        f1690 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ck
    /* JADX INFO: renamed from: ｋ */
    public final Object mo5407(String str, List<Object> list, ch chVar) {
        byte b10 = 8;
        switch (str.hashCode()) {
            case -1836320845:
                if (!str.equals(m6491("\t￭\ufffe\ufffe\ufffb\u0006\f\uffef\uffff�\f\u000f", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 12, true, 5 - Color.blue(0), 144 - (Process.myPid() >> 22)).intern())) {
                    b10 = -1;
                } else {
                    int i10 = f1690 + 75;
                    f1691 = i10 % 128;
                    b10 = i10 % 2 == 0 ? (byte) 7 : (byte) 40;
                }
                break;
            case -1833890347:
                b10 = !str.equals(m6504("娂啒ዯ婣\ue8b7葞끛鳆῏䈻\ufaf8儊턗ঈ㲓", ((byte) KeyEvent.getModifierMetaStateMask()) + 1).intern()) ? (byte) -1 : (byte) 9;
                break;
            case -1803337567:
                b10 = !str.equals(m6504("鼪詺\ue45a齙䑇孷䛾〺\udae4鴖౩﷾ᐘ횶쨟뭍侦⡡鞅Ī觘深嵯", Color.alpha(0)).intern()) ? (byte) -1 : (byte) 27;
                break;
            case -1712168770:
                b10 = 14;
                if (!str.equals(m6504("쟴诞쵋잕ഄ嫒濿祵舷鲹╕뒉䳆휚\ue328", View.MeasureSpec.getSize(0)).intern())) {
                    b10 = -1;
                }
                break;
            case -1409157227:
                b10 = !str.equals(m6491("\n\ufffe￼\u000b￪\u0006\f\t\ufffa￼￬\t\u0003", ((byte) KeyEvent.getModifierMetaStateMask()) + 14, false, TextUtils.indexOf("", "") + 1, (-16777069) - Color.rgb(0, 0, 0)).intern()) ? (byte) -1 : (byte) 0;
                break;
            case -1362450249:
                b10 = !str.equals(m6491("\ufffb\u000e\u0003\u0010\uffff￣\b\u0000\t\u0002\ufffb\r\uffdd\f\uffff", 15 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), false, View.MeasureSpec.getSize(0) + 9, 144 - TextUtils.getOffsetAfter("", 0)).intern()) ? (byte) -1 : (byte) 33;
                break;
            case -1273813711:
                b10 = !str.equals(m6491("\u000b\u000e\b￬\u0005\u000b￮\b\ufffe�\u0002\uffef\r\ufffe\f\ufffe￼", 'A' - AndroidCharacter.getMirror('0'), true, 15 - (ViewConfiguration.getScrollBarSize() >> 8), 145 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern()) ? (byte) -1 : (byte) 23;
                break;
            case -1249364341:
                b10 = !str.equals(m6491("\u0001\uffff\u000e\uffde\r\n", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 6, false, 6 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), TextUtils.getOffsetAfter("", 0) + 144).intern()) ? (byte) -1 : (byte) 31;
                break;
            case -1245993915:
                b10 = !str.equals(m6504("ᙶ훯دᘑꅕߢꒋ픤去솆\uee38ᣨ鵣訵⡓幾웹瓒痭\ue42e\u0093", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1).intern()) ? (byte) -1 : (byte) 22;
                break;
            case -1190960472:
                b10 = !str.equals(m6504("ꢔ\ud988덠ꣳ䭠ࢅᇄ㼛\ued46컥孱\uf2cc⎽蕖鴕둋砛箵삢ป빱㸪\u0a43솷\uf4da", ViewConfiguration.getMaximumFlingVelocity() >> 16).intern()) ? (byte) -1 : (byte) 29;
                break;
            case -1099149698:
                b10 = !str.equals(m6491("�\u0001\u000e\uffdf\u0000\u000e�\uffdf\u0000\n￡\u0010\u0001\u0003\u0001\f\u0015\ufff0\u0001\u0012\u0005\u0010", 22 - View.MeasureSpec.makeMeasureSpec(0, 0), true, ExpandableListView.getPackedPositionGroup(0L) + 14, 142 - ExpandableListView.getPackedPositionType(0L)).intern()) ? (byte) -1 : (byte) 6;
                break;
            case -1091371232:
                if (!str.equals(m6491("\b\u000e\u000b￼\ufffe￮\u000b\u0005\f\ufffa��￬", TextUtils.indexOf((CharSequence) "", '0', 0) + 14, false, 9 - TextUtils.getOffsetAfter("", 0), View.resolveSize(0, 0) + 145).intern())) {
                    b10 = -1;
                }
                break;
            case -1016025794:
                b10 = !str.equals(m6491("\u0000\u0000�\u000f\b\u000e\ufff1\u0001\u0003�\t￥", 12 - Color.blue(0), true, 3 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 142 - ((Process.getThreadPriority(0) + 20) >> 6)).intern()) ? (byte) -1 : (byte) 10;
                break;
            case -924327250:
                b10 = !str.equals(m6491("\f￣\u0002\u0002\uffff\u0011\n\u0010\ufff3\u0002\u0010\uffff￡\u0002", (ViewConfiguration.getTapTimeout() >> 16) + 14, true, 4 - TextUtils.lastIndexOf("", '0'), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 140).intern()) ? (byte) -1 : (byte) 12;
                break;
            case -905814529:
                b10 = !str.equals(m6504("뛬\uf3ceᜭ뚟\ue5b7⋃떉釋\uf33f\ue4b6", View.MeasureSpec.getMode(0)).intern()) ? (byte) -1 : (byte) 32;
                break;
            case -890333697:
                b10 = !str.equals(m6491("\u0000\ufffe\rￜ\u000b\ufffe\ufffa\r\u0002\u000f\ufffe￭\u0012\t\ufffe", View.resolveSize(0, 0) + 15, false, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 15, TextUtils.getCapsMode("", 0, 0) + 145).intern()) ? (byte) -1 : (byte) 5;
                break;
            case -887729623:
                b10 = !str.equals(m6491("\uffff\u000e￣\u0007\ufffb\u0001\uffff\uffef\f\u0006\r\u0001", View.MeasureSpec.getSize(0) + 12, false, 11 - TextUtils.indexOf("", "", 0, 0), 144 - TextUtils.indexOf("", "")).intern()) ? (byte) -1 : (byte) 1;
                break;
            case -869156349:
                if (!str.equals(m6491("\t￠\u0005\n\u0004\u0005", (ViewConfiguration.getPressedStateDuration() >> 16) + 6, true, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 5, 148 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern())) {
                    b10 = -1;
                } else {
                    f1691 = (f1690 + 19) % 128;
                    b10 = 34;
                }
                break;
            case -747967915:
                if (!str.equals(m6491("\u000f\ufff2\u000b\f\u0000￦\u0001\u0001\ufffe\t", 9 - TextUtils.lastIndexOf("", '0', 0), true, 10 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 141 - TextUtils.getOffsetAfter("", 0)).intern())) {
                    b10 = -1;
                } else {
                    f1690 = (f1691 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
                }
                break;
            case -333660891:
                if (!str.equals(m6504("鑈䒀죏鐯륽閍橫촓톁召⃚ÊὝᡚ\ue6b3䙖䓇\ue6bd묍ﰆ芭", ImageFormat.getBitsPerPixel(0) + 1).intern())) {
                    b10 = -1;
                } else {
                    f1690 = (f1691 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
                    b10 = 24;
                }
                break;
            case -259609707:
                if (!str.equals(m6504("橫仄嚺樌㳅鿉\uf41e䢸⾥妨뺉蕼\ue159ለ磿쏏뫧\uecdf╥禨粙ꥏ\uef8f", View.getDefaultSize(0, 0)).intern())) {
                    b10 = -1;
                } else {
                    int i11 = f1691 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
                    f1690 = i11 % 128;
                    b10 = i11 % 2 != 0 ? (byte) 28 : (byte) 60;
                }
                break;
            case -140869031:
                b10 = !str.equals(m6504("雭輛䖻隊帑帖\ue71f⩺팢顦궹\ue7aa᷈폦毙ꄅ䙞ⴼ㙾᭻耎梖", Color.green(0)).intern()) ? (byte) -1 : (byte) 20;
                break;
            case 20418827:
                b10 = !str.equals(m6491("\ufff9�\nￛ\f�\u000b�\b\u0011￬�\u000e\u0001\f", Color.rgb(0, 0, 0) + 16777231, true, 7 - (ViewConfiguration.getLongPressTimeout() >> 16), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 146).intern()) ? (byte) -1 : (byte) 17;
                break;
            case 108267695:
                b10 = !str.equals(m6504("춘븄鼳췫\ueb08漉㶗齹衛ꥣ眭劅䚪\ue2c0녰ᐟᴍ᰾\uece0깵", ViewConfiguration.getPressedStateDuration() >> 16).intern()) ? (byte) -1 : (byte) 25;
                break;
            case 177098421:
                b10 = str.equals(m6491("\u0000\u0000\ufff2\u0005\u0000\u0001\u000b\ufff1\u000e\b�", View.MeasureSpec.getMode(0) + 11, false, 9 - TextUtils.indexOf((CharSequence) "", '0'), 143 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern()) ? (byte) 15 : (byte) -1;
                break;
            case 213978610:
                b10 = !str.equals(m6491("\u000e\u0000\u000f￠\t\uffff\uffde￼\r\uffff\uffde\r\u0000￼\u000f\u0004\u0011\u0000\uffef\u0014\u000b\u0000", 21 - TextUtils.indexOf((CharSequence) "", '0'), false, 22 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), Gravity.getAbsoluteGravity(0, 0) + 143).intern()) ? (byte) -1 : (byte) 18;
                break;
            case 779164621:
                if (!str.equals(m6491("\ufffb\n\r\u0007￫\f�\u000b�\ufffb\n\r\u0007￫\u0004\n￭�", 18 - (ViewConfiguration.getJumpTapTimeout() >> 16), true, Color.red(0) + 8, KeyEvent.normalizeMetaState(0) + 146).intern())) {
                    b10 = -1;
                } else {
                    int i12 = f1691 + 35;
                    f1690 = i12 % 128;
                    b10 = i12 % 2 != 0 ? (byte) 19 : (byte) 13;
                }
                break;
            case 801466981:
                b10 = !str.equals(m6504("傰ஆ鎾僑痌\uda8aㄊƱᕾᳪ箍챵\udb82坊뷻諆耼", View.resolveSize(0, 0)).intern()) ? (byte) -1 : (byte) 11;
                break;
            case 1195083870:
                b10 = !str.equals(m6504("\uec3c紲橸\uec5d᱇갾죌栩꧵橞艭ꗰ朩⇨䐄\ue34c", ViewConfiguration.getFadingEdgeLength() >> 16).intern()) ? (byte) -1 : (byte) 16;
                break;
            case 1323380041:
                b10 = !str.equals(m6504("竳隊ﹻ窔㪣䞇峟仍㼺臦᙮茔\uf1e6쩐퀇얨", KeyEvent.normalizeMetaState(0)).intern()) ? (byte) -1 : (byte) 2;
                break;
            case 1340011123:
                b10 = !str.equals(m6504("\uf0a4㺴⠀\uf0c3᩠\uefb9誤渑땧⧓쀞ꏭ箖扰٣", ViewConfiguration.getDoubleTapTimeout() >> 16).intern()) ? (byte) -1 : (byte) 3;
                break;
            case 1345250484:
                b10 = !str.equals(m6504("틒Ꮂौ튡₱슿ꯨ哊需ӟ\ue15d餝姻佬✹\udf9aɝ놏窎旊쐷\uf410끯ꩦ躜", ViewConfiguration.getPressedStateDuration() >> 16).intern()) ? (byte) -1 : (byte) 30;
                break;
            case 1939710523:
                if (!str.equals(m6504("䣰䀲齚䢗♁鄿㷾到ള坕睄鿌쏂ᳶ넙\ud956顥\ue208\uec89挼", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1).intern())) {
                    b10 = -1;
                } else {
                    f1691 = (f1690 + 5) % 128;
                    b10 = 26;
                }
                break;
            case 2108820561:
                if (!str.equals(m6491("\ufffb\u0007￣\u000e\uffff\r\uffff�\f\u000f\t￭\u0006\f\uffef\uffff\u0001", 17 - TextUtils.indexOf("", "", 0, 0), true, (Process.myTid() >> 22) + 6, 144 - TextUtils.indexOf("", "", 0, 0)).intern())) {
                    b10 = -1;
                } else {
                    f1691 = (f1690 + 45) % 128;
                    b10 = 21;
                }
                break;
            case 2109208793:
                b10 = !str.equals(m6504("淣싀뜪涄翶Ꮝᖎ\u0b8b⠭햬弙왏\ue6d1鸌饯胼뵯惻", KeyEvent.getDeadChar(0, 0)).intern()) ? (byte) -1 : (byte) 4;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return m6492();
            case 1:
                return m6508();
            case 2:
                return m6505();
            case 3:
                return m6496();
            case 4:
                return m6501();
            case 5:
                return Integer.valueOf(m6483().m6856());
            case 6:
                return Integer.valueOf(m6485().m6856());
            case 7:
                m6502((String) cy.m6435(list, 0, String.class));
                return null;
            case 8:
                m6503((List<String>) cy.m6435(list, 0, List.class));
                return null;
            case 9:
                m6497((String) cy.m6435(list, 0, String.class));
                return null;
            case 10:
                m6512((List<String>) cy.m6435(list, 0, List.class));
                return null;
            case 11:
                m6506((String) cy.m6435(list, 0, String.class));
                return null;
            case 12:
                m6507((List<String>) cy.m6435(list, 0, List.class));
                f1691 = (f1690 + 19) % 128;
                return null;
            case 13:
                m6494((String) cy.m6435(list, 0, String.class));
                return null;
            case 14:
                m6495((List<String>) cy.m6435(list, 0, List.class));
                return null;
            case 15:
                m6510((String) cy.m6435(list, 0, String.class));
                return null;
            case 16:
                m6498((List<String>) cy.m6435(list, 0, List.class));
                return null;
            case 17:
                m6509(hn.m6854(((Integer) cy.m6435(list, 0, Integer.class)).intValue()));
                f1690 = (f1691 + 105) % 128;
                return null;
            case 18:
                m6493(hn.m6854(((Integer) cy.m6435(list, 0, Integer.class)).intValue()));
                return null;
            case 19:
                m6482((String) cy.m6435(list, 0, String.class));
                return null;
            case 20:
                return m6487();
            case 21:
                m6488((String) cy.m6435(list, 0, String.class));
                return null;
            case 22:
                return m6489();
            case 23:
                m6484((String) cy.m6435(list, 0, String.class));
                return null;
            case 24:
                return m6481();
            case 25:
                m6490((String) cy.m6435(list, 0, String.class));
                return null;
            case 26:
                return m6480();
            case 27:
                m6486((String) cy.m6435(list, 0, String.class));
                return null;
            case 28:
                return m6475();
            case 29:
                return m6478();
            case 30:
                m6500((JSONObject) cy.m6435(list, 0, JSONObject.class));
                return null;
            case 31:
                return m6479();
            case 32:
                m6477((String) cy.m6435(list, 0, String.class));
                return null;
            case 33:
                return m6476();
            case 34:
                return m6474();
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Object m6476() {
        /*
            r1 = this;
            java.util.List<java.lang.String> r0 = r1.f1697
            int r0 = r0.size()
            if (r0 > 0) goto L2b
            int r0 = com.ironsource.adqualitysdk.sdk.i.dg.f1691
            int r0 = r0 + 25
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dg.f1690 = r0
            java.util.List<java.lang.String> r0 = r1.f1700
            int r0 = r0.size()
            if (r0 > 0) goto L2b
            java.util.List<java.lang.String> r0 = r1.f1698
            int r0 = r0.size()
            if (r0 <= 0) goto L21
            goto L2b
        L21:
            int r0 = com.ironsource.adqualitysdk.sdk.i.dg.f1690
            int r0 = r0 + 11
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dg.f1691 = r0
            r0 = 0
            goto L2c
        L2b:
            r0 = 1
        L2c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dg.m6476():java.lang.Object");
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private String m6481() {
        int i10 = f1691 + 55;
        f1690 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f1696.optString(ii.f2525);
        }
        this.f1696.optString(ii.f2525);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void m6499(java.util.List<java.lang.String> r3, java.util.List<java.lang.String> r4) {
        /*
            int r0 = com.ironsource.adqualitysdk.sdk.i.dg.f1690
            int r1 = r0 + 23
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.dg.f1691 = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L13
            r1 = 23
            int r1 = r1 / 0
            if (r3 == 0) goto L37
            goto L15
        L13:
            if (r3 == 0) goto L37
        L15:
            int r0 = r0 + 73
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dg.f1691 = r0
            java.util.Iterator r3 = r3.iterator()
        L1f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L37
            int r0 = com.ironsource.adqualitysdk.sdk.i.dg.f1691
            int r0 = r0 + 1
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dg.f1690 = r0
            java.lang.Object r0 = r3.next()
            java.lang.String r0 = (java.lang.String) r0
            m6511(r0, r4)
            goto L1f
        L37:
            int r3 = com.ironsource.adqualitysdk.sdk.i.dg.f1690
            int r3 = r3 + 111
            int r4 = r3 % 128
            com.ironsource.adqualitysdk.sdk.i.dg.f1691 = r4
            int r3 = r3 % 2
            if (r3 == 0) goto L47
            r3 = 48
            int r3 = r3 / 0
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dg.m6499(java.util.List, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void m6511(java.lang.String r3, java.util.List<java.lang.String> r4) {
        /*
            if (r4 == 0) goto L31
            int r0 = com.ironsource.adqualitysdk.sdk.i.dg.f1691
            int r0 = r0 + 43
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dg.f1690 = r1
            int r0 = r0 % 2
            r1 = 1
            if (r0 != 0) goto L1a
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            r2 = 78
            int r2 = r2 / 0
            if (r0 == r1) goto L31
            goto L20
        L1a:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L31
        L20:
            boolean r0 = r4.contains(r3)
            if (r0 == r1) goto L31
            r4.add(r3)
            int r3 = com.ironsource.adqualitysdk.sdk.i.dg.f1691
            int r3 = r3 + 15
            int r3 = r3 % 128
            com.ironsource.adqualitysdk.sdk.i.dg.f1690 = r3
        L31:
            int r3 = com.ironsource.adqualitysdk.sdk.i.dg.f1690
            int r3 = r3 + 95
            int r4 = r3 % 128
            com.ironsource.adqualitysdk.sdk.i.dg.f1691 = r4
            int r3 = r3 % 2
            if (r3 != 0) goto L3e
            return
        L3e:
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dg.m6511(java.lang.String, java.util.List):void");
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6491(String str, int i10, boolean z10, int i11, int i12) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.f640) {
            try {
                char[] cArr2 = new char[i10];
                b.f641 = 0;
                while (true) {
                    int i13 = b.f641;
                    if (i13 >= i10) {
                        break;
                    }
                    b.f643 = cArr[i13];
                    cArr2[b.f641] = (char) (b.f643 + i12);
                    int i14 = b.f641;
                    cArr2[i14] = (char) (cArr2[i14] - f1692);
                    b.f641 = i14 + 1;
                }
                if (i11 > 0) {
                    b.f642 = i11;
                    char[] cArr3 = new char[i10];
                    System.arraycopy(cArr2, 0, cArr3, 0, i10);
                    int i15 = b.f642;
                    System.arraycopy(cArr3, 0, cArr2, i10 - i15, i15);
                    int i16 = b.f642;
                    System.arraycopy(cArr3, i16, cArr2, 0, i10 - i16);
                }
                if (z10) {
                    char[] cArr4 = new char[i10];
                    b.f641 = 0;
                    while (true) {
                        int i17 = b.f641;
                        if (i17 >= i10) {
                            break;
                        }
                        cArr4[i17] = cArr2[(i10 - i17) - 1];
                        b.f641 = i17 + 1;
                    }
                    cArr2 = cArr4;
                }
                str2 = new String(cArr2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }
}
