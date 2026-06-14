package io.odeeo.internal.c2;

import io.odeeo.internal.x1.n;

/* JADX INFO: loaded from: classes10.dex */
public final class g implements io.odeeo.internal.z0.b<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<n> f70828a;

    public g(io.odeeo.internal.n2.a<n> aVar) {
        this.f70828a = aVar;
    }

    public static io.odeeo.internal.z0.b<e> create(io.odeeo.internal.n2.a<n> aVar) {
        return new g(aVar);
    }

    public static void injectRetryManagerProvider(e eVar, io.odeeo.internal.n2.a<n> aVar) {
        eVar.f70797g = aVar;
    }

    @Override // io.odeeo.internal.z0.b
    public void injectMembers(e eVar) {
        injectRetryManagerProvider(eVar, this.f70828a);
    }
}
