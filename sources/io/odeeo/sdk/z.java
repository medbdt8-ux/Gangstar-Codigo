package io.odeeo.sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public final class z implements io.odeeo.internal.a1.c<y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f76954a;

    public z(io.odeeo.internal.n2.a<Context> aVar) {
        this.f76954a = aVar;
    }

    public static z create(io.odeeo.internal.n2.a<Context> aVar) {
        return new z(aVar);
    }

    public static y newInstance(Context context) {
        return new y(context);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public y get() {
        return newInstance(this.f76954a.get());
    }
}
