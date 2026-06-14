package com.hyprmx.android.sdk.webview;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebView f32310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f32311b;

    public e(WebView webView, f fVar) {
        this.f32310a = webView;
        this.f32311b = fVar;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f32310a.setWebViewClient(new WebViewClient());
        w wVar = (w) this.f32311b.f32312a;
        wVar.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        HyprMXLog.d("onCreateWindow " + url);
        Intrinsics.checkNotNullParameter(url, "url");
        wVar.f32335c.a(url);
        return true;
    }
}
