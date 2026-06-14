package io.didomi.sdk;

import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
public final class ne implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f66909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f66910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f66911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f66912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f66913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dagger.internal.c f66914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final dagger.internal.c f66915g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dagger.internal.c f66916h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final dagger.internal.c f66917i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final dagger.internal.c f66918j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final dagger.internal.c f66919k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final dagger.internal.c f66920l;

    private ne(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9, dagger.internal.c cVar10, dagger.internal.c cVar11, dagger.internal.c cVar12) {
        this.f66909a = cVar;
        this.f66910b = cVar2;
        this.f66911c = cVar3;
        this.f66912d = cVar4;
        this.f66913e = cVar5;
        this.f66914f = cVar6;
        this.f66915g = cVar7;
        this.f66916h = cVar8;
        this.f66917i = cVar9;
        this.f66918j = cVar10;
        this.f66919k = cVar11;
        this.f66920l = cVar12;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public me get() {
        return a((n0) this.f66909a.get(), (b1) this.f66910b.get(), (r1) this.f66911c.get(), (ja) this.f66912d.get(), (qe) this.f66913e.get(), (rk) this.f66914f.get(), (wk) this.f66915g.get(), (il) this.f66916h.get(), (g1) this.f66917i.get(), (d7) this.f66918j.get(), (io.didomi.sdk.apiEvents.b) this.f66919k.get(), (CoroutineDispatcher) this.f66920l.get());
    }

    public static ne a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9, dagger.internal.c cVar10, dagger.internal.c cVar11, dagger.internal.c cVar12) {
        return new ne(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10, cVar11, cVar12);
    }

    public static me a(n0 n0Var, b1 b1Var, r1 r1Var, ja jaVar, qe qeVar, rk rkVar, wk wkVar, il ilVar, g1 g1Var, d7 d7Var, io.didomi.sdk.apiEvents.b bVar, CoroutineDispatcher coroutineDispatcher) {
        return new me(n0Var, b1Var, r1Var, jaVar, qeVar, rkVar, wkVar, ilVar, g1Var, d7Var, bVar, coroutineDispatcher);
    }
}
