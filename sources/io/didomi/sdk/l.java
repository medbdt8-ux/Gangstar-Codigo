package io.didomi.sdk;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes10.dex */
public final class l implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f66437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f66438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f66439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f66440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f66441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dagger.internal.c f66442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final dagger.internal.c f66443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dagger.internal.c f66444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final dagger.internal.c f66445i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final dagger.internal.c f66446j;

    private l(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9, dagger.internal.c cVar10) {
        this.f66437a = cVar;
        this.f66438b = cVar2;
        this.f66439c = cVar3;
        this.f66440d = cVar4;
        this.f66441e = cVar5;
        this.f66442f = cVar6;
        this.f66443g = cVar7;
        this.f66444h = cVar8;
        this.f66445i = cVar9;
        this.f66446j = cVar10;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public io.didomi.sdk.apiEvents.a get() {
        return a((n0) this.f66437a.get(), (r1) this.f66438b.get(), (d) this.f66439c.get(), (h8) this.f66440d.get(), (ja) this.f66441e.get(), (rk) this.f66442f.get(), (wk) this.f66443g.get(), (il) this.f66444h.get(), (g1) this.f66445i.get(), (SharedPreferences) this.f66446j.get());
    }

    public static l a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9, dagger.internal.c cVar10) {
        return new l(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10);
    }

    public static io.didomi.sdk.apiEvents.a a(n0 n0Var, r1 r1Var, d dVar, h8 h8Var, ja jaVar, rk rkVar, wk wkVar, il ilVar, g1 g1Var, SharedPreferences sharedPreferences) {
        return new io.didomi.sdk.apiEvents.a(n0Var, r1Var, dVar, h8Var, jaVar, rkVar, wkVar, ilVar, g1Var, sharedPreferences);
    }
}
