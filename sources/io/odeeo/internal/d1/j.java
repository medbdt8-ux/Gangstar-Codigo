package io.odeeo.internal.d1;

import io.odeeo.internal.d1.i;

/* JADX INFO: loaded from: classes10.dex */
public final class j implements io.odeeo.internal.a1.c<i.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.w1.a> f71553a;

    public j(io.odeeo.internal.n2.a<io.odeeo.internal.w1.a> aVar) {
        this.f71553a = aVar;
    }

    public static j create(io.odeeo.internal.n2.a<io.odeeo.internal.w1.a> aVar) {
        return new j(aVar);
    }

    public static i.a newInstance(io.odeeo.internal.w1.a aVar) {
        return new i.a(aVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public i.a get() {
        return newInstance(this.f71553a.get());
    }
}
