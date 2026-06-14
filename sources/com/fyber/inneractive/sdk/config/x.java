package com.fyber.inneractive.sdk.config;

import com.fyber.inneractive.sdk.util.d1;

/* JADX INFO: loaded from: classes5.dex */
public final class x implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IAConfigManager f15443a;

    public x(IAConfigManager iAConfigManager) {
        this.f15443a = iAConfigManager;
    }

    @Override // com.fyber.inneractive.sdk.config.r
    public final void onGlobalConfigChanged(s sVar, o oVar) {
        if (oVar.a("dv_enabled_v3", 0, 0) == 1) {
            this.f15443a.G.a();
        }
        com.fyber.inneractive.sdk.network.f fVar = this.f15443a.I;
        fVar.getClass();
        int iA = IAConfigManager.O.f15250u.f15418b.a("send_events_batch_interval", 30, -1);
        int i10 = iA >= 0 ? iA : 30;
        String property = System.getProperty("fyber.marketplace.use_batch_interval");
        int i11 = (property == null || Boolean.getBoolean(property)) ? i10 : 0;
        fVar.f16242f = true;
        fVar.f16241e = i11;
        d1 d1Var = fVar.f16240d;
        if (d1Var != null && d1Var.hasMessages(12312329)) {
            fVar.f16240d.removeMessages(12312329);
        }
        long j10 = fVar.f16241e * 1000;
        d1 d1Var2 = fVar.f16240d;
        if (d1Var2 != null) {
            d1Var2.post(new com.fyber.inneractive.sdk.network.c(fVar, 12312329, j10));
        }
    }
}
