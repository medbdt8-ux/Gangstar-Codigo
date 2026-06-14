package io.odeeo.internal.k1;

import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes10.dex */
public final class t implements io.odeeo.internal.a1.c<OkHttpClient> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f72854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.x1.d> f72855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.x1.a> f72856c;

    public t(q qVar, io.odeeo.internal.n2.a<io.odeeo.internal.x1.d> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.x1.a> aVar2) {
        this.f72854a = qVar;
        this.f72855b = aVar;
        this.f72856c = aVar2;
    }

    public static t create(q qVar, io.odeeo.internal.n2.a<io.odeeo.internal.x1.d> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.x1.a> aVar2) {
        return new t(qVar, aVar, aVar2);
    }

    public static OkHttpClient provideHttpClient(q qVar, io.odeeo.internal.x1.d dVar, io.odeeo.internal.x1.a aVar) {
        return (OkHttpClient) io.odeeo.internal.a1.e.checkNotNullFromProvides(qVar.provideHttpClient(dVar, aVar));
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public OkHttpClient get() {
        return provideHttpClient(this.f72854a, this.f72855b.get(), this.f72856c.get());
    }
}
