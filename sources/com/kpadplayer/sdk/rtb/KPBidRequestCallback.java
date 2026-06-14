package com.kpadplayer.sdk.rtb;

import com.kpadplayer.sdk.KPError;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface KPBidRequestCallback {
    void onBidResponse(@NotNull KPBid kPBid);

    void onError(@NotNull KPError kPError);
}
