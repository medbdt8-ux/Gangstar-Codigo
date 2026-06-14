package com.hyprmx.android.sdk.placement;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements HyprMXLoadAdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oc.l f32118a;

    public b(oc.l lVar) {
        this.f32118a = lVar;
    }

    @Override // com.hyprmx.android.sdk.placement.HyprMXLoadAdListener
    public final void onAdLoaded(boolean z10) {
        this.f32118a.invoke(Boolean.valueOf(z10));
    }
}
