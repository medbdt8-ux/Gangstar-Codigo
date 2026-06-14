package com.ironsource;

import com.ironsource.C3632o3;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.logger.IronLog;

/* JADX INFO: renamed from: com.ironsource.n3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC3615n3<Smash extends C3632o3<?>> extends AbstractC3562k3<Smash, AdapterAdRewardListener> implements U0 {
    public AbstractC3615n3(U u10, C3603ma c3603ma, C3417ba c3417ba) {
        super(u10, c3603ma, c3417ba);
    }

    @Override // com.ironsource.U0
    public void a(C3632o3<?> c3632o3, C3454dd c3454dd) {
        IronLog.INTERNAL.verbose(b(c3632o3.k()));
        this.f37698t.b(c3454dd, c3632o3.f());
    }
}
