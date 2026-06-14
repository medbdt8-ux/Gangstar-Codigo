package com.iab.omid.library.applovin.publisher;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.internal.g;
import com.iab.omid.library.applovin.internal.h;
import com.iab.omid.library.applovin.utils.c;
import com.iab.omid.library.applovin.utils.f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b extends AdSessionStatePublisher {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WebView f32450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Long f32451h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<String, VerificationScriptResource> f32452i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f32453j;

    class a extends WebViewClient {
        a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
            if (b.this.getWebView() == webView) {
                Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                b.this.a((WebView) null);
            }
            webView.destroy();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.applovin.publisher.b$b, reason: collision with other inner class name */
    class RunnableC0375b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WebView f32455a;

        RunnableC0375b() {
            this.f32455a = b.this.f32450g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f32455a.destroy();
        }
    }

    public b(String str, Map<String, VerificationScriptResource> map, String str2) {
        super(str);
        this.f32451h = null;
        this.f32452i = map;
        this.f32453j = str2;
    }

    @Override // com.iab.omid.library.applovin.publisher.AdSessionStatePublisher
    public void b() {
        super.b();
        new Handler().postDelayed(new RunnableC0375b(), Math.max(4000 - (this.f32451h == null ? 4000L : TimeUnit.MILLISECONDS.convert(f.b() - this.f32451h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f32450g = null;
    }

    @Override // com.iab.omid.library.applovin.publisher.AdSessionStatePublisher
    public void i() {
        super.i();
        j();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    void j() {
        WebView webView = new WebView(g.b().a());
        this.f32450g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f32450g.getSettings().setAllowContentAccess(false);
        this.f32450g.getSettings().setAllowFileAccess(false);
        this.f32450g.setWebViewClient(new a());
        a(this.f32450g);
        h.a().c(this.f32450g, this.f32453j);
        for (String str : this.f32452i.keySet()) {
            h.a().d(this.f32450g, this.f32452i.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f32451h = Long.valueOf(f.b());
    }

    @Override // com.iab.omid.library.applovin.publisher.AdSessionStatePublisher
    public void a(com.iab.omid.library.applovin.adsession.a aVar, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            c.a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        a(aVar, adSessionContext, jSONObject);
    }
}
