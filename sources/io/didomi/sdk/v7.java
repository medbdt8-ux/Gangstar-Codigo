package io.didomi.sdk;

import android.content.Context;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class v7 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t7 f68190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f68191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f68192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f68193d;

    private v7(t7 t7Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        this.f68190a = t7Var;
        this.f68191b = cVar;
        this.f68192c = cVar2;
        this.f68193d = cVar3;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public g1 get() {
        return a(this.f68190a, (Context) this.f68191b.get(), (DidomiInitializeParameters) this.f68192c.get(), (m9) this.f68193d.get());
    }

    public static v7 a(t7 t7Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        return new v7(t7Var, cVar, cVar2, cVar3);
    }

    public static g1 a(t7 t7Var, Context context, DidomiInitializeParameters didomiInitializeParameters, m9 m9Var) {
        return (g1) Preconditions.checkNotNullFromProvides(t7Var.a(context, didomiInitializeParameters, m9Var));
    }
}
