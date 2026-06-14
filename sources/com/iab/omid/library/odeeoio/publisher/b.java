package com.iab.omid.library.odeeoio.publisher;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.odeeoio.adsession.AdSessionContext;
import com.iab.omid.library.odeeoio.adsession.VerificationScriptResource;
import com.iab.omid.library.odeeoio.internal.g;
import com.iab.omid.library.odeeoio.internal.h;
import com.iab.omid.library.odeeoio.utils.c;
import com.iab.omid.library.odeeoio.utils.f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b extends AdSessionStatePublisher {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WebView f33786g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Long f33787h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<String, VerificationScriptResource> f33788i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f33789j;

    public class a extends WebViewClient {
        public a() {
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

    /* JADX INFO: renamed from: com.iab.omid.library.odeeoio.publisher.b$b, reason: collision with other inner class name */
    public class RunnableC0411b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WebView f33791a;

        public RunnableC0411b() {
            this.f33791a = b.this.f33786g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f33791a.destroy();
        }
    }

    public b(String str, Map<String, VerificationScriptResource> map, String str2) {
        super(str);
        this.f33787h = null;
        this.f33788i = map;
        this.f33789j = str2;
    }

    @Override // com.iab.omid.library.odeeoio.publisher.AdSessionStatePublisher
    public void b() {
        super.b();
        new Handler().postDelayed(new RunnableC0411b(), Math.max(4000 - (this.f33787h == null ? 4000L : TimeUnit.MILLISECONDS.convert(f.b() - this.f33787h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f33786g = null;
    }

    @Override // com.iab.omid.library.odeeoio.publisher.AdSessionStatePublisher
    public void i() {
        super.i();
        j();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void j() {
        WebView webView = new WebView(g.b().a());
        this.f33786g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f33786g.getSettings().setAllowContentAccess(false);
        this.f33786g.getSettings().setAllowFileAccess(false);
        this.f33786g.setWebViewClient(new a());
        a(this.f33786g);
        h.a().c(this.f33786g, this.f33789j);
        for (String str : this.f33788i.keySet()) {
            h.a().d(this.f33786g, this.f33788i.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f33787h = Long.valueOf(f.b());
    }

    @Override // com.iab.omid.library.odeeoio.publisher.AdSessionStatePublisher
    public void a(com.iab.omid.library.odeeoio.adsession.a aVar, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            c.a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        a(aVar, adSessionContext, jSONObject);
    }
}
