package i4;

import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import com.helpshift.AndroidOSUtil;
import com.helpshift.core.HSContext;
import com.helpshift.log.HSLogger;
import com.helpshift.util.ResourceCacheUtil;

/* JADX INFO: loaded from: classes7.dex */
public class n extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c4.d f55271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f55272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f55273c;

    public n(c4.d dVar, l lVar) {
        this.f55271a = dVar;
        this.f55273c = lVar;
    }

    private void a() {
        if (this.f55272b) {
            return;
        }
        this.f55271a.ensureCacheURLsListAvailable();
        this.f55272b = true;
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        super.onPageCommitVisible(webView, str);
        HSLogger.d("HelpcntrWebClient", "onPageCommitVisible called for HC");
        this.f55273c.onHCPageCommitVisible();
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        HSLogger.e("HelpcntrWebClient", "HelpCenter load failed.Failed Status " + webResourceError.getErrorCode());
        if (HSContext.getInstance().getDevice().isOnline()) {
            return;
        }
        HSLogger.e("HelpcntrWebClient", "No Internet Connection.Showing Retry UI");
        this.f55273c.onHelpcenterError();
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (AndroidOSUtil.currentOSAPILevel() < 21) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        if (!"GET".equalsIgnoreCase(webResourceRequest.getMethod())) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        a();
        if (!this.f55271a.shouldCacheUrl(webResourceRequest.getUrl().getPath())) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        WebResourceResponse webResourceResponse = ResourceCacheUtil.getWebResourceResponse(this.f55271a, webResourceRequest);
        if (webResourceResponse != null) {
            return webResourceResponse;
        }
        WebResourceResponse webResourceResponseShouldInterceptRequest = super.shouldInterceptRequest(webView, webResourceRequest);
        if (webResourceResponseShouldInterceptRequest != null) {
            HSLogger.d("HelpcntrWebClient", "Webview response received for request-" + webResourceRequest + " status:" + webResourceResponseShouldInterceptRequest.getStatusCode() + " MimeType:" + webResourceResponseShouldInterceptRequest.getMimeType());
        } else {
            HSLogger.e("HelpcntrWebClient", "Webview response error for request-" + webResourceRequest.getUrl());
        }
        return webResourceResponseShouldInterceptRequest;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!str.startsWith("https://") && !str.startsWith("http://")) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        webView.loadUrl(str);
        return false;
    }
}
