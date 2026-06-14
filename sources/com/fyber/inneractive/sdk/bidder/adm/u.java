package com.fyber.inneractive.sdk.bidder.adm;

import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.flow.c0;

/* JADX INFO: loaded from: classes5.dex */
public final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f15096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Exception f15097b;

    public u(c0 c0Var, Exception exc) {
        this.f15096a = c0Var;
        this.f15097b = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var = this.f15096a;
        if (c0Var != null) {
            c0Var.a(this.f15097b, InneractiveErrorCode.INVALID_INPUT, new com.fyber.inneractive.sdk.response.e[0]);
        }
    }
}
