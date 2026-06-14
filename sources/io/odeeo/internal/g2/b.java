package io.odeeo.internal.g2;

import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements io.odeeo.internal.a1.c<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f72177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> f72178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.e1.d> f72179c;

    public b(io.odeeo.internal.n2.a<Context> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.e1.d> aVar3) {
        this.f72177a = aVar;
        this.f72178b = aVar2;
        this.f72179c = aVar3;
    }

    public static b create(io.odeeo.internal.n2.a<Context> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.e1.d> aVar3) {
        return new b(aVar, aVar2, aVar3);
    }

    public static a newInstance(Context context, io.odeeo.internal.j2.a aVar, io.odeeo.internal.e1.d dVar) {
        return new a(context, aVar, dVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public a get() {
        return newInstance(this.f72177a.get(), this.f72178b.get(), this.f72179c.get());
    }
}
