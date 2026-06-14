package io.bidmachine.ads.networks.gam;

import androidx.annotation.NonNull;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
abstract class b implements b0, c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final aa.c f55545a;

    b(aa.c cVar) {
        this.f55545a = cVar;
    }

    aa.c a() {
        return this.f55545a;
    }

    @Override // io.bidmachine.ads.networks.gam.c0
    public void onAdClicked() {
        this.f55545a.onAdClicked();
    }

    @Override // io.bidmachine.ads.networks.gam.c0
    public void onAdExpired() {
        this.f55545a.onAdExpired();
    }

    @Override // io.bidmachine.ads.networks.gam.b0
    public void onAdLoadFailed(@NonNull BMError bMError) {
        this.f55545a.onAdLoadFailed(bMError);
    }

    @Override // io.bidmachine.ads.networks.gam.b0, io.bidmachine.ads.networks.gam.e0
    public abstract /* synthetic */ void onAdLoaded(@NonNull InternalGAMAd internalGAMAd);

    @Override // io.bidmachine.ads.networks.gam.c0
    public void onAdShowFailed(@NonNull BMError bMError) {
        this.f55545a.onAdShowFailed(bMError);
    }

    @Override // io.bidmachine.ads.networks.gam.c0
    public void onAdShown() {
        this.f55545a.onAdShown();
    }
}
