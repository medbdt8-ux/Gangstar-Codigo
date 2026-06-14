package com.fyber.marketplace.fairbid.impl;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.external.ImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.flow.k;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.fyber.inneractive.sdk.response.e f19036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.fyber.inneractive.sdk.interfaces.c f19037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InneractiveUnitController f19038c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f19039e;

    public b(e eVar, InneractiveUnitController inneractiveUnitController, r1.a aVar, com.fyber.inneractive.sdk.response.e eVar2, com.fyber.inneractive.sdk.interfaces.c cVar) {
        this.f19039e = eVar;
        this.f19036a = eVar2;
        this.f19037b = cVar;
        this.f19038c = inneractiveUnitController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f19039e;
        r featureProvider = eVar.f19049f.getFeatureProvider(eVar.f19047d);
        if (featureProvider == null) {
            featureProvider = r.a();
        }
        r rVar = featureProvider;
        com.fyber.inneractive.sdk.response.e eVar2 = this.f19036a;
        com.fyber.inneractive.sdk.config.global.e eVar3 = new com.fyber.inneractive.sdk.config.global.e();
        ImpressionData impressionData = eVar2.f18672t;
        eVar3.f15307a = impressionData != null ? impressionData.getDemandId() : null;
        try {
            eVar3.f15308b = Long.valueOf(IAConfigManager.O.f15233d);
        } catch (NumberFormatException unused) {
            IAlog.a("invalid publisherId", new Object[0]);
        }
        rVar.a(eVar3);
        com.fyber.inneractive.sdk.interfaces.c cVar = this.f19037b;
        com.fyber.inneractive.sdk.response.e eVar4 = this.f19036a;
        boolean z10 = this.f19039e.f19046c;
        a aVar = new a(this);
        k kVar = (k) cVar;
        kVar.f15692h = z10;
        kVar.a(null, eVar4, rVar, aVar, null);
    }
}
