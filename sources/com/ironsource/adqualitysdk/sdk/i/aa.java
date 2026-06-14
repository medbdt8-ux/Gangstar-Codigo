package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.bb;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class aa<T> extends w<WebView, T> implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static int f82 = 1;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f83;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int[] f84 = {1594466908, 70053590, -1853993156, -1651885613, -1363589518, -1327246956, 148482363, 103756643, -1090315171, -1821303560, 418425182, 459745578, 1882349428, 1003797834, 1139472536, 763093441, -378964702, -1878391366};

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private jr f85;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private Map<WebView, jp> f86 = new WeakHashMap();

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private List<jk> f87 = new ArrayList();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private jp f88;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean f89;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private List<String> f90;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f91;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean f92;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.aa$3, reason: invalid class name */
    final class AnonymousClass3 implements jk {

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static int f93 = 1;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static int f95 = 0;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static int f96 = 233;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static boolean f97 = true;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static boolean f99 = true;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static char[] f98 = {348, 349, 331, 332, 330, 334, 336, 347, 342, 344, 333, 340};

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static long f94 = -6421200361903824872L;

        AnonymousClass3() {
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        static /* synthetic */ void m4858(AnonymousClass3 anonymousClass3, WebView webView, String str, boolean z10) {
            f93 = (f95 + 103) % 128;
            anonymousClass3.m4861(webView, str, z10);
            int i10 = f93 + 37;
            f95 = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private void m4861(final WebView webView, final String str, final boolean z10) {
            t.m7584(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.aa.3.3
                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ */
                public final void mo4866() {
                    final String originalUrl = webView.getOriginalUrl();
                    final Object objMo4853 = aa.this.mo4853(webView);
                    t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.aa.3.3.2

                        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                        private static int f109 = 0;

                        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                        private static char f110 = 25079;

                        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
                        private static int f111 = 1;

                        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                        private static int f112;

                        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                        private static long f113;

                        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                        private static String m4867(char c10, String str2, int i10, String str3, String str4) {
                            String str5;
                            Object charArray = str4;
                            if (str4 != null) {
                                charArray = str4.toCharArray();
                            }
                            char[] cArr = (char[]) charArray;
                            Object charArray2 = str3;
                            if (str3 != null) {
                                charArray2 = str3.toCharArray();
                            }
                            char[] cArr2 = (char[]) charArray2;
                            Object charArray3 = str2;
                            if (str2 != null) {
                                charArray3 = str2.toCharArray();
                            }
                            char[] cArr3 = (char[]) charArray3;
                            synchronized (j.f2655) {
                                try {
                                    char[] cArr4 = (char[]) cArr3.clone();
                                    char[] cArr5 = (char[]) cArr.clone();
                                    cArr4[0] = (char) (c10 ^ cArr4[0]);
                                    cArr5[2] = (char) (cArr5[2] + ((char) i10));
                                    int length = cArr2.length;
                                    char[] cArr6 = new char[length];
                                    j.f2657 = 0;
                                    while (true) {
                                        int i11 = j.f2657;
                                        if (i11 < length) {
                                            int i12 = (i11 + 2) % 4;
                                            int i13 = (i11 + 3) % 4;
                                            int i14 = cArr4[i11 % 4] * 32718;
                                            char c11 = cArr5[i12];
                                            char c12 = (char) ((i14 + c11) % 65535);
                                            j.f2656 = c12;
                                            cArr5[i13] = (char) (((cArr4[i13] * 32718) + c11) / 65535);
                                            cArr4[i13] = c12;
                                            int i15 = j.f2657;
                                            cArr6[i15] = (char) (((((long) (c12 ^ cArr2[i15])) ^ f113) ^ ((long) f112)) ^ ((long) f110));
                                            j.f2657 = i15 + 1;
                                        } else {
                                            str5 = new String(cArr6);
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return str5;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put(ii.f2530, str);
                                jSONObject.put(ii.f2529, m4867((char) (48645 - TextUtils.lastIndexOf("", '0', 0, 0)), "ꙩ¸ۻꮾ", (-83838810) - View.MeasureSpec.getMode(0), "ẫ厫匽", "\u0000\u0000\u0000\u0000").intern());
                                jSONObject.put(ii.f2536, originalUrl);
                                if (z10) {
                                    jSONObject.put(ii.f2537, true);
                                }
                                f111 = (f109 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
                            } catch (JSONException e10) {
                                String strIntern = m4867((char) (43105 - (Process.myTid() >> 22)), "ⱇ붗憨薨", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1, "ጭ硱㹿\ud9ec컉쳌衤\ua9db랧籹瓅栗쏒\uaac4呴䭱", "\u0000\u0000\u0000\u0000").intern();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(m4867((char) (49375 - ExpandableListView.getPackedPositionGroup(0L)), "\ud855챂\udf93폀", (-1815330087) - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), "\ue596證キ륱楺\uf17b斕誶\u137e\udfddⰳ꣙䡞剙鉉\uf352肏頀\ud9e0閉擝ꑑꯤ̾孚脁⹄", "\u0000\u0000\u0000\u0000").intern());
                                sb2.append(e10.getLocalizedMessage());
                                k.m7411(strIntern, sb2.toString());
                            }
                            C04293 c04293 = C04293.this;
                            aa aaVar = aa.this;
                            aaVar.mo6294(jSONObject, webView, aa.m4839(aaVar), objMo4853);
                            int i10 = f109 + 77;
                            f111 = i10 % 128;
                            if (i10 % 2 == 0) {
                                throw null;
                            }
                        }
                    });
                }
            });
            f93 = (f95 + 5) % 128;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.jk
        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final void mo4864(WebView webView) {
            int i10 = f93 + 7;
            f95 = i10 % 128;
            if (i10 % 2 != 0) {
                aa.m4836(aa.this, webView);
                int i11 = 70 / 0;
            } else {
                aa.m4836(aa.this, webView);
            }
            f95 = (f93 + 21) % 128;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ironsource.adqualitysdk.sdk.i.jk
        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        public final void mo4865(WebView webView, String str, String str2) {
            f95 = (f93 + 93) % 128;
            String strSubstring = str2.substring(0, str2.indexOf(63));
            String strSubstring2 = str2.substring(str2.indexOf(63) + 1);
            if (strSubstring.equals(m4860(Process.getGidForName("") + 128, null, null, "\u0086\u0085\u0084\u0083\u0082\u0081").intern())) {
                f93 = (f95 + 99) % 128;
                aa.m4836(aa.this, webView);
                return;
            }
            if (strSubstring.equals(m4860(TextUtils.indexOf((CharSequence) "", '0') + 128, null, null, "\u0083\u0085\u0084\u0083\u0082\u0081").intern())) {
                JSONObject jSONObjectM4835 = aa.m4835(strSubstring2);
                aa aaVar = aa.this;
                aaVar.m4848(jSONObjectM4835, webView, aaVar.mo4853(webView));
                return;
            }
            if (strSubstring.equals(m4859("\ue06b넝䊘ᐨꖽ睌", TextUtils.indexOf((CharSequence) "", '0') + 20850).intern())) {
                JSONObject jSONObjectM48352 = aa.m4835(strSubstring2);
                aa aaVar2 = aa.this;
                aaVar2.mo6299(jSONObjectM48352, webView, aa.m4839(aaVar2), aa.this.mo4853(webView));
                int i10 = f93 + 17;
                f95 = i10 % 128;
                if (i10 % 2 != 0) {
                    throw null;
                }
                return;
            }
            if (strSubstring.equals(m4860(Color.red(0) + 127, null, null, "\u0084\u0085\u0084\u0083\u0082\u0081").intern())) {
                JSONObject jSONObjectM48353 = aa.m4835(strSubstring2);
                jSONObjectM48353.remove(ii.f2538);
                aa aaVar3 = aa.this;
                aaVar3.mo6297(jSONObjectM48353, webView, aaVar3.mo4853(webView));
                return;
            }
            if (!strSubstring.equals(m4859("\ue06bꮛ瞔Ξ쾥鮯", View.getDefaultSize(0, 0) + 19447).intern())) {
                return;
            }
            JSONObject jSONObjectM48354 = aa.m4835(strSubstring2);
            jz.m7378(jSONObjectM48354.optString(m4860(ExpandableListView.getPackedPositionChild(0L) + 128, null, null, "\u0087\u0085\u0082").intern()), jSONObjectM48354.optString(m4860(127 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), null, null, "\u0087\u0081\u0089\u0088\u0086").intern()), jSONObjectM48354.optString(m4860(175 - AndroidCharacter.getMirror('0'), null, null, "\u0086\u008b\u008a\u0084\u0088\u0086").intern()), jSONObjectM48354.optString(m4860((Process.myPid() >> 22) + 127, null, null, "\u008c\u0082\u0081\u0088\u0086").intern()));
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m4859(String str, int i10) {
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
                            cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f94);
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

        @Override // com.ironsource.adqualitysdk.sdk.i.jk
        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final void mo4863(final WebView webView, final String str, final boolean z10) {
            t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.aa.3.1
                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                public final void mo4866() {
                    if (aa.m4838(aa.this)) {
                        if (aa.m4844(aa.this) == null || aa.m4844(aa.this).isEmpty()) {
                            AnonymousClass3.m4858(AnonymousClass3.this, webView, str, z10);
                            return;
                        }
                        Iterator it = aa.m4844(aa.this).iterator();
                        while (it.hasNext()) {
                            if (str.startsWith((String) it.next())) {
                                AnonymousClass3.m4858(AnonymousClass3.this, webView, str, z10);
                                return;
                            }
                        }
                    }
                }
            });
            int i10 = f95 + 37;
            f93 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ironsource.adqualitysdk.sdk.i.jk
        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final void mo4862(WebView webView, String str) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(ii.f2539, str);
                jSONObject.put(ii.f2533, ii.f2531);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(ii.f2540, jSONObject);
                aa aaVar = aa.this;
                aaVar.mo6290(jSONObject2, webView, this, aaVar.mo4853(webView));
                int i10 = f93 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
                f95 = i10 % 128;
                if (i10 % 2 != 0) {
                    throw null;
                }
            } catch (Exception e10) {
                jz.m7384(m4859("\ue04f\udd42騄埳ᒍ퉆輕䳠\u0984읧萏䇃㺈ﱇ뤏盛", View.MeasureSpec.getMode(0) + 15679).intern(), m4859("\ue05d뺗嶐ﲀ鮞㫉\ud995碁ផ뚜喎\uf4ae鎪㊦퇮炼ྫ꺶䷲\uecba讪⪼질棗ހꛇ䗙\ue4d8菚", TextUtils.lastIndexOf("", '0', 0) + 24318).intern(), e10, false);
            }
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static String m4860(int i10, String str, int[] iArr, String str2) throws UnsupportedEncodingException {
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
                    char[] cArr2 = f98;
                    int i11 = f96;
                    if (f97) {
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
                    if (f99) {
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
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m4835(String str) {
        int i10 = f82 + 111;
        f83 = i10 % 128;
        if (i10 % 2 != 0) {
            m4845(str);
            throw null;
        }
        JSONObject jSONObjectM4845 = m4845(str);
        int i11 = f82 + 59;
        f83 = i11 % 128;
        if (i11 % 2 == 0) {
            return jSONObjectM4845;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ bb.e m4839(aa aaVar) {
        f83 = (f82 + 19) % 128;
        bb.e eVarM4843 = aaVar.m4843();
        int i10 = f83 + 45;
        f82 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 58 / 0;
        }
        return eVarM4843;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ List m4844(aa aaVar) {
        int i10 = f83 + 75;
        f82 = i10 % 128;
        int i11 = i10 % 2;
        List<String> list = aaVar.f90;
        if (i11 != 0) {
            return list;
        }
        throw null;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = (f82 + 31) % 128;
        f83 = i18;
        try {
            if (view instanceof WebView) {
                f82 = (i18 + 21) % 128;
                WebView webView = (WebView) view;
                if (!this.f86.containsKey(webView)) {
                    return;
                }
                f83 = (f82 + 7) % 128;
                m4840(webView);
            }
        } catch (Throwable th) {
            jz.m7384(m4842(new int[]{1564771333, 915765877, -1400676273, 885069838, 614638983, -1448460249, 282442206, -302089182}, TextUtils.getOffsetAfter("", 0) + 16).intern(), m4842(new int[]{1058366237, 2130765143, 1005805103, -1946277814, -1288518523, -1128869323, -1069974364, -1229944129, -464082752, -822456456, -1425469540, 1647781359}, TextUtils.lastIndexOf("", '0', 0, 0) + 24).intern(), th, false);
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m4847() {
        Iterator<WebView> it = this.f86.keySet().iterator();
        while (it.hasNext()) {
            int i10 = f83 + 33;
            f82 = i10 % 128;
            if (i10 % 2 == 0) {
                WebView next = it.next();
                next.removeOnLayoutChangeListener(this);
                this.f86.get(next);
                this.f87.iterator();
                throw null;
            }
            WebView next2 = it.next();
            next2.removeOnLayoutChangeListener(this);
            jp jpVar = this.f86.get(next2);
            Iterator<jk> it2 = this.f87.iterator();
            while (it2.hasNext()) {
                int i11 = f83 + 37;
                f82 = i11 % 128;
                if (i11 % 2 == 0) {
                    jpVar.m7297(it2.next());
                    throw null;
                }
                jpVar.m7297(it2.next());
            }
        }
        this.f87.clear();
        this.f88 = null;
        this.f86.clear();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    abstract T mo4853(WebView webView);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ironsource.adqualitysdk.sdk.i.w, com.ironsource.adqualitysdk.sdk.i.r
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ void mo4855(JSONObject jSONObject, Object obj, Object obj2) {
        int i10 = f82 + 87;
        f83 = i10 % 128;
        int i11 = i10 % 2;
        m4841(jSONObject, (WebView) obj, obj2);
        if (i11 != 0) {
            int i12 = 44 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ void m4836(aa aaVar, WebView webView) {
        f83 = (f82 + 111) % 128;
        aaVar.m4840(webView);
        int i10 = f83 + 75;
        f82 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    final void m4851(String str, List<String> list, boolean z10, boolean z11, boolean z12) {
        this.f92 = z10;
        this.f85 = new jr(str, z12);
        this.f89 = z11;
        this.f90 = list;
        int i10 = f82 + 97;
        f83 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 80 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final WebView m4852() {
        int i10 = f83;
        f82 = (i10 + 25) % 128;
        jp jpVar = this.f88;
        if (jpVar == null) {
            return null;
        }
        int i11 = i10 + 39;
        f82 = i11 % 128;
        if (i11 % 2 != 0) {
            return jpVar.m7299();
        }
        jpVar.m7299();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ironsource.adqualitysdk.sdk.i.w, com.ironsource.adqualitysdk.sdk.i.r
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ void mo4857(JSONObject jSONObject, Object obj, Object obj2) {
        int i10 = f82 + 53;
        f83 = i10 % 128;
        int i11 = i10 % 2;
        m4848(jSONObject, (WebView) obj, obj2);
        if (i11 != 0) {
            throw null;
        }
        int i12 = f83 + 77;
        f82 = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ boolean m4838(aa aaVar) {
        int i10 = f82;
        int i11 = i10 + 73;
        f83 = i11 % 128;
        int i12 = i11 % 2;
        boolean z10 = aaVar.f89;
        if (i12 != 0) {
            throw null;
        }
        f83 = (i10 + 69) % 128;
        return z10;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private bb.e m4843() {
        int i10 = f82;
        int i11 = i10 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f83 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        jp jpVar = this.f88;
        if (jpVar != null) {
            return jpVar.m7296();
        }
        f83 = (i10 + 1) % 128;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005b A[PHI: r0
      0x005b: PHI (r0v5 com.ironsource.adqualitysdk.sdk.i.jp) = (r0v4 com.ironsource.adqualitysdk.sdk.i.jp), (r0v10 com.ironsource.adqualitysdk.sdk.i.jp) binds: [B:12:0x0059, B:9:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m4849(android.webkit.WebView r6) {
        /*
            r5 = this;
            r0 = 6
            if (r6 == 0) goto L83
            int r1 = com.ironsource.adqualitysdk.sdk.i.aa.f82
            int r1 = r1 + 49
            int r1 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.aa.f83 = r1
            java.util.Map<android.webkit.WebView, com.ironsource.adqualitysdk.sdk.i.jp> r1 = r5.f86
            boolean r1 = r1.containsKey(r6)
            if (r1 != 0) goto L83
            int r1 = com.ironsource.adqualitysdk.sdk.i.aa.f82
            int r1 = r1 + 7
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.aa.f83 = r2
            int r1 = r1 % 2
            r2 = 1
            java.lang.String r3 = ""
            r4 = 0
            if (r1 == 0) goto L40
            int[] r0 = new int[r0]
            r0 = {x0084: FILL_ARRAY_DATA , data: [2135740597, 1392841499, 784182799, -848769730, -1914940706, -766611418} // fill-array
            r1 = 70
            int r3 = android.text.TextUtils.getCapsMode(r3, r4, r2)
            int r1 = r1 >> r3
            java.lang.String r0 = m4842(r0, r1)
            java.lang.String r0 = r0.intern()
            com.ironsource.adqualitysdk.sdk.i.jp r0 = com.ironsource.adqualitysdk.sdk.i.jp.m7293(r6, r0)
            com.ironsource.adqualitysdk.sdk.i.jp r1 = r5.f88
            if (r1 != 0) goto L65
            goto L5b
        L40:
            int[] r0 = new int[r0]
            r0 = {x0094: FILL_ARRAY_DATA , data: [2135740597, 1392841499, 784182799, -848769730, -1914940706, -766611418} // fill-array
            int r1 = android.text.TextUtils.getCapsMode(r3, r4, r4)
            int r1 = 9 - r1
            java.lang.String r0 = m4842(r0, r1)
            java.lang.String r0 = r0.intern()
            com.ironsource.adqualitysdk.sdk.i.jp r0 = com.ironsource.adqualitysdk.sdk.i.jp.m7293(r6, r0)
            com.ironsource.adqualitysdk.sdk.i.jp r1 = r5.f88
            if (r1 != 0) goto L65
        L5b:
            r5.f88 = r0
            int r1 = com.ironsource.adqualitysdk.sdk.i.aa.f82
            int r1 = r1 + 117
            int r1 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.aa.f83 = r1
        L65:
            java.util.Map<android.webkit.WebView, com.ironsource.adqualitysdk.sdk.i.jp> r1 = r5.f86
            r1.put(r6, r0)
            com.ironsource.adqualitysdk.sdk.i.jk r1 = r5.m4834()
            java.util.List<com.ironsource.adqualitysdk.sdk.i.jk> r3 = r5.f87
            r3.add(r1)
            r0.m7300(r1)
            r5.m4840(r6)
            r6.addOnLayoutChangeListener(r5)
            int r6 = com.ironsource.adqualitysdk.sdk.i.aa.f82
            int r6 = r6 + r2
            int r6 = r6 % 128
            com.ironsource.adqualitysdk.sdk.i.aa.f83 = r6
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.aa.m4849(android.webkit.WebView):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b A[PHI: r0
      0x002b: PHI (r0v6 com.ironsource.adqualitysdk.sdk.i.jp) = (r0v5 com.ironsource.adqualitysdk.sdk.i.jp), (r0v11 com.ironsource.adqualitysdk.sdk.i.jp) binds: [B:8:0x0029, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m4840(android.webkit.WebView r4) {
        /*
            r3 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.aa.f83
            int r0 = r0 + 85
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.aa.f82 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L1d
            java.util.Map<android.webkit.WebView, com.ironsource.adqualitysdk.sdk.i.jp> r0 = r3.f86
            java.lang.Object r0 = r0.get(r4)
            com.ironsource.adqualitysdk.sdk.i.jp r0 = (com.ironsource.adqualitysdk.sdk.i.jp) r0
            boolean r1 = r3.f92
            r2 = 32
            int r2 = r2 / 0
            if (r1 == 0) goto L5a
            goto L2b
        L1d:
            java.util.Map<android.webkit.WebView, com.ironsource.adqualitysdk.sdk.i.jp> r0 = r3.f86
            java.lang.Object r0 = r0.get(r4)
            com.ironsource.adqualitysdk.sdk.i.jp r0 = (com.ironsource.adqualitysdk.sdk.i.jp) r0
            boolean r1 = r3.f92
            r2 = 1
            r1 = r1 ^ r2
            if (r1 == r2) goto L5a
        L2b:
            boolean r1 = r0.m7295()
            if (r1 == 0) goto L5a
            int r1 = com.ironsource.adqualitysdk.sdk.i.aa.f82
            int r1 = r1 + 99
            int r1 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.aa.f83 = r1
            boolean r1 = com.ironsource.adqualitysdk.sdk.i.ki.m7498(r4)
            if (r1 == 0) goto L40
            goto L57
        L40:
            int r1 = com.ironsource.adqualitysdk.sdk.i.aa.f82
            int r1 = r1 + 49
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.aa.f83 = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L54
            r0.m7301()
            r0 = 22
            int r0 = r0 / 0
            goto L57
        L54:
            r0.m7301()
        L57:
            r3.m4846(r4)
        L5a:
            int r4 = com.ironsource.adqualitysdk.sdk.i.aa.f82
            int r4 = r4 + 41
            int r4 = r4 % 128
            com.ironsource.adqualitysdk.sdk.i.aa.f83 = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.aa.m4840(android.webkit.WebView):void");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m4854(String str) {
        int i10 = f82;
        this.f91 = str;
        int i11 = i10 + 109;
        f83 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 37 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m4842(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f84.clone();
                e.f1913 = 0;
                while (true) {
                    int i11 = e.f1913;
                    if (i11 < iArr.length) {
                        int i12 = iArr[i11];
                        char c10 = (char) (i12 >> 16);
                        cArr[0] = c10;
                        char c11 = (char) i12;
                        cArr[1] = c11;
                        char c12 = (char) (iArr[i11 + 1] >> 16);
                        cArr[2] = c12;
                        char c13 = (char) iArr[i11 + 1];
                        cArr[3] = c13;
                        e.f1915 = (c10 << 16) + c11;
                        e.f1912 = (c12 << 16) + c13;
                        e.m6722(iArr2);
                        for (int i13 = 0; i13 < 16; i13++) {
                            int i14 = e.f1915 ^ iArr2[i13];
                            e.f1915 = i14;
                            e.f1912 = e.m6723(i14) ^ e.f1912;
                            int i15 = e.f1915;
                            e.f1915 = e.f1912;
                            e.f1912 = i15;
                        }
                        int i16 = e.f1915;
                        e.f1915 = e.f1912;
                        e.f1912 = i16;
                        e.f1912 = i16 ^ iArr2[16];
                        e.f1915 ^= iArr2[17];
                        int i17 = e.f1913;
                        int i18 = e.f1915;
                        cArr[0] = (char) (i18 >>> 16);
                        cArr[1] = (char) i18;
                        int i19 = e.f1912;
                        cArr[2] = (char) (i19 >>> 16);
                        cArr[3] = (char) i19;
                        e.m6722(iArr2);
                        int i20 = e.f1913;
                        cArr2[i20 << 1] = cArr[0];
                        cArr2[(i20 << 1) + 1] = cArr[1];
                        cArr2[(i20 << 1) + 2] = cArr[2];
                        cArr2[(i20 << 1) + 3] = cArr[3];
                        e.f1913 = i20 + 2;
                    } else {
                        str = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m4846(WebView webView) {
        f83 = (f82 + 77) % 128;
        this.f85.m7313(webView);
        int i10 = f83 + 91;
        f82 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005b, code lost:
    
        if (android.text.TextUtils.isEmpty(r7) == false) goto L11;
     */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static org.json.JSONObject m4845(java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.aa.m4845(java.lang.String):org.json.JSONObject");
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m4841(JSONObject jSONObject, WebView webView, T t10) {
        int i10 = f82 + 37;
        f83 = i10 % 128;
        if (i10 % 2 == 0) {
            jSONObject.remove(ii.f2538);
            super.mo4855(jSONObject, webView, t10);
            int i11 = f83 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            f82 = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 77 / 0;
                return;
            }
            return;
        }
        jSONObject.remove(ii.f2538);
        super.mo4855(jSONObject, webView, t10);
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.w
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String mo4856(T t10) {
        int i10 = f82;
        String str = this.f91;
        f83 = (i10 + 13) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m4848(JSONObject jSONObject, WebView webView, T t10) {
        int i10 = f82 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f83 = i10 % 128;
        if (i10 % 2 != 0) {
            m4837(jSONObject, webView);
            super.mo4857(jSONObject, webView, t10);
            int i11 = 14 / 0;
        } else {
            m4837(jSONObject, webView);
            super.mo4857(jSONObject, webView, t10);
        }
        f83 = (f82 + 93) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m4850(List<WebView> list) {
        f82 = (f83 + 99) % 128;
        if (list != null) {
            Iterator<WebView> it = list.iterator();
            while (it.hasNext()) {
                m4849(it.next());
                f82 = (f83 + 47) % 128;
            }
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private jk m4834() {
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        f82 = (f83 + 13) % 128;
        return anonymousClass3;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b A[PHI: r0
      0x002b: PHI (r0v6 java.lang.String) = (r0v5 java.lang.String), (r0v8 java.lang.String) binds: [B:14:0x0029, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void m4837(org.json.JSONObject r3, android.webkit.WebView r4) {
        /*
            int r0 = com.ironsource.adqualitysdk.sdk.i.aa.f82
            int r0 = r0 + 55
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.aa.f83 = r0
            if (r4 == 0) goto L2f
            int r0 = r0 + 83
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.aa.f82 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L23
            java.lang.String r0 = com.ironsource.adqualitysdk.sdk.i.ii.f2496     // Catch: org.json.JSONException -> L2f
            android.os.IBinder r4 = r4.getWindowToken()     // Catch: org.json.JSONException -> L2f
            r2 = 90
            int r2 = r2 / r1
            if (r4 == 0) goto L2c
            goto L2b
        L21:
            r3 = move-exception
            throw r3
        L23:
            java.lang.String r0 = com.ironsource.adqualitysdk.sdk.i.ii.f2496     // Catch: org.json.JSONException -> L2f
            android.os.IBinder r4 = r4.getWindowToken()     // Catch: org.json.JSONException -> L2f
            if (r4 == 0) goto L2c
        L2b:
            r1 = 1
        L2c:
            r3.put(r0, r1)     // Catch: org.json.JSONException -> L2f
        L2f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.aa.m4837(org.json.JSONObject, android.webkit.WebView):void");
    }
}
