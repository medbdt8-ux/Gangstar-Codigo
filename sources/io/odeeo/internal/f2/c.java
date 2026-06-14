package io.odeeo.internal.f2;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements io.odeeo.internal.a1.c<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> f71995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.a2.b> f71996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.e1.d> f71997c;

    public c(io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.a2.b> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.e1.d> aVar3) {
        this.f71995a = aVar;
        this.f71996b = aVar2;
        this.f71997c = aVar3;
    }

    public static c create(io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.a2.b> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.e1.d> aVar3) {
        return new c(aVar, aVar2, aVar3);
    }

    public static b newInstance(io.odeeo.internal.j2.a aVar, io.odeeo.internal.a2.b bVar, io.odeeo.internal.e1.d dVar) {
        return new b(aVar, bVar, dVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public b get() {
        return newInstance(this.f71995a.get(), this.f71996b.get(), this.f71997c.get());
    }
}
