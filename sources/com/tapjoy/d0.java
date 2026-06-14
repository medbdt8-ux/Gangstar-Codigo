package com.tapjoy;

import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJOfferwallDiscoverView f53209a;

    public d0(TJOfferwallDiscoverView tJOfferwallDiscoverView) {
        this.f53209a = tJOfferwallDiscoverView;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        this.f53209a.f53045b.flushMessageQueue();
        TJOfferwallDiscoverView tJOfferwallDiscoverView = this.f53209a;
        if (!tJOfferwallDiscoverView.f53049f && tJOfferwallDiscoverView.isLaidOut()) {
            this.f53209a.f53045b.display();
            this.f53209a.f53049f = true;
        }
        this.f53209a.f53050g = true;
    }
}
