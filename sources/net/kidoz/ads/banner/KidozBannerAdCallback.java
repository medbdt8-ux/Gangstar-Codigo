package net.kidoz.ads.banner;

import net.kidoz.sdk.KidozError;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface KidozBannerAdCallback {
    void onAdClosed();

    void onAdFailedToLoad(@NotNull KidozError kidozError);

    void onAdFailedToShow(@NotNull KidozError kidozError);

    void onAdImpression();

    void onAdLoaded();

    void onAdShown();
}
