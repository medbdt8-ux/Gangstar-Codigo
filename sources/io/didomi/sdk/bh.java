package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class bh implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f65375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f65376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f65377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f65378d;

    private bh(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        this.f65375a = cVar;
        this.f65376b = cVar2;
        this.f65377c = cVar3;
        this.f65378d = cVar4;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ah get() {
        return a((n0) this.f65375a.get(), (wl) this.f65376b.get(), (h9) this.f65377c.get(), (p9) this.f65378d.get());
    }

    public static bh a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        return new bh(cVar, cVar2, cVar3, cVar4);
    }

    public static ah a(n0 n0Var, wl wlVar, h9 h9Var, p9 p9Var) {
        return new ah(n0Var, wlVar, h9Var, p9Var);
    }
}
