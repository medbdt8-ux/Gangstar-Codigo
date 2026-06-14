package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class lc implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f66480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f66481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f66482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f66483d;

    private lc(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        this.f66480a = cVar;
        this.f66481b = cVar2;
        this.f66482c = cVar3;
        this.f66483d = cVar4;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public kc get() {
        return a((n0) this.f66480a.get(), (wl) this.f66481b.get(), (h9) this.f66482c.get(), (p9) this.f66483d.get());
    }

    public static lc a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        return new lc(cVar, cVar2, cVar3, cVar4);
    }

    public static kc a(n0 n0Var, wl wlVar, h9 h9Var, p9 p9Var) {
        return new kc(n0Var, wlVar, h9Var, p9Var);
    }
}
