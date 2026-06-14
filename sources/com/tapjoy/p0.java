package com.tapjoy;

import com.tapjoy.TJWebViewActivity;

/* JADX INFO: loaded from: classes8.dex */
public final class p0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f53516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TJWebViewActivity.BridgeDelegate f53517b;

    public p0(TJWebViewActivity.BridgeDelegate bridgeDelegate, float f10) {
        this.f53517b = bridgeDelegate;
        this.f53516a = f10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f53517b.getWebView() == null || this.f53517b.getWebView().getSettings() == null) {
            return;
        }
        this.f53517b.getWebView().getSettings().setTextZoom((int) (this.f53516a * 100.0f));
    }
}
