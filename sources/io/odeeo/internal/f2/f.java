package io.odeeo.internal.f2;

import io.odeeo.internal.x1.h;

/* JADX INFO: loaded from: classes10.dex */
public final class f implements io.odeeo.internal.a1.c<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<h> f72018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.k1.b> f72019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<String> f72020c;

    public f(io.odeeo.internal.n2.a<h> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.k1.b> aVar2, io.odeeo.internal.n2.a<String> aVar3) {
        this.f72018a = aVar;
        this.f72019b = aVar2;
        this.f72020c = aVar3;
    }

    public static f create(io.odeeo.internal.n2.a<h> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.k1.b> aVar2, io.odeeo.internal.n2.a<String> aVar3) {
        return new f(aVar, aVar2, aVar3);
    }

    public static e newInstance(h hVar, io.odeeo.internal.k1.b bVar, String str) {
        return new e(hVar, bVar, str);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public e get() {
        return newInstance(this.f72018a.get(), this.f72019b.get(), this.f72020c.get());
    }
}
