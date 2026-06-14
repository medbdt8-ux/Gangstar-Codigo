package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class z9 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f68583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f68584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f68585c;

    private z9(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        this.f68583a = cVar;
        this.f68584b = cVar2;
        this.f68585c = cVar3;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public y9 get() {
        return a((n0) this.f68583a.get(), (g1) this.f68584b.get(), (z7) this.f68585c.get());
    }

    public static z9 a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        return new z9(cVar, cVar2, cVar3);
    }

    public static y9 a(n0 n0Var, g1 g1Var, z7 z7Var) {
        return new y9(n0Var, g1Var, z7Var);
    }
}
