package io.odeeo.internal.k1;

/* JADX INFO: loaded from: classes10.dex */
public final class m implements io.odeeo.internal.a1.c<io.odeeo.internal.l1.j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f72829a;

    public m(k kVar) {
        this.f72829a = kVar;
    }

    public static m create(k kVar) {
        return new m(kVar);
    }

    public static io.odeeo.internal.l1.j provideDeviceTimeProvider(k kVar) {
        return (io.odeeo.internal.l1.j) io.odeeo.internal.a1.e.checkNotNullFromProvides(kVar.provideDeviceTimeProvider());
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public io.odeeo.internal.l1.j get() {
        return provideDeviceTimeProvider(this.f72829a);
    }
}
