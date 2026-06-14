package io.odeeo.internal.h1;

import io.odeeo.internal.x1.n;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements io.odeeo.internal.z0.b<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<n> f72409a;

    public c(io.odeeo.internal.n2.a<n> aVar) {
        this.f72409a = aVar;
    }

    public static io.odeeo.internal.z0.b<a> create(io.odeeo.internal.n2.a<n> aVar) {
        return new c(aVar);
    }

    public static void injectRetryManagerProvider(a aVar, io.odeeo.internal.n2.a<n> aVar2) {
        aVar.f72383j = aVar2;
    }

    @Override // io.odeeo.internal.z0.b
    public void injectMembers(a aVar) {
        injectRetryManagerProvider(aVar, this.f72409a);
    }
}
