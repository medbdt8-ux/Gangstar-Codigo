package io.didomi.sdk;

import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
public final class za implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ya f68586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f68587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f68588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f68589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f68590e;

    private za(ya yaVar, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        this.f68586a = yaVar;
        this.f68587b = cVar;
        this.f68588c = cVar2;
        this.f68589d = cVar3;
        this.f68590e = cVar4;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public p9 get() {
        return a(this.f68586a, (n0) this.f68587b.get(), (g1) this.f68588c.get(), (i8) this.f68589d.get(), (CoroutineDispatcher) this.f68590e.get());
    }

    public static za a(ya yaVar, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        return new za(yaVar, cVar, cVar2, cVar3, cVar4);
    }

    public static p9 a(ya yaVar, n0 n0Var, g1 g1Var, i8 i8Var, CoroutineDispatcher coroutineDispatcher) {
        return (p9) Preconditions.checkNotNullFromProvides(yaVar.a(n0Var, g1Var, i8Var, coroutineDispatcher));
    }
}
