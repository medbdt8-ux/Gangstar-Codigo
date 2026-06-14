package io.didomi.sdk;

import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class la implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ka f66478a;

    private la(ka kaVar) {
        this.f66478a = kaVar;
    }

    public static DidomiInitializeParameters b(ka kaVar) {
        return (DidomiInitializeParameters) Preconditions.checkNotNullFromProvides(kaVar.a());
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DidomiInitializeParameters get() {
        return b(this.f66478a);
    }

    public static la a(ka kaVar) {
        return new la(kaVar);
    }
}
