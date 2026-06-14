package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class yd implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f68539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f68540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f68541c;

    private yd(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        this.f68539a = cVar;
        this.f68540b = cVar2;
        this.f68541c = cVar3;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public xd get() {
        return a((n0) this.f68539a.get(), (h9) this.f68540b.get(), (p9) this.f68541c.get());
    }

    public static yd a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        return new yd(cVar, cVar2, cVar3);
    }

    public static xd a(n0 n0Var, h9 h9Var, p9 p9Var) {
        return new xd(n0Var, h9Var, p9Var);
    }
}
