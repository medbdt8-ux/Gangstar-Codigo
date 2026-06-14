package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f53525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TJAdUnitJSBridge f53526b;

    public r(TJAdUnitJSBridge tJAdUnitJSBridge, String str) {
        this.f53526b = tJAdUnitJSBridge;
        this.f53525a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TJAdUnitJSBridge tJAdUnitJSBridge = this.f53526b;
        if (tJAdUnitJSBridge.f52978c != null) {
            tJAdUnitJSBridge.invokeJSCallback(this.f53525a, Boolean.TRUE);
        } else {
            tJAdUnitJSBridge.invokeJSCallback(this.f53525a, Boolean.FALSE);
        }
    }
}
