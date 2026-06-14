package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class w<K, T> implements r<K, T> {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f3134 = 0;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static long f3135 = -5697547024372043317L;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static char f3136 = 61782;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f3137 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f3138 = 62558;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f3139 = 5786;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f3140 = 64147;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private r<K, T> f3141 = new r<K, T>() { // from class: com.ironsource.adqualitysdk.sdk.i.w.5
        @Override // com.ironsource.adqualitysdk.sdk.i.r
        /* JADX INFO: renamed from: ﻐ */
        public final void mo6289(JSONObject jSONObject, K k10, T t10) {
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.r
        /* JADX INFO: renamed from: ﻛ */
        public final void mo6293(JSONObject jSONObject, K k10, T t10) {
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.r
        /* JADX INFO: renamed from: ｋ */
        public final void mo6297(JSONObject jSONObject, K k10, T t10) {
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.r
        /* JADX INFO: renamed from: ﾇ */
        public final void mo4855(JSONObject jSONObject, K k10, T t10) {
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.r
        /* JADX INFO: renamed from: ﾒ */
        public final void mo4857(JSONObject jSONObject, K k10, T t10) {
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.r
        /* JADX INFO: renamed from: ﻐ */
        public final void mo6290(JSONObject jSONObject, K k10, Object obj, T t10) {
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.r
        /* JADX INFO: renamed from: ﻛ */
        public final void mo6294(JSONObject jSONObject, K k10, Object obj, T t10) {
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.r
        /* JADX INFO: renamed from: ﾇ */
        public final void mo6299(JSONObject jSONObject, K k10, Object obj, T t10) {
        }
    };

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private r<K, T> f3142;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private r<K, T> m7635() {
        int i10 = f3137 + 91;
        int i11 = i10 % 128;
        f3134 = i11;
        if (i10 % 2 != 0) {
            throw null;
        }
        r<K, T> rVar = this.f3142;
        if (rVar != null) {
            return rVar;
        }
        r<K, T> rVar2 = this.f3141;
        f3137 = (i11 + 41) % 128;
        return rVar2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.r
    /* JADX INFO: renamed from: ﻐ */
    public final void mo6289(JSONObject jSONObject, K k10, T t10) {
        JSONObject jSONObjectM7634;
        String strM7633;
        int i10 = f3137 + 71;
        f3134 = i10 % 128;
        if (i10 % 2 != 0) {
            jSONObjectM7634 = m7634(jSONObject, t10);
            strM7633 = m7633("熊ꬒ쒑\ue19f᭓㐕凖誅ꑇ", 55997 >> View.MeasureSpec.getMode(0));
        } else {
            jSONObjectM7634 = m7634(jSONObject, t10);
            strM7633 = m7633("熊ꬒ쒑\ue19f᭓㐕凖誅ꑇ", 55997 - View.MeasureSpec.getMode(0));
        }
        m7636(strM7633.intern(), jSONObjectM7634);
        m7635().mo6289(jSONObjectM7634, k10, t10);
        f3134 = (f3137 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.r
    /* JADX INFO: renamed from: ﻛ */
    public final void mo6294(JSONObject jSONObject, K k10, Object obj, T t10) {
        f3137 = (f3134 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        JSONObject jSONObjectM7634 = m7634(jSONObject, t10);
        m7636(m7633("熊⏂픱蛯㠓\ued83鼦ㅛ\ue2c6鑺䦩ﬂ겥席\uf050ꖈ坱ࢅ멛", 21102 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), jSONObjectM7634);
        m7635().mo6294(jSONObjectM7634, k10, obj, t10);
        f3134 = (f3137 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m7638(r<K, T> rVar) {
        int i10 = f3137 + 85;
        f3134 = i10 % 128;
        int i11 = i10 % 2;
        this.f3142 = rVar;
        if (i11 != 0) {
            int i12 = 67 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    protected abstract String mo4856(T t10);

    @Override // com.ironsource.adqualitysdk.sdk.i.r
    /* JADX INFO: renamed from: ﾒ */
    public void mo4857(JSONObject jSONObject, K k10, T t10) {
        JSONObject jSONObjectM7634;
        int iIndexOf;
        int i10 = f3137 + 69;
        f3134 = i10 % 128;
        if (i10 % 2 != 0) {
            jSONObjectM7634 = m7634(jSONObject, t10);
            iIndexOf = 76 >> TextUtils.indexOf((CharSequence) "", '@');
        } else {
            jSONObjectM7634 = m7634(jSONObject, t10);
            iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 14;
        }
        m7636(m7637("ﭩ\uf5e1쀱\u0ae5\udafc\ud98d쾷쎌䪞氏\uf5fd薪\ue7ff\uef9b", iIndexOf).intern(), jSONObjectM7634);
        m7635().mo4857(jSONObjectM7634, k10, t10);
        f3137 = (f3134 + 13) % 128;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.r
    /* JADX INFO: renamed from: ﾇ */
    public void mo4855(JSONObject jSONObject, K k10, T t10) {
        f3134 = (f3137 + 3) % 128;
        JSONObject jSONObjectM7634 = m7634(jSONObject, t10);
        m7636(m7637("ﭩ\uf5e1쀱\u0ae5\udafc\ud98d쾷쎌䪞氏\uf5fd薪퇙ꚦ沭ˣ⼔풺\ue7ff\uef9b", 19 - KeyEvent.normalizeMetaState(0)).intern(), jSONObjectM7634);
        m7635().mo4855(jSONObjectM7634, k10, t10);
        f3137 = (f3134 + 59) % 128;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.r
    /* JADX INFO: renamed from: ﻛ */
    public final void mo6293(JSONObject jSONObject, K k10, T t10) {
        f3137 = (f3134 + 99) % 128;
        JSONObject jSONObjectM7634 = m7634(jSONObject, t10);
        m7636(m7637("襑绞ｽ蜐\udc82祦隡⠬\uf52d\ue476썛鋃⎶쁜", (ViewConfiguration.getWindowTouchSlop() >> 8) + 14).intern(), jSONObjectM7634);
        m7635().mo6293(jSONObjectM7634, k10, t10);
        int i10 = f3134 + 51;
        f3137 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 85 / 0;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.r
    /* JADX INFO: renamed from: ｋ */
    public final void mo6297(JSONObject jSONObject, K k10, T t10) {
        JSONObject jSONObjectM7634;
        String strM7633;
        int i10 = f3137 + 29;
        f3134 = i10 % 128;
        if (i10 % 2 != 0) {
            jSONObjectM7634 = m7634(jSONObject, t10);
            strM7633 = m7633("熈\u07bd鶾Ꮆꦨ㾩뗹䮻솥垵\uedbb掞崙", 28546 / (ViewConfiguration.getKeyRepeatDelay() - 35));
        } else {
            jSONObjectM7634 = m7634(jSONObject, t10);
            strM7633 = m7633("熈\u07bd鶾Ꮆꦨ㾩뗹䮻솥垵\uedbb掞崙", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 30211);
        }
        m7636(strM7633.intern(), jSONObjectM7634);
        m7635().mo6297(jSONObjectM7634, k10, t10);
        f3134 = (f3137 + 39) % 128;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.r
    /* JADX INFO: renamed from: ﾇ */
    public final void mo6299(JSONObject jSONObject, K k10, Object obj, T t10) {
        int i10 = f3137 + 97;
        f3134 = i10 % 128;
        int i11 = i10 % 2;
        JSONObject jSONObjectM7634 = m7634(jSONObject, t10);
        m7636(m7633("熊쳰୕䦵蓛썹ƒ尹魖\ud9f8ᑇ", Color.blue(0) + 48479).intern(), jSONObjectM7634);
        m7635().mo6299(jSONObjectM7634, k10, obj, t10);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m7637(String str, int i10) {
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
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f3138)) ^ ((c11 >>> 5) + f3136)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f3139) ^ ((c12 + i12) ^ ((c12 << 4) + f3140))));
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

    @Override // com.ironsource.adqualitysdk.sdk.i.r
    /* JADX INFO: renamed from: ﻐ */
    public final void mo6290(JSONObject jSONObject, K k10, Object obj, T t10) {
        JSONObject jSONObjectM7634;
        int gidForName;
        int i10 = f3137 + 105;
        f3134 = i10 % 128;
        if (i10 % 2 != 0) {
            jSONObjectM7634 = m7634(jSONObject, t10);
            gidForName = 2700 >>> Process.getGidForName("");
        } else {
            jSONObjectM7634 = m7634(jSONObject, t10);
            gidForName = 25666 - Process.getGidForName("");
        }
        m7636(m7633("熜ᗫ뤮崢\ue0a2蓲⠼챰厧\uf7aa", gidForName).intern(), jSONObjectM7634);
        m7635().mo6290(jSONObjectM7634, k10, obj, t10);
        int i11 = f3134 + 99;
        f3137 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private JSONObject m7634(JSONObject jSONObject, T t10) {
        int i10 = f3137 + 53;
        f3134 = i10 % 128;
        try {
        } catch (JSONException e10) {
            k.m7410(m7633("熊茼钥ꘓ믩쵰\uded5펫\ue521\uf6b0ࠇ᷵⽗\u20c5", 62099 - TextUtils.getOffsetBefore("", 0)).intern(), m7633("熎卢㐏ᤵ𥉉\udfacꂊ艄杶䠙ⴱ໋폡뒳阑筻對℥˃\ue7fe죷꩖轪倉㔭", MotionEvent.axisFromString("") + 8924).intern(), e10);
        }
        if (i10 % 2 == 0) {
            if (!jSONObject.has(ii.f2542)) {
                jSONObject.put(ii.f2542, mo4856(t10));
            }
            if (!jSONObject.has(ii.f2538)) {
                jSONObject.put(ii.f2538, jy.m7376());
                f3137 = (f3134 + 73) % 128;
            }
            return jSONObject;
        }
        jSONObject.has(ii.f2542);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m7636(String str, JSONObject jSONObject) {
        String strIntern = m7633("熊茼钥ꘓ믩쵰\uded5펫\ue521\uf6b0ࠇ᷵⽗\u20c5", ((byte) KeyEvent.getModifierMetaStateMask()) + 62100).intern();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getName());
        sb2.append(m7637("ࡤ휡\ud993姙", 3 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern());
        sb2.append(str);
        k.m7403(strIntern, sb2.toString(), jSONObject);
        f3137 = (f3134 + 101) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m7633(String str, int i10) {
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
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f3135);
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
}
