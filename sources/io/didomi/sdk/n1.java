package io.didomi.sdk;

import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
public final class n1 implements dagger.internal.b {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final n1 f66886a = new n1();
    }

    public static n1 a() {
        return a.f66886a;
    }

    public static CoroutineDispatcher c() {
        return (CoroutineDispatcher) Preconditions.checkNotNullFromProvides(l1.f66453a.b());
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoroutineDispatcher get() {
        return c();
    }
}
