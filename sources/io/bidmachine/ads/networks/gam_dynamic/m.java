package io.bidmachine.ads.networks.gam_dynamic;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
abstract class m extends i implements f0, l0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f55719b;

    m(aa.i iVar, l lVar) {
        super(iVar);
        this.f55719b = lVar;
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.l0
    public void onAdClosed() {
        ((aa.i) a()).onAdClosed();
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.l0
    public void onAdComplete() {
        ((aa.i) a()).onAdFinished();
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.i, io.bidmachine.ads.networks.gam_dynamic.f0, io.bidmachine.ads.networks.gam_dynamic.i0
    public void onAdLoaded(@NonNull k0 k0Var) {
        this.f55719b.f55716b = k0Var;
        ((aa.i) a()).onAdLoaded();
    }
}
