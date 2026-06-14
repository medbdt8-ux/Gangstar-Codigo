package io.bidmachine.ads.networks.gam;

import androidx.annotation.NonNull;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
interface j0 extends b0, h0 {
    @Override // io.bidmachine.ads.networks.gam.h0, io.bidmachine.ads.networks.gam.c0
    /* synthetic */ void onAdClicked();

    @Override // io.bidmachine.ads.networks.gam.h0
    /* synthetic */ void onAdClosed();

    @Override // io.bidmachine.ads.networks.gam.h0
    /* synthetic */ void onAdComplete();

    @Override // io.bidmachine.ads.networks.gam.h0, io.bidmachine.ads.networks.gam.c0
    /* synthetic */ void onAdExpired();

    @Override // io.bidmachine.ads.networks.gam.b0
    /* synthetic */ void onAdLoadFailed(@NonNull BMError bMError);

    @Override // io.bidmachine.ads.networks.gam.b0, io.bidmachine.ads.networks.gam.e0
    /* synthetic */ void onAdLoaded(@NonNull InternalGAMAd internalGAMAd);

    @Override // io.bidmachine.ads.networks.gam.h0, io.bidmachine.ads.networks.gam.c0
    /* synthetic */ void onAdShowFailed(@NonNull BMError bMError);

    @Override // io.bidmachine.ads.networks.gam.h0, io.bidmachine.ads.networks.gam.c0
    /* synthetic */ void onAdShown();
}
