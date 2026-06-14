package io.odeeo.internal.m1;

import io.odeeo.internal.a1.c;
import io.odeeo.internal.m1.a;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements c<a.C0989a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.h1.a> f73406a;

    public b(io.odeeo.internal.n2.a<io.odeeo.internal.h1.a> aVar) {
        this.f73406a = aVar;
    }

    public static b create(io.odeeo.internal.n2.a<io.odeeo.internal.h1.a> aVar) {
        return new b(aVar);
    }

    public static a.C0989a newInstance(io.odeeo.internal.h1.a aVar) {
        return new a.C0989a(aVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public a.C0989a get() {
        return newInstance(this.f73406a.get());
    }
}
