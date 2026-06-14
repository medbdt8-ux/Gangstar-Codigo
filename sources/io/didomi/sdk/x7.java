package io.didomi.sdk;

import android.content.Context;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
public final class x7 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t7 f68438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f68439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f68440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f68441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f68442e;

    private x7(t7 t7Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        this.f68438a = t7Var;
        this.f68439b = cVar;
        this.f68440c = cVar2;
        this.f68441d = cVar3;
        this.f68442e = cVar4;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public hd get() {
        return a(this.f68438a, (Context) this.f68439b.get(), (p0) this.f68440c.get(), (z7) this.f68441d.get(), (CoroutineDispatcher) this.f68442e.get());
    }

    public static x7 a(t7 t7Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        return new x7(t7Var, cVar, cVar2, cVar3, cVar4);
    }

    public static hd a(t7 t7Var, Context context, p0 p0Var, z7 z7Var, CoroutineDispatcher coroutineDispatcher) {
        return (hd) Preconditions.checkNotNullFromProvides(t7Var.a(context, p0Var, z7Var, coroutineDispatcher));
    }
}
