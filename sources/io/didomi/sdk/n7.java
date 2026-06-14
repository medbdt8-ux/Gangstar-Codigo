package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class n7 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f66901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f66902b;

    private n7(dagger.internal.c cVar, dagger.internal.c cVar2) {
        this.f66901a = cVar;
        this.f66902b = cVar2;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public m7 get() {
        return a((d) this.f66901a.get(), (i7) this.f66902b.get());
    }

    public static n7 a(dagger.internal.c cVar, dagger.internal.c cVar2) {
        return new n7(cVar, cVar2);
    }

    public static m7 a(d dVar, i7 i7Var) {
        return new m7(dVar, i7Var);
    }
}
