package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdListener;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class bc {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static int f741 = 0;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static int f742 = 1;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char f743 = 20736;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static char f744 = 37094;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static char f745 = 24403;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static long f746 = 5730028978743684473L;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static char f747 = 33909;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private ISAdQualityAdListener f748;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private Handler f749;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private af f750;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Set<in> f752 = new HashSet();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Set<String> f751 = new HashSet();

    public bc(Handler handler, af afVar) {
        this.f750 = afVar;
        this.f749 = handler;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ void m5370(bc bcVar, String str, JSONObject jSONObject) {
        int i10 = f741 + 97;
        f742 = i10 % 128;
        int i11 = i10 % 2;
        bcVar.m5373(str, jSONObject);
        if (i11 == 0) {
            int i12 = 91 / 0;
        }
        int i13 = f742 + 27;
        f741 = i13 % 128;
        if (i13 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ af m5374(bc bcVar) {
        int i10 = f741;
        f742 = (i10 + 49) % 128;
        af afVar = bcVar.f750;
        int i11 = i10 + 111;
        f742 = i11 % 128;
        if (i11 % 2 != 0) {
            return afVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final void m5377(JSONObject jSONObject) {
        int i10 = f741 + 17;
        f742 = i10 % 128;
        m5382(m5375("ᦁ\uea99\ue1b3뤨≱磙㿤㑸侨\uf324㸊̮秘\uab1c㹁ᅴ", i10 % 2 == 0 ? ExpandableListView.getPackedPositionType(1L) * 83 : 15 - ExpandableListView.getPackedPositionType(0L)).intern(), jSONObject);
        int i11 = f742 + 31;
        f741 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final void m5378(JSONObject jSONObject) {
        f741 = (f742 + 103) % 128;
        m5382(m5375("ᦁ\uea99\ue1b3뤨㸊̮黊ꚯ㥟\ufada涪\ue201", 11 - (ViewConfiguration.getTouchSlop() >> 8)).intern(), jSONObject);
        f741 = (f742 + 95) % 128;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final void m5379(JSONObject jSONObject) {
        int i10 = f742 + 63;
        f741 = i10 % 128;
        m5382((i10 % 2 != 0 ? m5376("ⴘꝷ㧗뉡ҩ餽ᎄ\ue5f6繣\uf0c3䕂\udfb3倁", 35436 << TextUtils.lastIndexOf("", (char) 7, 1, 0)) : m5376("ⴘꝷ㧗뉡ҩ餽ᎄ\ue5f6繣\uf0c3䕂\udfb3倁", 35436 - TextUtils.lastIndexOf("", '0', 0, 0))).intern(), jSONObject);
        int i11 = f741 + 33;
        f742 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 46 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final void m5380(JSONObject jSONObject) {
        int i10 = f742 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f741 = i10 % 128;
        m5382(m5375("ᦁ\uea99\ue1b3뤨덶멉⯿鲝귐㬼", i10 % 2 != 0 ? (ViewConfiguration.getMinimumFlingVelocity() % 56) + 67 : (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 10).intern(), jSONObject);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m5384(JSONObject jSONObject) {
        f742 = (f741 + 65) % 128;
        m5382(m5376("ⴘ\uf60b鬯박䅞橞ེ큯\uf585麅ꎷ", 56081 - KeyEvent.getDeadChar(0, 0)).intern(), jSONObject);
        int i10 = f742 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f741 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 5 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m5385(ISAdQualityAdListener iSAdQualityAdListener) {
        int i10 = f742;
        this.f748 = iSAdQualityAdListener;
        f741 = (i10 + 97) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m5390(JSONObject jSONObject) {
        f742 = (f741 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        int iOptInt = jSONObject.optInt(ii.f2543);
        ISAdQualityAdListener iSAdQualityAdListener = this.f748;
        if (iSAdQualityAdListener != null) {
            int i10 = f742 + 49;
            f741 = i10 % 128;
            if (i10 % 2 == 0) {
                iSAdQualityAdListener.adDisplayed(jSONObject.optString(ii.f2541), ISAdQualityAdType.fromInt(iOptInt));
            } else {
                iSAdQualityAdListener.adDisplayed(jSONObject.optString(ii.f2541), ISAdQualityAdType.fromInt(iOptInt));
                int i11 = 30 / 0;
            }
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m5372(String str, JSONObject jSONObject) {
        Iterator it = new HashSet(this.f752).iterator();
        while (it.hasNext()) {
            f742 = (f741 + 77) % 128;
            JSONObject jSONObjectMo5228 = ((in) it.next()).mo5228(str, jSONObject);
            if (jSONObjectMo5228 != null) {
                int i10 = f741 + 21;
                f742 = i10 % 128;
                int i11 = i10 % 2;
                kb.m7438(jSONObject, jSONObjectMo5228);
                if (i11 == 0) {
                    throw null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m5383(JSONObject jSONObject) {
        f741 = (f742 + 45) % 128;
        m5382(m5375("ᦁ\uea99\ue1b3뤨慇৶轠\ude9b轼\uea3b涪\ue201", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 10).intern(), jSONObject);
        f742 = (f741 + 29) % 128;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m5386(JSONObject jSONObject) {
        int i10 = f741 + 7;
        f742 = i10 % 128;
        m5382((i10 % 2 == 0 ? m5376("ⴘ뉧\u13f7\uf351僾ぼ釶煠훥뙹\u17ff", TextUtils.indexOf("", "", 1) * 40829) : m5376("ⴘ뉧\u13f7\uf351僾ぼ釶煠훥뙹\u17ff", 40829 - TextUtils.indexOf("", "", 0))).intern(), jSONObject);
        f741 = (f742 + 43) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m5388(JSONObject jSONObject) {
        ISAdQualityAdListener iSAdQualityAdListener = this.f748;
        if (iSAdQualityAdListener != null) {
            f742 = (f741 + 95) % 128;
            iSAdQualityAdListener.adClosed(jSONObject.optString(ii.f2541), ISAdQualityAdType.fromInt(jSONObject.optInt(ii.f2543)));
            f742 = (f741 + 17) % 128;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m5373(final String str, JSONObject jSONObject) {
        m5372(str, jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        try {
            String str2 = ii.f2541;
            jSONObject2.put(str2, jSONObject.remove(str2));
            String str3 = ii.f2498;
            jSONObject2.put(str3, jSONObject.remove(str3));
            f741 = (f742 + 83) % 128;
        } catch (JSONException unused) {
        }
        this.f750.m4959(str, jSONObject, jSONObject2, new it() { // from class: com.ironsource.adqualitysdk.sdk.i.bc.4
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                if (ii.f2490.contains(str)) {
                    t.m7584(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.bc.4.1
                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            bc.m5374(bc.this).m4957();
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m5382(final String str, final JSONObject jSONObject) {
        this.f749.post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.bc.3
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                bc.m5370(bc.this, str, jSONObject);
            }
        });
        int i10 = f741 + 19;
        f742 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 64 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m5381(String str, String str2, String str3, String str4, JSONObject jSONObject, boolean z10) {
        synchronized (this.f751) {
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str3);
                sb2.append(m5375("铳렃", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1).intern());
                sb2.append(str2);
                String string = sb2.toString();
                if (!this.f751.contains(string) || z10 || ap.m5057().mo5088()) {
                    this.f751.add(string);
                    if (Math.random() * 100.0d < m5371()) {
                        JSONObject jSONObjectM4932 = af.m4932(str, str2, str3, str4, jSONObject);
                        m5372(m5376("ⴍ꾸⡄ꔏ⟏ꁾ㴰뿜", 33456 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern(), jSONObjectM4932);
                        this.f750.m4963(m5376("ⴍ꾸⡄ꔏ⟏ꁾ㴰뿜", 33457 - Color.red(0)).intern(), jSONObjectM4932);
                        return;
                    }
                    k.m7391(m5375("膟⪬ᗯ퀦東桙ᗯ퀦쓺⊉Ǧꃖ", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 11).intern(), m5376("ⴽ▭㱰㜭\u0fecںᥳျ棿掻稻䴒䗕岿坊긘ꛛ릛끁譞菘骎\ued22\ue5ecﲵ\uf72c칦욶\ud9b1큹⬻⏴㫾\u0d50у᳞ឌ湛愄禒炅䭔䈉媣굶ꐨ볠랦蹭", 2236 - MotionEvent.axisFromString("")).intern());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m5387(String str, String str2, String str3, String str4) {
        int i10 = f741 + 97;
        f742 = i10 % 128;
        if (i10 % 2 == 0) {
            m5381(str, str2, str3, str4, null, false);
        } else {
            m5381(str, str2, str3, str4, null, false);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m5375(String str, int i10) {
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
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f744)) ^ ((c11 >>> 5) + f745)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f747) ^ ((c12 + i12) ^ ((c12 << 4) + f743))));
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

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static double m5371() {
        if (ap.m5057().mo5075()) {
            int i10 = f741 + 87;
            f742 = i10 % 128;
            if (i10 % 2 != 0) {
                return 100.0d;
            }
            throw null;
        }
        int i11 = f741 + 67;
        f742 = i11 % 128;
        if (i11 % 2 != 0) {
            return ap.m5057().mo5074();
        }
        ap.m5057().mo5074();
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m5389(in inVar) {
        f741 = (f742 + 55) % 128;
        this.f752.add(inVar);
        int i10 = f742 + 25;
        f741 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 73 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5376(String str, int i10) {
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
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f746);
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
