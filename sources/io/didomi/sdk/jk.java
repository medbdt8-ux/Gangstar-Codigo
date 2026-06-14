package io.didomi.sdk;

import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
public final class jk implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f66263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f66264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f66265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f66266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f66267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dagger.internal.c f66268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final dagger.internal.c f66269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dagger.internal.c f66270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final dagger.internal.c f66271i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final dagger.internal.c f66272j;

    private jk(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9, dagger.internal.c cVar10) {
        this.f66263a = cVar;
        this.f66264b = cVar2;
        this.f66265c = cVar3;
        this.f66266d = cVar4;
        this.f66267e = cVar5;
        this.f66268f = cVar6;
        this.f66269g = cVar7;
        this.f66270h = cVar8;
        this.f66271i = cVar9;
        this.f66272j = cVar10;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ik get() {
        return a((io.didomi.sdk.apiEvents.b) this.f66263a.get(), (n0) this.f66264b.get(), (d7) this.f66265c.get(), (h9) this.f66266d.get(), (ok) this.f66267e.get(), (al) this.f66268f.get(), (wl) this.f66269g.get(), (p9) this.f66270h.get(), (od) this.f66271i.get(), (CoroutineDispatcher) this.f66272j.get());
    }

    public static jk a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9, dagger.internal.c cVar10) {
        return new jk(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10);
    }

    public static ik a(io.didomi.sdk.apiEvents.b bVar, n0 n0Var, d7 d7Var, h9 h9Var, ok okVar, al alVar, wl wlVar, p9 p9Var, od odVar, CoroutineDispatcher coroutineDispatcher) {
        return new ik(bVar, n0Var, d7Var, h9Var, okVar, alVar, wlVar, p9Var, odVar, coroutineDispatcher);
    }
}
