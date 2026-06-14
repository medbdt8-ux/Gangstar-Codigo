package com.ironsource.sdk.controller;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.CountDownTimer;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.facebook.internal.security.CertificateUtil;
import com.ironsource.Ag;
import com.ironsource.B1;
import com.ironsource.Be;
import com.ironsource.C3411b4;
import com.ironsource.C3445d4;
import com.ironsource.C3451da;
import com.ironsource.C3462e4;
import com.ironsource.C3497g5;
import com.ironsource.C3502ga;
import com.ironsource.C3517h8;
import com.ironsource.C3518h9;
import com.ironsource.C3530i4;
import com.ironsource.C3542j0;
import com.ironsource.C3580l4;
import com.ironsource.C3620n8;
import com.ironsource.C3633o4;
import com.ironsource.C3671q8;
import com.ironsource.C3680r1;
import com.ironsource.C3687r8;
import com.ironsource.C3704s8;
import com.ironsource.C3755v8;
import com.ironsource.C3789x8;
import com.ironsource.C3802y4;
import com.ironsource.C3823z8;
import com.ironsource.D5;
import com.ironsource.EnumC3551j9;
import com.ironsource.H8;
import com.ironsource.Ib;
import com.ironsource.InterfaceC3414b7;
import com.ironsource.InterfaceC3431c7;
import com.ironsource.InterfaceC3513h4;
import com.ironsource.InterfaceC3622na;
import com.ironsource.InterfaceC3667q4;
import com.ironsource.InterfaceC3689ra;
import com.ironsource.InterfaceC3700s4;
import com.ironsource.InterfaceC3714t1;
import com.ironsource.InterfaceC3717t4;
import com.ironsource.InterfaceC3734u4;
import com.ironsource.InterfaceC3751v4;
import com.ironsource.InterfaceC3805y7;
import com.ironsource.Kb;
import com.ironsource.L;
import com.ironsource.Lc;
import com.ironsource.N6;
import com.ironsource.Nc;
import com.ironsource.Oc;
import com.ironsource.Pc;
import com.ironsource.S7;
import com.ironsource.V3;
import com.ironsource.V4;
import com.ironsource.W4;
import com.ironsource.Wf;
import com.ironsource.X3;
import com.ironsource.Xd;
import com.ironsource.Y0;
import com.ironsource.Y3;
import com.ironsource.Y6;
import com.ironsource.Yc;
import com.ironsource.Yd;
import com.ironsource.Z0;
import com.ironsource.Z4;
import com.ironsource.Zc;
import com.ironsource.dg;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.OpenUrlActivity;
import com.ironsource.sdk.controller.f;
import com.ironsource.sdk.controller.k;
import com.ironsource.sdk.controller.l;
import com.ironsource.sdk.controller.m;
import com.ironsource.sdk.controller.p;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.zg;
import com.unity3d.ironsourceads.internal.services.a;
import com.unity3d.services.core.di.ServiceProvider;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class v implements com.ironsource.sdk.controller.l, Lc, DownloadListener {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final String f39292b0 = "about:blank";

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static int f39293c0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static String f39294d0 = "is_store";

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static String f39295e0 = "external_url";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static String f39296f0 = "secondary_web_view";

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static String f39297g0 = "success";

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static String f39298h0 = "fail";
    private String A;
    private com.ironsource.sdk.controller.d B;
    private dg C;
    private Z0 D;
    private W4 G;
    private com.ironsource.sdk.controller.o H;
    private com.ironsource.sdk.controller.q I;
    private com.ironsource.sdk.controller.u J;
    private com.ironsource.sdk.controller.i K;
    private com.ironsource.sdk.controller.a L;
    private com.ironsource.sdk.controller.j M;
    private C3680r1 N;
    private C3802y4 O;
    private zg P;
    private com.ironsource.sdk.controller.c Q;
    private V3 R;
    private JSONObject S;
    private l.a T;
    private l.b U;
    private C3580l4 V;
    private boolean W;
    C3462e4 Y;
    final C3502ga Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S7 f39299a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private Nc f39300a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC3513h4 f39301b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f39305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f39306g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C3497g5 f39307h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f39308i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p f39309j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f39310k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private CountDownTimer f39311l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CountDownTimer f39312m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final o f39316q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f39317r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private FrameLayout f39318s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private WebChromeClient.CustomViewCallback f39319t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private FrameLayout f39320u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private u f39321v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f39322w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private InterfaceC3751v4 f39323x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private InterfaceC3734u4 f39324y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private InterfaceC3717t4 f39325z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f39302c = v.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f39303d = "IronSource";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f39304e = "We're sorry, some error occurred. we will investigate it";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f39313n = 50;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f39314o = 50;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f39315p = C3411b4.e.f36590b;
    private Object E = new Object();
    private boolean F = false;
    private final InterfaceC3805y7 X = Ib.U().i();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.a(1);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3687r8 f39327a;

        b(C3687r8 c3687r8) {
            this.f39327a = c3687r8;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.Q.c("controller html - failed to download - " + this.f39327a.b());
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f39329a;

        c(Context context) {
            this.f39329a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.e(this.f39329a);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f39331a;

        d(Context context) {
            this.f39331a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.f(this.f39331a);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3671q8.e f39333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f39334b;

        e(C3671q8.e eVar, String str) {
            this.f39333a = eVar;
            this.f39334b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC3700s4 interfaceC3700s4A;
            C3671q8.e eVar = this.f39333a;
            if ((eVar == C3671q8.e.RewardedVideo || eVar == C3671q8.e.Interstitial) && (interfaceC3700s4A = v.this.a(eVar)) != null) {
                interfaceC3700s4A.b(this.f39333a, this.f39334b);
            }
        }
    }

    class g implements zg {
        g() {
        }

        @Override // com.ironsource.zg
        public void a(String str, JSONObject jSONObject) {
            v.this.i(v.this.e(str, jSONObject.toString()));
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f39338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WebView f39339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f39340c;

        h(JSONObject jSONObject, WebView webView, String str) {
            this.f39338a = jSONObject;
            this.f39339b = webView;
            this.f39340c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.a(this.f39338a, this.f39339b);
            v.this.m("about:blank");
            v.this.m(this.f39340c);
        }
    }

    class i extends CountDownTimer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f39342a;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.Q.c(C3411b4.c.f36559j);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(long j10, long j11, int i10) {
            super(j10, j11);
            this.f39342a = i10;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.i(v.this.f39302c, "Loading Controller Timer Finish");
            int i10 = this.f39342a;
            if (i10 == 3) {
                v.this.b(new a());
            } else {
                v.this.a(i10 + 1);
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            Logger.i(v.this.f39302c, "Loading Controller Timer Tick " + j10);
        }
    }

    class j implements s {
        j() {
        }

        @Override // com.ironsource.sdk.controller.v.s
        public void a(String str, C3671q8.e eVar, V4 v42) {
            v.this.a(str, eVar, v42);
        }
    }

    class k implements s {
        k() {
        }

        @Override // com.ironsource.sdk.controller.v.s
        public void a(String str, C3671q8.e eVar, V4 v42) {
            v.this.a(str, eVar, v42);
        }
    }

    class l implements s {
        l() {
        }

        @Override // com.ironsource.sdk.controller.v.s
        public void a(String str, C3671q8.e eVar, V4 v42) {
            v.this.a(str, eVar, v42);
        }
    }

    class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3671q8.e f39348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ V4 f39349b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f39350c;

        m(C3671q8.e eVar, V4 v42, String str) {
            this.f39348a = eVar;
            this.f39349b = v42;
            this.f39350c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            V4 v42;
            C3671q8.e eVar = C3671q8.e.RewardedVideo;
            C3671q8.e eVar2 = this.f39348a;
            if ((eVar != eVar2 && C3671q8.e.Interstitial != eVar2 && C3671q8.e.Banner != eVar2) || (v42 = this.f39349b) == null || TextUtils.isEmpty(v42.h())) {
                return;
            }
            InterfaceC3700s4 interfaceC3700s4A = v.this.a(this.f39348a);
            Log.d(v.this.f39302c, "onAdProductInitFailed (message:" + this.f39350c + ")(" + this.f39348a + ")");
            if (interfaceC3700s4A != null) {
                interfaceC3700s4A.a(this.f39348a, this.f39349b.h(), this.f39350c);
            }
        }
    }

    class n implements Runnable {
        n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.a(1);
        }
    }

    private class o extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public View getVideoLoadingProgressView() {
            FrameLayout frameLayout = new FrameLayout(v.this.Z.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return frameLayout;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            Logger.i("MyApplication", consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId());
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebChromeClient(this);
            webView2.setWebViewClient(new q());
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            Logger.i("onCreateWindow", "onCreateWindow");
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            Logger.i("Test", "onHideCustomView");
            View view = v.this.f39317r;
            if (view == null) {
                return;
            }
            view.setVisibility(8);
            v vVar = v.this;
            vVar.f39318s.removeView(vVar.f39317r);
            v vVar2 = v.this;
            vVar2.f39317r = null;
            vVar2.f39318s.setVisibility(8);
            v.this.f39319t.onCustomViewHidden();
            v.this.Z.setVisibility(0);
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            Logger.i("Test", "onShowCustomView");
            v.this.Z.setVisibility(8);
            if (v.this.f39317r != null) {
                Logger.i("Test", "mCustomView != null");
                customViewCallback.onCustomViewHidden();
                return;
            }
            Logger.i("Test", "mCustomView == null");
            v.this.f39318s.addView(view);
            v vVar = v.this;
            vVar.f39317r = view;
            vVar.f39319t = customViewCallback;
            vVar.f39318s.setVisibility(0);
        }

        private o() {
        }
    }

    static class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        C3671q8.e f39354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f39355b;

        public p(C3671q8.e eVar, String str) {
            this.f39354a = eVar;
            this.f39355b = str;
        }

        String a() {
            return this.f39355b;
        }

        C3671q8.e b() {
            return this.f39354a;
        }
    }

    private class q extends WebViewClient {
        @Override // android.webkit.WebViewClient
        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Logger.e(v.this.f39302c, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Context contextP = v.this.p();
            contextP.startActivity(new OpenUrlActivity.e(new k.c()).a(str).b(false).a(contextP));
            return true;
        }

        private q() {
        }
    }

    public class r {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f39358a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f39359b;

            a(String str, String str2) {
                this.f39358a = str;
                this.f39359b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f39358a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(v.this.f39302c, "onRVShowFail(message:" + this.f39358a + ")");
                v.this.f39323x.b(this.f39359b, str);
            }
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f39361a;

            b(String str) {
                this.f39361a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(v.this.f39302c, "onInterstitialInitSuccess()");
                v.this.f39324y.a(C3671q8.e.Interstitial, this.f39361a, (Y0) null);
            }
        }

        class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f39363a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f39364b;

            c(String str, String str2) {
                this.f39363a = str;
                this.f39364b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f39363a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(v.this.f39302c, "onInterstitialInitFail(message:" + str + ")");
                v.this.f39324y.a(C3671q8.e.Interstitial, this.f39364b, str);
            }
        }

        class d implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC3700s4 f39366a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C3671q8.e f39367b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f39368c;

            d(InterfaceC3700s4 interfaceC3700s4, C3671q8.e eVar, String str) {
                this.f39366a = interfaceC3700s4;
                this.f39367b = eVar;
                this.f39368c = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f39366a.a(this.f39367b, this.f39368c);
            }
        }

        class e implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f39370a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ JSONObject f39371b;

            e(String str, JSONObject jSONObject) {
                this.f39370a = str;
                this.f39371b = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.f39324y.a(this.f39370a, this.f39371b);
            }
        }

        class f implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f39373a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f39374b;

            f(String str, String str2) {
                this.f39373a = str;
                this.f39374b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f39373a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                v.this.f39324y.a(this.f39374b, str);
            }
        }

        class g implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f39376a;

            g(String str) {
                this.f39376a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(v.this.f39302c, "onBannerInitSuccess()");
                v.this.f39325z.a(C3671q8.e.Banner, this.f39376a, (Y0) null);
            }
        }

        class h implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f39378a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f39379b;

            h(String str, String str2) {
                this.f39378a = str;
                this.f39379b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f39378a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(v.this.f39302c, "onBannerInitFail(message:" + str + ")");
                v.this.f39325z.a(C3671q8.e.Banner, this.f39379b, str);
            }
        }

        class i implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f39381a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C3517h8 f39382b;

            i(String str, C3517h8 c3517h8) {
                this.f39381a = str;
                this.f39382b = c3517h8;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(v.this.f39302c, "onBannerLoadSuccess()");
                v.this.f39325z.a(this.f39381a, this.f39382b);
            }
        }

        class j implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f39384a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f39385b;

            j(String str, String str2) {
                this.f39384a = str;
                this.f39385b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(v.this.f39302c, "onLoadBannerFail()");
                String str = this.f39384a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                v.this.f39325z.c(this.f39385b, str);
            }
        }

        class k implements Runnable {
            k() {
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.F();
            }
        }

        class l implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f39388a;

            l(String str) {
                this.f39388a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (new JSONObject(this.f39388a).has(f.b.f39139b)) {
                        v.this.T.a(f.a.a(this.f39388a));
                    } else {
                        v.this.U.a(Kb.a(this.f39388a));
                    }
                } catch (JSONException e10) {
                    C3633o4.d().a(e10);
                    Logger.e(v.this.f39302c, "failed to parse received message");
                    IronLog.INTERNAL.error(e10.toString());
                }
            }
        }

        class m implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C3671q8.e f39390a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f39391b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f39392c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ JSONObject f39393d;

            m(C3671q8.e eVar, String str, String str2, JSONObject jSONObject) {
                this.f39390a = eVar;
                this.f39391b = str;
                this.f39392c = str2;
                this.f39393d = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                InterfaceC3700s4 interfaceC3700s4A;
                C3671q8.e eVar = this.f39390a;
                if ((eVar == C3671q8.e.Interstitial || eVar == C3671q8.e.RewardedVideo || eVar == C3671q8.e.Banner) && (interfaceC3700s4A = v.this.a(eVar)) != null) {
                    interfaceC3700s4A.a(this.f39390a, this.f39391b, this.f39392c, this.f39393d);
                }
            }
        }

        class n implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f39395a;

            n(String str) {
                this.f39395a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logger.i(v.this.f39302c, "omidAPI(" + this.f39395a + ")");
                    v.this.H.a(new Yd(this.f39395a).toString(), r.this.new w());
                } catch (Exception e10) {
                    C3633o4.d().a(e10);
                    IronLog.INTERNAL.error(e10.toString());
                    Logger.i(v.this.f39302c, "omidAPI failed with exception " + e10.getMessage());
                }
            }
        }

        class o implements Runnable {
            o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.B();
            }
        }

        class p implements Runnable {
            p() {
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.Z.removeJavascriptInterface(C3411b4.f36504e);
            }
        }

        class q implements Runnable {
            q() {
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.Z.getSettings().setMixedContentMode(0);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$r, reason: collision with other inner class name */
        class RunnableC0461r implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f39400a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f39401b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Y0 f39402c;

            RunnableC0461r(int i10, String str, Y0 y02) {
                this.f39400a = i10;
                this.f39401b = str;
                this.f39402c = y02;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f39400a <= 0) {
                    v.this.f39323x.c(this.f39401b);
                } else {
                    Log.d(v.this.f39302c, "onRVInitSuccess()");
                    v.this.f39323x.a(C3671q8.e.RewardedVideo, this.f39401b, this.f39402c);
                }
            }
        }

        class s implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f39404a;

            s(String str) {
                this.f39404a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    v.this.M.a(new JSONObject(this.f39404a), r.this.new w());
                } catch (Exception e10) {
                    C3633o4.d().a(e10);
                    IronLog.INTERNAL.error(e10.toString());
                    Logger.i(v.this.f39302c, "fileSystemAPI failed with exception " + e10.getMessage());
                }
            }
        }

        class t implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f39406a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f39407b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f39408c;

            t(String str, String str2, int i10) {
                this.f39406a = str;
                this.f39407b = str2;
                this.f39408c = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f39406a.equalsIgnoreCase(C3671q8.e.RewardedVideo.toString())) {
                    v.this.f39323x.a(this.f39407b, this.f39408c);
                }
            }
        }

        class u implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f39410a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f39411b;

            u(String str, int i10) {
                this.f39410a = str;
                this.f39411b = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.f39324y.onInterstitialAdRewarded(this.f39410a, this.f39411b);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$v, reason: collision with other inner class name */
        class RunnableC0462v implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f39413a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f39414b;

            RunnableC0462v(String str, String str2) {
                this.f39413a = str;
                this.f39414b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f39413a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(v.this.f39302c, "onRVInitFail(message:" + str + ")");
                v.this.f39323x.a(C3671q8.e.RewardedVideo, this.f39414b, str);
            }
        }

        public r() {
        }

        @JavascriptInterface
        public void adClicked(String str) {
            Logger.i(v.this.f39302c, "adClicked(" + str + ")");
            Yd yd = new Yd(str);
            String strD = yd.d(C3411b4.i.f36666m);
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(yd);
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                return;
            }
            C3671q8.e eVarG = v.this.g(strD);
            InterfaceC3700s4 interfaceC3700s4A = v.this.a(eVarG);
            if (eVarG == null || interfaceC3700s4A == null) {
                return;
            }
            v.this.b(new d(interfaceC3700s4A, eVarG, strFetchDemandSourceId));
        }

        @JavascriptInterface
        public void adCredited(String str) {
            Log.d(v.this.f39303d, "adCredited(" + str + ")");
            Yd yd = new Yd(str);
            String strD = yd.d(C3411b4.i.f36662k);
            int i10 = strD != null ? Integer.parseInt(strD) : 0;
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(yd);
            String strD2 = yd.d(C3411b4.i.f36666m);
            if (TextUtils.isEmpty(strD2)) {
                Log.d(v.this.f39303d, "adCredited | product type is missing");
            }
            if (C3671q8.e.Interstitial.toString().equalsIgnoreCase(strD2)) {
                a(strFetchDemandSourceId, i10);
            } else if (v.this.r(strD2)) {
                v.this.b(new t(strD2, strFetchDemandSourceId, i10));
            }
        }

        @JavascriptInterface
        public void adUnitsReady(String str) {
            Logger.i(v.this.f39302c, "adUnitsReady(" + str + ")");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(new Yd(str));
            Y0 y02 = new Y0(str);
            if (!y02.g()) {
                v.this.a(str, false, C3411b4.c.f36567r, (String) null);
                return;
            }
            v.this.a(str, true, (String) null, (String) null);
            String strD = y02.d();
            if (C3671q8.e.RewardedVideo.toString().equalsIgnoreCase(strD) && v.this.r(strD)) {
                v.this.b(new RunnableC0461r(Integer.parseInt(y02.c()), strFetchDemandSourceId, y02));
            }
        }

        @JavascriptInterface
        public void adViewAPI(String str) {
            try {
                Logger.i(v.this.f39302c, "adViewAPI(" + str + ")");
                v.this.L.a(new Yd(str).toString(), new w());
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
                Logger.i(v.this.f39302c, "adViewAPI failed with exception " + e10.getMessage());
            }
        }

        @JavascriptInterface
        public void androidSandboxApi(final String str) {
            S7.f35745a.b(new Runnable() { // from class: com.ironsource.sdk.controller.l0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f39185a.b(str);
                }
            });
        }

        @JavascriptInterface
        public void bannerViewAPI(String str) {
            Logger.i(v.this.f39302c, "bannerViewAPI is not supported in this native version, only adview API");
        }

        @JavascriptInterface
        public void cleanAdInstance(String str) {
            C3671q8.e eVarG;
            try {
                Logger.i(v.this.f39302c, "cleanAdInstance(" + str + ")");
                Yd yd = new Yd(str);
                String strD = yd.d(C3411b4.i.f36666m);
                String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(yd);
                if (TextUtils.isEmpty(strFetchDemandSourceId) || (eVarG = v.this.g(strD)) == null) {
                    return;
                }
                v.this.G.b(eVarG, strFetchDemandSourceId);
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                v.this.a(str, false, e10.getMessage(), (String) null);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @JavascriptInterface
        public void clearLastUpdateTimeData(String str) {
            try {
                ArrayList<String> arrayListA = C3451da.e().a();
                Yd yd = new Yd(str);
                if (!arrayListA.isEmpty()) {
                    yd.b(C3411b4.i.f36689x0, arrayListA.toString());
                }
                v.this.a(yd.toString(), true, (String) null, (String) null);
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                v.this.a(str, false, e10.getMessage(), (String) null);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        void d(String str) {
            v.this.i(v.this.a(C3411b4.h.f36617e, str, (String) null, (String) null));
        }

        @JavascriptInterface
        public void deleteFile(String str) {
            try {
                Logger.i(v.this.f39302c, "deleteFile(" + str + ")");
                Yd yd = new Yd(str);
                String strD = yd.d("file");
                String strD2 = yd.d("path");
                if (strD2 != null && !TextUtils.isEmpty(strD)) {
                    C3823z8 c3823z8 = new C3823z8(IronSourceStorageUtils.buildAbsolutePathToDirInCache(v.this.A, strD2), strD);
                    IronSourceStorageUtils.ensurePathSafety(c3823z8, v.this.A);
                    if (!c3823z8.exists()) {
                        v.this.a(str, false, C3411b4.c.f36555f, "1");
                        return;
                    } else {
                        v.this.a(str, IronSourceStorageUtils.deleteFile(c3823z8), (String) null, (String) null);
                        return;
                    }
                }
                v.this.a(str, false, C3411b4.c.f36556g, "1");
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                v.this.a(str, false, e10.getMessage(), (String) null);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @JavascriptInterface
        public void deleteFolder(String str) {
            try {
                Logger.i(v.this.f39302c, "deleteFolder(" + str + ")");
                String strD = new Yd(str).d("path");
                if (strD == null) {
                    v.this.a(str, false, C3411b4.c.f36556g, "1");
                    return;
                }
                C3823z8 c3823z8 = new C3823z8(IronSourceStorageUtils.buildAbsolutePathToDirInCache(v.this.A, strD));
                IronSourceStorageUtils.ensurePathSafety(c3823z8, v.this.A);
                if (!c3823z8.exists()) {
                    v.this.a(str, false, C3411b4.c.f36554e, "1");
                } else {
                    v.this.a(str, IronSourceStorageUtils.deleteFolder(c3823z8.getPath()), (String) null, (String) null);
                }
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                v.this.a(str, false, e10.getMessage(), (String) null);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @JavascriptInterface
        public void destroyInlineStore(String str) {
            Logger.i(v.this.f39302c, "destroyInlineStore() called");
            try {
                a.AbstractC0750a abstractC0750aA = new com.unity3d.ironsourceads.internal.services.b().a(v.this.p(), EnumC3551j9.f37444b.a(new Yd(str).a(C3411b4.f.f36600e, EnumC3551j9.APP_ACTIVITY.b())));
                if (abstractC0750aA instanceof a.AbstractC0750a.C0751a) {
                    v.this.a(str, false, ((a.AbstractC0750a.C0751a) abstractC0750aA).b(), (String) null);
                } else {
                    v.this.a(str, true, (String) null, (String) null);
                }
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                v.this.a(str, false, e10.getLocalizedMessage(), (String) null);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @JavascriptInterface
        public void deviceDataAPI(String str) {
            try {
                Logger.i(v.this.f39302c, "deviceDataAPI(" + str + ")");
                v.this.K.a(new Yd(str).toString(), new w());
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
                Logger.i(v.this.f39302c, "deviceDataAPI failed with exception " + e10.getMessage());
            }
        }

        @JavascriptInterface
        public void displayWebView(String str) {
            Logger.i(v.this.f39302c, "displayWebView(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
            Yd yd = new Yd(str);
            boolean zBooleanValue = ((Boolean) yd.b("display")).booleanValue();
            String strD = yd.d(C3411b4.i.f36666m);
            boolean zC = yd.c(C3411b4.i.f36682u);
            String strD2 = yd.d("adViewId");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(yd);
            boolean zC2 = yd.c(C3411b4.i.f36693z0);
            if (!zBooleanValue) {
                v.this.a(u.Gone);
                v.this.n();
                return;
            }
            v.this.F = yd.c(C3411b4.i.f36684v);
            boolean zC3 = yd.c(C3411b4.i.f36690y);
            u uVarU = v.this.u();
            u uVar = u.Display;
            if (uVarU == uVar) {
                Logger.i(v.this.f39302c, "State: " + v.this.f39321v);
                return;
            }
            v.this.a(uVar);
            Logger.i(v.this.f39302c, "State: " + v.this.f39321v);
            Context contextP = v.this.p();
            String strS = v.this.s();
            int iK = v.this.X.K(contextP);
            if (zC) {
                com.ironsource.sdk.controller.h hVar = new com.ironsource.sdk.controller.h(contextP);
                hVar.addView(v.this.f39320u);
                hVar.a(v.this);
                return;
            }
            Intent intent = zC3 ? new Intent(contextP, (Class<?>) InterstitialActivity.class) : new Intent(contextP, (Class<?>) ControllerActivity.class);
            C3671q8.e eVar = C3671q8.e.RewardedVideo;
            if (eVar.toString().equalsIgnoreCase(strD)) {
                if ("application".equals(strS)) {
                    strS = SDKUtils.translateRequestedOrientation(v.this.X.N(contextP));
                }
                intent.putExtra(C3411b4.i.f36666m, eVar.toString());
                v.this.D.a(eVar.ordinal());
                v.this.D.f(strFetchDemandSourceId);
                if (v.this.r(eVar.toString())) {
                    v.this.f39323x.c(eVar, strFetchDemandSourceId);
                }
            } else {
                C3671q8.e eVar2 = C3671q8.e.Interstitial;
                if (eVar2.toString().equalsIgnoreCase(strD)) {
                    if ("application".equals(strS)) {
                        strS = SDKUtils.translateRequestedOrientation(v.this.X.N(contextP));
                    }
                    intent.putExtra(C3411b4.i.f36666m, eVar2.toString());
                }
            }
            if (strD2 != null) {
                intent.putExtra("adViewId", strD2);
            }
            intent.putExtra(C3411b4.i.f36693z0, zC2);
            intent.setFlags(536870912);
            intent.putExtra(C3411b4.i.f36684v, v.this.F);
            intent.putExtra(C3411b4.i.A, strS);
            intent.putExtra(C3411b4.i.B, iK);
            v vVar = v.this;
            vVar.f39309j = new p(vVar.g(strD), strFetchDemandSourceId);
            contextP.startActivity(intent);
        }

        @JavascriptInterface
        public void dsSharedSignalsAPI(String str) {
            try {
                Logger.i(v.this.f39302c, "dsSharedSignalsAPI(" + str + ")");
                v.this.O.a(new Yd(str).toString(), new w());
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
                Logger.i(v.this.f39302c, "dsSharedSignalsAPI failed with exception " + e10.getMessage());
            }
        }

        @JavascriptInterface
        public void fileSystemAPI(String str) {
            Logger.i(v.this.f39302c, "fileSystemAPI(" + str + ")");
            v.this.a(new s(str));
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x005f  */
        @android.webkit.JavascriptInterface
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void getApplicationInfo(java.lang.String r5) {
            /*
                r4 = this;
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                java.lang.String r0 = com.ironsource.sdk.controller.v.B(r0)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "getApplicationInfo("
                r1.append(r2)
                r1.append(r5)
                java.lang.String r2 = ")"
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                com.ironsource.sdk.utils.Logger.i(r0, r1)
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                java.lang.String r0 = com.ironsource.sdk.controller.v.f0(r0, r5)
                com.ironsource.sdk.controller.v r1 = com.ironsource.sdk.controller.v.this
                java.lang.String r1 = com.ironsource.sdk.controller.v.d0(r1, r5)
                com.ironsource.Yd r2 = new com.ironsource.Yd
                r2.<init>(r5)
                java.lang.String r5 = "productType"
                java.lang.String r5 = r2.d(r5)
                java.lang.String r2 = com.ironsource.sdk.utils.SDKUtils.fetchDemandSourceId(r2)
                com.ironsource.sdk.controller.v r3 = com.ironsource.sdk.controller.v.this
                java.lang.Object[] r5 = com.ironsource.sdk.controller.v.j0(r3, r5, r2)
                r2 = 0
                r2 = r5[r2]
                java.lang.String r2 = (java.lang.String) r2
                r3 = 1
                r5 = r5[r3]
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L58
                boolean r5 = android.text.TextUtils.isEmpty(r1)
                if (r5 != 0) goto L5f
                r0 = r1
                goto L60
            L58:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L5f
                goto L60
            L5f:
                r0 = 0
            L60:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L75
                com.ironsource.sdk.controller.v r5 = com.ironsource.sdk.controller.v.this
                java.lang.String r1 = "onGetApplicationInfoSuccess"
                java.lang.String r3 = "onGetApplicationInfoFail"
                java.lang.String r5 = com.ironsource.sdk.controller.v.Y(r5, r0, r2, r1, r3)
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                com.ironsource.sdk.controller.v.l0(r0, r5)
            L75:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.v.r.getApplicationInfo(java.lang.String):void");
        }

        @JavascriptInterface
        public void getCachedFilesMap(String str) {
            Logger.i(v.this.f39302c, "getCachedFilesMap(" + str + ")");
            String strE = v.this.e(str);
            if (TextUtils.isEmpty(strE)) {
                return;
            }
            Yd yd = new Yd(str);
            if (!yd.a("path")) {
                v.this.a(str, false, C3411b4.c.f36568s, (String) null);
                return;
            }
            String str2 = (String) yd.b("path");
            if (!IronSourceStorageUtils.isPathExist(v.this.A, str2)) {
                v.this.a(str, false, C3411b4.c.f36569t, (String) null);
                return;
            }
            v.this.i(v.this.a(strE, IronSourceStorageUtils.getCachedFilesMap(v.this.A, str2), C3411b4.h.f36632s, C3411b4.h.f36631r));
        }

        @JavascriptInterface
        public void getConnectivityInfo(String str) {
            String strE;
            Logger.i(v.this.f39302c, "getConnectivityInfo(" + str + ")");
            Yd yd = new Yd(str);
            String strD = yd.d(v.f39297g0);
            String strD2 = yd.d(v.f39298h0);
            JSONObject jSONObject = new JSONObject();
            v vVar = v.this;
            V3 v32 = vVar.R;
            if (v32 != null) {
                jSONObject = v32.a(vVar.Z.getContext());
            }
            if (jSONObject.length() > 0) {
                strE = v.this.e(strD, jSONObject.toString());
            } else {
                strE = v.this.e(strD2, v.this.a("errMsg", C3411b4.c.A, null, null, null, null, null, null, null, false));
            }
            v.this.i(strE);
        }

        @JavascriptInterface
        public void getControllerConfig(String str) {
            Logger.i(v.this.f39302c, "getControllerConfig(" + str + ")");
            String strD = new Yd(str).d(v.f39297g0);
            if (TextUtils.isEmpty(strD)) {
                return;
            }
            JSONObject controllerConfigAsJSONObject = SDKUtils.getControllerConfigAsJSONObject();
            c(controllerConfigAsJSONObject);
            v.this.i(v.this.e(strD, controllerConfigAsJSONObject.toString()));
        }

        @JavascriptInterface
        public void getDemandSourceState(String str) {
            String strD;
            Logger.i(v.this.f39302c, "getMediationState(" + str + ")");
            Yd yd = new Yd(str);
            String strD2 = yd.d("demandSourceName");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(yd);
            String strD3 = yd.d(C3411b4.i.f36666m);
            if (strD3 == null || strD2 == null) {
                return;
            }
            try {
                C3671q8.e productType = SDKUtils.getProductType(strD3);
                if (productType != null) {
                    V4 v4A = v.this.G.a(productType, strFetchDemandSourceId);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C3411b4.i.f36666m, strD3);
                    jSONObject.put("demandSourceName", strD2);
                    jSONObject.put("demandSourceId", strFetchDemandSourceId);
                    if (v4A == null || v4A.a(-1)) {
                        strD = v.this.d(str);
                    } else {
                        strD = v.this.e(str);
                        jSONObject.put("state", v4A.j());
                    }
                    a(strD, jSONObject.toString());
                }
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                v.this.a(str, false, e10.getMessage(), (String) null);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0056  */
        @android.webkit.JavascriptInterface
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void getDeviceStatus(java.lang.String r5) {
            /*
                r4 = this;
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                java.lang.String r0 = com.ironsource.sdk.controller.v.B(r0)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "getDeviceStatus("
                r1.append(r2)
                r1.append(r5)
                java.lang.String r2 = ")"
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                com.ironsource.sdk.utils.Logger.i(r0, r1)
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                java.lang.String r0 = com.ironsource.sdk.controller.v.f0(r0, r5)
                com.ironsource.sdk.controller.v r1 = com.ironsource.sdk.controller.v.this
                java.lang.String r5 = com.ironsource.sdk.controller.v.d0(r1, r5)
                com.ironsource.sdk.controller.v r1 = com.ironsource.sdk.controller.v.this
                com.ironsource.ga r2 = r1.Z
                android.content.Context r2 = r2.getContext()
                java.lang.Object[] r1 = com.ironsource.sdk.controller.v.e0(r1, r2)
                r2 = 0
                r2 = r1[r2]
                java.lang.String r2 = (java.lang.String) r2
                r3 = 1
                r1 = r1[r3]
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 == 0) goto L4f
                boolean r0 = android.text.TextUtils.isEmpty(r5)
                if (r0 != 0) goto L56
                r0 = r5
                goto L57
            L4f:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L56
                goto L57
            L56:
                r0 = 0
            L57:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L6c
                com.ironsource.sdk.controller.v r5 = com.ironsource.sdk.controller.v.this
                java.lang.String r1 = "onGetDeviceStatusSuccess"
                java.lang.String r3 = "onGetDeviceStatusFail"
                java.lang.String r5 = com.ironsource.sdk.controller.v.Y(r5, r0, r2, r1, r3)
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.v.this
                com.ironsource.sdk.controller.v.l0(r0, r5)
            L6c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.v.r.getDeviceStatus(java.lang.String):void");
        }

        @JavascriptInterface
        public void getDeviceVolume(String str) {
            Logger.i(v.this.f39302c, "getDeviceVolume(" + str + ")");
            try {
                Context context = v.this.Z.getContext();
                float fA = Z4.b(context).a(context);
                Yd yd = new Yd(str);
                yd.b(C3411b4.j.P, String.valueOf(fA));
                v.this.a(yd.toString(), true, (String) null, (String) null);
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @JavascriptInterface
        public void getInitSummery(String str) {
            Logger.i(v.this.f39302c, "getInitSummery(" + str + ")");
            Yd yd = new Yd(str);
            yd.a(C3411b4.j.f36731s0, v.this.S);
            v.this.a(yd.toString(), true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void getOrientation(String str) {
            C3789x8.a(Xd.f36106z, new C3704s8().a(D5.f34592y, str).a());
            String strE = v.this.e(str);
            String string = SDKUtils.getOrientation(v.this.Z.getContext()).toString();
            if (TextUtils.isEmpty(strE)) {
                return;
            }
            v.this.i(v.this.a(strE, string, C3411b4.h.X, C3411b4.h.Y));
        }

        @JavascriptInterface
        public void getUserData(String str) {
            Logger.i(v.this.f39302c, "getUserData(" + str + ")");
            Yd yd = new Yd(str);
            if (!yd.a("key")) {
                v.this.a(str, false, C3411b4.c.F, (String) null);
                return;
            }
            String strE = v.this.e(str);
            String strD = yd.d("key");
            v.this.i(v.this.e(strE, v.this.a(strD, C3451da.e().a(strD), null, null, null, null, null, null, null, false)));
        }

        @JavascriptInterface
        public void iabTokenAPI(String str) {
            try {
                Logger.i(v.this.f39302c, "iabTokenAPI(" + str + ")");
                v.this.J.a(new Yd(str).toString(), new w());
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
                Logger.i(v.this.f39302c, "iabTokenAPI failed with exception " + e10.getMessage());
            }
        }

        @JavascriptInterface
        public void initController(String str) {
            Logger.i(v.this.f39302c, "initController(" + str + ")");
            Yd yd = new Yd(str);
            CountDownTimer countDownTimer = v.this.f39312m;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                v.this.f39312m = null;
            }
            if (yd.a(C3411b4.i.f36674q)) {
                String strD = yd.d(C3411b4.i.f36674q);
                if (C3411b4.i.f36678s.equalsIgnoreCase(strD)) {
                    v vVar = v.this;
                    vVar.f39308i = true;
                    vVar.Q.d();
                } else {
                    if (C3411b4.i.f36676r.equalsIgnoreCase(strD)) {
                        v.this.Q.c();
                        return;
                    }
                    if (!C3411b4.i.f36680t.equalsIgnoreCase(strD)) {
                        Logger.i(v.this.f39302c, "No STAGE mentioned! should not get here!");
                        return;
                    }
                    String strD2 = yd.d("errMsg");
                    v.this.Q.c("controller js failed to initialize : " + strD2);
                }
            }
        }

        @JavascriptInterface
        public void omidAPI(String str) {
            v.this.c(new n(str));
        }

        @JavascriptInterface
        public void onAdWindowsClosed(String str) {
            Logger.i(v.this.f39302c, "onAdWindowsClosed(" + str + ")");
            v.this.D.a();
            v.this.D.f(null);
            v.this.f39309j = null;
            Yd yd = new Yd(str);
            String strD = yd.d(C3411b4.i.f36666m);
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(yd);
            C3671q8.e eVarG = v.this.g(strD);
            Log.d(v.this.f39303d, "onAdClosed() with type " + eVarG);
            if (v.this.r(strD)) {
                v.this.a(eVarG, strFetchDemandSourceId);
            }
        }

        @JavascriptInterface
        public void onCleanUpNonDisplayBannersSuccess(String str) {
            Logger.i(v.this.f39302c, "onCleanUpNonDisplayBannersSuccess() value=" + str);
        }

        @JavascriptInterface
        public void onGetApplicationInfoFail(String str) {
            Logger.i(v.this.f39302c, "onGetApplicationInfoFail(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetApplicationInfoSuccess(String str) {
            Logger.i(v.this.f39302c, "onGetApplicationInfoSuccess(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapFail(String str) {
            Logger.i(v.this.f39302c, "onGetCachedFilesMapFail(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapSuccess(String str) {
            Logger.i(v.this.f39302c, "onGetCachedFilesMapSuccess(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetDeviceStatusFail(String str) {
            Logger.i(v.this.f39302c, "onGetDeviceStatusFail(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetDeviceStatusSuccess(String str) {
            Logger.i(v.this.f39302c, "onGetDeviceStatusSuccess(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onInitBannerFail(String str) {
            Logger.i(v.this.f39302c, "onInitBannerFail(" + str + ")");
            Yd yd = new Yd(str);
            String strD = yd.d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(yd);
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                Logger.i(v.this.f39302c, "onInitBannerFail failed with no demand source");
                return;
            }
            W4 w42 = v.this.G;
            C3671q8.e eVar = C3671q8.e.Banner;
            V4 v4A = w42.a(eVar, strFetchDemandSourceId);
            if (v4A != null) {
                v4A.b(3);
            }
            if (v.this.r(eVar.toString())) {
                v.this.b(new h(strD, strFetchDemandSourceId));
            }
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onInitBannerSuccess(String str) {
            Logger.i(v.this.f39302c, "onInitBannerSuccess()");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(new Yd(str));
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                Logger.i(v.this.f39302c, "onInitBannerSuccess failed with no demand source");
            } else if (v.this.r(C3671q8.e.Banner.toString())) {
                v.this.b(new g(strFetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onInitInterstitialFail(String str) {
            Logger.i(v.this.f39302c, "onInitInterstitialFail(" + str + ")");
            Yd yd = new Yd(str);
            String strD = yd.d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(yd);
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                Logger.i(v.this.f39302c, "onInitInterstitialSuccess failed with no demand source");
                return;
            }
            W4 w42 = v.this.G;
            C3671q8.e eVar = C3671q8.e.Interstitial;
            V4 v4A = w42.a(eVar, strFetchDemandSourceId);
            if (v4A != null) {
                v4A.b(3);
            }
            if (v.this.r(eVar.toString())) {
                v.this.b(new c(strD, strFetchDemandSourceId));
            }
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onInitInterstitialSuccess(String str) {
            Logger.i(v.this.f39302c, "onInitInterstitialSuccess()");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(new Yd(str));
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                Logger.i(v.this.f39302c, "onInitInterstitialSuccess failed with no demand source");
            } else if (v.this.r(C3671q8.e.Interstitial.toString())) {
                v.this.b(new b(strFetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onInitRewardedVideoFail(String str) {
            Logger.i(v.this.f39302c, "onInitRewardedVideoFail(" + str + ")");
            Yd yd = new Yd(str);
            String strD = yd.d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(yd);
            W4 w42 = v.this.G;
            C3671q8.e eVar = C3671q8.e.RewardedVideo;
            V4 v4A = w42.a(eVar, strFetchDemandSourceId);
            if (v4A != null) {
                v4A.b(3);
            }
            if (v.this.r(eVar.toString())) {
                v.this.b(new RunnableC0462v(strD, strFetchDemandSourceId));
            }
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onLoadBannerFail(String str) {
            Logger.i(v.this.f39302c, "onLoadBannerFail()");
            Yd yd = new Yd(str);
            String strD = yd.d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(yd);
            v.this.a(str, true, (String) null, (String) null);
            if (!TextUtils.isEmpty(strFetchDemandSourceId) && v.this.r(C3671q8.e.Banner.toString())) {
                v.this.b(new j(strD, strFetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onLoadBannerSuccess(String str) {
            Logger.i(v.this.f39302c, "onLoadBannerSuccess()");
            Yd yd = new Yd(str);
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(yd);
            String strD = yd.d("adViewId");
            v.this.a(str, true, (String) null, (String) null);
            H8 h8A = C3620n8.a().a(strD);
            if (h8A == null) {
                v.this.f39325z.c(strFetchDemandSourceId, "not found view for the current adViewId= " + strD);
                return;
            }
            if (h8A instanceof C3517h8) {
                C3517h8 c3517h8 = (C3517h8) h8A;
                if (v.this.r(C3671q8.e.Banner.toString())) {
                    v.this.b(new i(strFetchDemandSourceId, c3517h8));
                }
            }
        }

        @JavascriptInterface
        public void onLoadInterstitialFail(String str) {
            Logger.i(v.this.f39302c, "onLoadInterstitialFail(" + str + ")");
            Yd yd = new Yd(str);
            String strD = yd.d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(yd);
            v.this.a(str, true, (String) null, (String) null);
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                return;
            }
            a(strFetchDemandSourceId, false);
            if (v.this.r(C3671q8.e.Interstitial.toString())) {
                v.this.b(new f(strD, strFetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onLoadInterstitialSuccess(String str) {
            Logger.i(v.this.f39302c, "onLoadInterstitialSuccess(" + str + ")");
            Yd yd = new Yd(str);
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(yd);
            JSONObject jSONObjectA = yd.a();
            a(strFetchDemandSourceId, true);
            v.this.a(str, true, (String) null, (String) null);
            if (v.this.r(C3671q8.e.Interstitial.toString())) {
                v.this.b(new e(strFetchDemandSourceId, jSONObjectA));
            }
        }

        @JavascriptInterface
        public void onReceivedMessage(String str) {
            Logger.i(v.this.f39302c, "onReceivedMessage(" + str + ")");
            S7.f35745a.b(new l(str));
        }

        @JavascriptInterface
        public void onShowInterstitialFail(String str) {
            Logger.i(v.this.f39302c, "onShowInterstitialFail(" + str + ")");
            Yd yd = new Yd(str);
            final String strD = yd.d("errMsg");
            final String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(yd);
            v.this.a(str, true, (String) null, (String) null);
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                return;
            }
            final boolean zR = v.this.r(C3671q8.e.Interstitial.toString());
            v.this.b(new Runnable() { // from class: com.ironsource.sdk.controller.m0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f39193a.a(zR, strD, strFetchDemandSourceId);
                }
            });
        }

        @JavascriptInterface
        public void onShowInterstitialSuccess(String str) {
            Logger.i(v.this.f39302c, "onShowInterstitialSuccess(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
            final String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(new Yd(str));
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                Logger.i(v.this.f39302c, "onShowInterstitialSuccess called with no demand");
                return;
            }
            Z0 z02 = v.this.D;
            C3671q8.e eVar = C3671q8.e.Interstitial;
            z02.a(eVar.ordinal());
            v.this.D.f(strFetchDemandSourceId);
            final boolean zR = v.this.r(eVar.toString());
            v.this.b(new Runnable() { // from class: com.ironsource.sdk.controller.k0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f39182a.a(zR, strFetchDemandSourceId);
                }
            });
        }

        @JavascriptInterface
        public void onShowRewardedVideoFail(String str) {
            Logger.i(v.this.f39302c, "onShowRewardedVideoFail(" + str + ")");
            Yd yd = new Yd(str);
            String strD = yd.d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(yd);
            if (v.this.r(C3671q8.e.RewardedVideo.toString())) {
                v.this.b(new a(strD, strFetchDemandSourceId));
            }
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onShowRewardedVideoSuccess(String str) {
            Logger.i(v.this.f39302c, "onShowRewardedVideoSuccess(" + str + ")");
            v.this.a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onVideoStatusChanged(String str) {
            Log.d(v.this.f39302c, "onVideoStatusChanged(" + str + ")");
            Yd yd = new Yd(str);
            String strD = yd.d(C3411b4.i.f36666m);
            if (v.this.C == null || TextUtils.isEmpty(strD)) {
                return;
            }
            String strD2 = yd.d("status");
            if (C3411b4.i.f36649d0.equalsIgnoreCase(strD2)) {
                v.this.C.onVideoStarted();
                return;
            }
            if (C3411b4.i.f36651e0.equalsIgnoreCase(strD2)) {
                v.this.C.onVideoPaused();
                return;
            }
            if (C3411b4.i.f36653f0.equalsIgnoreCase(strD2)) {
                v.this.C.onVideoResumed();
                return;
            }
            if (C3411b4.i.f36655g0.equalsIgnoreCase(strD2)) {
                v.this.C.onVideoEnded();
                return;
            }
            if (C3411b4.i.f36657h0.equalsIgnoreCase(strD2)) {
                v.this.C.onVideoStopped();
                return;
            }
            Logger.i(v.this.f39302c, "onVideoStatusChanged: unknown status: " + strD2);
        }

        @JavascriptInterface
        public void openInlineStore(String str) {
            try {
                Logger.i(v.this.f39302c, "openInlineStore(" + str + ")");
                Yd yd = new Yd(str);
                a.AbstractC0750a abstractC0750aA = new com.unity3d.ironsourceads.internal.services.b().a(v.this.p(), new C3518h9(yd.d("url"), yd.d(C3411b4.f.f36598c), EnumC3551j9.f37444b.a(yd.a(C3411b4.f.f36600e, EnumC3551j9.APP_ACTIVITY.b())), (!yd.a(C3411b4.f.f36599d) || yd.e(C3411b4.f.f36599d)) ? null : (JSONObject) yd.b(C3411b4.f.f36599d)));
                if (abstractC0750aA instanceof a.AbstractC0750a.C0751a) {
                    v.this.a(str, false, ((a.AbstractC0750a.C0751a) abstractC0750aA).b(), (String) null);
                } else {
                    v.this.a(str, true, (String) null, (String) null);
                }
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                v.this.a(str, false, e10.getLocalizedMessage(), (String) null);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @JavascriptInterface
        public void openUrl(String str) {
            try {
                Logger.i(v.this.f39302c, "openUrl(" + str + ")");
                Yd yd = new Yd(str);
                p.c cVarA = new p.a(yd.d("method"), new Pc(v.this.F, 805306368)).a(yd.c(C3411b4.i.L0) ? v.this.Z.getContext() : v.this.p(), new Oc(yd.d("url"), yd.d("package_name")));
                if (cVarA instanceof p.c.a) {
                    v.this.a(str, false, ((p.c.a) cVarA).b(), (String) null);
                } else {
                    v.this.a(str, true, (String) null, (String) null);
                }
            } catch (Exception e10) {
                v.this.a(str, false, e10.getLocalizedMessage(), (String) null);
            }
        }

        @JavascriptInterface
        public void pauseControllerWebview() {
            v.this.c(new o());
        }

        @JavascriptInterface
        public void permissionsAPI(String str) {
            try {
                Logger.i(v.this.f39302c, "permissionsAPI(" + str + ")");
                v.this.I.a(new Yd(str).toString(), new w());
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
                Logger.i(v.this.f39302c, "permissionsAPI failed with exception " + e10.getMessage());
            }
        }

        @JavascriptInterface
        public void postAdEventNotification(String str) {
            try {
                Logger.i(v.this.f39302c, "postAdEventNotification(" + str + ")");
                Yd yd = new Yd(str);
                String strD = yd.d(C3411b4.i.f36661j0);
                if (TextUtils.isEmpty(strD)) {
                    v.this.a(str, false, C3411b4.c.f36572w, (String) null);
                    return;
                }
                String strD2 = yd.d(C3411b4.i.f36663k0);
                String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(yd);
                String str2 = !TextUtils.isEmpty(strFetchDemandSourceId) ? strFetchDemandSourceId : strD2;
                JSONObject jSONObject = (JSONObject) yd.b(C3411b4.i.f36665l0);
                String strD3 = yd.d(C3411b4.i.f36666m);
                C3671q8.e eVarG = v.this.g(strD3);
                if (!v.this.r(strD3)) {
                    v.this.a(str, false, C3411b4.c.f36571v, (String) null);
                    return;
                }
                String strE = v.this.e(str);
                if (!TextUtils.isEmpty(strE)) {
                    v.this.i(v.this.a(strE, v.this.a(C3411b4.i.f36666m, strD3, C3411b4.i.f36661j0, strD, "demandSourceName", strD2, "demandSourceId", str2, null, false), C3411b4.h.f36614c0, C3411b4.h.f36616d0));
                }
                v.this.b(new m(eVarG, str2, strD, jSONObject));
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @JavascriptInterface
        public void removeCloseEventHandler(String str) {
            Logger.i(v.this.f39302c, "removeCloseEventHandler(" + str + ")");
            CountDownTimer countDownTimer = v.this.f39311l;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            v.this.f39310k = true;
        }

        @JavascriptInterface
        public void removeMessagingInterface(String str) {
            v.this.c(new p());
        }

        @JavascriptInterface
        public void requestToDestroyBanner(String str) {
            Logger.i(v.this.f39302c, "onCleanUpNonDisplayBannersFail() value=" + str);
        }

        @JavascriptInterface
        public void resumeControllerWebview() {
            v.this.c(new k());
        }

        @JavascriptInterface
        public void saveFile(String str) {
            try {
                Logger.i(v.this.f39302c, "saveFile(" + str + ")");
                Yd yd = new Yd(str);
                String strD = yd.d("path");
                String strD2 = yd.d("file");
                if (TextUtils.isEmpty(strD2)) {
                    v.this.a(str, false, C3411b4.c.f36556g, "1");
                    return;
                }
                C3823z8 c3823z8 = new C3823z8(IronSourceStorageUtils.buildAbsolutePathToDirInCache(v.this.A, strD), SDKUtils.getFileName(strD2));
                IronSourceStorageUtils.ensurePathSafety(c3823z8, v.this.A);
                v vVar = v.this;
                if (vVar.X.a(vVar.A) <= 0) {
                    v.this.a(str, false, C3445d4.A, (String) null);
                    return;
                }
                if (c3823z8.exists()) {
                    v.this.a(str, false, C3445d4.f36924z, (String) null);
                    return;
                }
                if (!X3.h(v.this.Z.getContext())) {
                    v.this.a(str, false, C3445d4.C, (String) null);
                    return;
                }
                v.this.a(str, true, (String) null, (String) null);
                v.this.f39307h.a(c3823z8, strD2, yd.a("connectionTimeout", 0), yd.a("readTimeout", 0));
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                v.this.a(str, false, e10.getMessage(), (String) null);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @JavascriptInterface
        public void setBackButtonState(String str) {
            Logger.i(v.this.f39302c, "setBackButtonState(" + str + ")");
            C3451da.e().c(new Yd(str).d("state"));
        }

        @JavascriptInterface
        public void setForceClose(String str) {
            Logger.i(v.this.f39302c, "setForceClose(" + str + ")");
            Yd yd = new Yd(str);
            String strD = yd.d("width");
            String strD2 = yd.d("height");
            v.this.f39313n = Integer.parseInt(strD);
            v.this.f39314o = Integer.parseInt(strD2);
            v.this.f39315p = yd.d(C3411b4.i.L);
        }

        @JavascriptInterface
        public void setMixedContentAlwaysAllow(String str) {
            Logger.i(v.this.f39302c, "setMixedContentAlwaysAllow(" + str + ")");
            v.this.c(new q());
        }

        @JavascriptInterface
        public void setOrientation(String str) {
            try {
                Logger.i(v.this.f39302c, "setOrientation(" + str + ")");
                String strD = new Yd(str).d("orientation");
                v.this.o(strD);
                v vVar = v.this;
                if (vVar.f39300a0 != null) {
                    v.this.f39300a0.onOrientationChanged(strD, vVar.X.K(vVar.Z.getContext()));
                }
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @JavascriptInterface
        public void setStoreSearchKeys(String str) {
            Logger.i(v.this.f39302c, "setStoreSearchKeys(" + str + ")");
            C3451da.e().e(str);
        }

        @JavascriptInterface
        public void setUserData(String str) {
            Logger.i(v.this.f39302c, "setUserData(" + str + ")");
            Yd yd = new Yd(str);
            if (!yd.a("key")) {
                v.this.a(str, false, C3411b4.c.F, (String) null);
                return;
            }
            if (!yd.a("value")) {
                v.this.a(str, false, C3411b4.c.G, (String) null);
                return;
            }
            String strD = yd.d("key");
            String strD2 = yd.d("value");
            C3451da.e().a(strD, strD2);
            v.this.i(v.this.e(v.this.e(str), v.this.a(strD, strD2, null, null, null, null, null, null, null, false)));
        }

        @JavascriptInterface
        public void setWebviewBackgroundColor(String str) {
            Logger.i(v.this.f39302c, "setWebviewBackgroundColor(" + str + ")");
            v.this.q(str);
        }

        @JavascriptInterface
        public void stillAlive(String str) {
            Logger.i(v.this.f39302c, "stillAlive(" + str + ")");
            v.this.f39301b.a();
        }

        private void a(JSONObject jSONObject) {
            try {
                jSONObject.put("controllerSourceData", v.this.B.f());
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                Logger.d(v.this.f39302c, "Unable to add controller source data into controllerConfig");
            }
        }

        private void b(JSONObject jSONObject) {
            try {
                FeaturesManager featuresManager = FeaturesManager.getInstance();
                if (featuresManager.a().isEmpty()) {
                    return;
                }
                jSONObject.put(C3411b4.a.f36531h, new JSONArray((Collection) featuresManager.a()));
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                C3789x8.a(Xd.f36096p, new C3704s8().a(D5.A, e10.getMessage()).a());
                Logger.d(v.this.f39302c, "getControllerConfig Error while adding supported features data from FeaturesManager");
            }
        }

        private void c(JSONObject jSONObject) {
            b(jSONObject);
            a(jSONObject, SDKUtils.getTesterParameters());
            if (v.this.W) {
                return;
            }
            a(jSONObject);
        }

        public class w implements InterfaceC3622na {
            public w() {
            }

            @Override // com.ironsource.InterfaceC3622na
            public void a(boolean z10, @NotNull String str, @NotNull String str2) {
                Yd yd = new Yd();
                yd.b(z10 ? v.f39297g0 : v.f39298h0, str);
                yd.b("data", str2);
                v.this.a(yd.toString(), z10, (String) null, (String) null);
            }

            @Override // com.ironsource.InterfaceC3622na
            public void a(boolean z10, @NotNull String str, Yd yd) {
                yd.b(z10 ? v.f39297g0 : v.f39298h0, str);
                v.this.a(yd.toString(), z10, (String) null, (String) null);
            }

            @Override // com.ironsource.InterfaceC3622na
            public void a(boolean z10, @NotNull String str, JSONObject jSONObject) {
                try {
                    jSONObject.put(z10 ? v.f39297g0 : v.f39298h0, str);
                    v.this.a(jSONObject.toString(), z10, (String) null, (String) null);
                } catch (JSONException e10) {
                    C3633o4.d().a(e10);
                    IronLog.INTERNAL.error(e10.toString());
                }
            }
        }

        private void a(JSONObject jSONObject, String str) {
            if (a(str)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str);
                    jSONObject.putOpt("testerABGroup", jSONObject2.get("testerABGroup"));
                    jSONObject.putOpt("testFriendlyName", jSONObject2.get("testFriendlyName"));
                } catch (JSONException e10) {
                    C3633o4.d().a(e10);
                    Logger.d(v.this.f39302c, "getControllerConfig Error while parsing Tester AB Group parameters");
                }
            }
        }

        void c(String str) {
            v.this.i(v.this.a(C3411b4.h.f36615d, str, (String) null, (String) null));
        }

        boolean a(String str) {
            if (TextUtils.isEmpty(str) || str.contains("-1")) {
                return false;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.getString("testerABGroup").isEmpty()) {
                    return false;
                }
                return !jSONObject.getString("testFriendlyName").isEmpty();
            } catch (JSONException e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(String str) {
            try {
                InterfaceC3714t1 interfaceC3714t1A = InterfaceC3714t1.a(str);
                v vVar = v.this;
                C3680r1.a aVarA = vVar.N.a(vVar.Z.getContext(), interfaceC3714t1A);
                v.this.i(v.this.e(aVarA.f(), aVarA.i().toString()));
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        private void a(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            v.this.i(v.this.e(str, str2));
        }

        private void a(String str, int i10) {
            V4 v4A;
            v vVar = v.this;
            C3671q8.e eVar = C3671q8.e.Interstitial;
            if (vVar.r(eVar.toString()) && (v4A = v.this.G.a(eVar, str)) != null && v4A.k()) {
                v.this.b(new u(str, i10));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(boolean z10, String str) {
            if (z10) {
                v.this.f39324y.c(C3671q8.e.Interstitial, str);
                v.this.f39324y.b(str);
            }
            a(str, false);
        }

        private void a(String str, boolean z10) {
            V4 v4A = v.this.G.a(C3671q8.e.Interstitial, str);
            if (v4A != null) {
                v4A.a(z10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(boolean z10, String str, String str2) {
            if (z10) {
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                v.this.f39324y.d(str2, str);
            }
            a(str2, false);
        }
    }

    private interface s {
        void a(String str, C3671q8.e eVar, V4 v42);
    }

    static class t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f39417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f39418b;

        t() {
        }
    }

    public enum u {
        Display,
        Gone
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$v, reason: collision with other inner class name */
    private class C0463v extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            Logger.i("onPageFinished", str);
            if (str.contains("adUnit") || str.contains("index.html")) {
                v.this.A();
            }
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            Logger.i("onPageStarted", str);
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            com.ironsource.sdk.controller.c cVar;
            Logger.i("onReceivedError", str2 + " " + str);
            if (str2.contains(C3411b4.f36505f) && (cVar = v.this.Q) != null) {
                cVar.c("controller html - web-view receivedError on loading - " + str + " (errorCode: " + i10 + ")");
            }
            super.onReceivedError(webView, i10, str, str2);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.e(v.this.f39302c, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            String str = renderProcessGoneDetail.didCrash() ? "Render process was observed to crash" : "Render process was killed by the system";
            com.ironsource.sdk.controller.c cVar = v.this.Q;
            if (cVar != null) {
                cVar.b(str);
            }
            v.this.v();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            boolean zContains;
            Logger.i("shouldInterceptRequest", str);
            try {
                zContains = new URL(str).getFile().contains("mraid.js");
            } catch (MalformedURLException e10) {
                C3633o4.d().a(e10);
                zContains = false;
            }
            if (zContains) {
                String str2 = AdPayload.FILE_SCHEME + v.this.A + File.separator + "mraid.js";
                try {
                    new FileInputStream(new File(str2));
                    return new WebResourceResponse("text/javascript", "UTF-8", getClass().getResourceAsStream(str2));
                } catch (FileNotFoundException e11) {
                    C3633o4.d().a(e11);
                }
            }
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Logger.i("shouldOverrideUrlLoading", str);
            try {
                if (v.this.h(str)) {
                    v.this.z();
                    return true;
                }
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }

        private C0463v() {
        }
    }

    public v(Context context, W4 w42, C3462e4 c3462e4, com.ironsource.sdk.controller.c cVar, S7 s72, int i10, C3497g5 c3497g5, String str, l.a aVar, l.b bVar, String str2, String str3) throws Throwable {
        C3502ga c3502ga = new C3502ga(context, new InterfaceC3689ra.a());
        this.Z = c3502ga;
        Logger.i(this.f39302c, "C'tor");
        this.Y = c3462e4;
        this.Q = cVar;
        this.f39299a = s72;
        this.G = w42;
        a(context, c3502ga);
        this.A = str;
        this.D = new Z0();
        this.S = new JSONObject();
        this.f39307h = c3497g5;
        this.T = aVar;
        this.U = bVar;
        boolean zOptBoolean = SDKUtils.getNetworkConfiguration().optBoolean(C3411b4.a.f36532i, false);
        this.W = zOptBoolean;
        if (zOptBoolean) {
            this.V = new C3580l4(new C3530i4(SDKUtils.getControllerUrl(), this.A, SDKUtils.getNetworkConfiguration().optBoolean("useWebViewUserAgent", false), new Zc(SDKUtils.getControllerUrl())), new oc.l() { // from class: com.ironsource.sdk.controller.i0
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return this.f39175a.c((C3823z8) obj);
                }
            }, c3497g5, new InterfaceC3667q4.a());
        } else {
            c3497g5.a(this);
            this.B = new com.ironsource.sdk.controller.d(SDKUtils.getNetworkConfiguration(), this.A, SDKUtils.getControllerUrl(), c3497g5);
        }
        o oVar = new o();
        this.f39316q = oVar;
        c3502ga.setWebViewClient(new C0463v());
        c3502ga.setWebChromeClient(oVar);
        Ag.a(c3502ga);
        a(c3502ga);
        c3502ga.setDownloadListener(this);
        this.R = c(context);
        b(context);
        b(i10);
        this.f39305f = str2;
        this.f39306g = str3;
        this.f39301b = InterfaceC3513h4.a(FeaturesManager.getInstance().getFeatureFlagHealthCheck());
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
        Logger.i(this.f39302c, str + " " + str4);
    }

    class f extends V3 {
        f(JSONObject jSONObject, Context context) {
            super(jSONObject, context);
        }

        @Override // com.ironsource.V3, com.ironsource.InterfaceC3720t7
        public void a(String str, JSONObject jSONObject) {
            v vVar = v.this;
            if (vVar.f39308i) {
                vVar.n(str);
            }
        }

        @Override // com.ironsource.V3, com.ironsource.InterfaceC3720t7
        public void b(String str, JSONObject jSONObject) {
            if (jSONObject == null || !v.this.f39308i) {
                return;
            }
            try {
                jSONObject.put("connectionType", str);
                v.this.e(jSONObject);
            } catch (JSONException e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }

        @Override // com.ironsource.V3, com.ironsource.InterfaceC3720t7
        public void a() {
            v vVar = v.this;
            if (vVar.f39308i) {
                vVar.n("none");
            }
        }
    }

    @SuppressLint({"NewApi"})
    private void G() {
    }

    @SuppressLint({"AddJavascriptInterface"})
    private void a(WebView webView) {
        com.ironsource.sdk.controller.s sVar = new com.ironsource.sdk.controller.s(com.ironsource.sdk.controller.s.a());
        webView.addJavascriptInterface(a(sVar), "Android");
        webView.addJavascriptInterface(b(sVar), C3411b4.f36504e);
    }

    private V3 c(Context context) {
        return new f(SDKUtils.getControllerConfigAsJSONObject(), context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] f(String str, String str2) {
        boolean z10;
        JSONObject jSONObject = new JSONObject();
        boolean z11 = true;
        Map<String, String> mapG = null;
        if (TextUtils.isEmpty(str)) {
            z10 = true;
        } else {
            V4 v4A = this.G.a(g(str), str2);
            if (v4A != null) {
                mapG = v4A.g();
                mapG.put("demandSourceName", v4A.f());
                mapG.put("demandSourceId", v4A.h());
            }
            try {
                jSONObject.put(C3411b4.i.f36666m, str);
            } catch (JSONException e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
            z10 = false;
            try {
                Map<String, String> initSDKParams = SDKUtils.getInitSDKParams();
                if (initSDKParams != null) {
                    jSONObject = SDKUtils.mergeJSONObjects(jSONObject, new JSONObject(initSDKParams));
                }
            } catch (Exception e11) {
                C3633o4.d().a(e11);
                IronLog.INTERNAL.error(e11.toString());
            }
        }
        if (!TextUtils.isEmpty(this.f39306g)) {
            try {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36704f), SDKUtils.encodeString(this.f39306g));
            } catch (JSONException e12) {
                C3633o4.d().a(e12);
                IronLog.INTERNAL.error(e12.toString());
            }
        }
        if (!TextUtils.isEmpty(this.f39305f)) {
            try {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36706g), SDKUtils.encodeString(this.f39305f));
            } catch (JSONException e13) {
                C3633o4.d().a(e13);
                IronLog.INTERNAL.error(e13.toString());
            }
            z11 = z10;
        }
        if (mapG != null && !mapG.isEmpty()) {
            for (Map.Entry<String, String> entry : mapG.entrySet()) {
                if (entry.getKey().equalsIgnoreCase("sdkWebViewCache")) {
                    p(entry.getValue());
                }
                try {
                    jSONObject.put(SDKUtils.encodeString(entry.getKey()), SDKUtils.encodeString(entry.getValue()));
                } catch (JSONException e14) {
                    C3633o4.d().a(e14);
                    IronLog.INTERNAL.error(e14.toString());
                }
            }
        }
        return new Object[]{jSONObject.toString(), Boolean.valueOf(z11)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c(new Runnable() { // from class: com.ironsource.sdk.controller.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f39161a.k(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(String str) {
        this.Z.a(new m.b(str, q()).a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(String str) {
        try {
            Logger.i(this.f39302c, "load(): " + str);
            this.Z.loadUrl(str);
        } catch (Throwable th) {
            C3633o4.d().a(th);
            Logger.e(this.f39302c, "WebViewController::load: " + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        Nc nc2 = this.f39300a0;
        if (nc2 != null) {
            nc2.onCloseRequested();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r(String str) {
        boolean z10 = false;
        if (TextUtils.isEmpty(str)) {
            Logger.d(this.f39302c, "Trying to trigger a listener - no product was found");
            return false;
        }
        if (!str.equalsIgnoreCase(C3671q8.e.Interstitial.toString()) ? !(!str.equalsIgnoreCase(C3671q8.e.RewardedVideo.toString()) ? !str.equalsIgnoreCase(C3671q8.e.Banner.toString()) || this.f39325z == null : this.f39323x == null) : this.f39324y != null) {
            z10 = true;
        }
        if (!z10) {
            Logger.d(this.f39302c, "Trying to trigger a listener - no listener was found for product " + str);
        }
        return z10;
    }

    public void A() {
        i(f(C3411b4.h.A));
    }

    public void B() {
        try {
            this.Z.onPause();
        } catch (Throwable th) {
            C3633o4.d().a(th);
            Logger.i(this.f39302c, "WebViewController: onPause() - " + th);
        }
    }

    public void C() {
        this.C = null;
    }

    public void D() {
        this.Z.a();
        this.f39300a0 = null;
    }

    public void E() {
        this.Z.requestFocus();
    }

    public void F() {
        try {
            this.Z.onResume();
        } catch (Throwable th) {
            C3633o4.d().a(th);
            Logger.i(this.f39302c, "WebViewController: onResume() - " + th);
        }
    }

    com.ironsource.sdk.controller.r b(com.ironsource.sdk.controller.s sVar) {
        return new com.ironsource.sdk.controller.r(sVar);
    }

    public void d(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = C3411b4.c.f36575z;
        }
        i(e(C3411b4.h.f36612a0, a("errMsg", str, "url", str2, null, null, null, null, null, false)));
    }

    @Override // com.ironsource.sdk.controller.l
    public void e() {
        i(f(C3411b4.h.f36633t));
    }

    public void g(String str, String str2) {
        i(e(C3411b4.h.W, a(C3411b4.i.f36672p, str2, C3411b4.i.f36666m, str, null, null, null, null, null, false)));
    }

    @Override // com.ironsource.sdk.controller.l
    public C3671q8.c h() {
        return C3671q8.c.Web;
    }

    public void j(String str) {
        i(e(C3411b4.f.f36605j, a("errMsg", str, null, null, null, null, null, null, null, false)));
    }

    public void l(String str) {
        i(e(C3411b4.h.f36636w, a("action", str, null, null, null, null, null, null, null, false)));
    }

    public zg o() {
        if (this.P == null) {
            this.P = new g();
        }
        return this.P;
    }

    public Context p() {
        return this.Y.a();
    }

    public int q() {
        return f39293c0;
    }

    public String s() {
        return this.f39322w;
    }

    public Z0 t() {
        return this.D;
    }

    public u u() {
        return this.f39321v;
    }

    public void v() {
        if (this.f39309j == null) {
            return;
        }
        n();
        C3671q8.e eVarB = this.f39309j.b();
        String strA = this.f39309j.a();
        if (r(eVarB.toString())) {
            a(eVarB, strA);
        }
    }

    public void w() {
        this.f39316q.onHideCustomView();
    }

    public boolean x() {
        return this.f39317r != null;
    }

    public void y() {
        i(f(C3411b4.f.f36603h));
    }

    public void z() {
        i(f(C3411b4.h.Z));
    }

    private void p(String str) {
        if (str.equalsIgnoreCase("0")) {
            this.Z.getSettings().setCacheMode(2);
        } else {
            this.Z.getSettings().setCacheMode(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(String str) {
        Yd yd = new Yd(str);
        String strD = yd.d("color");
        String strD2 = yd.d("adViewId");
        int color = !"transparent".equalsIgnoreCase(strD) ? Color.parseColor(strD) : 0;
        if (strD2 != null) {
            WebView presentingView = C3620n8.a().a(strD2).getPresentingView();
            if (presentingView != null) {
                presentingView.setBackgroundColor(color);
                return;
            }
            return;
        }
        this.Z.setBackgroundColor(color);
    }

    @Override // com.ironsource.sdk.controller.l
    public void b() {
        if (this.W) {
            this.V.b();
            return;
        }
        this.B.a(new C3704s8());
        if (this.B.k()) {
            a(1);
        }
    }

    public void c(String str, String str2) {
        try {
            i(e(C3411b4.h.f36629p, a("file", str, "path", b(str2), null, null, null, null, null, false)));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            b(str, str2, e10.getMessage());
        }
    }

    public boolean h(String str) {
        try {
            if (!new Be(str, C3451da.e().d(), FeaturesManager.getInstance().getFeatureFlagClickCheck().b()).a()) {
                return false;
            }
            Wf.a(p(), str);
            return true;
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e(String str) {
        return new Yd(str).d(f39297g0);
    }

    public void n(String str) {
        try {
            String strD = Y3.d(this.Z.getContext());
            Logger.i(this.f39302c, "device status changed, connection type " + str);
            C3755v8.a(str);
            C3755v8.b(strD);
            i(e(C3411b4.h.f36637x, a("connectionType", str, "rawConnectionType", strD, null, null, null, null, null, false)));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error("Exception: " + Log.getStackTraceString(e10));
        }
    }

    private String d(JSONObject jSONObject) {
        Z4 z4B = Z4.b(this.Z.getContext());
        StringBuilder sb2 = new StringBuilder();
        String sDKVersion = SDKUtils.getSDKVersion();
        if (!TextUtils.isEmpty(sDKVersion)) {
            sb2.append(C3411b4.j.f36726q);
            sb2.append(C3411b4.j.f36696b);
            sb2.append(sDKVersion);
            sb2.append(C3411b4.j.f36698c);
        }
        String strE = z4B.e();
        if (!TextUtils.isEmpty(strE)) {
            sb2.append(C3411b4.j.f36718m);
            sb2.append(C3411b4.j.f36696b);
            sb2.append(strE);
        }
        Uri uri = Uri.parse(SDKUtils.getControllerUrl());
        if (uri != null) {
            String str = uri.getScheme() + CertificateUtil.DELIMITER;
            String host = uri.getHost();
            int port = uri.getPort();
            if (port != -1) {
                host = host + CertificateUtil.DELIMITER + port;
            }
            sb2.append(C3411b4.j.f36698c);
            sb2.append("protocol");
            sb2.append(C3411b4.j.f36696b);
            sb2.append(str);
            sb2.append(C3411b4.j.f36698c);
            sb2.append("domain");
            sb2.append(C3411b4.j.f36696b);
            sb2.append(host);
            if (jSONObject.keys().hasNext()) {
                try {
                    String string = new JSONObject(jSONObject, new String[]{C3411b4.j.Z, C3411b4.j.f36706g}).toString();
                    if (!TextUtils.isEmpty(string)) {
                        sb2.append(C3411b4.j.f36698c);
                        sb2.append("controllerConfig");
                        sb2.append(C3411b4.j.f36696b);
                        sb2.append(string);
                    }
                } catch (JSONException e10) {
                    C3633o4.d().a(e10);
                    IronLog.INTERNAL.error(e10.toString());
                }
            }
            sb2.append(C3411b4.j.f36698c);
            sb2.append("debug");
            sb2.append(C3411b4.j.f36696b);
            sb2.append(q());
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C3671q8.e g(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C3671q8.e eVar = C3671q8.e.Interstitial;
        if (str.equalsIgnoreCase(eVar.toString())) {
            return eVar;
        }
        C3671q8.e eVar2 = C3671q8.e.RewardedVideo;
        if (str.equalsIgnoreCase(eVar2.toString())) {
            return eVar2;
        }
        C3671q8.e eVar3 = C3671q8.e.Banner;
        if (str.equalsIgnoreCase(eVar3.toString())) {
            return eVar3;
        }
        return null;
    }

    public void o(String str) {
        this.f39322w = str;
    }

    public void e(JSONObject jSONObject) {
        Logger.i(this.f39302c, "device connection info changed: " + jSONObject.toString());
        i(e(C3411b4.h.f36638y, a(C3411b4.j.f36709h0, jSONObject.toString(), null, null, null, null, null, null, null, false)));
    }

    com.ironsource.sdk.controller.g a(com.ironsource.sdk.controller.s sVar) {
        return new com.ironsource.sdk.controller.g(new com.ironsource.sdk.controller.b(new r()), sVar);
    }

    public void b(int i10) {
        f39293c0 = i10;
    }

    @Override // com.ironsource.sdk.controller.l
    public void g() {
        i(f(C3411b4.h.f36634u));
    }

    private void c(JSONObject jSONObject) throws JSONException {
        jSONObject.put(SDKUtils.encodeString("gpi"), Yc.e(this.Z.getContext()));
        jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36725p0), SDKUtils.encodeString(Yc.b(this.Z.getContext())));
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(V4 v42, Map<String, String> map, InterfaceC3734u4 interfaceC3734u4) {
        a(v42, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Context context) {
        try {
            V3 v32 = this.R;
            if (v32 == null) {
                return;
            }
            v32.b(context);
        } catch (Throwable th) {
            C3633o4.d().a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }

    public void a(com.ironsource.sdk.controller.o oVar) {
        this.H = oVar;
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(V4 v42) {
        Map<String, String> mapB = v42.b();
        if (mapB != null) {
            i(e(C3411b4.h.T, SDKUtils.flatMapToJsonAsString(mapB)));
        }
        this.G.b(C3671q8.e.Interstitial, v42.h());
    }

    public FrameLayout r() {
        return this.f39320u;
    }

    public void a(com.ironsource.sdk.controller.q qVar) {
        this.I = qVar;
    }

    public void a(com.ironsource.sdk.controller.u uVar) {
        this.J = uVar;
    }

    public void a(com.ironsource.sdk.controller.i iVar) {
        this.K = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e(String str, String str2) {
        return new m.a(str, str2).a();
    }

    public void a(com.ironsource.sdk.controller.a aVar) {
        this.L = aVar;
        aVar.a(o());
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(JSONObject jSONObject) {
        i(e(C3411b4.h.f36618e0, jSONObject != null ? jSONObject.toString() : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object c(C3823z8 c3823z8) {
        this.f39307h.a(this);
        if (c3823z8 != null && c3823z8.exists()) {
            a(c3823z8);
            return null;
        }
        a(new C3823z8(C3411b4.f36505f), new C3687r8(1, "Unable to download Html file"));
        return null;
    }

    public void a(com.ironsource.sdk.controller.j jVar) {
        this.M = jVar;
    }

    public void a(C3680r1 c3680r1) {
        this.N = c3680r1;
    }

    private void a(Context context, WebView webView) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f39320u = new FrameLayout(context);
        this.f39318s = new FrameLayout(context);
        this.f39318s.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f39318s.setVisibility(8);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(webView);
        this.f39320u.addView(this.f39318s, layoutParams);
        this.f39320u.addView(frameLayout);
    }

    private String b(String str) {
        String str2 = this.A + File.separator;
        return str.contains(str2) ? str.substring(str2.length()) : str;
    }

    public void c(String str) {
        if (str.equals("forceClose")) {
            n();
        }
        i(e(C3411b4.h.f36639z, a("action", str, null, null, null, null, null, null, null, false)));
    }

    public void b(String str, String str2, String str3) {
        try {
            i(e(C3411b4.h.f36630q, a("file", str, "path", b(str2), "errMsg", str3, null, null, null, false)));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
        }
    }

    private String c(String str, String str2, String str3) {
        return new m.a(str, null, str2, str3).a();
    }

    void c(Runnable runnable) {
        S7 s72 = this.f39299a;
        if (s72 != null) {
            s72.d(runnable);
        }
    }

    public void b(boolean z10, String str) {
        i(e(C3411b4.h.V, a(C3411b4.i.K, str, null, null, null, null, null, null, C3411b4.i.f36670o, z10)));
    }

    @SuppressLint({"NewApi"})
    private void a(WebSettings webSettings) {
        webSettings.setMediaPlaybackRequiresUserGesture(false);
    }

    private String b(String str, String str2) {
        return a(str, str2, "errMsg");
    }

    public void a(C3802y4 c3802y4) {
        this.O = c3802y4;
    }

    @Override // com.ironsource.sdk.controller.l
    public void b(Context context) {
        a(new c(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC3700s4 a(C3671q8.e eVar) {
        if (eVar == C3671q8.e.Interstitial) {
            return this.f39324y;
        }
        if (eVar == C3671q8.e.RewardedVideo) {
            return this.f39323x;
        }
        if (eVar == C3671q8.e.Banner) {
            return this.f39325z;
        }
        return null;
    }

    void b(Runnable runnable) {
        S7 s72 = this.f39299a;
        if (s72 != null) {
            s72.c(runnable);
        }
    }

    public void a(dg dgVar) {
        this.C = dgVar;
    }

    public void a(int i10) {
        String string;
        if (!this.W && !this.B.m()) {
            Logger.i(this.f39302c, "load(): Mobile Controller HTML Does not exist");
            return;
        }
        JSONObject controllerConfigAsJSONObject = SDKUtils.getControllerConfigAsJSONObject();
        String strD = d(controllerConfigAsJSONObject);
        Map<String, String> initSDKParams = SDKUtils.getInitSDKParams();
        if (initSDKParams != null && initSDKParams.containsKey("sessionid")) {
            strD = String.format("%s&sessionid=%s", strD, initSDKParams.get("sessionid"));
        }
        if (this.W) {
            string = this.V.c().toURI().toString();
        } else {
            string = this.B.g().toURI().toString();
        }
        this.f39299a.d(new h(controllerConfigAsJSONObject, this.Z, string + "?" + strD));
        this.f39312m = new i(ServiceProvider.SCAR_SIGNALS_FETCH_TIMEOUT, 1000L, i10).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Context context) {
        try {
            V3 v32 = this.R;
            if (v32 == null) {
                return;
            }
            v32.c(context);
        } catch (Throwable th) {
            C3633o4.d().a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d(String str) {
        return new Yd(str).d(f39298h0);
    }

    private String f(String str) {
        return new m.a(str).a();
    }

    @Override // com.ironsource.sdk.controller.l
    public void f() {
        a(this.D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] d(Context context) {
        Z4 z4B = Z4.b(context);
        JSONObject jSONObject = new JSONObject();
        boolean z10 = false;
        try {
            jSONObject.put(C3411b4.j.f36738z, "none");
            jSONObject.put(C3411b4.j.A, SDKUtils.translateDeviceOrientation(this.X.z(context)));
            String strD = z4B.d();
            if (strD != null) {
                jSONObject.put(SDKUtils.encodeString("deviceOEM"), SDKUtils.encodeString(strD));
            }
            String strC = z4B.c();
            if (strC != null) {
                jSONObject.put(SDKUtils.encodeString("deviceModel"), SDKUtils.encodeString(strC));
            } else {
                z10 = true;
            }
            SDKUtils.loadGoogleAdvertiserInfo(context);
            String advertiserId = SDKUtils.getAdvertiserId();
            if (!TextUtils.isEmpty(advertiserId)) {
                Logger.i(this.f39302c, "add AID");
                jSONObject.put("deviceIds" + C3411b4.j.f36700d + C3411b4.j.L + C3411b4.j.f36702e, SDKUtils.encodeString(advertiserId));
            }
            String limitAdTracking = SDKUtils.getLimitAdTracking();
            if (!TextUtils.isEmpty(limitAdTracking)) {
                Logger.i(this.f39302c, "add LAT");
                jSONObject.put(C3411b4.j.M, Boolean.parseBoolean(limitAdTracking));
            }
            String strE = z4B.e();
            if (strE != null) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36718m), SDKUtils.encodeString(strE));
            } else {
                z10 = true;
            }
            String strF = z4B.f();
            if (strF != null) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36720n), strF.replaceAll("[^0-9/.]", ""));
            } else {
                z10 = true;
            }
            String strF2 = z4B.f();
            if (strF2 != null) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36722o), SDKUtils.encodeString(strF2));
            }
            String strValueOf = String.valueOf(z4B.a());
            if (strValueOf != null) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36724p), strValueOf);
            } else {
                z10 = true;
            }
            jSONObject.put(N6.f35407j0, String.valueOf(C3542j0.a()));
            String sDKVersion = SDKUtils.getSDKVersion();
            if (sDKVersion != null) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36726q), SDKUtils.encodeString(sDKVersion));
            }
            if (z4B.b() != null && z4B.b().length() > 0) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36728r), SDKUtils.encodeString(z4B.b()));
            }
            String strB = Y3.b(context);
            if (strB.equals("none")) {
                z10 = true;
            } else {
                jSONObject.put(SDKUtils.encodeString("connectionType"), SDKUtils.encodeString(strB));
            }
            String strD2 = Y3.d(context);
            if (strD2 != null) {
                jSONObject.put(SDKUtils.encodeString("rawConnectionType"), SDKUtils.encodeString(strD2));
            } else {
                z10 = true;
            }
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36734v), Y3.e(context));
            jSONObject.put("uxt", IronSourceStorageUtils.isUxt());
            String language = context.getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36736x), SDKUtils.encodeString(language.toUpperCase(Locale.getDefault())));
            }
            jSONObject.put(C3411b4.j.f36737y, SDKUtils.encodeString(String.valueOf(this.X.a(this.A))));
            String strValueOf2 = String.valueOf(this.X.o());
            if (TextUtils.isEmpty(strValueOf2)) {
                z10 = true;
            } else {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.G) + C3411b4.j.f36700d + SDKUtils.encodeString("width") + C3411b4.j.f36702e, SDKUtils.encodeString(strValueOf2));
            }
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.G) + C3411b4.j.f36700d + SDKUtils.encodeString("height") + C3411b4.j.f36702e, SDKUtils.encodeString(String.valueOf(this.X.b())));
            String strG = B1.g(this.Z.getContext());
            if (!TextUtils.isEmpty(strG)) {
                jSONObject.put(SDKUtils.encodeString("bundleId"), SDKUtils.encodeString(strG));
            }
            String strValueOf3 = String.valueOf(this.X.r());
            if (!TextUtils.isEmpty(strValueOf3)) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.K), SDKUtils.encodeString(strValueOf3));
            }
            String strValueOf4 = String.valueOf(this.X.p());
            if (!TextUtils.isEmpty(strValueOf4)) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.O), SDKUtils.encodeString(strValueOf4));
            }
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.P), Z4.b(context).a(context));
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.Y), this.X.k(context));
            jSONObject.put(SDKUtils.encodeString("mcc"), X3.b(context));
            jSONObject.put(SDKUtils.encodeString("mnc"), X3.c(context));
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.S), X3.f(context));
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.R), SDKUtils.encodeString(X3.g(context)));
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.V), B1.f(context));
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.X), B1.d(context));
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.W), SDKUtils.encodeString(B1.b(context)));
            String strE2 = B1.e(context);
            if (!TextUtils.isEmpty(strE2)) {
                jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36699c0), SDKUtils.encodeString(strE2));
            }
            c(jSONObject);
            jSONObject.put(SDKUtils.encodeString(C3411b4.j.f36727q0), this.X.t(context));
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        return new Object[]{jSONObject.toString(), Boolean.valueOf(z10)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, WebView webView) {
        boolean zOptBoolean = jSONObject.optBoolean("inspectWebview");
        if (zOptBoolean) {
            WebView.setWebContentsDebuggingEnabled(zOptBoolean);
        }
    }

    private void a(String str, C3671q8.e eVar, V4 v42, s sVar) {
        if (TextUtils.isEmpty(str)) {
            sVar.a("Application key are missing", eVar, v42);
        } else {
            i(a(eVar, v42).f39418b);
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, V4 v42, InterfaceC3751v4 interfaceC3751v4) {
        this.f39305f = str;
        this.f39306g = str2;
        this.f39323x = interfaceC3751v4;
        this.D.i(str);
        this.D.j(str2);
        a(str, C3671q8.e.RewardedVideo, v42, new j());
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, V4 v42, InterfaceC3734u4 interfaceC3734u4) {
        this.f39305f = str;
        this.f39306g = str2;
        this.f39324y = interfaceC3734u4;
        this.D.g(str);
        this.D.h(this.f39306g);
        a(this.f39305f, C3671q8.e.Interstitial, v42, new k());
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, InterfaceC3734u4 interfaceC3734u4) {
        HashMap map = new HashMap();
        map.put("demandSourceName", str);
        String strFlatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(map);
        this.D.d(str, true);
        i(a(C3411b4.h.E, strFlatMapToJsonAsString, C3411b4.h.F, C3411b4.h.G));
    }

    private void a(V4 v42, Map<String, String> map) {
        Map<String, String> mapMergeHashMaps = SDKUtils.mergeHashMaps(new Map[]{map, v42.b()});
        if (map.containsKey("adm")) {
            this.f39301b.a(new InterfaceC3513h4.d() { // from class: com.ironsource.sdk.controller.g0
                @Override // com.ironsource.InterfaceC3513h4.d
                public final void a(InterfaceC3414b7 interfaceC3414b7) {
                    this.f39155a.a(interfaceC3414b7);
                }
            });
        }
        this.D.d(v42.h(), true);
        i(a(C3411b4.h.E, SDKUtils.flatMapToJsonAsString(mapMergeHashMaps), C3411b4.h.F, C3411b4.h.G));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(InterfaceC3414b7 interfaceC3414b7) {
        interfaceC3414b7.a(new InterfaceC3431c7() { // from class: com.ironsource.sdk.controller.j0
            @Override // com.ironsource.InterfaceC3431c7
            public final void a(Y6 y62) {
                this.f39181a.a(y62);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Y6 y62) {
        try {
            this.Q.a(y62);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            Logger.e(this.f39302c, "handleLoadAd: " + e10);
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, InterfaceC3734u4 interfaceC3734u4) {
        i(a(C3671q8.e.Interstitial, jSONObject));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(V4 v42, Map<String, String> map, InterfaceC3734u4 interfaceC3734u4) {
        i(a(C3671q8.e.Interstitial, new JSONObject(SDKUtils.mergeHashMaps(new Map[]{map, v42.b()}))));
    }

    @Override // com.ironsource.sdk.controller.l
    public boolean a(String str) {
        V4 v4A = this.G.a(C3671q8.e.Interstitial, str);
        return v4A != null && v4A.d();
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(String str, String str2, V4 v42, InterfaceC3717t4 interfaceC3717t4) {
        this.f39305f = str;
        this.f39306g = str2;
        this.f39325z = interfaceC3717t4;
        a(str, C3671q8.e.Banner, v42, new l());
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(V4 v42, Map<String, String> map, InterfaceC3717t4 interfaceC3717t4) {
        Map<String, String> mapMergeHashMaps = SDKUtils.mergeHashMaps(new Map[]{map, v42.b()});
        if (map != null) {
            i(a(C3411b4.h.N, SDKUtils.flatMapToJsonAsString(mapMergeHashMaps), C3411b4.h.O, C3411b4.h.R));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(V4 v42) {
        Map<String, String> mapB = v42.b();
        if (mapB != null) {
            i(a(C3411b4.h.S, SDKUtils.flatMapToJsonAsString(mapB), C3411b4.h.P, C3411b4.h.Q));
        }
        this.G.b(C3671q8.e.Banner, v42.h());
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, InterfaceC3717t4 interfaceC3717t4) {
        i(a(C3411b4.h.N, jSONObject.toString(), C3411b4.h.O, C3411b4.h.R));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(f.c cVar, l.a aVar) {
        i(a(cVar.e(), cVar.h(), C3411b4.h.U, C3411b4.h.U));
    }

    private t a(C3671q8.e eVar, V4 v42) {
        t tVar = new t();
        if (eVar == C3671q8.e.RewardedVideo || eVar == C3671q8.e.Interstitial || eVar == C3671q8.e.Banner) {
            HashMap map = new HashMap();
            map.put(C3411b4.j.f36706g, this.f39305f);
            if (!TextUtils.isEmpty(this.f39306g)) {
                map.put(C3411b4.j.f36704f, this.f39306g);
            }
            if (v42 != null) {
                if (v42.g() != null) {
                    map.putAll(v42.g());
                    map.put(C3411b4.i.f36691y0, String.valueOf(L.f35233a.c(v42.h())));
                }
                map.put("demandSourceName", v42.f());
                map.put("demandSourceId", v42.h());
            }
            String strFlatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(map);
            C3411b4.h hVarA = C3411b4.h.a(eVar);
            String strA = a(hVarA.f36640a, strFlatMapToJsonAsString, hVarA.f36641b, hVarA.f36642c);
            tVar.f39417a = hVarA.f36640a;
            tVar.f39418b = strA;
        }
        return tVar;
    }

    private String a(C3671q8.e eVar, JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("sessionDepth", Integer.toString(jSONObject.optInt("sessionDepth")));
        String strOptString = jSONObject.optString("demandSourceName");
        String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jSONObject);
        V4 v4A = this.G.a(eVar, strFetchDemandSourceId);
        if (v4A != null) {
            if (v4A.g() != null) {
                map.putAll(v4A.g());
            }
            if (!TextUtils.isEmpty(strOptString)) {
                map.put("demandSourceName", strOptString);
            }
            if (!TextUtils.isEmpty(strFetchDemandSourceId)) {
                map.put("demandSourceId", strFetchDemandSourceId);
            }
        }
        String strFlatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(map);
        C3411b4.h hVarB = C3411b4.h.b(eVar);
        return a(hVarB.f36640a, strFlatMapToJsonAsString, hVarB.f36641b, hVarB.f36642c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, C3671q8.e eVar, V4 v42) {
        if (r(eVar.toString())) {
            b(new m(eVar, v42, str));
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject, InterfaceC3751v4 interfaceC3751v4) {
        i(a(C3671q8.e.RewardedVideo, jSONObject));
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.S = jSONObject;
        }
    }

    public void a(boolean z10, String str) {
        i(e(C3411b4.h.V, a(C3411b4.i.M0, str, null, null, null, null, null, null, C3411b4.i.f36670o, z10)));
    }

    public void a(int i10, boolean z10) {
        i(e(C3411b4.f.f36604i, a(C3411b4.f.f36601f, String.valueOf(i10), null, null, null, null, null, null, C3411b4.f.f36602g, z10)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, boolean z10, String str2, String str3) {
        String strD = new Yd(str).d(z10 ? f39297g0 : f39298h0);
        if (TextUtils.isEmpty(strD)) {
            return;
        }
        i(e(strD, a(b(str, str2), str3)));
    }

    private String a(String str, String str2) {
        return a(str, str2, C3411b4.i.f36654g);
    }

    private String a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        try {
            return new JSONObject(str).put(str3, str2).toString();
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                jSONObject.put(str, SDKUtils.encodeString(str2));
            }
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                jSONObject.put(str3, SDKUtils.encodeString(str4));
            }
            if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                jSONObject.put(str5, SDKUtils.encodeString(str6));
            }
            if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str8)) {
                jSONObject.put(str7, SDKUtils.encodeString(str8));
            }
            if (!TextUtils.isEmpty(str9)) {
                jSONObject.put(str9, z10);
            }
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        return jSONObject.toString();
    }

    @Override // com.ironsource.Lc
    public void a(C3823z8 c3823z8) {
        if (this.W && this.V.a(c3823z8)) {
            a(1);
        } else if (c3823z8.getName().contains(C3411b4.f36505f)) {
            this.B.a(new n());
        } else {
            c(c3823z8.getName(), c3823z8.getParent());
        }
    }

    @Override // com.ironsource.Lc
    public void a(C3823z8 c3823z8, C3687r8 c3687r8) {
        if (this.W && this.V.a(c3823z8)) {
            this.Q.c("controller html - failed to download - " + c3687r8.b());
            return;
        }
        if (c3823z8.getName().contains(C3411b4.f36505f)) {
            this.B.a(new a(), new b(c3687r8));
        } else {
            b(c3823z8.getName(), c3823z8.getParent(), c3687r8.b());
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(Context context) {
        a(new d(context));
    }

    public void a(Nc nc2) {
        this.f39300a0 = nc2;
        this.Z.a(nc2);
    }

    public void a(u uVar) {
        this.f39321v = uVar;
    }

    @Override // com.ironsource.sdk.controller.l
    public void a() {
        this.Z.destroy();
        C3497g5 c3497g5 = this.f39307h;
        if (c3497g5 != null) {
            c3497g5.d();
        }
        V3 v32 = this.R;
        if (v32 != null) {
            v32.b();
        }
        CountDownTimer countDownTimer = this.f39312m;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, String str2, String str3, String str4) {
        return new m.a(str, str2, str3, str4).a();
    }

    void a(C3671q8.e eVar, String str) {
        b(new e(eVar, str));
    }

    public void a(Z0 z02) {
        synchronized (this.E) {
            try {
                if (z02.j() && this.f39308i) {
                    Log.d(this.f39302c, "restoreState(state:" + z02 + ")");
                    int iC = z02.c();
                    if (iC != -1) {
                        C3671q8.e eVar = C3671q8.e.RewardedVideo;
                        if (iC == eVar.ordinal()) {
                            Log.d(this.f39302c, "onRVAdClosed()");
                            String strB = z02.b();
                            InterfaceC3700s4 interfaceC3700s4A = a(eVar);
                            if (interfaceC3700s4A != null && !TextUtils.isEmpty(strB)) {
                                interfaceC3700s4A.b(eVar, strB);
                            }
                        } else {
                            C3671q8.e eVar2 = C3671q8.e.Interstitial;
                            if (iC == eVar2.ordinal()) {
                                Log.d(this.f39302c, "onInterstitialAdClosed()");
                                String strB2 = z02.b();
                                InterfaceC3700s4 interfaceC3700s4A2 = a(eVar2);
                                if (interfaceC3700s4A2 != null && !TextUtils.isEmpty(strB2)) {
                                    interfaceC3700s4A2.b(eVar2, strB2);
                                }
                            }
                        }
                        z02.a(-1);
                        z02.f(null);
                    } else {
                        Log.d(this.f39302c, "No ad was opened");
                    }
                    String strD = z02.d();
                    String strF = z02.f();
                    for (V4 v42 : this.G.a(C3671q8.e.Interstitial)) {
                        if (v42.e() == 2) {
                            Log.d(this.f39302c, "initInterstitial(appKey:" + strD + ", userId:" + strF + ", demandSource:" + v42.f() + ")");
                            a(strD, strF, v42, this.f39324y);
                        }
                    }
                    String strG = z02.g();
                    String strH = z02.h();
                    for (V4 v43 : this.G.a(C3671q8.e.RewardedVideo)) {
                        if (v43.e() == 2) {
                            String strF2 = v43.f();
                            Log.d(this.f39302c, "onRVNoMoreOffers()");
                            this.f39323x.c(strF2);
                            Log.d(this.f39302c, "initRewardedVideo(appKey:" + strG + ", userId:" + strH + ", demandSource:" + strF2 + ")");
                            a(strG, strH, v43, this.f39323x);
                        }
                    }
                    z02.a(false);
                }
                this.D = z02;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void a(Runnable runnable) {
        S7 s72 = this.f39299a;
        if (s72 != null) {
            s72.b(runnable);
        }
    }

    @Override // com.ironsource.sdk.controller.l
    public void a(Activity activity) {
        this.Y.a(activity);
    }
}
