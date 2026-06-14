package com.tapjoy.internal;

import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes8.dex */
public final class v1 implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b2 f53453a;

    public v1(s1 s1Var) {
        this.f53453a = s1Var;
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        b2 b2Var;
        x1 x1Var;
        p.f53394b.deleteObserver(this);
        Boolean bool = Boolean.TRUE;
        Boolean boolValueOf = Boolean.valueOf(bool.equals(obj));
        if (!(obj instanceof String)) {
            bool = boolValueOf;
        }
        if (bool.booleanValue() || (x1Var = (b2Var = this.f53453a).f53264h) == null || x1Var.f53469a == null) {
            return;
        }
        b2Var.f53262f = new a2(b2Var);
        b2 b2Var2 = this.f53453a;
        b2Var2.f53259c.execute(b2Var2.f53262f);
    }
}
