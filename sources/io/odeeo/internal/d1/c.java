package io.odeeo.internal.d1;

import io.odeeo.internal.d1.b;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements io.odeeo.internal.a1.c<b.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.w1.a> f71540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.k2.g> f71541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<g> f71542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<e> f71543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<i> f71544e;

    public c(io.odeeo.internal.n2.a<io.odeeo.internal.w1.a> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.k2.g> aVar2, io.odeeo.internal.n2.a<g> aVar3, io.odeeo.internal.n2.a<e> aVar4, io.odeeo.internal.n2.a<i> aVar5) {
        this.f71540a = aVar;
        this.f71541b = aVar2;
        this.f71542c = aVar3;
        this.f71543d = aVar4;
        this.f71544e = aVar5;
    }

    public static c create(io.odeeo.internal.n2.a<io.odeeo.internal.w1.a> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.k2.g> aVar2, io.odeeo.internal.n2.a<g> aVar3, io.odeeo.internal.n2.a<e> aVar4, io.odeeo.internal.n2.a<i> aVar5) {
        return new c(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static b.a newInstance(io.odeeo.internal.w1.a aVar, io.odeeo.internal.k2.g gVar, g gVar2, e eVar, i iVar) {
        return new b.a(aVar, gVar, gVar2, eVar, iVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public b.a get() {
        return newInstance(this.f71540a.get(), this.f71541b.get(), this.f71542c.get(), this.f71543d.get(), this.f71544e.get());
    }
}
