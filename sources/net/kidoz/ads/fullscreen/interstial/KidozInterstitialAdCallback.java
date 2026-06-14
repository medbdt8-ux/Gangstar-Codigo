package net.kidoz.ads.fullscreen.interstial;

import net.kidoz.sdk.KidozError;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface KidozInterstitialAdCallback {
    void onAdClosed(@NotNull KidozInterstitialAd kidozInterstitialAd);

    void onAdFailedToLoad(@NotNull KidozError kidozError);

    void onAdFailedToShow(@NotNull KidozInterstitialAd kidozInterstitialAd, @NotNull KidozError kidozError);

    void onAdImpression(@NotNull KidozInterstitialAd kidozInterstitialAd);

    void onAdLoaded(@NotNull KidozInterstitialAd kidozInterstitialAd);

    void onAdShown(@NotNull KidozInterstitialAd kidozInterstitialAd);
}
