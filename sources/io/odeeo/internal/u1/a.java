package io.odeeo.internal.u1;

import android.net.Uri;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public b f75378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f75379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f75380c;

    @Override // android.webkit.WebViewClient
    public synchronized void onPageFinished(@NotNull WebView webView, @Nullable String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (!this.f75379b) {
            this.f75379b = true;
            b bVar = this.f75378a;
            if (bVar != null) {
                bVar.onLoaded();
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(@Nullable WebView webView, int i10, @Nullable String str, @Nullable String str2) {
    }

    public final void resetState() {
        this.f75379b = false;
        this.f75380c = false;
    }

    public final void setListener(@Nullable b bVar) {
        this.f75378a = bVar;
        this.f75379b = false;
        this.f75380c = false;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable String str) {
        return false;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest, @Nullable WebResourceError webResourceError) {
        String string;
        if (webResourceRequest == null || !webResourceRequest.isForMainFrame() || webResourceError == null || this.f75380c) {
            return;
        }
        this.f75380c = true;
        int errorCode = webResourceError.getErrorCode();
        CharSequence description = webResourceError.getDescription();
        if (description == null || (string = description.toString()) == null) {
            string = "Unknown error";
        }
        b bVar = this.f75378a;
        if (bVar == null) {
            return;
        }
        bVar.onError(errorCode, string, "modern_api_error");
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest) {
        Uri url;
        String string = (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) ? null : url.toString();
        if (string == null) {
            return false;
        }
        if (!j.startsWith$default(string, "http://", false, 2, (Object) null) && !j.startsWith$default(string, "https://", false, 2, (Object) null)) {
            return false;
        }
        b bVar = this.f75378a;
        if (bVar == null) {
            return true;
        }
        bVar.onAdClicked(string);
        return true;
    }
}
