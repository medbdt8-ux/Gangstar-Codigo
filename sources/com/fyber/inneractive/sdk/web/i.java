package com.fyber.inneractive.sdk.web;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Rect;
import android.os.Handler;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.util.IAlog;
import com.iab.omid.library.fyber.adsession.AdSession;

/* JADX INFO: loaded from: classes5.dex */
public abstract class i implements j, com.fyber.inneractive.sdk.util.m0, l, x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f18903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j0 f18904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k0 f18905d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f18907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j1 f18908g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f18911j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f18912k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f18913l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d f18914m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final c f18915n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public e f18916o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f18917p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f18918q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public InneractiveAdRequest f18919r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.fyber.inneractive.sdk.flow.x f18920s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public com.fyber.inneractive.sdk.response.e f18921t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f18902a = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f18909h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f18910i = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f18906e = false;

    public i(boolean z10, com.fyber.inneractive.sdk.config.global.r rVar) {
        this.f18912k = z10;
        this.f18903b = a(rVar);
        i1 i1Var = (i1) this;
        this.f18915n = new c(i1Var);
        this.f18914m = new d(i1Var);
    }

    @Override // com.fyber.inneractive.sdk.web.j
    public void a(WebView webView) {
    }

    public abstract boolean a(String str, com.fyber.inneractive.sdk.util.g1 g1Var);

    public void b(boolean z10) {
        IAlog.a("%s destroy is fatal: %b", IAlog.a(this), Boolean.valueOf(z10));
        e eVar = this.f18916o;
        if (eVar != null && !eVar.f18878a.isTerminated() && !eVar.f18878a.isShutdown()) {
            e eVar2 = this.f18916o;
            eVar2.f18883f = true;
            eVar2.f18878a.shutdownNow();
            Handler handler = eVar2.f18879b;
            if (handler != null) {
                com.fyber.inneractive.sdk.util.d dVar = eVar2.f18881d;
                if (dVar != null) {
                    handler.removeCallbacks(dVar);
                }
                com.fyber.inneractive.sdk.util.e eVar3 = eVar2.f18880c;
                if (eVar3 != null) {
                    eVar2.f18879b.removeCallbacks(eVar3);
                }
                eVar2.f18879b = null;
            }
            this.f18916o = null;
        }
        m mVar = this.f18903b;
        if (mVar != null) {
            com.fyber.inneractive.sdk.util.l0.f18811a.a(mVar);
            com.fyber.inneractive.sdk.util.v.a(this.f18903b);
            this.f18903b.setWebChromeClient(null);
            if (f() == null) {
                this.f18903b.destroy();
            } else {
                com.fyber.inneractive.sdk.measurement.tracker.e eVarF = f();
                AdSession adSession = eVarF.f16053a;
                if (adSession != null) {
                    try {
                        adSession.finish();
                    } catch (Throwable unused) {
                    }
                    com.fyber.inneractive.sdk.util.r.f18828b.postDelayed(new com.fyber.inneractive.sdk.measurement.tracker.c(eVarF), z10 ? 0 : 1000);
                    eVarF.f16053a = null;
                    eVarF.f16054b = null;
                }
            }
        }
        k0 k0Var = this.f18905d;
        if (k0Var != null) {
            k0Var.f18948e = null;
        }
        c cVar = this.f18915n;
        if (cVar != null) {
            com.fyber.inneractive.sdk.util.r.f18828b.removeCallbacks(cVar);
        }
        d dVar2 = this.f18914m;
        if (dVar2 != null) {
            com.fyber.inneractive.sdk.util.r.f18828b.removeCallbacks(dVar2);
        }
        this.f18908g = null;
        if (!z10) {
            this.f18907f = null;
        }
        this.f18903b = null;
        this.f18904c = null;
        this.f18905d = null;
        this.f18920s = null;
        this.f18919r = null;
    }

    @Override // com.fyber.inneractive.sdk.web.j
    public void d() {
    }

    public void e() {
        b(false);
    }

    public abstract com.fyber.inneractive.sdk.measurement.tracker.e f();

    public com.fyber.inneractive.sdk.util.g1 g() {
        m mVar = this.f18903b;
        return mVar != null ? mVar.getLastClickedLocation() : new com.fyber.inneractive.sdk.util.g1();
    }

    public void h() {
        WebSettings settings = this.f18903b.getSettings();
        boolean z10 = true;
        settings.setJavaScriptEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        if (!IAConfigManager.O.f15246q && com.fyber.inneractive.sdk.util.s.a()) {
            settings.setMixedContentMode(2);
        }
        if (this.f18906e) {
            settings.setMediaPlaybackRequiresUserGesture(false);
        }
        m mVar = this.f18903b;
        mVar.setHorizontalScrollBarEnabled(false);
        mVar.setHorizontalScrollbarOverlay(false);
        mVar.setVerticalScrollBarEnabled(false);
        mVar.setVerticalScrollbarOverlay(false);
        mVar.getSettings().setSupportZoom(false);
        this.f18903b.setFocusable(true);
        this.f18903b.setBackgroundColor(0);
        j0 j0Var = new j0();
        this.f18904c = j0Var;
        this.f18903b.setWebChromeClient(j0Var);
        try {
            Context context = this.f18903b.getContext();
            ApplicationInfo applicationInfo = context != null ? context.getApplicationInfo() : null;
            if (applicationInfo == null || (applicationInfo.flags & 2) == 0) {
                z10 = false;
            }
            WebView.setWebContentsDebuggingEnabled(z10);
        } catch (Exception unused) {
            IAlog.a("Could not set web contents debugging flag", new Object[0]);
        }
        this.f18903b.setListener(this);
    }

    public final void i() {
        IAlog.a("IAWebViewController resetClick()", new Object[0]);
        c cVar = this.f18915n;
        if (cVar != null) {
            com.fyber.inneractive.sdk.util.r.f18828b.removeCallbacks(cVar);
        }
        d dVar = this.f18914m;
        if (dVar != null) {
            com.fyber.inneractive.sdk.util.r.f18828b.removeCallbacks(dVar);
        }
        this.f18911j = false;
    }

    public void setAdContent(com.fyber.inneractive.sdk.flow.x xVar) {
        this.f18920s = xVar;
    }

    public void setAdRequest(InneractiveAdRequest inneractiveAdRequest) {
        this.f18919r = inneractiveAdRequest;
    }

    public void setAdResponse(com.fyber.inneractive.sdk.response.e eVar) {
        this.f18921t = eVar;
    }

    public void setListener(j1 j1Var) {
        this.f18908g = j1Var;
    }

    public final void a(ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams) {
        m mVar = this.f18903b;
        if (mVar != null) {
            if (layoutParams != null) {
                viewGroup.addView(mVar, layoutParams);
            } else {
                viewGroup.addView(mVar);
            }
            com.fyber.inneractive.sdk.util.l0.f18811a.a(viewGroup.getContext(), this.f18903b, this);
            this.f18903b.setTapListener(this);
        }
    }

    public final m a(com.fyber.inneractive.sdk.config.global.r rVar) {
        boolean z10;
        int i10;
        int i11;
        int iMax;
        m mVar = new m();
        if (rVar != null) {
            com.fyber.inneractive.sdk.config.global.features.f fVar = (com.fyber.inneractive.sdk.config.global.features.f) rVar.a(com.fyber.inneractive.sdk.config.global.features.f.class);
            Boolean boolC = fVar.c("agg_res");
            boolean zBooleanValue = boolC != null ? boolC.booleanValue() : false;
            Integer numA = fVar.a("agg_res_ct");
            int iMax2 = Math.max(numA != null ? numA.intValue() : 500, 50);
            Integer numA2 = fVar.a("agg_res_rt");
            int iMax3 = Math.max(numA2 != null ? numA2.intValue() : 500, 50);
            Integer numA3 = fVar.a("agg_res_retries");
            z10 = zBooleanValue;
            i11 = iMax3;
            iMax = Math.max(numA3 != null ? numA3.intValue() : 2, 1);
            i10 = iMax2;
        } else {
            z10 = false;
            i10 = 500;
            i11 = 500;
            iMax = 2;
        }
        k0 k0Var = new k0(this, z10, i10, i11, iMax);
        this.f18905d = k0Var;
        mVar.setWebViewClient(k0Var);
        return mVar;
    }

    @Override // com.fyber.inneractive.sdk.util.m0
    public final void a(float f10, Rect rect) {
        if (f10 == this.f18909h && rect.equals(this.f18910i)) {
            return;
        }
        this.f18909h = f10;
        this.f18910i.set(rect);
        m mVar = this.f18903b;
        if (mVar != null) {
            mVar.a();
        }
    }

    @Override // com.fyber.inneractive.sdk.web.j
    public boolean a(WebView webView, String str) {
        IAlog.a("%shandleUrl called with: %s", IAlog.a(this), str);
        if (this.f18903b == null) {
            IAlog.a("handleUrl: web view already destroyed. Cannot handle url", new Object[0]);
            return false;
        }
        if (com.fyber.inneractive.sdk.util.j1.a(str)) {
            this.f18903b.loadUrl("chrome://crash");
            return true;
        }
        if (str != null && str.startsWith("data:")) {
            return false;
        }
        com.fyber.inneractive.sdk.util.g1 g1VarG = g();
        if (a(str, g1VarG)) {
            return true;
        }
        a(new h(this, str, g1VarG));
        return true;
    }

    public void a(boolean z10) {
        IAlog.a("%sonWebViewVisibilityChanged called with: %s", IAlog.a(this), Boolean.valueOf(z10));
        j1 j1Var = this.f18908g;
        if (j1Var != null) {
            j1Var.a(z10);
        }
    }

    @Override // com.fyber.inneractive.sdk.web.j
    public void a() {
        j1 j1Var = this.f18908g;
        if (j1Var != null) {
            j1Var.a();
        }
        b(true);
    }

    public final void a(f fVar) {
        IAlog.e("IAWebViewController Web view click detected", new Object[0]);
        if (this.f18911j) {
            IAlog.e("IAWebViewController Native click detected before web view request. Processing click", new Object[0]);
            fVar.d();
            i();
            return;
        }
        if (this.f18912k) {
            IAlog.e("IAWebViewController Native click was not detected yet. Caching click request and waiting", new Object[0]);
            d dVar = this.f18914m;
            if (dVar != null) {
                com.fyber.inneractive.sdk.util.r.f18828b.removeCallbacks(dVar);
            }
            this.f18913l = fVar;
            if (this.f18914m != null) {
                com.fyber.inneractive.sdk.util.r.f18828b.postDelayed(this.f18914m, IAConfigManager.O.f15250u.f15418b.a("click_timeout", 1000, 1000));
                return;
            }
            return;
        }
        d dVar2 = this.f18914m;
        if (dVar2 != null) {
            com.fyber.inneractive.sdk.util.r.f18828b.removeCallbacks(dVar2);
        }
        this.f18913l = null;
        fVar.d();
    }
}
