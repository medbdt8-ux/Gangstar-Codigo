package io.bidmachine;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
class e4 implements InitializationParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b9.o f56460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b9.d f56461b;

    e4(TargetingParams targetingParams, b9.d dVar) {
        this.f56460a = new t5(dVar, targetingParams);
        this.f56461b = dVar;
    }

    @Override // io.bidmachine.GeneralParams
    @NonNull
    public b9.d getDataRestrictions() {
        return this.f56461b;
    }

    @Override // io.bidmachine.GeneralParams
    @NonNull
    public b9.o getTargetingInfo() {
        return this.f56460a;
    }

    @Override // io.bidmachine.GeneralParams
    public boolean isTestMode() {
        return g2.e().D();
    }
}
