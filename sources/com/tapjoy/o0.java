package com.tapjoy;

import com.tapjoy.TJWebViewActivity;

/* JADX INFO: loaded from: classes8.dex */
public final class o0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJTaskHandler f53512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TJWebViewActivity.BridgeDelegate f53513b;

    public o0(TJWebViewActivity.BridgeDelegate bridgeDelegate, TJTaskHandler tJTaskHandler) {
        this.f53513b = bridgeDelegate;
        this.f53512a = tJTaskHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f53513b.getWebView() == null || this.f53513b.getWebView().getSettings() == null) {
                this.f53512a.onComplete(Float.valueOf(1.0f));
            } else {
                this.f53512a.onComplete(Float.valueOf(this.f53513b.getWebView().getSettings().getTextZoom() / 100.0f));
            }
        } catch (Exception e10) {
            TapjoyLog.d("Error getting text zoom: " + e10.getMessage());
            this.f53512a.onComplete(Float.valueOf(1.0f));
        }
    }
}
