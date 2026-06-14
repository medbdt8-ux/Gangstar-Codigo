package net.kidoz.ads.fullscreen.rewarded;

import net.kidoz.sdk.KidozError;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface KidozRewardedAdCallback {
    void onAdClosed(@NotNull KidozRewardedAd kidozRewardedAd);

    void onAdFailedToLoad(@NotNull KidozError kidozError);

    void onAdFailedToShow(@NotNull KidozRewardedAd kidozRewardedAd, @NotNull KidozError kidozError);

    void onAdImpression(@NotNull KidozRewardedAd kidozRewardedAd);

    void onAdLoaded(@NotNull KidozRewardedAd kidozRewardedAd);

    void onAdShown(@NotNull KidozRewardedAd kidozRewardedAd);

    void onRewardReceived(@NotNull KidozRewardedAd kidozRewardedAd);
}
