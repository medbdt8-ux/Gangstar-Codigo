package com.iab.omid.library.gameloft.publisher;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.gameloft.adsession.AdSessionContext;
import com.iab.omid.library.gameloft.adsession.VerificationScriptResource;
import com.iab.omid.library.gameloft.internal.g;
import com.iab.omid.library.gameloft.internal.h;
import com.iab.omid.library.gameloft.utils.c;
import com.iab.omid.library.gameloft.utils.f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b extends AdSessionStatePublisher {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WebView f33116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Long f33117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<String, VerificationScriptResource> f33118i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f33119j;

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

    /* JADX INFO: renamed from: com.iab.omid.library.gameloft.publisher.b$b, reason: collision with other inner class name */
    class RunnableC0395b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WebView f33121a;

        RunnableC0395b() {
            this.f33121a = b.this.f33116g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f33121a.destroy();
        }
    }

    public b(String str, Map<String, VerificationScriptResource> map, String str2) {
        super(str);
        this.f33117h = null;
        this.f33118i = map;
        this.f33119j = str2;
    }

    @Override // com.iab.omid.library.gameloft.publisher.AdSessionStatePublisher
    public void b() {
        super.b();
        new Handler().postDelayed(new RunnableC0395b(), Math.max(4000 - (this.f33117h == null ? 4000L : TimeUnit.MILLISECONDS.convert(f.b() - this.f33117h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f33116g = null;
    }

    @Override // com.iab.omid.library.gameloft.publisher.AdSessionStatePublisher
    public void i() {
        super.i();
        j();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    void j() {
        WebView webView = new WebView(g.b().a());
        this.f33116g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f33116g.getSettings().setAllowContentAccess(false);
        this.f33116g.getSettings().setAllowFileAccess(false);
        this.f33116g.setWebViewClient(new a());
        a(this.f33116g);
        h.a().c(this.f33116g, this.f33119j);
        for (String str : this.f33118i.keySet()) {
            h.a().c(this.f33116g, this.f33118i.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f33117h = Long.valueOf(f.b());
    }

    @Override // com.iab.omid.library.gameloft.publisher.AdSessionStatePublisher
    public void a(com.iab.omid.library.gameloft.adsession.a aVar, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            c.a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        a(aVar, adSessionContext, jSONObject);
    }
}
