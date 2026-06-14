package com.helpshift.views;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebSettings;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes7.dex */
public class HSWebView extends WebView {
    public HSWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    private void a() {
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setSupportMultipleWindows(true);
        settings.setDomStorageEnabled(true);
        settings.setMixedContentMode(1);
        settings.setCacheMode(2);
        settings.setAllowFileAccess(true);
        setLayerType(2, null);
    }

    private void b() {
        if (isInEditMode()) {
            return;
        }
        a();
    }

    public void destroyCustomWebview() {
        removeAllViews();
        destroy();
    }

    public HSWebView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        b();
    }

    public HSWebView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        b();
    }

    public HSWebView(Context context, AttributeSet attributeSet, int i10, boolean z10) {
        super(context, attributeSet, i10, z10);
        b();
    }

    public HSWebView(Context context) {
        super(context);
        b();
    }
}
