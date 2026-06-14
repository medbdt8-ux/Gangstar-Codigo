package io.didomi.sdk;

import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class ma implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ka f66567a;

    private ma(ka kaVar) {
        this.f66567a = kaVar;
    }

    public static m9 b(ka kaVar) {
        return (m9) Preconditions.checkNotNullFromProvides(kaVar.b());
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public m9 get() {
        return b(this.f66567a);
    }

    public static ma a(ka kaVar) {
        return new ma(kaVar);
    }
}
