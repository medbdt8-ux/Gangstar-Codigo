package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class m2 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f66540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f66541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f66542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f66543d;

    private m2(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        this.f66540a = cVar;
        this.f66541b = cVar2;
        this.f66542c = cVar3;
        this.f66543d = cVar4;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public l2 get() {
        return a((n0) this.f66540a.get(), (h9) this.f66541b.get(), (wl) this.f66542c.get(), (p9) this.f66543d.get());
    }

    public static m2 a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        return new m2(cVar, cVar2, cVar3, cVar4);
    }

    public static l2 a(n0 n0Var, h9 h9Var, wl wlVar, p9 p9Var) {
        return new l2(n0Var, h9Var, wlVar, p9Var);
    }
}
