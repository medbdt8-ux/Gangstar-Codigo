package io.odeeo.internal.k1;

/* JADX INFO: loaded from: classes10.dex */
public final class l implements io.odeeo.internal.a1.c<io.odeeo.internal.l1.h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f72827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.e1.d> f72828b;

    public l(k kVar, io.odeeo.internal.n2.a<io.odeeo.internal.e1.d> aVar) {
        this.f72827a = kVar;
        this.f72828b = aVar;
    }

    public static l create(k kVar, io.odeeo.internal.n2.a<io.odeeo.internal.e1.d> aVar) {
        return new l(kVar, aVar);
    }

    public static io.odeeo.internal.l1.h provideApplicationStateProvider(k kVar, io.odeeo.internal.e1.d dVar) {
        return (io.odeeo.internal.l1.h) io.odeeo.internal.a1.e.checkNotNullFromProvides(kVar.provideApplicationStateProvider(dVar));
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public io.odeeo.internal.l1.h get() {
        return provideApplicationStateProvider(this.f72827a, this.f72828b.get());
    }
}
