package com.fyber.inneractive.sdk.web;

import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.util.IAlog;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class v0 implements com.fyber.inneractive.sdk.ignite.r {
    public boolean B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebView f18982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.ignite.h f18983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.fyber.inneractive.sdk.ignite.m f18985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f18986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f18987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f18988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.flow.v f18989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public t0 f18990i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f18992k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.config.global.r f18994m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f18996o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public n0 f18997p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public WeakReference f18998q;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f18991j = "invalid_task_id";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f18993l = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f18995n = 10;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f18999r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f19000s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AtomicInteger f19001t = new AtomicInteger(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AtomicBoolean f19002u = new AtomicBoolean(false);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AtomicBoolean f19003v = new AtomicBoolean(false);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f19004w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f19005x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f19006y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f19007z = false;
    public boolean A = false;
    public boolean C = false;
    public boolean D = false;
    public final m0 E = new m0(this);

    public v0(w0 w0Var) {
        this.f18984c = w0Var.f19009a;
        this.f18985d = w0Var.f19010b;
        this.f18986e = w0Var.f19011c;
        this.f18994m = w0Var.f19012d;
        this.f18987f = w0Var.f19013e;
        this.f18988g = w0Var.f19014f;
        this.f18989h = w0Var.f19015g;
        com.fyber.inneractive.sdk.ignite.h hVar = IAConfigManager.O.E;
        this.f18983b = hVar;
        hVar.f16009h.add(this);
        this.f18982a = new WebView(com.fyber.inneractive.sdk.util.o.f18820a);
    }

    @Override // com.fyber.inneractive.sdk.ignite.r
    public final void a(String str, String str2) {
        if (str == null || str2 == null || !str2.equals(this.f18984c)) {
            return;
        }
        this.f18991j = str;
    }

    @Override // com.fyber.inneractive.sdk.ignite.r
    public final void b(String str) {
        this.f19007z = false;
        this.A = true;
        if (this.f18991j.equals(str)) {
            this.f18983b.m();
            d("onInstallationSuccess();");
        }
    }

    @Override // com.fyber.inneractive.sdk.ignite.r
    public final void c(String str) {
        com.fyber.inneractive.sdk.flow.v vVar;
        IIgniteServiceAPI iIgniteServiceAPI;
        if (this.f19003v.get() && str != null) {
            if (str.equals(com.fyber.inneractive.sdk.ignite.j.NOT_CONNECTED.a()) || str.equals(com.fyber.inneractive.sdk.ignite.j.SESSION_EXPIRED.a())) {
                if (this.f19001t.getAndIncrement() < 2) {
                    this.f18983b.a(new q0(this));
                    return;
                }
                com.fyber.inneractive.sdk.ignite.h hVar = this.f18983b;
                com.fyber.inneractive.sdk.ignite.l lVar = hVar.f16017p;
                if (lVar == null || !lVar.isConnected() || (iIgniteServiceAPI = hVar.f16003b) == null || !iIgniteServiceAPI.asBinder().isBinderAlive()) {
                    com.fyber.inneractive.sdk.ignite.j jVar = com.fyber.inneractive.sdk.ignite.j.FAILED_TO_BIND_SERVICE;
                    com.fyber.inneractive.sdk.ignite.h hVar2 = this.f18983b;
                    if (hVar2.f16010i || (vVar = this.f18989h) == null) {
                        return;
                    }
                    hVar2.f16010i = true;
                    vVar.a(com.fyber.inneractive.sdk.network.t.IGNITE_FLOW_FAILED_TO_START, null, jVar.a(), null);
                }
            }
        }
    }

    public final void d(String str) {
        com.fyber.inneractive.sdk.util.r.f18828b.post(new o0(this, str));
    }

    public final void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f18992k = str;
        WebSettings settings = this.f18982a.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setUseWideViewPort(true);
        this.f18982a.setInitialScale(1);
        this.f18982a.setBackgroundColor(-1);
        this.f18982a.setWebViewClient(this.E);
        WebView webView = this.f18982a;
        webView.setLongClickable(false);
        webView.setOnLongClickListener(new com.fyber.inneractive.sdk.util.p0());
        this.f18982a.addJavascriptInterface(new u0(this), "nativeInterface");
        this.f18982a.loadUrl(str);
        com.fyber.inneractive.sdk.config.global.r rVar = this.f18994m;
        if (rVar != null) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            Integer numA = ((com.fyber.inneractive.sdk.config.global.features.q) rVar.a(com.fyber.inneractive.sdk.config.global.features.q.class)).a("load_timeout");
            int i10 = 10;
            int iIntValue = numA != null ? numA.intValue() : 10;
            if (iIntValue < 30 && iIntValue > 2) {
                i10 = iIntValue;
            }
            long millis = timeUnit.toMillis(i10);
            this.f18995n = millis;
            IAlog.a("InternalStoreWebpageController: Starting load timeout with %d", Long.valueOf(millis));
        }
        this.f18996o = System.currentTimeMillis();
        n0 n0Var = new n0(this);
        this.f18997p = n0Var;
        com.fyber.inneractive.sdk.util.r.f18828b.postDelayed(n0Var, this.f18995n);
    }

    @Override // com.fyber.inneractive.sdk.ignite.r
    public final void a(String str) {
        this.f19007z = true;
        if (this.f18991j.equals(str)) {
            this.f18983b.m();
            d("onInstallStart();");
        }
    }

    @Override // com.fyber.inneractive.sdk.ignite.r
    public final void a(String str, int i10, double d10) {
        if (this.f18991j.equals(str)) {
            if (i10 == 0) {
                d(String.format("onDownloadProgress(%f);", Double.valueOf(d10)));
            } else {
                if (i10 != 1) {
                    return;
                }
                d("onInstallationProgress();");
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.ignite.r
    public final void a(String str, String str2, String str3) {
        com.fyber.inneractive.sdk.flow.v vVar;
        IIgniteServiceAPI iIgniteServiceAPI;
        if (this.D) {
            this.f19007z = false;
            if (this.f18991j.equals(str)) {
                this.f18983b.m();
                if (!this.f19003v.get() && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str2) && str2.equals("App already installed")) {
                    d("onInstallationSuccess();");
                    this.A = true;
                    return;
                }
            }
            if ((str2 != null && (str2.equals(com.fyber.inneractive.sdk.ignite.j.NOT_CONNECTED.a()) || str2.equals(com.fyber.inneractive.sdk.ignite.j.SESSION_EXPIRED.a()))) || !this.f18983b.n()) {
                if (this.f19001t.getAndIncrement() < 2) {
                    this.f18983b.a(new p0(this, str2, str3));
                    return;
                }
                this.f18983b.m();
                d("onInstallationFailed();");
                com.fyber.inneractive.sdk.ignite.h hVar = this.f18983b;
                com.fyber.inneractive.sdk.ignite.l lVar = hVar.f16017p;
                if (lVar == null || !lVar.isConnected() || (iIgniteServiceAPI = hVar.f16003b) == null || !iIgniteServiceAPI.asBinder().isBinderAlive()) {
                    com.fyber.inneractive.sdk.ignite.j jVar = com.fyber.inneractive.sdk.ignite.j.FAILED_TO_BIND_SERVICE;
                    com.fyber.inneractive.sdk.ignite.h hVar2 = this.f18983b;
                    if (!hVar2.f16010i && (vVar = this.f18989h) != null) {
                        hVar2.f16010i = true;
                        vVar.a(com.fyber.inneractive.sdk.network.t.IGNITE_FLOW_FAILED_TO_START, null, jVar.a(), null);
                    }
                }
            } else if (!TextUtils.equals(str2, com.fyber.inneractive.sdk.ignite.j.DOWNLOAD_IS_CANCELLED.a())) {
                this.f18983b.m();
                d("onInstallationFailed();");
            }
            com.fyber.inneractive.sdk.ignite.m mVar = this.f18985d;
            if (mVar != null) {
                this.f18989h.a(com.fyber.inneractive.sdk.network.t.IGNITE_FLOW_FAILED_TO_INSTALL_APP, str2, str3, mVar);
            }
        }
    }
}
