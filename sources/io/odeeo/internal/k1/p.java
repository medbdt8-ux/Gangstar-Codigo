package io.odeeo.internal.k1;

/* JADX INFO: loaded from: classes10.dex */
public final class p implements io.odeeo.internal.a1.c<io.odeeo.internal.w1.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f72847a;

    public p(o oVar) {
        this.f72847a = oVar;
    }

    public static p create(o oVar) {
        return new p(oVar);
    }

    public static io.odeeo.internal.w1.a provideOdeeoLogger(o oVar) {
        return (io.odeeo.internal.w1.a) io.odeeo.internal.a1.e.checkNotNullFromProvides(oVar.provideOdeeoLogger());
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public io.odeeo.internal.w1.a get() {
        return provideOdeeoLogger(this.f72847a);
    }
}
