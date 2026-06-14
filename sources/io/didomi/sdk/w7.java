package io.didomi.sdk;

import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class w7 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t7 f68309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f68310b;

    private w7(t7 t7Var, dagger.internal.c cVar) {
        this.f68309a = t7Var;
        this.f68310b = cVar;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public z7 get() {
        return a(this.f68309a, (wk) this.f68310b.get());
    }

    public static w7 a(t7 t7Var, dagger.internal.c cVar) {
        return new w7(t7Var, cVar);
    }

    public static z7 a(t7 t7Var, wk wkVar) {
        return (z7) Preconditions.checkNotNullFromProvides(t7Var.a(wkVar));
    }
}
