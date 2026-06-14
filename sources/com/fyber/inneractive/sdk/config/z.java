package com.fyber.inneractive.sdk.config;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f15449a;

    public z(a0 a0Var) {
        this.f15449a = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15449a.f15256a.K = new com.fyber.inneractive.sdk.measurement.e();
        a0 a0Var = this.f15449a;
        com.fyber.inneractive.sdk.measurement.e eVar = a0Var.f15256a.K;
        Context context = a0Var.f15257b;
        if (eVar.f16028a) {
            return;
        }
        eVar.f16028a = true;
        com.fyber.inneractive.sdk.util.r.f18828b.post(new com.fyber.inneractive.sdk.measurement.d(eVar, context));
    }
}
