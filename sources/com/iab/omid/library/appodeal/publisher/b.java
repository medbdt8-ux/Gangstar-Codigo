package com.iab.omid.library.appodeal.publisher;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.appodeal.adsession.AdSessionContext;
import com.iab.omid.library.appodeal.adsession.VerificationScriptResource;
import com.iab.omid.library.appodeal.internal.g;
import com.iab.omid.library.appodeal.internal.h;
import com.iab.omid.library.appodeal.utils.c;
import com.iab.omid.library.appodeal.utils.f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b extends AdSessionStatePublisher {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WebView f32586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Long f32587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<String, VerificationScriptResource> f32588i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f32589j;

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

    /* JADX INFO: renamed from: com.iab.omid.library.appodeal.publisher.b$b, reason: collision with other inner class name */
    class RunnableC0379b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WebView f32591a;

        RunnableC0379b() {
            this.f32591a = b.this.f32586g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f32591a.destroy();
        }
    }

    public b(String str, Map<String, VerificationScriptResource> map, String str2) {
        super(str);
        this.f32587h = null;
        this.f32588i = map;
        this.f32589j = str2;
    }

    @Override // com.iab.omid.library.appodeal.publisher.AdSessionStatePublisher
    public void b() {
        super.b();
        new Handler().postDelayed(new RunnableC0379b(), Math.max(4000 - (this.f32587h == null ? 4000L : TimeUnit.MILLISECONDS.convert(f.b() - this.f32587h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f32586g = null;
    }

    @Override // com.iab.omid.library.appodeal.publisher.AdSessionStatePublisher
    public void i() {
        super.i();
        j();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    void j() {
        WebView webView = new WebView(g.b().a());
        this.f32586g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f32586g.getSettings().setAllowContentAccess(false);
        this.f32586g.getSettings().setAllowFileAccess(false);
        this.f32586g.setWebViewClient(new a());
        a(this.f32586g);
        h.a().c(this.f32586g, this.f32589j);
        for (String str : this.f32588i.keySet()) {
            h.a().d(this.f32586g, this.f32588i.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f32587h = Long.valueOf(f.b());
    }

    @Override // com.iab.omid.library.appodeal.publisher.AdSessionStatePublisher
    public void a(com.iab.omid.library.appodeal.adsession.a aVar, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            c.a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        a(aVar, adSessionContext, jSONObject);
    }
}
