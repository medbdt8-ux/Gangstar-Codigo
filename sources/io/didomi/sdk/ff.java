package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class ff implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f65751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f65752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f65753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f65754d;

    private ff(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        this.f65751a = cVar;
        this.f65752b = cVar2;
        this.f65753c = cVar3;
        this.f65754d = cVar4;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ef get() {
        return a((n0) this.f65751a.get(), (h9) this.f65752b.get(), (wl) this.f65753c.get(), (p9) this.f65754d.get());
    }

    public static ff a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        return new ff(cVar, cVar2, cVar3, cVar4);
    }

    public static ef a(n0 n0Var, h9 h9Var, wl wlVar, p9 p9Var) {
        return new ef(n0Var, h9Var, wlVar, p9Var);
    }
}
