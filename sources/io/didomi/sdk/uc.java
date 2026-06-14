package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class uc implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f68052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f68053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f68054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f68055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f68056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dagger.internal.c f68057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final dagger.internal.c f68058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dagger.internal.c f68059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final dagger.internal.c f68060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final dagger.internal.c f68061j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final dagger.internal.c f68062k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final dagger.internal.c f68063l;

    private uc(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9, dagger.internal.c cVar10, dagger.internal.c cVar11, dagger.internal.c cVar12) {
        this.f68052a = cVar;
        this.f68053b = cVar2;
        this.f68054c = cVar3;
        this.f68055d = cVar4;
        this.f68056e = cVar5;
        this.f68057f = cVar6;
        this.f68058g = cVar7;
        this.f68059h = cVar8;
        this.f68060i = cVar9;
        this.f68061j = cVar10;
        this.f68062k = cVar11;
        this.f68063l = cVar12;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public tc get() {
        return a((io.didomi.sdk.apiEvents.b) this.f68052a.get(), (n0) this.f68053b.get(), (b1) this.f68054c.get(), (g1) this.f68055d.get(), (d7) this.f68056e.get(), (h9) this.f68057f.get(), (al) this.f68058g.get(), (ll) this.f68059h.get(), (uk) this.f68060i.get(), (wl) this.f68061j.get(), (p9) this.f68062k.get(), (ba) this.f68063l.get());
    }

    public static uc a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9, dagger.internal.c cVar10, dagger.internal.c cVar11, dagger.internal.c cVar12) {
        return new uc(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10, cVar11, cVar12);
    }

    public static tc a(io.didomi.sdk.apiEvents.b bVar, n0 n0Var, b1 b1Var, g1 g1Var, d7 d7Var, h9 h9Var, al alVar, ll llVar, uk ukVar, wl wlVar, p9 p9Var, ba baVar) {
        return new tc(bVar, n0Var, b1Var, g1Var, d7Var, h9Var, alVar, llVar, ukVar, wlVar, p9Var, baVar);
    }
}
