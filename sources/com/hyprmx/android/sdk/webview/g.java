package com.hyprmx.android.sdk.webview;

import android.graphics.Bitmap;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.n0;
import com.hyprmx.android.sdk.utility.o0;
import com.hyprmx.android.sdk.utility.p0;
import com.hyprmx.android.sdk.utility.q0;
import com.hyprmx.android.sdk.utility.r0;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f32313a;

    public g(h client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.f32313a = client;
    }

    public final void a(WebView webView) {
        String url;
        WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
        Intrinsics.checkNotNullExpressionValue(webBackForwardListCopyBackForwardList, "view.copyBackForwardList()");
        ArrayList history = new ArrayList();
        int size = webBackForwardListCopyBackForwardList.getSize();
        for (int i10 = 0; i10 < size; i10++) {
            String url2 = webBackForwardListCopyBackForwardList.getItemAtIndex(i10).getUrl();
            Intrinsics.checkNotNullExpressionValue(url2, "backForwardList.getItemAtIndex(index).url");
            history.add(url2);
        }
        try {
            url = new URL(webView.getUrl()).getHost();
        } catch (MalformedURLException unused) {
            url = webView.getUrl();
        }
        String str = url;
        h hVar = this.f32313a;
        boolean zCanGoBack = webView.canGoBack();
        boolean zCanGoForward = webView.canGoForward();
        int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
        WebHistoryItem currentItem = webBackForwardListCopyBackForwardList.getCurrentItem();
        String url3 = currentItem != null ? currentItem.getUrl() : null;
        String title = webView.getTitle();
        w wVar = (w) hVar;
        wVar.getClass();
        Intrinsics.checkNotNullParameter(history, "history");
        wVar.f32336d.a(zCanGoBack, zCanGoForward, currentIndex, url3, str, title, history);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        w wVar = (w) this.f32313a;
        wVar.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        wVar.f32336d.f(url);
        a(view);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView view, String url, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        w wVar = (w) this.f32313a;
        wVar.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        wVar.f32336d.d(url);
        a(view);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView view, int i10, String description, String failingUrl) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
        ((w) this.f32313a).a(description, String.valueOf(i10), failingUrl);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        StringBuilder sb2 = new StringBuilder("onRenderProcessGone for ");
        sb2.append(webView != null ? Integer.valueOf(webView.hashCode()) : null);
        HyprMXLog.d(sb2.toString());
        ((w) this.f32313a).x();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        h hVar = this.f32313a;
        String string = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
        return ((w) hVar).a(string, request.getUrl().getScheme(), request.isForMainFrame());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        h hVar = this.f32313a;
        String url = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(url, "request.url.toString()");
        boolean zIsForMainFrame = request.isForMainFrame();
        w wVar = (w) hVar;
        wVar.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(url, "url");
        r0 r0VarA = wVar.f32335c.a(zIsForMainFrame, url);
        if (Intrinsics.areEqual(r0VarA, n0.f32268b)) {
            return false;
        }
        if (!Intrinsics.areEqual(r0VarA, o0.f32270b) && !Intrinsics.areEqual(r0VarA, p0.f32273b)) {
            if (!(r0VarA instanceof q0)) {
                throw new NoWhenBranchMatchedException();
            }
            String str = ((q0) r0VarA).f32274b;
            i iVar = wVar.f32333a;
            if (iVar != null) {
                ((d) iVar).b(str, null);
            }
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(error, "error");
        ((w) this.f32313a).a(error.getDescription().toString(), String.valueOf(error.getErrorCode()), String.valueOf(view.getUrl()));
    }
}
