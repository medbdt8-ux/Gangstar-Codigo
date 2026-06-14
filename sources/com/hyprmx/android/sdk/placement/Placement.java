package com.hyprmx.android.sdk.placement;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public interface Placement {
    @Nullable
    String getName();

    @NotNull
    PlacementType getType();

    boolean isAdAvailable();

    @Nullable
    Object loadAd(@NotNull String str, @NotNull jc.c<? super Boolean> cVar);

    @Nullable
    Object loadAd(@NotNull jc.c<? super Boolean> cVar);

    void loadAd(@NotNull HyprMXLoadAdListener hyprMXLoadAdListener);

    void loadAd(@NotNull String str, @NotNull HyprMXLoadAdListener hyprMXLoadAdListener);

    default void loadAd(@NotNull String bidResponse, @NotNull oc.l onResult) {
        Intrinsics.checkNotNullParameter(bidResponse, "bidResponse");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        loadAd(bidResponse, new b(onResult));
    }

    void setPlacementExpiryListener(@Nullable HyprMXPlacementExpiryListener hyprMXPlacementExpiryListener);

    void setType(@NotNull PlacementType placementType);

    void showAd(@NotNull HyprMXShowListener hyprMXShowListener);

    default void loadAd(@NotNull oc.l onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        loadAd(new a(onResult));
    }
}
