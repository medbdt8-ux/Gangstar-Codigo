package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class i9 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f66083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f66084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f66085c;

    private i9(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        this.f66083a = cVar;
        this.f66084b = cVar2;
        this.f66085c = cVar3;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public h9 get() {
        return a((n0) this.f66083a.get(), (od) this.f66084b.get(), (DidomiInitializeParameters) this.f66085c.get());
    }

    public static i9 a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        return new i9(cVar, cVar2, cVar3);
    }

    public static h9 a(n0 n0Var, od odVar, DidomiInitializeParameters didomiInitializeParameters) {
        return new h9(n0Var, odVar, didomiInitializeParameters);
    }
}
