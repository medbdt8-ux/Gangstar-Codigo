package com.hyprmx.android.sdk.placement;

import androidx.annotation.Keep;
import com.hyprmx.android.sdk.core.HyprMXErrors;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public interface HyprMXShowListener {
    void onAdClosed(@NotNull Placement placement, boolean z10);

    void onAdDisplayError(@NotNull Placement placement, @NotNull HyprMXErrors hyprMXErrors);

    void onAdImpression(@NotNull Placement placement);

    void onAdStarted(@NotNull Placement placement);
}
