package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.NonNull;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
abstract class i implements f0, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final aa.c f55692a;

    i(aa.c cVar) {
        this.f55692a = cVar;
    }

    aa.c a() {
        return this.f55692a;
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.g0
    public void onAdClicked() {
        this.f55692a.onAdClicked();
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.g0
    public void onAdExpired() {
        this.f55692a.onAdExpired();
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.f0
    public void onAdLoadFailed(@NonNull BMError bMError) {
        this.f55692a.onAdLoadFailed(bMError);
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.f0, io.bidmachine.ads.networks.gam_dynamic.i0
    public abstract /* synthetic */ void onAdLoaded(@NonNull InternalAd internalAd);

    @Override // io.bidmachine.ads.networks.gam_dynamic.g0
    public void onAdShowFailed(@NonNull BMError bMError) {
        this.f55692a.onAdShowFailed(bMError);
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.g0
    public void onAdShown() {
        this.f55692a.onAdShown();
    }
}
