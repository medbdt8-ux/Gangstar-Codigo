package com.tapjoy;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import androidx.webkit.ProxyConfig;
import java.util.HashSet;

/* JADX INFO: loaded from: classes8.dex */
public final class i0 extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJSplitWebView f53228a;

    public i0(TJSplitWebView tJSplitWebView) {
        this.f53228a = tJSplitWebView;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (this.f53228a.f53112l.booleanValue()) {
            ProgressBar progressBar = this.f53228a.f53116p;
            if (progressBar != null) {
                progressBar.setProgress(0);
                this.f53228a.f53116p.setVisibility(8);
            }
            this.f53228a.isFirstOrLastPage();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (this.f53228a.f53112l.booleanValue()) {
            if (this.f53228a.f53117q.getText().toString().isEmpty()) {
                this.f53228a.f53117q.setText(TapjoyUrlFormatter.getDomain(str));
            }
            this.f53228a.f53116p.setVisibility(0);
        }
        TapjoyLog.d("onPageStarted: " + str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i10, String str, String str2) {
        TapjoyLog.d("onReceivedError: " + str2 + " firstUrl:" + this.f53228a.f53104d);
        TJSplitWebView tJSplitWebView = this.f53228a;
        if (tJSplitWebView.f53121u) {
            tJSplitWebView.showErrorDialog();
        } else if (str2.equals(tJSplitWebView.f53104d)) {
            this.f53228a.f53110j.dismissSplitView(null, null);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        TJWebView tJWebView = this.f53228a.f53101a;
        if (tJWebView != null) {
            ViewGroup viewGroup = (ViewGroup) tJWebView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.f53228a.f53101a);
                viewGroup.removeAllViews();
            }
            this.f53228a.f53101a.destroy();
            this.f53228a.f53101a = null;
        }
        TJAdUnitJSBridge tJAdUnitJSBridge = this.f53228a.f53110j;
        if (tJAdUnitJSBridge != null) {
            tJAdUnitJSBridge.cleanUpJSBridge();
            this.f53228a.f53110j = null;
        }
        TapjoyLog.w("WebView rendering process exited while instantiating a WebViewClient unexpectedly");
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        TJSplitWebView tJSplitWebView = this.f53228a;
        String str2 = tJSplitWebView.f53106f;
        Uri uri = tJSplitWebView.f53107g;
        if (str2 != null && uri != null && str != null && str.startsWith(str2)) {
            this.f53228a.f53111k.startActivity(new Intent("android.intent.action.VIEW", uri));
            this.f53228a.f53110j.dismissSplitView(null, null);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        HashSet hashSet;
        TapjoyLog.d("shouldOverrideUrlLoading: " + webResourceRequest.getUrl().toString());
        Uri uri = Uri.parse(webResourceRequest.getUrl().toString());
        if (uri != null) {
            String host = uri.getHost();
            String scheme = uri.getScheme();
            if (scheme != null && host != null && ((scheme.equals(ProxyConfig.MATCH_HTTP) || scheme.equals("https")) && ((hashSet = this.f53228a.f53108h) == null || !hashSet.contains(host)))) {
                this.f53228a.f53105e = webResourceRequest.getUrl().toString();
                return false;
            }
        }
        try {
            this.f53228a.f53111k.startActivity(new Intent("android.intent.action.VIEW", uri));
            if (this.f53228a.f53112l.booleanValue()) {
                return true;
            }
            this.f53228a.f53110j.dismissSplitView(null, null);
            return true;
        } catch (Exception e10) {
            TapjoyLog.e(e10.getMessage());
            return true;
        }
    }
}
