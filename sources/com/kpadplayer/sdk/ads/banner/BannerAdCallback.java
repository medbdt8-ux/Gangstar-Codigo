package com.kpadplayer.sdk.ads.banner;

import com.kpadplayer.sdk.KPError;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface BannerAdCallback {
    void onAdClosed();

    void onAdFailedToLoad(@NotNull KPError kPError);

    void onAdFailedToShow(@NotNull KPError kPError);

    void onAdImpression();

    void onAdLoaded();

    void onAdShown();
}
