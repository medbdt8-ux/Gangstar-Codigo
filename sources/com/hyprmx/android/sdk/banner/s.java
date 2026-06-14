package com.hyprmx.android.sdk.banner;

import com.hyprmx.android.sdk.placement.HyprMXLoadAdListener;

/* JADX INFO: loaded from: classes7.dex */
public final class s implements HyprMXLoadAdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oc.l f31611a;

    public s(oc.l lVar) {
        this.f31611a = lVar;
    }

    @Override // com.hyprmx.android.sdk.placement.HyprMXLoadAdListener
    public final void onAdLoaded(boolean z10) {
        this.f31611a.invoke(Boolean.valueOf(z10));
    }
}
