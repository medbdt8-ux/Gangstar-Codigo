package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class sh implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f67686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f67687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f67688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f67689d;

    private sh(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        this.f67686a = cVar;
        this.f67687b = cVar2;
        this.f67688c = cVar3;
        this.f67689d = cVar4;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public rh get() {
        return a((n0) this.f67686a.get(), (h9) this.f67687b.get(), (p9) this.f67688c.get(), (od) this.f67689d.get());
    }

    public static sh a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        return new sh(cVar, cVar2, cVar3, cVar4);
    }

    public static rh a(n0 n0Var, h9 h9Var, p9 p9Var, od odVar) {
        return new rh(n0Var, h9Var, p9Var, odVar);
    }
}
