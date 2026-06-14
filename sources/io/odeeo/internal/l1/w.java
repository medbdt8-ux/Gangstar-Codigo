package io.odeeo.internal.l1;

import io.odeeo.internal.l1.v;

/* JADX INFO: loaded from: classes10.dex */
public final class w implements io.odeeo.internal.a1.c<v.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.m1.a> f73130a;

    public w(io.odeeo.internal.n2.a<io.odeeo.internal.m1.a> aVar) {
        this.f73130a = aVar;
    }

    public static w create(io.odeeo.internal.n2.a<io.odeeo.internal.m1.a> aVar) {
        return new w(aVar);
    }

    public static v.a newInstance(io.odeeo.internal.m1.a aVar) {
        return new v.a(aVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public v.a get() {
        return newInstance(this.f73130a.get());
    }
}
