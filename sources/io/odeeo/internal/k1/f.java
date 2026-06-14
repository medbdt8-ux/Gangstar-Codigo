package io.odeeo.internal.k1;

/* JADX INFO: loaded from: classes10.dex */
public final class f implements io.odeeo.internal.a1.c<io.odeeo.internal.k2.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f72786a;

    public f(d dVar) {
        this.f72786a = dVar;
    }

    public static f create(d dVar) {
        return new f(dVar);
    }

    public static io.odeeo.internal.k2.g provideDispatcherProvider(d dVar) {
        return (io.odeeo.internal.k2.g) io.odeeo.internal.a1.e.checkNotNullFromProvides(dVar.provideDispatcherProvider());
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public io.odeeo.internal.k2.g get() {
        return provideDispatcherProvider(this.f72786a);
    }
}
