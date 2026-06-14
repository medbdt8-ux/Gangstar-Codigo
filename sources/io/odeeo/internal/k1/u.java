package io.odeeo.internal.k1;

/* JADX INFO: loaded from: classes10.dex */
public final class u implements io.odeeo.internal.a1.c<io.odeeo.internal.x1.k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f72857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.q2.s> f72858b;

    public u(q qVar, io.odeeo.internal.n2.a<io.odeeo.internal.q2.s> aVar) {
        this.f72857a = qVar;
        this.f72858b = aVar;
    }

    public static u create(q qVar, io.odeeo.internal.n2.a<io.odeeo.internal.q2.s> aVar) {
        return new u(qVar, aVar);
    }

    public static io.odeeo.internal.x1.k provideOdeeoSDKApi(q qVar, io.odeeo.internal.q2.s sVar) {
        return (io.odeeo.internal.x1.k) io.odeeo.internal.a1.e.checkNotNullFromProvides(qVar.provideOdeeoSDKApi(sVar));
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public io.odeeo.internal.x1.k get() {
        return provideOdeeoSDKApi(this.f72857a, this.f72858b.get());
    }
}
