package com.fyber.inneractive.sdk.activities;

import android.view.View;
import android.webkit.WebView;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InneractiveInternalBrowserActivity f15085a;

    public k(InneractiveInternalBrowserActivity inneractiveInternalBrowserActivity) {
        this.f15085a = inneractiveInternalBrowserActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WebView webView = this.f15085a.f15064e;
        if (webView != null) {
            webView.reload();
            int i10 = IAlog.f18772a;
            this.f15085a.f15064e.getUrl();
        }
    }
}
