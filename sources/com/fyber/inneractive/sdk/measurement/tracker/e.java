package com.fyber.inneractive.sdk.measurement.tracker;

import android.webkit.WebView;
import com.fyber.inneractive.sdk.web.m;
import com.iab.omid.library.fyber.adsession.AdEvents;
import com.iab.omid.library.fyber.adsession.AdSession;
import com.iab.omid.library.fyber.adsession.AdSessionConfiguration;
import com.iab.omid.library.fyber.adsession.AdSessionContext;
import com.iab.omid.library.fyber.adsession.Partner;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AdSession f16053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AdEvents f16054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16055c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Partner f16056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WebView f16057e;

    public e(Partner partner, m mVar) {
        this.f16056d = partner;
        this.f16057e = mVar;
    }

    public abstract void a();

    public void a(m mVar) {
        AdSessionContext adSessionContextCreateHtmlAdSessionContext;
        try {
            AdSessionConfiguration adSessionConfigurationB = b();
            try {
                adSessionContextCreateHtmlAdSessionContext = AdSessionContext.createHtmlAdSessionContext(this.f16056d, mVar, "", "");
            } catch (Throwable unused) {
                adSessionContextCreateHtmlAdSessionContext = null;
            }
            AdSession adSessionCreateAdSession = AdSession.createAdSession(adSessionConfigurationB, adSessionContextCreateHtmlAdSessionContext);
            this.f16053a = adSessionCreateAdSession;
            adSessionCreateAdSession.registerAdView(mVar);
            this.f16053a.start();
        } catch (Throwable unused2) {
        }
    }

    public abstract AdSessionConfiguration b();

    public abstract void c();
}
