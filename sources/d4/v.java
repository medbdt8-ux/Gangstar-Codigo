package d4;

import android.content.Intent;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import com.helpshift.AndroidOSUtil;
import com.helpshift.log.HSLogger;
import com.helpshift.util.ResourceCacheUtil;

/* JADX INFO: loaded from: classes7.dex */
public class v extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c4.d f54285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f54286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b4.d f54287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f54288d;

    v(c4.d dVar, b4.d dVar2, p pVar) {
        this.f54285a = dVar;
        this.f54287c = dVar2;
        this.f54288d = pVar;
    }

    private void a() {
        if (this.f54286b) {
            return;
        }
        this.f54285a.ensureCacheURLsListAvailable();
        this.f54286b = true;
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        super.onPageCommitVisible(webView, str);
        this.f54288d.onWCPageCommitVisible();
        HSLogger.d("ChatWebClient", "onPageCommitVisible called for url: " + str);
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (AndroidOSUtil.currentOSAPILevel() < 21) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        if (!"GET".equalsIgnoreCase(webResourceRequest.getMethod())) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        a();
        if (!this.f54285a.shouldCacheUrl(webResourceRequest.getUrl().getPath())) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        WebResourceResponse webResourceResponse = ResourceCacheUtil.getWebResourceResponse(this.f54285a, webResourceRequest);
        if (webResourceResponse != null) {
            return webResourceResponse;
        }
        WebResourceResponse webResourceResponseShouldInterceptRequest = super.shouldInterceptRequest(webView, webResourceRequest);
        if (webResourceResponseShouldInterceptRequest != null) {
            HSLogger.d("ChatWebClient", "Webview response received for request-" + webResourceRequest + " status:" + webResourceResponseShouldInterceptRequest.getStatusCode() + " MimeType:" + webResourceResponseShouldInterceptRequest.getMimeType());
        } else {
            HSLogger.e("ChatWebClient", "Webview response error for request-" + webResourceRequest.getUrl());
        }
        return webResourceResponseShouldInterceptRequest;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        this.f54287c.sendIntentToSystemApp(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        return true;
    }
}
