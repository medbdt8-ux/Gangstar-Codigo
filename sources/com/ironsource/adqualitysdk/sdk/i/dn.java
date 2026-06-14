package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.kb;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class dn {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static int f1779 = 1;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char[] f1780 = {'s', 'u', 'p', 'e', 'r', 'a', 'b', 't', 'c', 'm', 'v', 'n', 'h', 'o', 'd', 'w'};

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static char f1781 = 4;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f1782;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private Map<String, dl> f1783;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private Map<String, du> f1784;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f1785;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private List<String> f1786;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private boolean f1787;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private List<Cdo> f1788;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f1789;

    public dn(final String str, String str2, JSONObject jSONObject) {
        this.f1789 = dy.m6705(str2);
        this.f1785 = dy.m6705(jSONObject.optString(m6602("\u0001\u0002\u0003\u0000á", ((Process.getThreadPriority(0) + 20) >> 6) + 5, (byte) (111 - View.MeasureSpec.makeMeasureSpec(0, 0))).intern()));
        this.f1787 = jSONObject.optBoolean(m6602("\u0006\u0007\u0003\u0004\u0005\u0006\u000b\u0004", 8 - (ViewConfiguration.getWindowTouchSlop() >> 8), (byte) (27 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24))).intern());
        this.f1786 = m6601(kb.m7435(jSONObject.optJSONArray(m6602("\u000b\u0001\n\u0005\u0000\u0007Ó", 7 - KeyEvent.keyCodeFromString(""), (byte) (View.getDefaultSize(0, 0) + 96)).intern()), new kb.a<String>() { // from class: com.ironsource.adqualitysdk.sdk.i.dn.4
            @Override // com.ironsource.adqualitysdk.sdk.i.kb.a
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ String mo5126(JSONArray jSONArray, int i10) {
                return dy.m6705(jSONArray.optString(i10));
            }
        }));
        this.f1788 = m6601(kb.m7435(jSONObject.optJSONArray(m6602("\u0001\u0000\u0005\u0003×", MotionEvent.axisFromString("") + 6, (byte) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 103)).intern()), new kb.a<Cdo>() { // from class: com.ironsource.adqualitysdk.sdk.i.dn.3
            @Override // com.ironsource.adqualitysdk.sdk.i.kb.a
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ Cdo mo5126(JSONArray jSONArray, int i10) {
                return new Cdo(jSONArray.optJSONObject(i10));
            }
        }));
        this.f1783 = m6603(kb.m7441(jSONObject.optJSONObject(m6602("\u0002\u000b\u0007\u000f\u0004\u0003", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 6, (byte) (Gravity.getAbsoluteGravity(0, 0) + 29)).intern()), new kb.e<dl>() { // from class: com.ironsource.adqualitysdk.sdk.i.dn.1
            @Override // com.ironsource.adqualitysdk.sdk.i.kb.e
            /* JADX INFO: renamed from: ﾒ */
            public final /* synthetic */ dl mo5125(JSONObject jSONObject2, String str3) {
                return new dl(jSONObject2.optJSONObject(str3));
            }
        }));
        this.f1784 = m6603(kb.m7441(jSONObject.optJSONObject(m6602("\u000b\u0001\u0004\u000f\u000e\u000fÊ", KeyEvent.normalizeMetaState(0) + 7, (byte) (((Process.getThreadPriority(0) + 20) >> 6) + 87)).intern()), new kb.e<du>() { // from class: com.ironsource.adqualitysdk.sdk.i.dn.2
            @Override // com.ironsource.adqualitysdk.sdk.i.kb.e
            /* JADX INFO: renamed from: ﾒ */
            public final /* synthetic */ du mo5125(JSONObject jSONObject2, String str3) {
                return new du(str, str3, jSONObject2.optJSONObject(str3));
            }
        }));
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static <T> List<T> m6601(List<T> list) {
        int i10 = f1782 + 53;
        f1779 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = f1782 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f1779 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 6 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static <K, V> Map<K, V> m6603(Map<K, V> map) {
        int i10 = (f1782 + 75) % 128;
        f1779 = i10;
        if (map == null) {
            return new HashMap();
        }
        f1782 = (i10 + 73) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final List<Cdo> m6604() {
        int i10 = f1782 + 41;
        f1779 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f1788;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final Map<String, dl> m6605() {
        int i10 = f1779 + 81;
        f1782 = i10 % 128;
        if (i10 % 2 == 0) {
            return this.f1783;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final boolean m6606() {
        int i10 = f1779 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f1782 = i10 % 128;
        if (i10 % 2 == 0) {
            return this.f1787;
        }
        int i11 = 11 / 0;
        return this.f1787;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Map<String, du> m6608() {
        int i10 = (f1779 + 87) % 128;
        f1782 = i10;
        Map<String, du> map = this.f1784;
        f1779 = (i10 + 3) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m6610() {
        int i10 = (f1782 + 71) % 128;
        f1779 = i10;
        String str = this.f1785;
        f1782 = (i10 + 67) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m6609() {
        int i10 = f1779;
        int i11 = i10 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f1782 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        String str = this.f1789;
        f1782 = (i10 + 85) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6602(String str, int i10, byte b10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.f2124) {
            try {
                char[] cArr2 = f1780;
                char c10 = f1781;
                char[] cArr3 = new char[i10];
                if (i10 % 2 != 0) {
                    i10--;
                    cArr3[i10] = (char) (cArr[i10] - b10);
                }
                if (i10 > 1) {
                    g.f2130 = 0;
                    while (true) {
                        int i11 = g.f2130;
                        if (i11 >= i10) {
                            break;
                        }
                        g.f2127 = cArr[i11];
                        g.f2128 = cArr[g.f2130 + 1];
                        if (g.f2127 == g.f2128) {
                            cArr3[g.f2130] = (char) (g.f2127 - b10);
                            cArr3[g.f2130 + 1] = (char) (g.f2128 - b10);
                        } else {
                            g.f2129 = g.f2127 / c10;
                            g.f2125 = g.f2127 % c10;
                            g.f2131 = g.f2128 / c10;
                            g.f2126 = g.f2128 % c10;
                            if (g.f2125 == g.f2126) {
                                g.f2129 = ((g.f2129 + c10) - 1) % c10;
                                g.f2131 = ((g.f2131 + c10) - 1) % c10;
                                int i12 = (g.f2129 * c10) + g.f2125;
                                int i13 = (g.f2131 * c10) + g.f2126;
                                int i14 = g.f2130;
                                cArr3[i14] = cArr2[i12];
                                cArr3[i14 + 1] = cArr2[i13];
                            } else if (g.f2129 == g.f2131) {
                                g.f2125 = ((g.f2125 + c10) - 1) % c10;
                                g.f2126 = ((g.f2126 + c10) - 1) % c10;
                                int i15 = (g.f2129 * c10) + g.f2125;
                                int i16 = (g.f2131 * c10) + g.f2126;
                                int i17 = g.f2130;
                                cArr3[i17] = cArr2[i15];
                                cArr3[i17 + 1] = cArr2[i16];
                            } else {
                                int i18 = (g.f2129 * c10) + g.f2126;
                                int i19 = (g.f2131 * c10) + g.f2125;
                                int i20 = g.f2130;
                                cArr3[i20] = cArr2[i18];
                                cArr3[i20 + 1] = cArr2[i19];
                            }
                        }
                        g.f2130 += 2;
                    }
                }
                str2 = new String(cArr3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final List<String> m6607() {
        List<String> list;
        int i10 = f1779 + 1;
        int i11 = i10 % 128;
        f1782 = i11;
        if (i10 % 2 != 0) {
            list = this.f1786;
            int i12 = 35 / 0;
        } else {
            list = this.f1786;
        }
        int i13 = i11 + 9;
        f1779 = i13 % 128;
        if (i13 % 2 != 0) {
            return list;
        }
        throw null;
    }
}
