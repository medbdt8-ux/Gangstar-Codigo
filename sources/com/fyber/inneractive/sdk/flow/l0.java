package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.t1;
import com.fyber.inneractive.sdk.util.v1;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f15700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f15701b;

    public l0(p0 p0Var, long j10) {
        this.f15701b = p0Var;
        this.f15700a = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f15701b.K()) {
            p0 p0Var = this.f15701b;
            p0Var.f15791n = new k0(this);
            long jA = p0Var.a(this.f15700a);
            p0 p0Var2 = this.f15701b;
            p0Var2.getClass();
            v1 v1Var = new v1(TimeUnit.MILLISECONDS, jA);
            p0Var2.f15792o = v1Var;
            v1Var.f18852e = new o0(p0Var2);
            t1 t1Var = new t1(v1Var);
            v1Var.f18850c = t1Var;
            v1Var.f18851d = false;
            t1Var.sendEmptyMessage(1932593528);
            p0 p0Var3 = this.f15701b;
            p0Var3.getClass();
            IAlog.a("%sad contains custom close. Will show transparent x in %d", IAlog.a(p0Var3), Long.valueOf(jA));
            this.f15701b.f15789l = null;
        } else {
            p0 p0Var4 = this.f15701b;
            p0Var4.getClass();
            IAlog.a("%sad does not contain custom close. Showing close button", IAlog.a(p0Var4));
            this.f15701b.d(false);
        }
        Runnable runnable = this.f15701b.f15789l;
        if (runnable != null) {
            com.fyber.inneractive.sdk.util.r.f18828b.removeCallbacks(runnable);
            this.f15701b.f15789l = null;
        }
    }
}
