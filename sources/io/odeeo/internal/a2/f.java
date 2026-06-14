package io.odeeo.internal.a2;

import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public final class f implements io.odeeo.internal.a1.c<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f70347a;

    public f(io.odeeo.internal.n2.a<Context> aVar) {
        this.f70347a = aVar;
    }

    public static f create(io.odeeo.internal.n2.a<Context> aVar) {
        return new f(aVar);
    }

    public static e newInstance(Context context) {
        return new e(context);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public e get() {
        return newInstance(this.f70347a.get());
    }
}
