package io.didomi.sdk;

import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
public final class m1 implements dagger.internal.b {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final m1 f66539a = new m1();
    }

    public static m1 a() {
        return a.f66539a;
    }

    public static CoroutineDispatcher c() {
        return (CoroutineDispatcher) Preconditions.checkNotNullFromProvides(l1.f66453a.a());
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoroutineDispatcher get() {
        return c();
    }
}
