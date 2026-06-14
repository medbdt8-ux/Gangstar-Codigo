package io.didomi.sdk;

import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class oa implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ka f67028a;

    private oa(ka kaVar) {
        this.f67028a = kaVar;
    }

    public static wk b(ka kaVar) {
        return (wk) Preconditions.checkNotNullFromProvides(kaVar.d());
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public wk get() {
        return b(this.f67028a);
    }

    public static oa a(ka kaVar) {
        return new oa(kaVar);
    }
}
