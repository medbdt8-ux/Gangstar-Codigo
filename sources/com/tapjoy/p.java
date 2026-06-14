package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements TJTaskHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f53514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TJAdUnitJSBridge f53515b;

    public p(TJAdUnitJSBridge tJAdUnitJSBridge, String str) {
        this.f53515b = tJAdUnitJSBridge;
        this.f53514a = str;
    }

    @Override // com.tapjoy.TJTaskHandler
    public final void onComplete(Object obj) {
        this.f53515b.invokeJSCallback(this.f53514a, (Boolean) obj);
    }
}
