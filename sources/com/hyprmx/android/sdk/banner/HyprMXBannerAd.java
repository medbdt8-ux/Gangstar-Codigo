package com.hyprmx.android.sdk.banner;

import androidx.annotation.Keep;
import com.hyprmx.android.sdk.placement.HyprMXLoadAdListener;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public interface HyprMXBannerAd {
    void destroy();

    @Nullable
    HyprMXBannerSize getAdSize();

    @Nullable
    HyprMXBannerListener getListener();

    @NotNull
    String getPlacementName();

    @Nullable
    Object loadAd(@NotNull String str, @NotNull jc.c<? super Boolean> cVar);

    @Nullable
    Object loadAd(@NotNull jc.c<? super Boolean> cVar);

    void loadAd(@NotNull HyprMXLoadAdListener hyprMXLoadAdListener);

    void loadAd(@NotNull String str, @NotNull HyprMXLoadAdListener hyprMXLoadAdListener);

    default void loadAd(@NotNull String bidResponse, @NotNull oc.l onResult) {
        Intrinsics.checkNotNullParameter(bidResponse, "bidResponse");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        loadAd(bidResponse, new t(onResult));
    }

    void setAdSize(@Nullable HyprMXBannerSize hyprMXBannerSize);

    void setListener(@Nullable HyprMXBannerListener hyprMXBannerListener);

    void setPlacementName(@NotNull String str);

    default void loadAd(@NotNull oc.l onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        loadAd(new s(onResult));
    }
}
