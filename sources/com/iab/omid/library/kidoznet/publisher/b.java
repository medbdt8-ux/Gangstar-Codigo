package com.iab.omid.library.kidoznet.publisher;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.kidoznet.adsession.AdSessionContext;
import com.iab.omid.library.kidoznet.adsession.VerificationScriptResource;
import com.iab.omid.library.kidoznet.internal.g;
import com.iab.omid.library.kidoznet.internal.h;
import com.iab.omid.library.kidoznet.utils.c;
import com.iab.omid.library.kidoznet.utils.f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b extends AdSessionStatePublisher {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WebView f33517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Long f33518h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<String, VerificationScriptResource> f33519i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f33520j;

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

    /* JADX INFO: renamed from: com.iab.omid.library.kidoznet.publisher.b$b, reason: collision with other inner class name */
    class RunnableC0403b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WebView f33522a;

        RunnableC0403b() {
            this.f33522a = b.this.f33517g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f33522a.destroy();
        }
    }

    public b(String str, Map<String, VerificationScriptResource> map, String str2) {
        super(str);
        this.f33518h = null;
        this.f33519i = map;
        this.f33520j = str2;
    }

    @Override // com.iab.omid.library.kidoznet.publisher.AdSessionStatePublisher
    public void b() {
        super.b();
        new Handler().postDelayed(new RunnableC0403b(), Math.max(4000 - (this.f33518h == null ? 4000L : TimeUnit.MILLISECONDS.convert(f.b() - this.f33518h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f33517g = null;
    }

    @Override // com.iab.omid.library.kidoznet.publisher.AdSessionStatePublisher
    public void i() {
        super.i();
        j();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    void j() {
        WebView webView = new WebView(g.b().a());
        this.f33517g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f33517g.getSettings().setAllowContentAccess(false);
        this.f33517g.getSettings().setAllowFileAccess(false);
        this.f33517g.setWebViewClient(new a());
        a(this.f33517g);
        h.a().c(this.f33517g, this.f33520j);
        for (String str : this.f33519i.keySet()) {
            h.a().c(this.f33517g, this.f33519i.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f33518h = Long.valueOf(f.b());
    }

    @Override // com.iab.omid.library.kidoznet.publisher.AdSessionStatePublisher
    public void a(com.iab.omid.library.kidoznet.adsession.a aVar, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            c.a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        a(aVar, adSessionContext, jSONObject);
    }
}
