package io.bidmachine.ads.networks.gam;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
abstract class c extends b implements b0, h0 {
    c(aa.i iVar) {
        super(iVar);
    }

    @Override // io.bidmachine.ads.networks.gam.h0
    public void onAdClosed() {
        ((aa.i) a()).onAdClosed();
    }

    @Override // io.bidmachine.ads.networks.gam.h0
    public void onAdComplete() {
        ((aa.i) a()).onAdFinished();
    }

    @Override // io.bidmachine.ads.networks.gam.b, io.bidmachine.ads.networks.gam.b0, io.bidmachine.ads.networks.gam.e0
    public void onAdLoaded(@NonNull g0 g0Var) {
        ((aa.i) a()).onAdLoaded();
    }
}
