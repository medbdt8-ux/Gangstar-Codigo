package com.mbridge.msdk.click;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.D5;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class o {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f40409r = "o";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f40410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f40411b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.setting.g f40413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f40414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f40415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f40416g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private WebView f40417h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f40418i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f40419j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f40420k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f40422m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f40423n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f40424o;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f40421l = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Runnable f40425p = new d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Runnable f40426q = new e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f40412c = new Handler(Looper.getMainLooper());

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f40427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f40428b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f40429c;

        a(String str, String str2, Context context) {
            this.f40427a = str;
            this.f40428b = str2;
            this.f40429c = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            o oVar = o.this;
            oVar.a(this.f40427a, this.f40428b, this.f40429c, oVar.f40415f);
        }
    }

    class b extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f40431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f40432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f40433c;

        b(String str, String str2, Context context) {
            this.f40431a = str;
            this.f40432b = str2;
            this.f40433c = context;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            try {
                webView.loadUrl("javascript:window.navigator.vibrate([]);");
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            try {
                webView.loadUrl("javascript:window.navigator.vibrate([]);");
                if (o.this.f40422m) {
                    o.this.f40420k = 0;
                    o.this.f();
                    return;
                }
                o.this.f40424o = false;
                if (webView.getTag() == null) {
                    webView.setTag("has_first_started");
                } else {
                    o.this.f40423n = true;
                }
                synchronized (o.f40409r) {
                    try {
                        o.this.f40415f = str;
                        if (o.this.f40414e == null || !o.this.f40414e.a(str)) {
                            o.this.h();
                        } else {
                            o.this.f40422m = true;
                            o.this.f();
                        }
                    } finally {
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            synchronized (o.f40409r) {
                o.this.f40422m = true;
                o.this.b();
                o.this.f();
            }
            if (o.this.f40414e != null) {
                o.this.f40414e.a(i10, webView.getUrl(), str, o.this.f40419j);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            try {
                if (MBridgeConstans.IS_SP_CBT_CF && sslErrorHandler != null) {
                    sslErrorHandler.cancel();
                }
                if (TextUtils.isEmpty(this.f40431a) || TextUtils.isEmpty(this.f40432b)) {
                    return;
                }
                new com.mbridge.msdk.foundation.same.report.h(this.f40433c).a(this.f40432b, this.f40431a, webView.getUrl());
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            try {
                synchronized (o.f40409r) {
                    o.this.f40422m = true;
                    o.this.b();
                    o.this.f();
                }
                if (o.this.f40414e != null) {
                    o.this.f40414e.a(-1, webView.getUrl(), "WebView render process crash.", o.this.f40419j);
                }
                if (webView != null) {
                    webView.destroy();
                }
                return true;
            } catch (Throwable th) {
                q0.b(o.f40409r, th.getMessage());
                return true;
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            synchronized (o.f40409r) {
                try {
                    o oVar = o.this;
                    oVar.f40424o = true;
                    oVar.c();
                    if (o.this.f40422m) {
                        o.this.d();
                        o.this.f();
                        return true;
                    }
                    o.this.f40415f = str;
                    if (o.this.f40414e != null && o.this.f40414e.c(str)) {
                        o.this.f40422m = true;
                        o.this.d();
                        o.this.f();
                        return true;
                    }
                    if (o.this.f40418i) {
                        HashMap map = new HashMap();
                        if (o.this.f40417h.getUrl() != null) {
                            map.put("Referer", o.this.f40417h.getUrl());
                        }
                        o.this.f40417h.loadUrl(str, map);
                    } else {
                        o.this.f40417h.loadUrl(str);
                    }
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    class c extends WebChromeClient {
        c() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i10) {
            if (i10 == 100) {
                try {
                    webView.loadUrl("javascript:window.navigator.vibrate([]);");
                    if (!o.this.f40422m) {
                        o oVar = o.this;
                        if (!oVar.f40424o) {
                            oVar.g();
                        }
                    }
                    if (o.this.f40414e != null) {
                        o.this.f40414e.b(webView.getUrl());
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.f40421l = true;
            o.this.f40420k = 1;
            o.this.e();
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.f40421l = true;
            o.this.f40420k = 2;
            o.this.e();
        }
    }

    interface f {
        void a(int i10, String str, String str2, String str3);

        void a(String str, boolean z10, String str2);

        boolean a(String str);

        boolean b(String str);

        boolean c(String str);
    }

    public o() {
        this.f40410a = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
        this.f40411b = 3000;
        com.mbridge.msdk.setting.g gVarD = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());
        this.f40413d = gVarD;
        if (gVarD == null) {
            this.f40413d = com.mbridge.msdk.setting.h.b().a();
        }
        this.f40418i = this.f40413d.J0();
        this.f40410a = (int) this.f40413d.p0();
        this.f40411b = (int) this.f40413d.p0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.f40412c.removeCallbacks(this.f40425p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.f40412c.removeCallbacks(this.f40426q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        synchronized (f40409r) {
            try {
                try {
                    b();
                    this.f40417h.destroy();
                    f fVar = this.f40414e;
                    if (fVar != null) {
                        fVar.a(this.f40415f, this.f40421l, this.f40419j);
                    }
                } catch (Exception e10) {
                    q0.b(f40409r, e10.getMessage());
                } catch (Throwable th) {
                    q0.b(f40409r, th.getMessage());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        synchronized (f40409r) {
            try {
                try {
                    try {
                        b();
                        f fVar = this.f40414e;
                        if (fVar != null) {
                            fVar.a(this.f40415f, this.f40421l, this.f40419j);
                        }
                    } finally {
                    }
                } catch (Exception e10) {
                    q0.b(f40409r, e10.getMessage());
                }
            } catch (Throwable th) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        c();
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        d();
        j();
    }

    private void i() {
        this.f40412c.postDelayed(this.f40425p, this.f40411b);
    }

    private void j() {
        this.f40412c.postDelayed(this.f40426q, this.f40410a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        c();
        d();
    }

    public void a(String str, String str2, Context context, String str3, String str4, f fVar) {
        if (fVar != null) {
            this.f40416g = str4;
            this.f40415f = str3;
            this.f40414e = fVar;
            a(str, str2, context);
            return;
        }
        throw new NullPointerException("OverrideUrlLoadingListener can not be null");
    }

    public void a(String str, String str2, Context context, String str3, f fVar) {
        if (fVar != null) {
            this.f40415f = str3;
            this.f40414e = fVar;
            a(str, str2, context);
            return;
        }
        throw new NullPointerException("OverrideUrlLoadingListener can not be null");
    }

    private void a(String str, String str2, Context context) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            a(str, str2, context, this.f40415f);
        } else {
            this.f40412c.post(new a(str, str2, context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, Context context, String str3) {
        try {
            a(context, str, str2);
            if (!TextUtils.isEmpty(this.f40416g)) {
                this.f40417h.getSettings().setDefaultTextEncodingName(D5.N);
                this.f40411b = 2000;
                this.f40410a = 2000;
                q0.c(f40409r, this.f40416g);
                this.f40417h.loadDataWithBaseURL(str3, this.f40416g, "*/*", D5.N, str3);
                return;
            }
            if (this.f40418i) {
                HashMap map = new HashMap();
                if (this.f40417h.getUrl() != null) {
                    map.put("Referer", this.f40417h.getUrl());
                }
                this.f40417h.loadUrl(str3, map);
                return;
            }
            this.f40417h.loadUrl(str3);
        } catch (Throwable th) {
            try {
                f fVar = this.f40414e;
                if (fVar != null) {
                    fVar.a(0, this.f40415f, th.getMessage(), this.f40419j);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void a(Context context, String str, String str2) {
        WebView webView = new WebView(context);
        this.f40417h = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f40417h.getSettings().setCacheMode(2);
        this.f40417h.getSettings().setLoadsImagesAutomatically(false);
        this.f40417h.setWebViewClient(new b(str2, str, context));
        this.f40417h.setWebChromeClient(new c());
    }
}
