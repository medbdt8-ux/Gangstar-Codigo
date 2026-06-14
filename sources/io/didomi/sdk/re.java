package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class re implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f67533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f67534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f67535c;

    private re(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        this.f67533a = cVar;
        this.f67534b = cVar2;
        this.f67535c = cVar3;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public qe get() {
        return a((n0) this.f67533a.get(), (g1) this.f67534b.get(), (z7) this.f67535c.get());
    }

    public static re a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        return new re(cVar, cVar2, cVar3);
    }

    public static qe a(n0 n0Var, g1 g1Var, z7 z7Var) {
        return new qe(n0Var, g1Var, z7Var);
    }
}
