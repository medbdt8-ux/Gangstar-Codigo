package io.didomi.sdk;

import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class bb implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ya f65352a;

    private bb(ya yaVar) {
        this.f65352a = yaVar;
    }

    public static al b(ya yaVar) {
        return (al) Preconditions.checkNotNullFromProvides(yaVar.a());
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public al get() {
        return b(this.f65352a);
    }

    public static bb a(ya yaVar) {
        return new bb(yaVar);
    }
}
