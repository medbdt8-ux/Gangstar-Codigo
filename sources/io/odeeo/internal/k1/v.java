package io.odeeo.internal.k1;

import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes10.dex */
public final class v implements io.odeeo.internal.a1.c<io.odeeo.internal.q2.s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f72859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<OkHttpClient> f72860b;

    public v(q qVar, io.odeeo.internal.n2.a<OkHttpClient> aVar) {
        this.f72859a = qVar;
        this.f72860b = aVar;
    }

    public static v create(q qVar, io.odeeo.internal.n2.a<OkHttpClient> aVar) {
        return new v(qVar, aVar);
    }

    public static io.odeeo.internal.q2.s provideRetrofit(q qVar, OkHttpClient okHttpClient) {
        return (io.odeeo.internal.q2.s) io.odeeo.internal.a1.e.checkNotNullFromProvides(qVar.provideRetrofit(okHttpClient));
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public io.odeeo.internal.q2.s get() {
        return provideRetrofit(this.f72859a, this.f72860b.get());
    }
}
