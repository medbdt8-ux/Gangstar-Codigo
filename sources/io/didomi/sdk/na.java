package io.didomi.sdk;

import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class na implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ka f66904a;

    private na(ka kaVar) {
        this.f66904a = kaVar;
    }

    public static ja b(ka kaVar) {
        return (ja) Preconditions.checkNotNullFromProvides(kaVar.c());
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ja get() {
        return b(this.f66904a);
    }

    public static na a(ka kaVar) {
        return new na(kaVar);
    }
}
