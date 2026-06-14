package com.iab.omid.library.jungroup.publisher;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends b {
    public c(WebView webView, String str) {
        super(str);
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        a(webView);
    }
}
