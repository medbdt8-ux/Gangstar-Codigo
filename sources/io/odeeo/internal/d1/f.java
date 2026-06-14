package io.odeeo.internal.d1;

import io.odeeo.internal.d1.e;

/* JADX INFO: loaded from: classes10.dex */
public final class f implements io.odeeo.internal.a1.c<e.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<g> f71548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.w1.a> f71549b;

    public f(io.odeeo.internal.n2.a<g> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.w1.a> aVar2) {
        this.f71548a = aVar;
        this.f71549b = aVar2;
    }

    public static f create(io.odeeo.internal.n2.a<g> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.w1.a> aVar2) {
        return new f(aVar, aVar2);
    }

    public static e.a newInstance(g gVar, io.odeeo.internal.w1.a aVar) {
        return new e.a(gVar, aVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public e.a get() {
        return newInstance(this.f71548a.get(), this.f71549b.get());
    }
}
