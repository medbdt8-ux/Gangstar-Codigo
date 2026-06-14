package io.odeeo.internal.i2;

import io.odeeo.internal.x1.k;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements io.odeeo.internal.a1.c<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<k> f72621a;

    public d(io.odeeo.internal.n2.a<k> aVar) {
        this.f72621a = aVar;
    }

    public static d create(io.odeeo.internal.n2.a<k> aVar) {
        return new d(aVar);
    }

    public static c newInstance(k kVar) {
        return new c(kVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public c get() {
        return newInstance(this.f72621a.get());
    }
}
