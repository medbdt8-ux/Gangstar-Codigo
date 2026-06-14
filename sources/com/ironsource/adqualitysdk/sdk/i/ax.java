package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class ax {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char f587 = 5;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static char[] f588 = {'c', 'o', 'm', '.', 'i', 'n', 'b', 'r', 'e', 'd', 'g', 'I', 'M', 'A', 't', 'v', 'y', 'p', 's', 'a', 'l', 'u', 'w', 'k', 'f'};

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f589 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f590 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static long f591 = -8352221218794928431L;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private final List<String> f594;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private JSONObject f595;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private JSONObject f596;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private final List<String> f593 = Arrays.asList(m5252("蚲捱䴢㞒ᆌ﮴\ue46f츊\ua8c6鋿粣多䌒ⴷ១\uf186\uda48쐋긨袢", (ViewConfiguration.getDoubleTapTimeout() >> 16) + 58831).intern(), m5252("蚰뙴\ue723ᓂ䖒畏ꉷ퍲þ㆗慝鸃켼ﳪⷥ", TextUtils.indexOf((CharSequence) "", '0') + 12492).intern(), "");

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final List<String> f592 = new ArrayList();

    ax() {
        List<String> listAsList = Arrays.asList(m5250("\u0001\u0002\u0003\u0004\u0000\t\u0003\u0002\t\u0001\u0002\b\t\u0006\u0005\t\t\u0002\n\u000f\u0001\r\u0007\n\u0006\u000b\u0003\u000e\b\u000e\u0004\n\u0000\u0013\t\u0013\u0085", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 37, (byte) (KeyEvent.normalizeMetaState(0) + 12)).intern(), m5252("蚲隡Ꚃ뚢웄혤\ue606\uf667ًឯ⟉㟥䟁圱杍睲蝄钰꒛듹쓏퐳\ue415\uf47fЗᖟ▙㗙䗚唰攚畑蕕镯ꊬ늘실틜\ue222\uf21cɰ", (-16773089) - Color.rgb(0, 0, 0)).intern(), m5250("\u0000\u0002\u0002\u0012\b\t\u0013\u000f\r\u0005\u0004\u0000\t\n\t\b\u0013\r\t\u0013\t\u0018\u0017\u0000\n\u0006\r\t\b\u0011\u0013\t\u0013\t\u000f\u0018\n\u0003\u0013\t\u0013\u0000\u000b\u0013", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 45, (byte) (53 - (ViewConfiguration.getJumpTapTimeout() >> 16))).intern(), m5250("\u0000\u0002\u0002\u0012\b\t\u0013\u000f\r\u0005\u0004\u0000\t\n\t\b\u0013\r\t\u0013\t\u0018\u0017\u0000\u0018\u0001\u0001\r\t\n\t\b\u0013\r\t\u0013\t\u0018\u0017\n\u0004\n\u0000\u0013\t\u0013ð", 47 - (ViewConfiguration.getLongPressTimeout() >> 16), (byte) (119 - ExpandableListView.getPackedPositionType(0L))).intern());
        this.f594 = listAsList;
        m5252("蚦䟔ч", 49522 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern();
        m5250("\u0014\u0011\u0013\b", Color.alpha(0) + 4, (byte) (AndroidCharacter.getMirror('0') - 18)).intern();
        m5250("\u0000\u0001\u009f", Color.argb(0, 0, 0, 0) + 3, (byte) (47 - (Process.myTid() >> 22))).intern();
        m5250("\u0000\u0001\u0013\b", AndroidCharacter.getMirror('0') - ',', (byte) (41 - View.combineMeasuredStates(0, 0))).intern();
        m5252("蚷존ᬋ", 20178 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern();
        m5252("蚴䊈\u0ef3", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 50220).intern();
        m5250("\t\u0018\u0013\f", 4 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (byte) ((Process.myTid() >> 22) + 8)).intern();
        this.f596 = new JSONObject();
        this.f595 = new JSONObject();
        try {
            Iterator<String> it = listAsList.iterator();
            while (it.hasNext()) {
                this.f595.put(it.next(), m5252("蚣坂", 53759 - Color.red(0)).intern());
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m5249(String str) {
        f590 = (f589 + 11) % 128;
        if (!TextUtils.isEmpty(str)) {
            try {
                this.f596 = new JSONObject(str);
                return;
            } catch (JSONException unused) {
            }
        }
        int i10 = f589 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f590 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ void m5251(ax axVar, String str) {
        f589 = (f590 + 49) % 128;
        axVar.m5249(str);
        int i10 = f589 + 9;
        f590 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 39 / 0;
        }
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final String m5253() {
        JSONObject jSONObject;
        String strIntern;
        int gidForName;
        int i10 = f589 + 77;
        f590 = i10 % 128;
        if (i10 % 2 == 0) {
            jSONObject = this.f596;
            strIntern = m5250("\u000e\u0013\u000e\u0013", View.MeasureSpec.getSize(0) * 5, (byte) (30 % ((byte) KeyEvent.getModifierMetaStateMask()))).intern();
            gidForName = 39822 >> Process.getGidForName("");
        } else {
            jSONObject = this.f596;
            strIntern = m5250("\u000e\u0013\u000e\u0013", View.MeasureSpec.getSize(0) + 4, (byte) (85 - ((byte) KeyEvent.getModifierMetaStateMask()))).intern();
            gidForName = Process.getGidForName("") + 39822;
        }
        return jSONObject.optString(strIntern, m5252("蚰ᴨ놧", gidForName).intern());
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final List<String> m5254() {
        List<String> listM7440 = kb.m7440(this.f596, m5252("蚴䊈\u0ef3", (KeyEvent.getMaxKeyCode() >> 16) + 50221).intern(), new ArrayList());
        f590 = (f589 + 39) % 128;
        return listM7440;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    final int m5255() {
        JSONObject jSONObject;
        String strIntern;
        int i10;
        int i11 = f589 + 9;
        f590 = i11 % 128;
        if (i11 % 2 == 0) {
            jSONObject = this.f596;
            strIntern = m5250("\u0001\u0003\b\u0005", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) * 3, (byte) ((TypedValue.complexToFraction(1, 1.0f, 1.0f) > 1.0f ? 1 : (TypedValue.complexToFraction(1, 1.0f, 1.0f) == 1.0f ? 0 : -1)) + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE)).intern();
            i10 = 10001;
        } else {
            jSONObject = this.f596;
            strIntern = m5250("\u0001\u0003\b\u0005", 5 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (byte) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 46)).intern();
            i10 = 3000;
        }
        int iOptInt = jSONObject.optInt(strIntern, i10);
        int i12 = f590 + 93;
        f589 = i12 % 128;
        if (i12 % 2 == 0) {
            return iOptInt;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final JSONObject m5256() {
        f589 = (f590 + 63) % 128;
        JSONObject jSONObjectOptJSONObject = this.f596.optJSONObject(m5252("蚵렜\ufbc5㪙", ExpandableListView.getPackedPositionChild(0L) + 16058).intern());
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = this.f595;
            f590 = (f589 + 35) % 128;
        }
        f589 = (f590 + 103) % 128;
        return jSONObjectOptJSONObject;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    final List<String> m5258() {
        JSONObject jSONObject;
        int longPressTimeout;
        int i10 = f589 + 29;
        f590 = i10 % 128;
        if (i10 % 2 == 0) {
            jSONObject = this.f596;
            longPressTimeout = ViewConfiguration.getLongPressTimeout() / 102;
        } else {
            jSONObject = this.f596;
            longPressTimeout = ViewConfiguration.getLongPressTimeout() >> 16;
        }
        return kb.m7440(jSONObject, m5252("蚦䟔ч", longPressTimeout + 49523).intern(), this.f593);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    final List<String> m5260() {
        JSONObject jSONObject;
        int offsetAfter;
        int iMyTid;
        int i10 = f590 + 101;
        f589 = i10 % 128;
        if (i10 % 2 != 0) {
            jSONObject = this.f596;
            offsetAfter = 2 - TextUtils.getOffsetAfter("", 0);
            iMyTid = Sdk.SDKError.Reason.TPAT_ERROR_VALUE >>> (Process.myTid() + 1);
        } else {
            jSONObject = this.f596;
            offsetAfter = TextUtils.getOffsetAfter("", 0) + 3;
            iMyTid = (Process.myTid() >> 22) + 47;
        }
        return kb.m7440(jSONObject, m5250("\u0000\u0001\u009f", offsetAfter, (byte) iMyTid).intern(), this.f592);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    final void m5262(iv ivVar) {
        m5249(ivVar.m7119(m5250("\f\t\u000f\u0004\t\u0007\u000f\u0004\u0081", View.MeasureSpec.makeMeasureSpec(0, 0) + 9, (byte) (22 - Color.alpha(0))).intern(), m5252("蛦㦢\uf85b", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 48988).intern(), new ip() { // from class: com.ironsource.adqualitysdk.sdk.i.ax.4
            @Override // com.ironsource.adqualitysdk.sdk.i.ip
            /* JADX INFO: renamed from: ｋ */
            public final void mo5230(String str) {
                ax.m5251(ax.this, str);
            }
        }));
        f590 = (f589 + 95) % 128;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final List<String> m5259() {
        List<String> listM7440 = kb.m7440(this.f596, m5252("蚷존ᬋ", 20177 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern(), new ArrayList());
        int i10 = f589 + 43;
        f590 = i10 % 128;
        if (i10 % 2 != 0) {
            return listM7440;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5250(String str, int i10, byte b10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.f2124) {
            try {
                char[] cArr2 = f588;
                char c10 = f587;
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

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    final int m5261() {
        f590 = (f589 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        int iOptInt = this.f596.optInt(m5250("\u0000\u0001\u0013\b", 3 - ((byte) KeyEvent.getModifierMetaStateMask()), (byte) (View.MeasureSpec.getMode(0) + 41)).intern(), 2);
        f589 = (f590 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return iOptInt;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5252(String str, int i10) {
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
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f591);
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

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    final int m5257() {
        f589 = (f590 + 73) % 128;
        int iOptInt = this.f596.optInt(m5250("\u0014\u0011\u0013\b", 3 - Process.getGidForName(""), (byte) ('N' - AndroidCharacter.getMirror('0'))).intern(), 7);
        f589 = (f590 + 65) % 128;
        return iOptInt;
    }
}
