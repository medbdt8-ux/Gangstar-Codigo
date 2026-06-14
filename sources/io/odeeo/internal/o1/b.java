package io.odeeo.internal.o1;

import io.odeeo.internal.a1.c;
import io.odeeo.internal.e1.d;
import io.odeeo.internal.o1.a;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements c<a.C0994a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<d> f73591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> f73592b;

    public b(io.odeeo.internal.n2.a<d> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> aVar2) {
        this.f73591a = aVar;
        this.f73592b = aVar2;
    }

    public static b create(io.odeeo.internal.n2.a<d> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> aVar2) {
        return new b(aVar, aVar2);
    }

    public static a.C0994a newInstance(d dVar, io.odeeo.internal.j2.a aVar) {
        return new a.C0994a(dVar, aVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public a.C0994a get() {
        return newInstance(this.f73591a.get(), this.f73592b.get());
    }
}
