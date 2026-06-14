package io.didomi.sdk;

import android.content.Context;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
public final class u0 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f67934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f67935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f67936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f67937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f67938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dagger.internal.c f67939f;

    private u0(s0 s0Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5) {
        this.f67934a = s0Var;
        this.f67935b = cVar;
        this.f67936c = cVar2;
        this.f67937d = cVar3;
        this.f67938e = cVar4;
        this.f67939f = cVar5;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c9 get() {
        return a(this.f67934a, (n0) this.f67935b.get(), (Context) this.f67936c.get(), (g1) this.f67937d.get(), (dd) this.f67938e.get(), (CoroutineDispatcher) this.f67939f.get());
    }

    public static u0 a(s0 s0Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5) {
        return new u0(s0Var, cVar, cVar2, cVar3, cVar4, cVar5);
    }

    public static c9 a(s0 s0Var, n0 n0Var, Context context, g1 g1Var, dd ddVar, CoroutineDispatcher coroutineDispatcher) {
        return (c9) Preconditions.checkNotNullFromProvides(s0Var.a(n0Var, context, g1Var, ddVar, coroutineDispatcher));
    }
}
