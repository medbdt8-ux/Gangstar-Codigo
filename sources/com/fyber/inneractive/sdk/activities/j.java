package com.fyber.inneractive.sdk.activities;

import android.view.View;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InneractiveInternalBrowserActivity f15084a;

    public j(InneractiveInternalBrowserActivity inneractiveInternalBrowserActivity) {
        this.f15084a = inneractiveInternalBrowserActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WebView webView = this.f15084a.f15064e;
        if (webView == null || !webView.canGoForward()) {
            return;
        }
        this.f15084a.f15064e.goForward();
    }
}
