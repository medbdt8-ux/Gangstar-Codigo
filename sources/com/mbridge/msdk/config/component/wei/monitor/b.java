package com.mbridge.msdk.config.component.wei.monitor;

import android.webkit.WebView;
import com.iab.omid.library.mmadbridge.adsession.AdSession;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    AdSession f41207a;

    public b(AdSession adSession) {
        this.f41207a = adSession;
    }

    public void a(WebView webView) {
        this.f41207a.registerAdView(webView);
    }
}
