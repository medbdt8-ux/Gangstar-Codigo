package com.tapjoy;

import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.webkit.URLUtil;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes8.dex */
public final class q0 extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJWebViewActivity f53524a;

    public q0(TJWebViewActivity tJWebViewActivity) {
        this.f53524a = tJWebViewActivity;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        this.f53524a.f53159g.flushMessageQueue();
        this.f53524a.f53159g.display();
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i10, String str, String str2) {
        super.onReceivedError(webView, i10, str, str2);
        if (webView != null) {
            webView.loadUrl(AndroidWebViewClient.BLANK_PAGE);
        }
        this.f53524a.showErrorDialog();
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        TJWebViewActivity tJWebViewActivity = this.f53524a;
        String string = webResourceRequest.getUrl().toString();
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) tJWebViewActivity.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                if (activeNetworkInfo.isConnected() && URLUtil.isValidUrl(string)) {
                    try {
                        if (string.startsWith("https://" + new URL(TapjoyConnectCore.getInstance().getHostURL()).getHost()) || string.startsWith(TapjoyConnectCore.getInstance().getRedirectDomain()) || string.startsWith(TapjoyUtil.getRedirectDomain(TapjoyConnectCore.getInstance().getPlacementURL()))) {
                            return false;
                        }
                    } catch (MalformedURLException unused) {
                    }
                    if (tJWebViewActivity.f53159g.allowRedirect) {
                        Uri uri = Uri.parse(string);
                        Intent intent = new Intent();
                        intent.setAction("android.intent.action.VIEW");
                        intent.setData(uri);
                        intent.addFlags(268435456);
                        if (tJWebViewActivity.f53158f.getContext() != null) {
                            try {
                                tJWebViewActivity.f53158f.getContext().startActivity(intent);
                                return true;
                            } catch (Exception e10) {
                                TapjoyLog.e("Exception in loading URL. " + e10.getMessage());
                            }
                        }
                    } else if (string.startsWith("javascript:")) {
                        try {
                            tJWebViewActivity.f53158f.evaluateJavascript(string.replaceFirst("javascript:", ""), null);
                            return true;
                        } catch (Exception e11) {
                            TapjoyLog.e("Exception in evaluateJavascript. Device not supported. " + e11);
                        }
                    }
                    return false;
                }
            }
        } catch (Exception e12) {
            TapjoyLog.d("Exception getting NetworkInfo: " + e12.getLocalizedMessage());
        }
        tJWebViewActivity.showErrorDialog();
        return true;
    }
}
