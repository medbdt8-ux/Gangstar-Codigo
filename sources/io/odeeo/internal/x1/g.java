package io.odeeo.internal.x1;

import android.content.Context;
import io.odeeo.internal.x1.f;

/* JADX INFO: loaded from: classes10.dex */
public final class g implements io.odeeo.internal.a1.c<f.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f76303a;

    public g(io.odeeo.internal.n2.a<Context> aVar) {
        this.f76303a = aVar;
    }

    public static g create(io.odeeo.internal.n2.a<Context> aVar) {
        return new g(aVar);
    }

    public static f.a newInstance(Context context) {
        return new f.a(context);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public f.a get() {
        return newInstance(this.f76303a.get());
    }
}
