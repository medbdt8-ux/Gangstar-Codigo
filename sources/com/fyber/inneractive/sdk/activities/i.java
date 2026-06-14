package com.fyber.inneractive.sdk.activities;

import android.view.View;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InneractiveInternalBrowserActivity f15083a;

    public i(InneractiveInternalBrowserActivity inneractiveInternalBrowserActivity) {
        this.f15083a = inneractiveInternalBrowserActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WebView webView = this.f15083a.f15064e;
        if (webView == null || !webView.canGoBack()) {
            return;
        }
        this.f15083a.f15064e.goBack();
    }
}
