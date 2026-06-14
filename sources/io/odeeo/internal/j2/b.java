package io.odeeo.internal.j2;

import android.content.Context;
import io.odeeo.internal.a1.c;
import io.odeeo.internal.a2.e;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements c<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f72725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.j1.a> f72726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<e> f72727c;

    public b(io.odeeo.internal.n2.a<Context> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.j1.a> aVar2, io.odeeo.internal.n2.a<e> aVar3) {
        this.f72725a = aVar;
        this.f72726b = aVar2;
        this.f72727c = aVar3;
    }

    public static b create(io.odeeo.internal.n2.a<Context> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.j1.a> aVar2, io.odeeo.internal.n2.a<e> aVar3) {
        return new b(aVar, aVar2, aVar3);
    }

    public static a newInstance(Context context, io.odeeo.internal.n2.a<io.odeeo.internal.j1.a> aVar, e eVar) {
        return new a(context, aVar, eVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public a get() {
        return newInstance(this.f72725a.get(), this.f72726b, this.f72727c.get());
    }
}
