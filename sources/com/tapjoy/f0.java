package com.tapjoy;

import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJSplitWebView f53214a;

    public f0(TJSplitWebView tJSplitWebView) {
        this.f53214a = tJSplitWebView;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i10) {
        super.onProgressChanged(webView, i10);
        this.f53214a.f53116p.setProgress(i10);
        this.f53214a.isFirstOrLastPage();
    }
}
