package com.fyber.inneractive.sdk.external;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NativeAdUnitController f15543a;

    public h(NativeAdUnitController nativeAdUnitController) {
        this.f15543a = nativeAdUnitController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15543a.a();
    }
}
