package com.hyprmx.android.sdk.placement;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements HyprMXLoadAdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oc.l f32117a;

    public a(oc.l lVar) {
        this.f32117a = lVar;
    }

    @Override // com.hyprmx.android.sdk.placement.HyprMXLoadAdListener
    public final void onAdLoaded(boolean z10) {
        this.f32117a.invoke(Boolean.valueOf(z10));
    }
}
