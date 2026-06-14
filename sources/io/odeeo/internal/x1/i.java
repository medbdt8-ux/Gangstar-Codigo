package io.odeeo.internal.x1;

import io.odeeo.internal.q2.s;

/* JADX INFO: loaded from: classes10.dex */
public final class i implements io.odeeo.internal.a1.c<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<k> f76307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<s> f76308b;

    public i(io.odeeo.internal.n2.a<k> aVar, io.odeeo.internal.n2.a<s> aVar2) {
        this.f76307a = aVar;
        this.f76308b = aVar2;
    }

    public static i create(io.odeeo.internal.n2.a<k> aVar, io.odeeo.internal.n2.a<s> aVar2) {
        return new i(aVar, aVar2);
    }

    public static h newInstance(k kVar, s sVar) {
        return new h(kVar, sVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public h get() {
        return newInstance(this.f76307a.get(), this.f76308b.get());
    }
}
