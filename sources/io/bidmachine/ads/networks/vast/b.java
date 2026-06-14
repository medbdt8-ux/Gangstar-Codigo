package io.bidmachine.ads.networks.vast;

import aa.i;
import androidx.annotation.NonNull;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.vast.VastRequest;
import io.bidmachine.utils.IabUtils;

/* JADX INFO: loaded from: classes9.dex */
class b implements f7.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f55813a;

    b(i iVar) {
        this.f55813a = iVar;
    }

    @Override // f7.c
    public void onVastLoadFailed(@NonNull VastRequest vastRequest, @NonNull IabError iabError) {
        if (iabError.getCode() == 6) {
            this.f55813a.onAdExpired();
        } else {
            this.f55813a.onAdLoadFailed(IabUtils.mapError(iabError));
        }
    }

    @Override // f7.c
    public void onVastLoaded(@NonNull VastRequest vastRequest) {
        this.f55813a.onAdLoaded();
    }
}
