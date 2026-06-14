package com.hyprmx.android.sdk.placement;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public interface HyprMXRewardedShowListener extends HyprMXShowListener {
    void onAdRewarded(@NotNull Placement placement, @NotNull String str, int i10);
}
