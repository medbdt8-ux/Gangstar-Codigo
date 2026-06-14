package io.didomi.sdk;

import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class jd implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final id f66256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f66257b;

    private jd(id idVar, dagger.internal.c cVar) {
        this.f66256a = idVar;
        this.f66257b = cVar;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public h8 get() {
        return a(this.f66256a, (n0) this.f66257b.get());
    }

    public static jd a(id idVar, dagger.internal.c cVar) {
        return new jd(idVar, cVar);
    }

    public static h8 a(id idVar, n0 n0Var) {
        return (h8) Preconditions.checkNotNullFromProvides(idVar.a(n0Var));
    }
}
