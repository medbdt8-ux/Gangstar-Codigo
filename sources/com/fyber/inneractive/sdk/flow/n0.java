package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.util.u1;
import com.fyber.inneractive.sdk.util.v1;

/* JADX INFO: loaded from: classes5.dex */
public final class n0 implements u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f15704a;

    public n0(p0 p0Var) {
        this.f15704a = p0Var;
    }

    @Override // com.fyber.inneractive.sdk.util.u1
    public final void a() {
        com.fyber.inneractive.sdk.util.r.f18828b.post(this.f15704a.f15789l);
        p0 p0Var = this.f15704a;
        v1 v1Var = p0Var.f15790m;
        if (v1Var != null) {
            v1Var.f18852e = null;
            p0Var.f15790m = null;
        }
        p0Var.f15794q = false;
    }
}
