package io.didomi.sdk;

import android.content.Context;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class v8 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r8 f68194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f68195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f68196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f68197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f68198e;

    private v8(r8 r8Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        this.f68194a = r8Var;
        this.f68195b = cVar;
        this.f68196c = cVar2;
        this.f68197d = cVar3;
        this.f68198e = cVar4;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public kotlin.f get() {
        return a(this.f68194a, (Context) this.f68195b.get(), (n0) this.f68196c.get(), (d7) this.f68197d.get(), (dd) this.f68198e.get());
    }

    public static v8 a(r8 r8Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        return new v8(r8Var, cVar, cVar2, cVar3, cVar4);
    }

    public static kotlin.f a(r8 r8Var, Context context, n0 n0Var, d7 d7Var, dd ddVar) {
        return (kotlin.f) Preconditions.checkNotNullFromProvides(r8Var.c(context, n0Var, d7Var, ddVar));
    }
}
