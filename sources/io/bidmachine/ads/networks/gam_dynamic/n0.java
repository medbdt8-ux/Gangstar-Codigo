package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.NonNull;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
interface n0 extends f0, l0 {
    @Override // io.bidmachine.ads.networks.gam_dynamic.l0, io.bidmachine.ads.networks.gam_dynamic.g0
    /* synthetic */ void onAdClicked();

    @Override // io.bidmachine.ads.networks.gam_dynamic.l0
    /* synthetic */ void onAdClosed();

    @Override // io.bidmachine.ads.networks.gam_dynamic.l0
    /* synthetic */ void onAdComplete();

    @Override // io.bidmachine.ads.networks.gam_dynamic.l0, io.bidmachine.ads.networks.gam_dynamic.g0
    /* synthetic */ void onAdExpired();

    @Override // io.bidmachine.ads.networks.gam_dynamic.f0
    /* synthetic */ void onAdLoadFailed(@NonNull BMError bMError);

    @Override // io.bidmachine.ads.networks.gam_dynamic.f0, io.bidmachine.ads.networks.gam_dynamic.i0
    /* synthetic */ void onAdLoaded(@NonNull InternalAd internalAd);

    @Override // io.bidmachine.ads.networks.gam_dynamic.l0, io.bidmachine.ads.networks.gam_dynamic.g0
    /* synthetic */ void onAdShowFailed(@NonNull BMError bMError);

    @Override // io.bidmachine.ads.networks.gam_dynamic.l0, io.bidmachine.ads.networks.gam_dynamic.g0
    /* synthetic */ void onAdShown();
}
