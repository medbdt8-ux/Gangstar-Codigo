package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements TJTaskHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f53507a;

    public n(o oVar) {
        this.f53507a = oVar;
    }

    @Override // com.tapjoy.TJTaskHandler
    public final void onComplete(Object obj) {
        o oVar = this.f53507a;
        oVar.f53511b.invokeJSCallback(oVar.f53510a, (Float) obj);
    }
}
