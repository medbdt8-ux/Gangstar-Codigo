package com.fyber.inneractive.sdk.activities;

import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InneractiveInternalBrowserActivity f15079a;

    public e(InneractiveInternalBrowserActivity inneractiveInternalBrowserActivity) {
        this.f15079a = inneractiveInternalBrowserActivity;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i10) {
        this.f15079a.setTitle("Page is Loading...");
        this.f15079a.setProgress(i10 * 100);
        if (i10 == 100) {
            this.f15079a.setTitle(webView.getUrl());
        }
    }
}
