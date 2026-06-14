package com.fyber.marketplace.fairbid.impl;

import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.flow.k;
import com.fyber.marketplace.fairbid.bridge.MarketplaceAdLoadError;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements com.fyber.inneractive.sdk.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f19035a;

    public a(b bVar) {
        this.f19035a = bVar;
    }

    @Override // com.fyber.inneractive.sdk.interfaces.a
    public final void a(InneractiveAdRequest inneractiveAdRequest) {
        b bVar = this.f19035a;
        bVar.f19039e.f19045b = new s1.e(bVar.f19038c, ((k) bVar.f19037b).f15687c);
        e eVar = this.f19035a.f19039e;
        eVar.internalOnAdLoaded(eVar, eVar.f19045b);
    }

    @Override // com.fyber.inneractive.sdk.interfaces.a
    public final void a(InneractiveInfrastructureError inneractiveInfrastructureError) {
        this.f19035a.getClass();
        MarketplaceAdLoadError marketplaceAdLoadError = MarketplaceAdLoadError.RESPONSE_VALIDATION_FAILED;
        throw null;
    }
}
