package com.tapjoy;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.FileInputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJAdUnit f53208a;

    public d(TJAdUnit tJAdUnit) {
        this.f53208a = tJAdUnit;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        TJAdUnitJSBridge tJAdUnitJSBridge;
        TapjoyLog.d("onPageFinished: " + str);
        TJAdUnit tJAdUnit = this.f53208a;
        if (tJAdUnit.f52965j) {
            return;
        }
        TJAdUnitActivity tJAdUnitActivity = tJAdUnit.f52957b;
        if (tJAdUnitActivity != null) {
            tJAdUnitActivity.setProgressSpinnerVisibility(false);
        }
        TJAdUnit tJAdUnit2 = this.f53208a;
        tJAdUnit2.f52965j = true;
        if (tJAdUnit2.f52961f && (tJAdUnitJSBridge = tJAdUnit2.f52958c) != null) {
            tJAdUnitJSBridge.display();
        }
        TJAdUnitJSBridge tJAdUnitJSBridge2 = this.f53208a.f52958c;
        if (tJAdUnitJSBridge2 != null) {
            tJAdUnitJSBridge2.flushMessageQueue();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        TapjoyLog.d("onPageStarted: " + str);
        TJAdUnitJSBridge tJAdUnitJSBridge = this.f53208a.f52958c;
        if (tJAdUnitJSBridge != null) {
            tJAdUnitJSBridge.allowRedirect = true;
            tJAdUnitJSBridge.customClose = false;
            tJAdUnitJSBridge.closeRequested = false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i10, String str, String str2) {
        TapjoyLog.d("error:" + str);
        TJAdUnitActivity tJAdUnitActivity = this.f53208a.f52957b;
        if (tJAdUnitActivity != null) {
            tJAdUnitActivity.showErrorDialog();
        }
        if (this.f53208a.getSdkBeacon() != null) {
            com.tapjoy.internal.g0 sdkBeacon = this.f53208a.getSdkBeacon();
            if (!TextUtils.isEmpty(sdkBeacon.f53312d)) {
                HashMap map = new HashMap(sdkBeacon.f53310b);
                map.put("error", "loadFailure");
                new com.tapjoy.internal.f0(sdkBeacon, map).start();
            }
        }
        super.onReceivedError(webView, i10, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        TapjoyLog.e("WebView rendering process exited while instantiating a WebViewClient unexpectedly");
        if (this.f53208a.getSdkBeacon() != null) {
            com.tapjoy.internal.g0 sdkBeacon = this.f53208a.getSdkBeacon();
            if (!TextUtils.isEmpty(sdkBeacon.f53312d)) {
                HashMap map = new HashMap(sdkBeacon.f53310b);
                map.put("error", "terminated");
                new com.tapjoy.internal.f0(sdkBeacon, map).start();
            }
        }
        View view = this.f53208a.f52959d;
        if (view != null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.f53208a.f52959d);
            }
            this.f53208a.f52959d = null;
        }
        TJWebView tJWebView = this.f53208a.f52960e;
        if (tJWebView != null) {
            ViewGroup viewGroup2 = (ViewGroup) tJWebView.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.f53208a.f52960e);
            }
            this.f53208a.f52960e.removeAllViews();
            this.f53208a.f52960e.destroy();
            this.f53208a.f52960e = null;
        }
        TJAdUnitJSBridge tJAdUnitJSBridge = this.f53208a.f52958c;
        if (tJAdUnitJSBridge != null) {
            tJAdUnitJSBridge.cleanUpJSBridge();
            this.f53208a.f52958c = null;
        }
        TJAdUnitActivity tJAdUnitActivity = this.f53208a.f52957b;
        if (tJAdUnitActivity == null) {
            return true;
        }
        tJAdUnitActivity.finish();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebResourceResponse webResourceResponse;
        TapjoyCacheData cachedDataForURL = this.f53208a.f52967l.getCachedDataForURL(str);
        if (cachedDataForURL != null) {
            try {
                webResourceResponse = new WebResourceResponse(cachedDataForURL.getMimeType(), "UTF-8", new FileInputStream(cachedDataForURL.getLocalFilePath()));
            } catch (Exception unused) {
                webResourceResponse = null;
            }
            if (webResourceResponse != null) {
                TapjoyLog.d("Reading request for " + str + " from cache -- localPath: " + cachedDataForURL.getLocalFilePath());
                return webResourceResponse;
            }
        }
        return super.shouldInterceptRequest(webView, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x010c  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldOverrideUrlLoading(android.webkit.WebView r4, android.webkit.WebResourceRequest r5) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.d.shouldOverrideUrlLoading(android.webkit.WebView, android.webkit.WebResourceRequest):boolean");
    }
}
