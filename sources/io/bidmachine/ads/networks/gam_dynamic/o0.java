package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
public interface o0 {
    void onAdLoadFailed(@NonNull InternalAd internalAd, @NonNull BMError bMError);

    void onAdLoaded(@NonNull InternalAd internalAd, @Nullable e0 e0Var);
}
