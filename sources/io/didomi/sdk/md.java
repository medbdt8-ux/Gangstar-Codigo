package io.didomi.sdk;

import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class md implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final id f66581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f66582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f66583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f66584d;

    private md(id idVar, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        this.f66581a = idVar;
        this.f66582b = cVar;
        this.f66583c = cVar2;
        this.f66584d = cVar3;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public wl get() {
        return a(this.f66581a, (n0) this.f66582b.get(), (h9) this.f66583c.get(), (sc) this.f66584d.get());
    }

    public static md a(id idVar, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        return new md(idVar, cVar, cVar2, cVar3);
    }

    public static wl a(id idVar, n0 n0Var, h9 h9Var, sc scVar) {
        return (wl) Preconditions.checkNotNullFromProvides(idVar.a(n0Var, h9Var, scVar));
    }
}
