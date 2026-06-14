package com.fyber.inneractive.sdk.dv.rewarded;

import com.fyber.inneractive.sdk.dv.i;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends RewardedAdLoadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f15488a;

    public e(g gVar) {
        this.f15488a = gVar;
    }

    public final void onRewardedAdFailedToLoad(int i10) {
        com.fyber.inneractive.sdk.dv.c cVar = this.f15488a.f15452g;
        if (cVar != null) {
            cVar.j();
            InneractiveAdRequest inneractiveAdRequest = this.f15488a.f15968a;
            String spotId = inneractiveAdRequest != null ? inneractiveAdRequest.getSpotId() : null;
            com.fyber.inneractive.sdk.dv.enums.a aVar = com.fyber.inneractive.sdk.dv.enums.a.Load;
            g gVar = this.f15488a;
            com.fyber.inneractive.sdk.dv.handler.e.a(spotId, aVar, gVar.f15968a, (i) gVar.f15969b, String.format("errorCode - %d", Integer.valueOf(i10)));
        }
    }

    public final void onRewardedAdLoaded() {
        g gVar = this.f15488a;
        if (gVar.f15452g != null) {
            gVar.g();
            this.f15488a.f15452g.g();
        }
    }
}
