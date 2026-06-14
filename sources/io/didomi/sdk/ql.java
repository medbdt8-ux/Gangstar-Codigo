package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class ql implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f67417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f67418b;

    private ql(dagger.internal.c cVar, dagger.internal.c cVar2) {
        this.f67417a = cVar;
        this.f67418b = cVar2;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public pl get() {
        return a((n0) this.f67417a.get(), (ja) this.f67418b.get());
    }

    public static ql a(dagger.internal.c cVar, dagger.internal.c cVar2) {
        return new ql(cVar, cVar2);
    }

    public static pl a(n0 n0Var, ja jaVar) {
        return new pl(n0Var, jaVar);
    }
}
