package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class y1 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f68491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f68492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f68493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f68494d;

    private y1(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        this.f68491a = cVar;
        this.f68492b = cVar2;
        this.f68493c = cVar3;
        this.f68494d = cVar4;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public x1 get() {
        return a((n0) this.f68491a.get(), (d7) this.f68492b.get(), (p9) this.f68493c.get(), (h9) this.f68494d.get());
    }

    public static y1 a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        return new y1(cVar, cVar2, cVar3, cVar4);
    }

    public static x1 a(n0 n0Var, d7 d7Var, p9 p9Var, h9 h9Var) {
        return new x1(n0Var, d7Var, p9Var, h9Var);
    }
}
