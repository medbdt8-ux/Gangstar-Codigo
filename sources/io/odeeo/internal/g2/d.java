package io.odeeo.internal.g2;

import io.odeeo.internal.x1.h;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements io.odeeo.internal.a1.c<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<h> f72190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.h1.a> f72191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.k1.b> f72192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<String> f72193d;

    public d(io.odeeo.internal.n2.a<h> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.h1.a> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.k1.b> aVar3, io.odeeo.internal.n2.a<String> aVar4) {
        this.f72190a = aVar;
        this.f72191b = aVar2;
        this.f72192c = aVar3;
        this.f72193d = aVar4;
    }

    public static d create(io.odeeo.internal.n2.a<h> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.h1.a> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.k1.b> aVar3, io.odeeo.internal.n2.a<String> aVar4) {
        return new d(aVar, aVar2, aVar3, aVar4);
    }

    public static c newInstance(h hVar, io.odeeo.internal.h1.a aVar, io.odeeo.internal.k1.b bVar, String str) {
        return new c(hVar, aVar, bVar, str);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public c get() {
        return newInstance(this.f72190a.get(), this.f72191b.get(), this.f72192c.get(), this.f72193d.get());
    }
}
