package com.unity3d.scar.adapter.common;

/* JADX INFO: loaded from: classes8.dex */
public interface f extends c {
    @Override // com.unity3d.scar.adapter.common.c
    /* synthetic */ void onAdClicked();

    @Override // com.unity3d.scar.adapter.common.c
    /* synthetic */ void onAdClosed();

    @Override // com.unity3d.scar.adapter.common.c
    /* synthetic */ void onAdFailedToLoad(int i10, String str);

    void onAdFailedToShow(int i10, String str);

    void onAdImpression();

    void onAdLeftApplication();

    @Override // com.unity3d.scar.adapter.common.c
    /* synthetic */ void onAdLoaded();

    @Override // com.unity3d.scar.adapter.common.c
    /* synthetic */ void onAdOpened();

    void onAdSkipped();
}
