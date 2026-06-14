package io.odeeo.internal.k1;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: loaded from: classes10.dex */
public final class s implements io.odeeo.internal.a1.c<ConnectivityManager> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f72852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f72853b;

    public s(q qVar, io.odeeo.internal.n2.a<Context> aVar) {
        this.f72852a = qVar;
        this.f72853b = aVar;
    }

    public static s create(q qVar, io.odeeo.internal.n2.a<Context> aVar) {
        return new s(qVar, aVar);
    }

    public static ConnectivityManager provideConnectivityManager(q qVar, Context context) {
        return (ConnectivityManager) io.odeeo.internal.a1.e.checkNotNullFromProvides(qVar.provideConnectivityManager(context));
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public ConnectivityManager get() {
        return provideConnectivityManager(this.f72852a, this.f72853b.get());
    }
}
