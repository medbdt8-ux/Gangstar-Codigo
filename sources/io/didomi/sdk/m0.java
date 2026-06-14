package io.didomi.sdk;

import android.content.Context;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class m0 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l0 f66533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f66534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f66535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f66536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f66537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dagger.internal.c f66538f;

    private m0(l0 l0Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5) {
        this.f66533a = l0Var;
        this.f66534b = cVar;
        this.f66535c = cVar2;
        this.f66536d = cVar3;
        this.f66537e = cVar4;
        this.f66538f = cVar5;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public n0 get() {
        return a(this.f66533a, (Context) this.f66534b.get(), (g1) this.f66535c.get(), (m9) this.f66536d.get(), (DidomiInitializeParameters) this.f66537e.get(), (hd) this.f66538f.get());
    }

    public static m0 a(l0 l0Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5) {
        return new m0(l0Var, cVar, cVar2, cVar3, cVar4, cVar5);
    }

    public static n0 a(l0 l0Var, Context context, g1 g1Var, m9 m9Var, DidomiInitializeParameters didomiInitializeParameters, hd hdVar) {
        return (n0) Preconditions.checkNotNullFromProvides(l0Var.a(context, g1Var, m9Var, didomiInitializeParameters, hdVar));
    }
}
