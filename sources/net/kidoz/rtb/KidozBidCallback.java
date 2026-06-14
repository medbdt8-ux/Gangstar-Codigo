package net.kidoz.rtb;

import net.kidoz.sdk.KidozError;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface KidozBidCallback {
    void onBidResponse(@NotNull KidozBid kidozBid);

    void onError(@NotNull KidozError kidozError);
}
