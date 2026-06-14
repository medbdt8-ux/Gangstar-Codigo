package io.didomi.sdk;

import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class ld implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final id f66484a;

    private ld(id idVar) {
        this.f66484a = idVar;
    }

    public static vk b(id idVar) {
        return (vk) Preconditions.checkNotNullFromProvides(idVar.a());
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public vk get() {
        return b(this.f66484a);
    }

    public static ld a(id idVar) {
        return new ld(idVar);
    }
}
