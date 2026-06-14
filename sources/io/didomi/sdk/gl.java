package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class gl implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f65925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f65926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f65927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f65928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f65929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dagger.internal.c f65930f;

    private gl(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6) {
        this.f65925a = cVar;
        this.f65926b = cVar2;
        this.f65927c = cVar3;
        this.f65928d = cVar4;
        this.f65929e = cVar5;
        this.f65930f = cVar6;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public fl get() {
        return a((n0) this.f65925a.get(), (b1) this.f65926b.get(), (g1) this.f65927c.get(), (h9) this.f65928d.get(), (il) this.f65929e.get(), (p9) this.f65930f.get());
    }

    public static gl a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6) {
        return new gl(cVar, cVar2, cVar3, cVar4, cVar5, cVar6);
    }

    public static fl a(n0 n0Var, b1 b1Var, g1 g1Var, h9 h9Var, il ilVar, p9 p9Var) {
        return new fl(n0Var, b1Var, g1Var, h9Var, ilVar, p9Var);
    }
}
