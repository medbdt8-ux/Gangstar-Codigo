package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f53510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TJAdUnitJSBridge f53511b;

    public o(TJAdUnitJSBridge tJAdUnitJSBridge, String str) {
        this.f53511b = tJAdUnitJSBridge;
        this.f53510a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f53511b.f52977b.getTextZoom(new n(this));
        } catch (Exception unused) {
            this.f53511b.invokeJSCallback(this.f53510a, Float.valueOf(1.0f));
        }
    }
}
