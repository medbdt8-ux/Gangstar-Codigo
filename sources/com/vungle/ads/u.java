package com.vungle.ads;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface u extends j {
    @Override // com.vungle.ads.j, com.vungle.ads.f
    /* synthetic */ void onAdClicked(@NotNull BaseAd baseAd);

    @Override // com.vungle.ads.j, com.vungle.ads.f
    /* synthetic */ void onAdEnd(@NotNull BaseAd baseAd);

    @Override // com.vungle.ads.j, com.vungle.ads.f
    /* synthetic */ void onAdFailedToLoad(@NotNull BaseAd baseAd, @NotNull VungleError vungleError);

    @Override // com.vungle.ads.j, com.vungle.ads.f
    /* synthetic */ void onAdFailedToPlay(@NotNull BaseAd baseAd, @NotNull VungleError vungleError);

    @Override // com.vungle.ads.j, com.vungle.ads.f
    /* synthetic */ void onAdImpression(@NotNull BaseAd baseAd);

    @Override // com.vungle.ads.j, com.vungle.ads.f
    /* synthetic */ void onAdLeftApplication(@NotNull BaseAd baseAd);

    @Override // com.vungle.ads.j, com.vungle.ads.f
    /* synthetic */ void onAdLoaded(@NotNull BaseAd baseAd);

    void onAdRewarded(@NotNull BaseAd baseAd);

    @Override // com.vungle.ads.j, com.vungle.ads.f
    /* synthetic */ void onAdStart(@NotNull BaseAd baseAd);
}
