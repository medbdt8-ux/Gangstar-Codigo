package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class pk implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f67263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f67264b;

    private pk(dagger.internal.c cVar, dagger.internal.c cVar2) {
        this.f67263a = cVar;
        this.f67264b = cVar2;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ok get() {
        return a((n0) this.f67263a.get(), (od) this.f67264b.get());
    }

    public static pk a(dagger.internal.c cVar, dagger.internal.c cVar2) {
        return new pk(cVar, cVar2);
    }

    public static ok a(n0 n0Var, od odVar) {
        return new ok(n0Var, odVar);
    }
}
