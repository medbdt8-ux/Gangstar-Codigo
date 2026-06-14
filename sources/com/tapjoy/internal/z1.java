package com.tapjoy.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes8.dex */
public final class z1 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a2 f53493a;

    public z1(a2 a2Var) {
        this.f53493a = a2Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        b2 b2Var = this.f53493a.f53245e;
        b2Var.f53257a.lock();
        try {
            b2Var.f53263g = 1000L;
            b2Var.f53258b.signal();
        } finally {
            b2Var.f53257a.unlock();
        }
    }
}
