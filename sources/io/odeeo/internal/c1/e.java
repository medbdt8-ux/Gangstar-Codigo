package io.odeeo.internal.c1;

import io.odeeo.internal.x1.n;
import io.odeeo.sdk.advertisement.AdLoader;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements io.odeeo.internal.z0.b<AdLoader> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<n> f70767a;

    public e(io.odeeo.internal.n2.a<n> aVar) {
        this.f70767a = aVar;
    }

    public static io.odeeo.internal.z0.b<AdLoader> create(io.odeeo.internal.n2.a<n> aVar) {
        return new e(aVar);
    }

    public static void injectRetryManagerProvider(AdLoader adLoader, io.odeeo.internal.n2.a<n> aVar) {
        adLoader.retryManagerProvider = aVar;
    }

    @Override // io.odeeo.internal.z0.b
    public void injectMembers(AdLoader adLoader) {
        injectRetryManagerProvider(adLoader, this.f70767a);
    }
}
