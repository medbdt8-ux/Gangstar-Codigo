package io.odeeo.internal.d1;

import android.content.Context;
import io.odeeo.internal.d1.g;

/* JADX INFO: loaded from: classes10.dex */
public final class h implements io.odeeo.internal.a1.c<g.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f71551a;

    public h(io.odeeo.internal.n2.a<Context> aVar) {
        this.f71551a = aVar;
    }

    public static h create(io.odeeo.internal.n2.a<Context> aVar) {
        return new h(aVar);
    }

    public static g.a newInstance(Context context) {
        return new g.a(context);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public g.a get() {
        return newInstance(this.f71551a.get());
    }
}
