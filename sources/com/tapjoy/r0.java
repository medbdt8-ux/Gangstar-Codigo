package com.tapjoy;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes8.dex */
public final class r0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebView f53527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f53528b;

    public r0(WebView webView, String str) {
        this.f53527a = webView;
        this.f53528b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f53527a != null) {
            if (!this.f53528b.startsWith("javascript:")) {
                try {
                    this.f53527a.loadUrl(this.f53528b);
                    return;
                } catch (Exception e10) {
                    TapjoyLog.d("Exception in loadUrl. Device not supported. " + e10.getMessage());
                    return;
                }
            }
            try {
                String strReplaceFirst = this.f53528b.replaceFirst("javascript:", "");
                this.f53528b = strReplaceFirst;
                WebView webView = this.f53527a;
                if (webView == null) {
                    return;
                }
                webView.evaluateJavascript(strReplaceFirst, null);
            } catch (Exception unused) {
                TapjoyLog.d("Exception in evaluateJavascript. Device not supported.");
            }
        }
    }
}
