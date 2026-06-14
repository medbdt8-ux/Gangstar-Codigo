package com.tapjoy;

import android.graphics.Color;
import com.tapjoy.TJWebViewActivity;

/* JADX INFO: loaded from: classes8.dex */
public final class l0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f53500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TJTaskHandler f53501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TJWebViewActivity.BridgeDelegate f53502c;

    public l0(TJWebViewActivity.BridgeDelegate bridgeDelegate, String str, TJTaskHandler tJTaskHandler) {
        this.f53502c = bridgeDelegate;
        this.f53500a = str;
        this.f53501b = tJTaskHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TJWebViewActivity.this.f53157e.setBackgroundColor(Color.parseColor(this.f53500a));
        this.f53501b.onComplete(Boolean.TRUE);
    }
}
