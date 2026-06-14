package io.didomi.sdk;

import android.content.Context;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class u7 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t7 f67973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f67974b;

    private u7(t7 t7Var, dagger.internal.c cVar) {
        this.f67973a = t7Var;
        this.f67974b = cVar;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public p0 get() {
        return a(this.f67973a, (Context) this.f67974b.get());
    }

    public static u7 a(t7 t7Var, dagger.internal.c cVar) {
        return new u7(t7Var, cVar);
    }

    public static p0 a(t7 t7Var, Context context) {
        return (p0) Preconditions.checkNotNullFromProvides(t7Var.a(context));
    }
}
