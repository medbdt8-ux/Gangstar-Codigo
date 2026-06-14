package io.odeeo.internal.i2;

import io.odeeo.internal.x1.k;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements io.odeeo.internal.a1.c<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<k> f72612a;

    public b(io.odeeo.internal.n2.a<k> aVar) {
        this.f72612a = aVar;
    }

    public static b create(io.odeeo.internal.n2.a<k> aVar) {
        return new b(aVar);
    }

    public static a newInstance(k kVar) {
        return new a(kVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public a get() {
        return newInstance(this.f72612a.get());
    }
}
