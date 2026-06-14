package io.didomi.sdk;

import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class s8 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r8 f67602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f67603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f67604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f67605d;

    private s8(r8 r8Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        this.f67602a = r8Var;
        this.f67603b = cVar;
        this.f67604c = cVar2;
        this.f67605d = cVar3;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public kotlin.f get() {
        return a(this.f67602a, (n0) this.f67603b.get(), (d7) this.f67604c.get(), (dd) this.f67605d.get());
    }

    public static s8 a(r8 r8Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        return new s8(r8Var, cVar, cVar2, cVar3);
    }

    public static kotlin.f a(r8 r8Var, n0 n0Var, d7 d7Var, dd ddVar) {
        return (kotlin.f) Preconditions.checkNotNullFromProvides(r8Var.a(n0Var, d7Var, ddVar));
    }
}
