package io.odeeo.internal.l1;

/* JADX INFO: loaded from: classes10.dex */
public final class s implements io.odeeo.internal.a1.c<r> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.c2.e> f73103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.h1.a> f73104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<j> f73105c;

    public s(io.odeeo.internal.n2.a<io.odeeo.internal.c2.e> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.h1.a> aVar2, io.odeeo.internal.n2.a<j> aVar3) {
        this.f73103a = aVar;
        this.f73104b = aVar2;
        this.f73105c = aVar3;
    }

    public static s create(io.odeeo.internal.n2.a<io.odeeo.internal.c2.e> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.h1.a> aVar2, io.odeeo.internal.n2.a<j> aVar3) {
        return new s(aVar, aVar2, aVar3);
    }

    public static r newInstance(io.odeeo.internal.c2.e eVar, io.odeeo.internal.h1.a aVar, j jVar) {
        return new r(eVar, aVar, jVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public r get() {
        return newInstance(this.f73103a.get(), this.f73104b.get(), this.f73105c.get());
    }
}
