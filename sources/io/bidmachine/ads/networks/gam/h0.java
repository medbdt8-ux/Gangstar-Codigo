package io.bidmachine.ads.networks.gam;

import androidx.annotation.NonNull;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
public interface h0 extends c0 {
    @Override // io.bidmachine.ads.networks.gam.c0
    /* synthetic */ void onAdClicked();

    void onAdClosed();

    void onAdComplete();

    @Override // io.bidmachine.ads.networks.gam.c0
    /* synthetic */ void onAdExpired();

    @Override // io.bidmachine.ads.networks.gam.c0
    /* synthetic */ void onAdShowFailed(@NonNull BMError bMError);

    @Override // io.bidmachine.ads.networks.gam.c0
    /* synthetic */ void onAdShown();
}
