package io.odeeo.internal.i2;

import io.odeeo.internal.x1.k;

/* JADX INFO: loaded from: classes10.dex */
public final class f implements io.odeeo.internal.a1.c<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<k> f72630a;

    public f(io.odeeo.internal.n2.a<k> aVar) {
        this.f72630a = aVar;
    }

    public static f create(io.odeeo.internal.n2.a<k> aVar) {
        return new f(aVar);
    }

    public static e newInstance(k kVar) {
        return new e(kVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public e get() {
        return newInstance(this.f72630a.get());
    }
}
