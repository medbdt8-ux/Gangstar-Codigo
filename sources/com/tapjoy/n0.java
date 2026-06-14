package com.tapjoy;

import com.tapjoy.TJWebViewActivity;

/* JADX INFO: loaded from: classes8.dex */
public final class n0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f53508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TJWebViewActivity.BridgeDelegate f53509b;

    public n0(TJWebViewActivity.BridgeDelegate bridgeDelegate, boolean z10) {
        this.f53509b = bridgeDelegate;
        this.f53508a = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TJWebViewActivity.this.f52954c.setClickable(this.f53508a);
    }
}
