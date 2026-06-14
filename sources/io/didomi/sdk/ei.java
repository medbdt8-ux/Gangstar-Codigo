package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class ei implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f65640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f65641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f65642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f65643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f65644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dagger.internal.c f65645f;

    private ei(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6) {
        this.f65640a = cVar;
        this.f65641b = cVar2;
        this.f65642c = cVar3;
        this.f65643d = cVar4;
        this.f65644e = cVar5;
        this.f65645f = cVar6;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public di get() {
        return a((n0) this.f65640a.get(), (b1) this.f65641b.get(), (g1) this.f65642c.get(), (h9) this.f65643d.get(), (il) this.f65644e.get(), (p9) this.f65645f.get());
    }

    public static ei a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6) {
        return new ei(cVar, cVar2, cVar3, cVar4, cVar5, cVar6);
    }

    public static di a(n0 n0Var, b1 b1Var, g1 g1Var, h9 h9Var, il ilVar, p9 p9Var) {
        return new di(n0Var, b1Var, g1Var, h9Var, ilVar, p9Var);
    }
}
