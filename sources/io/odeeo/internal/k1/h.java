package io.odeeo.internal.k1;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public final class h implements io.odeeo.internal.a1.c<Executor> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f72788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f72789b;

    public h(d dVar, io.odeeo.internal.n2.a<Context> aVar) {
        this.f72788a = dVar;
        this.f72789b = aVar;
    }

    public static h create(d dVar, io.odeeo.internal.n2.a<Context> aVar) {
        return new h(dVar, aVar);
    }

    public static Executor provideMainThreadExecutor(d dVar, Context context) {
        return (Executor) io.odeeo.internal.a1.e.checkNotNullFromProvides(dVar.provideMainThreadExecutor(context));
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public Executor get() {
        return provideMainThreadExecutor(this.f72788a, this.f72789b.get());
    }
}
