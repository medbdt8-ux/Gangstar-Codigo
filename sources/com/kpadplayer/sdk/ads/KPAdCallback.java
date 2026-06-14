package com.kpadplayer.sdk.ads;

import com.kpadplayer.sdk.KPError;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface KPAdCallback<T> {
    void onAdClosed(T t10);

    void onAdFailedToLoad(@NotNull KPError kPError);

    void onAdFailedToShow(T t10, @NotNull KPError kPError);

    void onAdImpression(T t10);

    void onAdLoaded(T t10);

    void onAdShown(T t10);
}
