package io.odeeo.internal.k1;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: loaded from: classes10.dex */
public final class r implements io.odeeo.internal.a1.c<io.odeeo.internal.y1.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f72849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f72850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<ConnectivityManager> f72851c;

    public r(q qVar, io.odeeo.internal.n2.a<Context> aVar, io.odeeo.internal.n2.a<ConnectivityManager> aVar2) {
        this.f72849a = qVar;
        this.f72850b = aVar;
        this.f72851c = aVar2;
    }

    public static r create(q qVar, io.odeeo.internal.n2.a<Context> aVar, io.odeeo.internal.n2.a<ConnectivityManager> aVar2) {
        return new r(qVar, aVar, aVar2);
    }

    public static io.odeeo.internal.y1.a provideAvailabilityCallback(q qVar, Context context, ConnectivityManager connectivityManager) {
        return (io.odeeo.internal.y1.a) io.odeeo.internal.a1.e.checkNotNullFromProvides(qVar.provideAvailabilityCallback(context, connectivityManager));
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public io.odeeo.internal.y1.a get() {
        return provideAvailabilityCallback(this.f72849a, this.f72850b.get(), this.f72851c.get());
    }
}
