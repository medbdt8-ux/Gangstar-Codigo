package io.bidmachine.ads.networks.gam;

import androidx.annotation.NonNull;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
interface e0 extends b0, c0 {
    @Override // io.bidmachine.ads.networks.gam.c0
    /* synthetic */ void onAdClicked();

    @Override // io.bidmachine.ads.networks.gam.c0
    /* synthetic */ void onAdExpired();

    @Override // io.bidmachine.ads.networks.gam.b0
    /* synthetic */ void onAdLoadFailed(@NonNull BMError bMError);

    /* synthetic */ void onAdLoaded(@NonNull InternalGAMAd internalGAMAd);

    @Override // io.bidmachine.ads.networks.gam.c0
    /* synthetic */ void onAdShowFailed(@NonNull BMError bMError);

    @Override // io.bidmachine.ads.networks.gam.c0
    /* synthetic */ void onAdShown();
}
