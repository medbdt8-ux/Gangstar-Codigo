package io.odeeo.internal.l1;

import io.odeeo.internal.l1.e;

/* JADX INFO: loaded from: classes10.dex */
public final class f implements io.odeeo.internal.a1.c<e.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.f2.b> f72999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.f2.e> f73000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.c1.g> f73001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.m1.a> f73002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<y> f73003e;

    public f(io.odeeo.internal.n2.a<io.odeeo.internal.f2.b> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.f2.e> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.c1.g> aVar3, io.odeeo.internal.n2.a<io.odeeo.internal.m1.a> aVar4, io.odeeo.internal.n2.a<y> aVar5) {
        this.f72999a = aVar;
        this.f73000b = aVar2;
        this.f73001c = aVar3;
        this.f73002d = aVar4;
        this.f73003e = aVar5;
    }

    public static f create(io.odeeo.internal.n2.a<io.odeeo.internal.f2.b> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.f2.e> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.c1.g> aVar3, io.odeeo.internal.n2.a<io.odeeo.internal.m1.a> aVar4, io.odeeo.internal.n2.a<y> aVar5) {
        return new f(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static e.a newInstance(io.odeeo.internal.f2.b bVar, io.odeeo.internal.f2.e eVar, io.odeeo.internal.c1.g gVar, io.odeeo.internal.m1.a aVar, y yVar) {
        return new e.a(bVar, eVar, gVar, aVar, yVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public e.a get() {
        return newInstance(this.f72999a.get(), this.f73000b.get(), this.f73001c.get(), this.f73002d.get(), this.f73003e.get());
    }
}
