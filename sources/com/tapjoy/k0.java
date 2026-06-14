package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
public final class k0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJWebViewActivity f53498a;

    public k0(TJWebViewActivity tJWebViewActivity) {
        this.f53498a = tJWebViewActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TJAdUnitJSBridge tJAdUnitJSBridge = this.f53498a.f53159g;
        if (tJAdUnitJSBridge == null || !tJAdUnitJSBridge.closeRequested) {
            return;
        }
        TapjoyLog.d("Did not receive callback from content. Closing ad.");
        this.f53498a.finish();
    }
}
