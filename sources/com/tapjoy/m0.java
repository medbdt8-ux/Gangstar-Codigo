package com.tapjoy;

import com.tapjoy.TJWebViewActivity;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f53505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TJWebViewActivity.BridgeDelegate f53506b;

    public m0(TJWebViewActivity.BridgeDelegate bridgeDelegate, boolean z10) {
        this.f53506b = bridgeDelegate;
        this.f53505a = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f53505a) {
            TJWebViewActivity.this.f52954c.setVisibility(0);
        } else {
            TJWebViewActivity.this.f52954c.setVisibility(4);
        }
    }
}
