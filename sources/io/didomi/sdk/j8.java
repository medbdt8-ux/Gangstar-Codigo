package io.didomi.sdk;

import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
public final class j8 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f66240a;

    private j8(dagger.internal.c cVar) {
        this.f66240a = cVar;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public i8 get() {
        return a((CoroutineDispatcher) this.f66240a.get());
    }

    public static j8 a(dagger.internal.c cVar) {
        return new j8(cVar);
    }

    public static i8 a(CoroutineDispatcher coroutineDispatcher) {
        return new i8(coroutineDispatcher);
    }
}
