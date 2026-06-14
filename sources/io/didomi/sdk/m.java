package io.didomi.sdk;

import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
public final class m implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f66525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f66526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f66527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f66528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f66529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dagger.internal.c f66530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final dagger.internal.c f66531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dagger.internal.c f66532h;

    private m(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8) {
        this.f66525a = cVar;
        this.f66526b = cVar2;
        this.f66527c = cVar3;
        this.f66528d = cVar4;
        this.f66529e = cVar5;
        this.f66530f = cVar6;
        this.f66531g = cVar7;
        this.f66532h = cVar8;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public io.didomi.sdk.apiEvents.b get() {
        return a((io.didomi.sdk.apiEvents.a) this.f66525a.get(), (n0) this.f66526b.get(), (p0) this.f66527c.get(), (g1) this.f66528d.get(), (r1) this.f66529e.get(), (wl) this.f66530f.get(), (z7) this.f66531g.get(), (CoroutineDispatcher) this.f66532h.get());
    }

    public static m a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8) {
        return new m(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8);
    }

    public static io.didomi.sdk.apiEvents.b a(io.didomi.sdk.apiEvents.a aVar, n0 n0Var, p0 p0Var, g1 g1Var, r1 r1Var, wl wlVar, z7 z7Var, CoroutineDispatcher coroutineDispatcher) {
        return new io.didomi.sdk.apiEvents.b(aVar, n0Var, p0Var, g1Var, r1Var, wlVar, z7Var, coroutineDispatcher);
    }
}
