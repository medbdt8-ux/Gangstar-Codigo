package io.odeeo.internal.k1;

/* JADX INFO: loaded from: classes10.dex */
public final class g implements io.odeeo.internal.a1.c<kotlinx.coroutines.s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f72787a;

    public g(d dVar) {
        this.f72787a = dVar;
    }

    public static g create(d dVar) {
        return new g(dVar);
    }

    public static kotlinx.coroutines.s provideIoCoroutineScope(d dVar) {
        return (kotlinx.coroutines.s) io.odeeo.internal.a1.e.checkNotNullFromProvides(dVar.provideIoCoroutineScope());
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public kotlinx.coroutines.s get() {
        return provideIoCoroutineScope(this.f72787a);
    }
}
