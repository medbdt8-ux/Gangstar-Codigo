package com.fyber.inneractive.sdk.flow.storepromo.controller.webview;

import com.fyber.inneractive.sdk.web.m;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f15832h;

    public a(b bVar) {
        this.f15832h = bVar;
        setWebViewClient(bVar);
        getSettings().setJavaScriptEnabled(true);
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        getSettings().setSupportZoom(false);
        setOverScrollMode(2);
    }

    @Override // com.fyber.inneractive.sdk.web.m, android.webkit.WebView
    public final void destroy() {
        b bVar = this.f15832h;
        bVar.f15834a = null;
        bVar.f15835b = null;
        super.destroy();
    }
}
