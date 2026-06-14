package io.bidmachine.iab.mraid;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ironsource.sdk.controller.f;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.bridge.JsBridgeHandler;
import io.bidmachine.iab.utils.Logger;
import io.bidmachine.iab.utils.Utils;
import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f56708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f56709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MraidWebView f56710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f56711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f56712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f56713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MraidViewState f56714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MraidOrientationProperties f56715h;

    public interface a {
        void onCalendarEvent(@Nullable String str);

        void onClose();

        void onError(@NonNull IabError iabError);

        void onExpand(@Nullable String str);

        void onLoaded();

        void onOpen(@NonNull String str);

        void onOpenPrivacySheet(@NonNull String str);

        void onOrientation(@NonNull MraidOrientationProperties mraidOrientationProperties);

        void onPageFinished(@NonNull String str);

        void onPlayVideo(@Nullable String str);

        void onResize(@NonNull k kVar);

        void onStorePicture(@Nullable String str);

        void onUseCustomClose(boolean z10);

        void onViewableChanged(boolean z10);
    }

    private class d implements u {
        private d() {
        }

        @Override // io.bidmachine.iab.mraid.u
        public void onMraidScreenMetricsChanged(l lVar) {
            if (!t.this.f56711d.get() || t.this.f56714g == MraidViewState.HIDDEN) {
                return;
            }
            t.this.applyScreenMetrics(lVar);
        }

        @Override // io.bidmachine.iab.mraid.u
        public void onViewableChanged(boolean z10) {
            if (t.this.f56711d.get()) {
                t.this.applyViewable(z10);
            }
            t.this.f56708a.onViewableChanged(z10);
        }
    }

    public t(@NonNull Context context, @NonNull a aVar, long j10) {
        this.f56708a = aVar;
        this.f56709b = j10;
        MraidWebView mraidWebView = new MraidWebView(context);
        this.f56710c = mraidWebView;
        mraidWebView.setWebViewClient(new c());
        mraidWebView.setMraidWebViewListener(new d());
        this.f56712e = false;
        this.f56713f = false;
        this.f56714g = MraidViewState.LOADING;
        this.f56711d = new AtomicBoolean(false);
    }

    private void b() {
        i("mraid.nativeCallComplete();");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        Map<String, String> commandUrl;
        MraidLog.d("MraidWebViewController", "handleJsCommand - %s", str);
        try {
            commandUrl = MraidUtils.parseCommandUrl(str);
        } catch (Throwable th) {
            MraidLog.e("MraidWebViewController", th);
        }
        if (commandUrl == null) {
            return;
        }
        String str2 = commandUrl.get(f.b.f39144g);
        if (str2 == null) {
            MraidLog.w("MraidWebViewController", "handleJsCommand not found", new Object[0]);
        } else {
            e(str2, commandUrl);
            b();
        }
    }

    private void e(String str, Map map) {
        str.hashCode();
        switch (str) {
            case "playVideo":
                this.f56708a.onPlayVideo((String) map.get("url"));
                break;
            case "openPrivacySheet":
                String str2 = (String) map.get("data");
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        this.f56708a.onOpenPrivacySheet(new String(Base64.decode(str2, 2)));
                    } catch (Throwable unused) {
                        MraidLog.e("MraidWebViewController", "data must be base64 encoded json", new Object[0]);
                        return;
                    }
                    break;
                } else {
                    MraidLog.e("MraidWebViewController", "data is null or empty", new Object[0]);
                    break;
                }
                break;
            case "expand":
                m((String) map.get("url"));
                break;
            case "loaded":
                this.f56708a.onLoaded();
                break;
            case "noFill":
                this.f56708a.onError(IabError.noFIll("Fired noFill event from mraid.js"));
                break;
            case "resize":
                MraidLog.d("MraidWebViewController", "mraid.resize is not supported", new Object[0]);
                break;
            case "createCalendarEvent":
                this.f56708a.onCalendarEvent((String) map.get("eventJSON"));
                break;
            case "open":
                String str3 = (String) map.get("url");
                if (TextUtils.isEmpty(str3)) {
                    MraidLog.e("MraidWebViewController", "url is null or empty", new Object[0]);
                    break;
                } else {
                    k(str3);
                    break;
                }
                break;
            case "close":
                this.f56708a.onClose();
                break;
            case "setOrientationProperties":
                MraidOrientationProperties mraidOrientationProperties = new MraidOrientationProperties(Boolean.parseBoolean((String) map.get("allowOrientationChange")), MraidOrientationProperties.forceOrientationFromString((String) map.get("forceOrientation")));
                this.f56715h = mraidOrientationProperties;
                this.f56708a.onOrientation(mraidOrientationProperties);
                break;
            case "storePicture":
                this.f56708a.onStorePicture((String) map.get("url"));
                break;
            case "useCustomClose":
                boolean z10 = Boolean.parseBoolean((String) map.get("useCustomClose"));
                if (this.f56712e != z10) {
                    this.f56712e = z10;
                    this.f56708a.onUseCustomClose(z10);
                    break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(String str) {
        if (!this.f56710c.wasClicked()) {
            MraidLog.d("MraidWebViewController", "Can't open url because webView wasn't clicked", new Object[0]);
        } else {
            this.f56708a.onOpen(str);
            this.f56710c.resetClicked();
        }
    }

    private void m(String str) {
        if (this.f56709b == 0 || System.currentTimeMillis() - this.f56710c.getClickTimeMs() > this.f56709b) {
            return;
        }
        this.f56708a.onExpand(str);
    }

    public void applyClick(int i10, int i11) {
        i(String.format("(function click(x, y) {var ev = new MouseEvent('click', {    'view': window,    'bubbles': true,    'cancelable': true,    'screenX': x,    'screenY': y});var el = document.elementFromPoint(x, y);if (el !== null) {      el.dispatchEvent(ev); }})(%s, %s)", Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    public void applyLogLevel(@Nullable Logger.LogLevel logLevel) {
        if (logLevel == Logger.LogLevel.debug) {
            i("mraid.logLevel = mraid.LogLevelEnum.DEBUG;");
            return;
        }
        if (logLevel == Logger.LogLevel.info) {
            i("mraid.logLevel = mraid.LogLevelEnum.INFO;");
            return;
        }
        if (logLevel == Logger.LogLevel.warning) {
            i("mraid.logLevel = mraid.LogLevelEnum.WARNING;");
        } else if (logLevel == Logger.LogLevel.error) {
            i("mraid.logLevel = mraid.LogLevelEnum.ERROR;");
        } else if (logLevel == Logger.LogLevel.none) {
            i("mraid.logLevel = mraid.LogLevelEnum.NONE;");
        }
    }

    public void applyPlacement(@Nullable MraidPlacementType mraidPlacementType) {
        if (mraidPlacementType == null) {
            return;
        }
        i("mraid.setPlacementType('" + mraidPlacementType.g() + "');");
    }

    public void applyScreenMetrics(@NonNull l lVar) {
        Rect screenRectDp = lVar.getScreenRectDp();
        Rect rootViewRectDp = lVar.getRootViewRectDp();
        i("mraid.setScreenSize(" + screenRectDp.width() + "," + screenRectDp.height() + ");mraid.setMaxSize(" + rootViewRectDp.width() + "," + rootViewRectDp.height() + ");mraid.setCurrentPosition(" + Utils.stringifyRect(lVar.getCurrentAdRectDp()) + ");mraid.setDefaultPosition(" + Utils.stringifyRect(lVar.getDefaultAdRectDp()) + ");mraid.fireSizeChangeEvent(" + Utils.stringifySize(lVar.getCurrentAdRectDp()) + ");");
    }

    public void applyState(@NonNull MraidViewState mraidViewState) {
        this.f56714g = mraidViewState;
        i("mraid.fireStateChangeEvent('" + mraidViewState.toJsString() + "');");
    }

    public void applySupportedServices(@NonNull h hVar) {
        i("mraid.setSupports(mraid.SUPPORTED_FEATURES.CALENDAR, " + hVar.isCalendarFeatureAvailable() + ");mraid.setSupports(mraid.SUPPORTED_FEATURES.INLINEVIDEO, " + hVar.isInlineVideoFeatureAvailable() + ");mraid.setSupports(mraid.SUPPORTED_FEATURES.SMS, " + hVar.isSmsFeatureAvailable() + ");mraid.setSupports(mraid.SUPPORTED_FEATURES.STOREPICTURE, " + hVar.isStorePictureFeatureAvailable() + ");mraid.setSupports(mraid.SUPPORTED_FEATURES.TEL, " + hVar.isTelFeatureAvailable() + ");");
    }

    public void applyViewable(boolean z10) {
        i("mraid.fireViewableChangeEvent(" + z10 + ");");
    }

    public void destroy() {
        MraidWebView mraidWebView = this.f56710c;
        Utils.removeFromParent(mraidWebView);
        mraidWebView.destroy();
    }

    @Nullable
    public MraidOrientationProperties getLastOrientationProperties() {
        return this.f56715h;
    }

    @NonNull
    public l getMraidScreenMetrics() {
        return this.f56710c.getMraidScreenMetrics();
    }

    @NonNull
    public MraidWebView getMraidWebView() {
        return this.f56710c;
    }

    void i(String str) {
        this.f56710c.injectJs(str);
    }

    public boolean isReceivedJsError() {
        return this.f56713f;
    }

    public boolean isUseCustomClose() {
        return this.f56712e;
    }

    public boolean isViewable() {
        return this.f56710c.isViewable();
    }

    public void load(@NonNull String str) {
        this.f56711d.set(false);
        this.f56710c.loadUrl(str);
    }

    public void notifyReady() {
        i("mraid.fireReadyEvent();");
    }

    public void reset() {
        this.f56710c.reset();
    }

    private class c extends WebViewClient {
        private c() {
        }

        private WebResourceResponse a() {
            String strH = MraidUtils.h();
            Charset charset = StandardCharsets.UTF_8;
            return new WebResourceResponse("text/javascript", charset.name(), new ByteArrayInputStream(strH.getBytes(charset)));
        }

        private void b(String str, String str2, int i10) {
            MraidLog.d("MraidWebViewController", "onError: %s / %s / %d", str, str2, Integer.valueOf(i10));
            if (str2 == null || !str2.contains("ERR_INTERNET_DISCONNECTED")) {
                return;
            }
            t.this.f56713f = true;
        }

        boolean c(Uri uri) {
            return "mraid.js".equals(uri.getLastPathSegment());
        }

        boolean d(String str) {
            return c(Uri.parse(str.toLowerCase(Locale.US)));
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            MraidLog.d("MraidWebViewController", "onPageFinished", new Object[0]);
            if (t.this.f56711d.compareAndSet(false, true)) {
                t.this.f56708a.onPageFinished(str);
                t.this.f56710c.onPageFinished();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            MraidLog.d("MraidWebViewController", "onPageStarted", new Object[0]);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            Uri url = webResourceRequest.getUrl();
            b(url != null ? url.toString() : null, webResourceError.getDescription().toString(), webResourceError.getErrorCode());
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            MraidLog.d("MraidWebViewController", "onRenderProcessGone", new Object[0]);
            t.this.destroy();
            t.this.f56708a.onError(IabError.internal("WebViewClient - onRenderProcessGone"));
            return true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return c(webResourceRequest.getUrl()) ? a() : super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("mraid://")) {
                t.this.d(str);
                return true;
            }
            if (JsBridgeHandler.isHandled(str)) {
                JsBridgeHandler.handleJsCommand(t.this.f56710c, str);
                return true;
            }
            t.this.k(str);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            if (d(str)) {
                return a();
            }
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            b(str2, str, i10);
            super.onReceivedError(webView, i10, str, str2);
        }
    }

    public void load(@Nullable String str, @NonNull String str2, @Nullable String str3, @Nullable String str4) {
        this.f56711d.set(false);
        this.f56710c.loadDataWithBaseURL(str, str2, str3, str4, null);
    }
}
