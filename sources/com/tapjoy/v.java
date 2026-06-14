package com.tapjoy;

import android.app.Activity;
import android.webkit.WebView;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebView f53534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f53535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f53536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TJAdUnitJSBridge f53537d;

    public v(TJAdUnitJSBridge tJAdUnitJSBridge, WebView webView, boolean z10, boolean z11) {
        this.f53537d = tJAdUnitJSBridge;
        this.f53534a = webView;
        this.f53535b = z10;
        this.f53536c = z11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!(this.f53537d.f52977b.getContext() instanceof Activity)) {
            TapjoyLog.e("Unable to present offerwall. No Activity context provided.");
            return;
        }
        if (!this.f53535b) {
            this.f53534a.setVisibility(4);
            if (this.f53534a.getParent() instanceof RelativeLayout) {
                ((RelativeLayout) this.f53534a.getParent()).getBackground().setAlpha(0);
                ((RelativeLayout) this.f53534a.getParent()).setBackgroundColor(0);
                return;
            }
            return;
        }
        this.f53534a.setVisibility(0);
        if (this.f53536c) {
            if (this.f53534a.getParent() instanceof RelativeLayout) {
                ((RelativeLayout) this.f53534a.getParent()).getBackground().setAlpha(0);
                ((RelativeLayout) this.f53534a.getParent()).setBackgroundColor(0);
                return;
            }
            return;
        }
        if (this.f53534a.getParent() instanceof RelativeLayout) {
            ((RelativeLayout) this.f53534a.getParent()).getBackground().setAlpha(255);
            ((RelativeLayout) this.f53534a.getParent()).setBackgroundColor(-1);
        }
        this.f53534a.setLayerType(0, null);
    }
}
