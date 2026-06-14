package io.didomi.sdk;

import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class kd implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final id f66326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f66327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f66328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f66329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f66330e;

    private kd(id idVar, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        this.f66326a = idVar;
        this.f66327b = cVar;
        this.f66328c = cVar2;
        this.f66329d = cVar3;
        this.f66330e = cVar4;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public sc get() {
        return a(this.f66326a, (hd) this.f66327b.get(), (g1) this.f66328c.get(), (h9) this.f66329d.get(), (n0) this.f66330e.get());
    }

    public static kd a(id idVar, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        return new kd(idVar, cVar, cVar2, cVar3, cVar4);
    }

    public static sc a(id idVar, hd hdVar, g1 g1Var, h9 h9Var, n0 n0Var) {
        return (sc) Preconditions.checkNotNullFromProvides(idVar.a(hdVar, g1Var, h9Var, n0Var));
    }
}
