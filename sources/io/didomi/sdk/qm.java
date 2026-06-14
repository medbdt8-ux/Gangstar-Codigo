package io.didomi.sdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Handler;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import io.didomi.sdk.qm;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class qm implements b9 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f67419d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private WebView f67420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f67421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public tm f67422c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends WebChromeClient {
        b() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(@NotNull ConsoleMessage consoleMessage) {
            Intrinsics.checkNotNullParameter(consoleMessage, "consoleMessage");
            if (consoleMessage.messageLevel().compareTo(ConsoleMessage.MessageLevel.ERROR) >= 0) {
                qm qmVar = qm.this;
                String strMessage = consoleMessage.message();
                Intrinsics.checkNotNullExpressionValue(strMessage, "message(...)");
                qmVar.c(strMessage);
            }
            return super.onConsoleMessage(consoleMessage);
        }
    }

    public static final class c extends WebViewClient {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f67425b;

        c(Integer num) {
            this.f67425b = num;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(@NotNull WebView view, @NotNull String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            qm.this.a(true);
            qm qmVar = qm.this;
            qmVar.a(qmVar.a().a(this.f67425b));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest, @Nullable WebResourceError webResourceError) {
            Log.e$default("Error while loading Web SDK Notice: " + ((webResourceError != null ? Integer.valueOf(webResourceError.getErrorCode()) : null) + " - " + ((Object) (webResourceError != null ? webResourceError.getDescription() : null))), null, 2, null);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(@Nullable WebView webView, @Nullable SslErrorHandler sslErrorHandler, @Nullable SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            Log.e$default("SSL error for url " + (sslError != null ? sslError.getUrl() : null) + ", code: " + (sslError != null ? Integer.valueOf(sslError.getPrimaryError()) : null), null, 2, null);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest) {
            Uri url;
            qm qmVar = qm.this;
            String string = (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) ? null : url.toString();
            if (string == null) {
                string = "";
            }
            return qmVar.b(string);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable String str) {
            qm qmVar = qm.this;
            if (str == null) {
                str = "";
            }
            return qmVar.b(str);
        }
    }

    public qm(@Nullable WebView webView, @Nullable tm tmVar) {
        this.f67420a = webView;
        if (tmVar != null) {
            a(tmVar);
        } else {
            s2 component$android_release = Didomi.Companion.getInstance().getComponent$android_release();
            if (component$android_release != null) {
                component$android_release.a(this);
            }
        }
        if (this.f67422c != null) {
            a().a(this);
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str) {
        Log.e$default("Javascript error: " + str, null, 2, null);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private final void d() {
        WebSettings settings;
        WebView webView = this.f67420a;
        if (webView == null || (settings = webView.getSettings()) == null) {
            return;
        }
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setCacheMode(-1);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccess(false);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 <= 29) {
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
        }
        if (i10 >= 26) {
            settings.setSafeBrowsingEnabled(true);
        }
    }

    public static final class d {
        d() {
        }

        public final void a() {
            qm.this.a().j();
            WebView webView = qm.this.f67420a;
            if (webView != null) {
                final qm qmVar = qm.this;
                new Handler(webView.getContext().getMainLooper()).post(new Runnable() { // from class: io.didomi.sdk.qq
                    @Override // java.lang.Runnable
                    public final void run() {
                        qm.d.a(qmVar);
                    }
                });
            }
        }

        @JavascriptInterface
        public final void onNoticeShown() {
            qm.this.a("showPreferences();");
        }

        @JavascriptInterface
        public final void onPreferencesClickCategoryAgree(@NotNull String categoryId) {
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            a();
        }

        @JavascriptInterface
        public final void onPreferencesClickCategoryDisagree(@NotNull String categoryId) {
            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
            a();
        }

        @JavascriptInterface
        public final void onPreferencesClickPurposeAgree(@NotNull String purposeId) {
            Intrinsics.checkNotNullParameter(purposeId, "purposeId");
            a();
        }

        @JavascriptInterface
        public final void onPreferencesClickPurposeDisagree(@NotNull String purposeId) {
            Intrinsics.checkNotNullParameter(purposeId, "purposeId");
            a();
        }

        @JavascriptInterface
        public final void onPreferencesShown() {
            qm.this.a("toggleFirstSlider();");
        }

        @JavascriptInterface
        public final void onSliderNotPresent() {
            a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(qm this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.c();
        }
    }

    public final void c() {
        if (this.f67422c != null) {
            a().a((b9) null);
        }
        WebView webView = this.f67420a;
        if (webView != null) {
            webView.removeJavascriptInterface("androidInterface");
        }
        WebView webView2 = this.f67420a;
        WebSettings settings = webView2 != null ? webView2.getSettings() : null;
        if (settings != null) {
            settings.setDomStorageEnabled(false);
        }
        this.f67420a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean b(String str) {
        Context context;
        if (a().a(str)) {
            return false;
        }
        WebView webView = this.f67420a;
        if (webView == null || (context = webView.getContext()) == null) {
            return true;
        }
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        return true;
    }

    public final void a(boolean z10) {
        this.f67421b = z10;
    }

    @NotNull
    public final tm a() {
        tm tmVar = this.f67422c;
        if (tmVar != null) {
            return tmVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    public final void a(@NotNull tm tmVar) {
        Intrinsics.checkNotNullParameter(tmVar, "<set-?>");
        this.f67422c = tmVar;
    }

    public static /* synthetic */ void a(qm qmVar, Object obj, Integer num, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            num = null;
        }
        qmVar.a(obj, num);
    }

    public /* synthetic */ qm(WebView webView, tm tmVar, int i10, kotlin.jvm.internal.l lVar) {
        this(webView, (i10 & 2) != 0 ? null : tmVar);
    }

    @SuppressLint({"JavascriptInterface"})
    public final void a(@NotNull Object javaScriptInterface, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(javaScriptInterface, "javaScriptInterface");
        WebView webView = this.f67420a;
        if (webView != null) {
            webView.addJavascriptInterface(javaScriptInterface, "androidInterface");
            webView.setLayerType(1, null);
            webView.setWebChromeClient(new b());
            webView.setWebViewClient(new c(num));
            webView.loadUrl("file:///android_asset/webview/web_sdk.html");
            return;
        }
        this.f67421b = false;
    }

    public final void b() {
        a(this, new d(), null, 2, null);
    }

    @Override // io.didomi.sdk.b9
    public void a(@NotNull final String javascriptString) {
        Intrinsics.checkNotNullParameter(javascriptString, "javascriptString");
        try {
            if (this.f67421b) {
                final WebView webView = this.f67420a;
                if (webView != null) {
                    new Handler(webView.getContext().getMainLooper()).post(new Runnable() { // from class: io.didomi.sdk.pq
                        @Override // java.lang.Runnable
                        public final void run() {
                            qm.a(webView, javascriptString);
                        }
                    });
                }
                Log.d$default("JS injection completed.", null, 2, null);
                return;
            }
            Log.d$default("Page is not loaded yet, JS was not injected.", null, 2, null);
        } catch (Exception e10) {
            Log.e("Error while injecting JS: " + e10.getMessage(), e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(WebView it, String javascriptString) {
        Intrinsics.checkNotNullParameter(it, "$it");
        Intrinsics.checkNotNullParameter(javascriptString, "$javascriptString");
        it.evaluateJavascript(javascriptString, null);
    }
}
