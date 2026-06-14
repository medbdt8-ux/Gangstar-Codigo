package io.odeeo.internal.u1;

import android.webkit.WebSettings;
import android.webkit.WebView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface g {

    public static final class a implements g {
        @Override // io.odeeo.internal.u1.g
        public void configure(@NotNull WebView webView) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            webView.setFocusable(false);
            webView.setHorizontalScrollBarEnabled(false);
            webView.setOverScrollMode(2);
            webView.setScrollBarStyle(33554432);
            webView.setVerticalScrollBarEnabled(false);
            webView.setVisibility(8);
            WebSettings settings = webView.getSettings();
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setJavaScriptEnabled(true);
            settings.setSupportZoom(false);
            settings.setDisplayZoomControls(false);
            settings.setDomStorageEnabled(true);
            settings.setAllowFileAccess(false);
            settings.setAllowContentAccess(false);
            settings.setCacheMode(2);
        }
    }

    void configure(@NotNull WebView webView);
}
