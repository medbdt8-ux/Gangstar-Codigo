package io.didomi.sdk;

import android.content.Context;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class y7 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t7 f68518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f68519b;

    private y7(t7 t7Var, dagger.internal.c cVar) {
        this.f68518a = t7Var;
        this.f68519b = cVar;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public od get() {
        return a(this.f68518a, (Context) this.f68519b.get());
    }

    public static y7 a(t7 t7Var, dagger.internal.c cVar) {
        return new y7(t7Var, cVar);
    }

    public static od a(t7 t7Var, Context context) {
        return (od) Preconditions.checkNotNullFromProvides(t7Var.b(context));
    }
}
