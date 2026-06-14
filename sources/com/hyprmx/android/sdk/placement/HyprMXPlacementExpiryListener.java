package com.hyprmx.android.sdk.placement;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public interface HyprMXPlacementExpiryListener {
    void onAdExpired(@NotNull Placement placement);
}
