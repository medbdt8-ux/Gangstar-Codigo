package com.iab.omid.library.audiomob.publisher;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.audiomob.adsession.AdSessionContext;
import com.iab.omid.library.audiomob.adsession.VerificationScriptResource;
import com.iab.omid.library.audiomob.internal.g;
import com.iab.omid.library.audiomob.internal.h;
import com.iab.omid.library.audiomob.utils.c;
import com.iab.omid.library.audiomob.utils.f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b extends AdSessionStatePublisher {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WebView f32721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Long f32722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<String, VerificationScriptResource> f32723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f32724j;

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

    /* JADX INFO: renamed from: com.iab.omid.library.audiomob.publisher.b$b, reason: collision with other inner class name */
    class RunnableC0383b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WebView f32726a;

        RunnableC0383b() {
            this.f32726a = b.this.f32721g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f32726a.destroy();
        }
    }

    public b(String str, Map<String, VerificationScriptResource> map, String str2) {
        super(str);
        this.f32722h = null;
        this.f32723i = map;
        this.f32724j = str2;
    }

    @Override // com.iab.omid.library.audiomob.publisher.AdSessionStatePublisher
    public void b() {
        super.b();
        new Handler().postDelayed(new RunnableC0383b(), Math.max(4000 - (this.f32722h == null ? 4000L : TimeUnit.MILLISECONDS.convert(f.b() - this.f32722h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f32721g = null;
    }

    @Override // com.iab.omid.library.audiomob.publisher.AdSessionStatePublisher
    public void i() {
        super.i();
        j();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    void j() {
        WebView webView = new WebView(g.b().a());
        this.f32721g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f32721g.getSettings().setAllowContentAccess(false);
        this.f32721g.getSettings().setAllowFileAccess(false);
        this.f32721g.setWebViewClient(new a());
        a(this.f32721g);
        h.a().c(this.f32721g, this.f32724j);
        for (String str : this.f32723i.keySet()) {
            h.a().d(this.f32721g, this.f32723i.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f32722h = Long.valueOf(f.b());
    }

    @Override // com.iab.omid.library.audiomob.publisher.AdSessionStatePublisher
    public void a(com.iab.omid.library.audiomob.adsession.a aVar, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            c.a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        a(aVar, adSessionContext, jSONObject);
    }
}
