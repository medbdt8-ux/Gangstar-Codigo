package com.tapjoy.internal;

import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes8.dex */
public final class y1 implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f53487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a2 f53488b;

    public y1(a2 a2Var, CountDownLatch countDownLatch) {
        this.f53488b = a2Var;
        this.f53487a = countDownLatch;
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        p.f53394b.deleteObserver(this);
        if (obj instanceof Boolean) {
            this.f53488b.f53241a = Boolean.TRUE.equals(obj);
        } else if (obj instanceof String) {
            a2 a2Var = this.f53488b;
            String str = (String) obj;
            a2Var.f53242b = str;
            a2Var.f53245e.f53266j = str;
        }
        this.f53487a.countDown();
    }
}
