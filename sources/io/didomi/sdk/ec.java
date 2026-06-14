package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class ec implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f65633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f65634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f65635c;

    private ec(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        this.f65633a = cVar;
        this.f65634b = cVar2;
        this.f65635c = cVar3;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public dc get() {
        return a((n0) this.f65633a.get(), (wl) this.f65634b.get(), (rk) this.f65635c.get());
    }

    public static ec a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        return new ec(cVar, cVar2, cVar3);
    }

    public static dc a(n0 n0Var, wl wlVar, rk rkVar) {
        return new dc(n0Var, wlVar, rkVar);
    }
}
