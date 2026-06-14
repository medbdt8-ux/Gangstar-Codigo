package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Process;
import android.text.AndroidCharacter;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class ki {

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static int f2953 = 1;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static int f2954;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static a f2955;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f2956;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static long f2957;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static a f2958;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static char f2959;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean f2960;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean f2961;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static boolean f2962;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean f2963;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean f2964;

    static {
        m7491();
        f2961 = true;
        f2960 = true;
        f2962 = true;
        byte b10 = 0;
        f2963 = false;
        f2964 = false;
        f2955 = new a(b10);
        f2958 = new a(b10);
        f2954 = (f2953 + 105) % 128;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
        if (m7503(r5.getContext()) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
    
        if (m7503(r5.getContext()) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return r5.getWebViewClient();
     */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.webkit.WebViewClient m7485(android.webkit.WebView r5) {
        /*
            int r0 = com.ironsource.adqualitysdk.sdk.i.ki.f2954
            int r0 = r0 + 115
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ki.f2953 = r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L58
            int r0 = com.ironsource.adqualitysdk.sdk.i.ki.f2953
            int r0 = r0 + 95
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ki.f2954 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L4f
            com.ironsource.adqualitysdk.sdk.i.au r0 = m7499()
            boolean r0 = r0.m5236()
            r1 = 1
            r0 = r0 ^ r1
            if (r0 == r1) goto L58
            int r0 = com.ironsource.adqualitysdk.sdk.i.ki.f2954
            int r0 = r0 + 111
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ki.f2953 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L40
            android.content.Context r0 = r5.getContext()
            boolean r0 = m7503(r0)
            r1 = 3
            int r1 = r1 / 0
            if (r0 == 0) goto L58
            goto L4a
        L40:
            android.content.Context r0 = r5.getContext()
            boolean r0 = m7503(r0)
            if (r0 == 0) goto L58
        L4a:
            android.webkit.WebViewClient r5 = androidx.webkit.internal.c.a(r5)
            goto L6c
        L4f:
            com.ironsource.adqualitysdk.sdk.i.au r5 = m7499()
            r5.m5236()
            r5 = 0
            throw r5
        L58:
            com.ironsource.adqualitysdk.sdk.i.hu r5 = m7500(r5)
            if (r5 == 0) goto L6d
            java.lang.Object r5 = r5.mo6916()
            android.webkit.WebViewClient r5 = (android.webkit.WebViewClient) r5
            int r0 = com.ironsource.adqualitysdk.sdk.i.ki.f2954
            int r0 = r0 + 71
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ki.f2953 = r0
        L6c:
            return r5
        L6d:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            float r0 = android.media.AudioTrack.getMinVolume()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            char r0 = (char) r0
            r1 = 0
            int r1 = android.widget.ExpandableListView.getPackedPositionType(r1)
            r2 = -848052355(0xffffffffcd73bf7d, float:-2.555883E8)
            int r2 = r2 - r1
            java.lang.String r1 = "絼玿拍槝"
            java.lang.String r3 = "\uef6e쟼㝝坪ñᾐ\udb35뜜\ue2ad仟쯺峪욵\ud8ea₺䒶㬽䘘ﴐ焙⛜\uf1a2槝ꀺ\uf731䋈ጔ\ua95a㈦掮\uef83萚佒"
            java.lang.String r4 = "\u0000\u0000\u0000\u0000"
            java.lang.String r0 = m7490(r3, r0, r4, r2, r1)
            java.lang.String r0 = r0.intern()
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ki.m7485(android.webkit.WebView):android.webkit.WebViewClient");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static WebChromeClient m7487(WebView webView) {
        int i10 = f2953 + 99;
        f2954 = i10 % 128;
        if (i10 % 2 == 0 ? Build.VERSION.SDK_INT >= 26 : Build.VERSION.SDK_INT >= 103) {
            if (m7499().m5234()) {
                int i11 = f2954 + 59;
                f2953 = i11 % 128;
                if (i11 % 2 == 0) {
                    m7492(webView.getContext());
                    throw null;
                }
                if (m7492(webView.getContext())) {
                    return webView.getWebChromeClient();
                }
            }
        }
        hu<WebChromeClient> huVarM7489 = m7489(webView);
        if (huVarM7489 != null) {
            return huVarM7489.mo6916();
        }
        throw new RuntimeException(m7490("․⬮䚽ㅉ矪⣧壸\ue2f4ﶀ\ueedb\uebcc逰颎蘇쵐熷佡뾵⥏몹谤ꈹ㪠謆ᴝ爥ៀꅊ\uef6d짤鍻奎詒걗䯧", (char) ('0' - AndroidCharacter.getMirror('0')), "\u0000\u0000\u0000\u0000", 24707 - AndroidCharacter.getMirror('0'), "厡♠\ud865噠").intern());
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static void m7491() {
        f2957 = 0L;
        f2956 = 0;
        f2959 = (char) 38086;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m7497(WebView webView, String str) {
        int i10 = f2954;
        f2953 = (i10 + 101) % 128;
        if (webView != null) {
            int i11 = i10 + 75;
            f2953 = i11 % 128;
            if (i11 % 2 == 0) {
                webView.getHandler();
                throw null;
            }
            if (webView.getHandler() == null && webView.getRootView() == null) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7490("밬꿘\uaacf\u1cc8\ud98a\uea38ꢗ㯚\udc1f酲䔈ש깇Ὲ繙᛭䛐믴㕇힅蠸趋", (char) View.getDefaultSize(0, 0), "\u0000\u0000\u0000\u0000", ViewConfiguration.getPressedStateDuration() >> 16, "ⶺ몸鳯겲").intern());
            sb2.append(str);
            sb2.append(m7490("\uea46葦뫡庭", (char) (46326 - View.MeasureSpec.getMode(0)), "\u0000\u0000\u0000\u0000", View.MeasureSpec.makeMeasureSpec(0, 0), "ᬫ趰\uf67f\uecb4").intern());
            webView.loadUrl(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static synchronized au m7499() {
        int i10 = f2953 + 65;
        f2954 = i10 % 128;
        if (i10 % 2 != 0) {
            ap.m5057().mo5068();
            throw null;
        }
        return ap.m5057().mo5068();
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static hu<WebChromeClient> m7489(WebView webView) {
        int i10 = f2953 + 53;
        f2954 = i10 % 128;
        if (i10 % 2 == 0) {
            m7496(webView.getContext());
            return m7493(webView, m7495(), f2958);
        }
        m7496(webView.getContext());
        m7493(webView, m7495(), f2958);
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static hu<WebViewClient> m7500(WebView webView) {
        int i10 = f2954 + 3;
        f2953 = i10 % 128;
        if (i10 % 2 == 0) {
            m7496(webView.getContext());
            m7493(webView, m7486(), f2955);
            throw null;
        }
        m7496(webView.getContext());
        hu<WebViewClient> huVarM7493 = m7493(webView, m7486(), f2955);
        f2953 = (f2954 + 43) % 128;
        return huVarM7493;
    }

    static class a {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private boolean f2966;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private boolean f2967;

        private a() {
            this.f2966 = false;
            this.f2967 = false;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private boolean m7504() {
            return this.f2966;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        final void m7505() {
            this.f2966 = true;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        final void m7506() {
            this.f2967 = true;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        final boolean m7507() {
            return m7504() || m7508();
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        final boolean m7508() {
            return this.f2967;
        }

        /* synthetic */ a(byte b10) {
            this();
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static boolean m7498(WebView webView) {
        f2953 = (f2954 + 111) % 128;
        boolean z10 = m7485(webView) instanceof hk;
        f2954 = (f2953 + 59) % 128;
        return z10;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m7496(Context context) {
        f2954 = (f2953 + 101) % 128;
        if (f2961) {
            f2961 = false;
            try {
                WebView webView = new WebView(context);
                hk hkVar = new hk(null, new WebViewClient() { // from class: com.ironsource.adqualitysdk.sdk.i.ki.3
                });
                webView.setWebViewClient(hkVar);
                hh hhVar = new hh(null, new WebChromeClient() { // from class: com.ironsource.adqualitysdk.sdk.i.ki.5
                });
                webView.setWebChromeClient(hhVar);
                f2955 = m7502(webView, hkVar, m7486());
                f2958 = m7502(webView, hhVar, m7495());
                return;
            } catch (Throwable th) {
                jz.m7384(m7490("\ue5d1輖렆ꎣ헇\u038d痜\ue40c璹鵇透ઊ", (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), "\u0000\u0000\u0000\u0000", Process.myTid() >> 22, "숼㩨㧲츈").intern(), m7490("\ue1fd픤䶃\ud989N⺽ꉙ॓१㰾쓒ുꁯꪄѬ\ue70b尌댺햹梵ݪ퓨쀤ᨶ薖\ue53cվ徨孚䊱\ue206ڵ", (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 21892), "\u0000\u0000\u0000\u0000", ViewConfiguration.getMaximumDrawingCacheSize() >> 24, "䤬ਬ蓳牕").intern(), th, false);
            }
        }
        int i10 = f2954 + 17;
        f2953 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 59 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    @androidx.annotation.RequiresApi(api = 26)
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean m7492(android.content.Context r4) {
        /*
            int r0 = com.ironsource.adqualitysdk.sdk.i.ki.f2953
            int r0 = r0 + 91
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ki.f2954 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L15
            boolean r0 = com.ironsource.adqualitysdk.sdk.i.ki.f2962
            r2 = 30
            int r2 = r2 / r1
            if (r0 == 0) goto L44
            goto L19
        L15:
            boolean r0 = com.ironsource.adqualitysdk.sdk.i.ki.f2962
            if (r0 == 0) goto L44
        L19:
            com.ironsource.adqualitysdk.sdk.i.ki.f2962 = r1
            android.webkit.WebView r0 = new android.webkit.WebView
            r0.<init>(r4)
            com.ironsource.adqualitysdk.sdk.i.hh r4 = new com.ironsource.adqualitysdk.sdk.i.hh
            com.ironsource.adqualitysdk.sdk.i.ki$2 r2 = new com.ironsource.adqualitysdk.sdk.i.ki$2
            r2.<init>()
            r3 = 0
            r4.<init>(r3, r2)
            r0.setWebChromeClient(r4)
            android.webkit.WebChromeClient r0 = androidx.webkit.internal.a.a(r0)
            if (r4 != r0) goto L42
            int r4 = com.ironsource.adqualitysdk.sdk.i.ki.f2953
            int r4 = r4 + 81
            int r0 = r4 % 128
            com.ironsource.adqualitysdk.sdk.i.ki.f2954 = r0
            int r4 = r4 % 2
            if (r4 == 0) goto L41
            goto L42
        L41:
            r1 = 1
        L42:
            com.ironsource.adqualitysdk.sdk.i.ki.f2964 = r1
        L44:
            boolean r4 = com.ironsource.adqualitysdk.sdk.i.ki.f2964
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ki.m7492(android.content.Context):boolean");
    }

    @RequiresApi(api = 26)
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean m7503(Context context) {
        boolean z10;
        if (f2960) {
            try {
                f2960 = false;
                WebView webView = new WebView(context);
                hk hkVar = new hk(null, new WebViewClient() { // from class: com.ironsource.adqualitysdk.sdk.i.ki.1
                });
                webView.setWebViewClient(hkVar);
                if (hkVar == webView.getWebViewClient()) {
                    f2954 = (f2953 + 103) % 128;
                    z10 = true;
                } else {
                    f2953 = (f2954 + 97) % 128;
                    z10 = false;
                }
                f2963 = z10;
                f2954 = (f2953 + 41) % 128;
            } catch (Throwable th) {
                jz.m7384(m7490("\ue5d1輖렆ꎣ헇\u038d痜\ue40c璹鵇透ઊ", (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), "\u0000\u0000\u0000\u0000", Color.blue(0), "숼㩨㧲츈").intern(), m7490("捣\ue683ꦤ\ud9d1\ue290㧺ꫧ틁㤂ꖉꍅ飽㖶Ꮹ≈惓䤿楀槕鑭\ufaee\ue4c7썵㢃큚岫曯섪뉹⨀츝慈忼ᩌ䝸젴", (char) View.getDefaultSize(0, 0), "\u0000\u0000\u0000\u0000", View.getDefaultSize(0, 0), "\uaad4眞ៃ\uf595").intern(), th, false);
            }
        }
        return f2963;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static <T> hu<T> m7488(Object obj, hy hyVar, final List<String> list, int i10) {
        hu<T> huVarM6975 = hs.m6907().m6910().m6975(obj, hyVar, new hm() { // from class: com.ironsource.adqualitysdk.sdk.i.ki.4
            @Override // com.ironsource.adqualitysdk.sdk.i.hm
            /* JADX INFO: renamed from: ﾒ */
            public final Field[] mo6852(Object obj2) {
                hs.m6907().m6909();
                return hq.m6884(obj2.getClass(), true, -1, list);
            }
        }, list, i10);
        f2953 = (f2954 + 99) % 128;
        return huVarM6975;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static hy m7486() {
        hy hyVar = new hy() { // from class: com.ironsource.adqualitysdk.sdk.i.ki.10
            @Override // com.ironsource.adqualitysdk.sdk.i.hy
            /* JADX INFO: renamed from: ﻐ */
            public final boolean mo6453(hu huVar) {
                return WebViewClient.class.equals(huVar.mo6917().getType());
            }
        };
        int i10 = f2953 + 59;
        f2954 = i10 % 128;
        if (i10 % 2 == 0) {
            return hyVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static <T> hu<T> m7493(WebView webView, hy hyVar, a aVar) {
        f2954 = (f2953 + 1) % 128;
        try {
            if (aVar.m7507()) {
                f2954 = (f2953 + 35) % 128;
                hu<T> huVarM7494 = m7494(webView, hyVar, m7499().m5237(), m7499().m5235());
                if (!aVar.m7508()) {
                    return huVarM7494;
                }
                int i10 = f2953;
                int i11 = i10 + 27;
                f2954 = i11 % 128;
                if (i11 % 2 != 0) {
                    throw null;
                }
                if (huVarM7494 == null) {
                    return huVarM7494;
                }
                int i12 = i10 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
                f2954 = i12 % 128;
                if (i12 % 2 == 0) {
                    T tMo6916 = huVarM7494.mo6916();
                    if (tMo6916 != null && !tMo6916.getClass().equals(huVarM7494.mo6917().getType())) {
                        return m7501(tMo6916, hyVar, m7499().m5239(), m7499().m5238());
                    }
                    int i13 = f2953 + 55;
                    f2954 = i13 % 128;
                    if (i13 % 2 == 0) {
                        return huVarM7494;
                    }
                    throw null;
                }
                huVarM7494.mo6916();
                throw null;
            }
        } catch (Throwable th) {
            jz.m7384(m7490("\ue5d1輖렆ꎣ헇\u038d痜\ue40c璹鵇透ઊ", (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), "\u0000\u0000\u0000\u0000", Color.argb(0, 0, 0, 0), "숼㩨㧲츈").intern(), m7490("졚ฟ뿅ɀ䝂팞\u0bad跕\uf467㱓ꌷ芍熲\ue48eᢁ쓂\uda73췯㽚鋬眆獑旊텸㵍퀯", (char) (((Process.getThreadPriority(0) + 20) >> 6) + 33912), "\u0000\u0000\u0000\u0000", ViewConfiguration.getEdgeSlop() >> 16, "櫣ᗫ硺꾄").intern(), th, false);
        }
        return null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m7490(String str, char c10, String str2, int i10, String str3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (j.f2655) {
            try {
                char[] cArr4 = (char[]) cArr.clone();
                char[] cArr5 = (char[]) cArr2.clone();
                cArr4[0] = (char) (c10 ^ cArr4[0]);
                cArr5[2] = (char) (cArr5[2] + ((char) i10));
                int length = cArr3.length;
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
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f2957) ^ ((long) f2956)) ^ ((long) f2959));
                        j.f2657 = i15 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str4;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static <T> a m7502(WebView webView, T t10, hy hyVar) {
        a aVar = new a((byte) 0);
        hu huVarM7494 = m7494(webView, hyVar, m7499().m5237(), m7499().m5235());
        if (huVarM7494 != null) {
            int i10 = f2953 + 27;
            f2954 = i10 % 128;
            if (i10 % 2 == 0) {
                Object objMo6916 = huVarM7494.mo6916();
                if (objMo6916 == t10) {
                    aVar.m7505();
                } else {
                    hu huVarM7501 = m7501(objMo6916, hyVar, m7499().m5239(), m7499().m5238());
                    if (huVarM7501 != null && huVarM7501.mo6916() == t10) {
                        f2953 = (f2954 + 7) % 128;
                        aVar.m7506();
                    }
                }
            } else {
                huVarM7494.mo6916();
                throw null;
            }
        }
        return aVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static <T> hu<T> m7501(T t10, hy hyVar, List<String> list, int i10) {
        f2953 = (f2954 + 97) % 128;
        hu<T> huVarM7488 = m7488(t10, hyVar, list, i10);
        f2954 = (f2953 + 9) % 128;
        return huVarM7488;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static <T> hu<T> m7494(WebView webView, hy hyVar, List<String> list, int i10) {
        f2953 = (f2954 + 81) % 128;
        hu<T> huVarM7488 = m7488(webView, hyVar, list, i10);
        f2953 = (f2954 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        return huVarM7488;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static hy m7495() {
        hy hyVar = new hy() { // from class: com.ironsource.adqualitysdk.sdk.i.ki.6
            @Override // com.ironsource.adqualitysdk.sdk.i.hy
            /* JADX INFO: renamed from: ﻐ */
            public final boolean mo6453(hu huVar) {
                return WebChromeClient.class.equals(huVar.mo6917().getType());
            }
        };
        int i10 = f2953 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f2954 = i10 % 128;
        if (i10 % 2 == 0) {
            return hyVar;
        }
        throw null;
    }
}
