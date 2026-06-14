package io.bidmachine.ads.networks.gam;

import androidx.annotation.NonNull;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
public interface m0 {
    void onAdLoadFailed(@NonNull InternalGAMAd internalGAMAd, @NonNull BMError bMError);

    void onAdLoaded(@NonNull InternalGAMAd internalGAMAd);
}
