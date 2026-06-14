package io.didomi.sdk;

import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class ab implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ya f65197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f65198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f65199c;

    private ab(ya yaVar, dagger.internal.c cVar, dagger.internal.c cVar2) {
        this.f65197a = yaVar;
        this.f65198b = cVar;
        this.f65199c = cVar2;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public uk get() {
        return a(this.f65197a, (g1) this.f65198b.get(), (n0) this.f65199c.get());
    }

    public static ab a(ya yaVar, dagger.internal.c cVar, dagger.internal.c cVar2) {
        return new ab(yaVar, cVar, cVar2);
    }

    public static uk a(ya yaVar, g1 g1Var, n0 n0Var) {
        return (uk) Preconditions.checkNotNullFromProvides(yaVar.a(g1Var, n0Var));
    }
}
