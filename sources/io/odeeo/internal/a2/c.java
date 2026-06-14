package io.odeeo.internal.a2;

import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements io.odeeo.internal.a1.c<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f70331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> f70332b;

    public c(io.odeeo.internal.n2.a<Context> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> aVar2) {
        this.f70331a = aVar;
        this.f70332b = aVar2;
    }

    public static c create(io.odeeo.internal.n2.a<Context> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> aVar2) {
        return new c(aVar, aVar2);
    }

    public static b newInstance(Context context, io.odeeo.internal.j2.a aVar) {
        return new b(context, aVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public b get() {
        return newInstance(this.f70331a.get(), this.f70332b.get());
    }
}
