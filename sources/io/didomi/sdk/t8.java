package io.didomi.sdk;

import android.content.Context;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class t8 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r8 f67803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f67804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f67805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f67806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f67807e;

    private t8(r8 r8Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        this.f67803a = r8Var;
        this.f67804b = cVar;
        this.f67805c = cVar2;
        this.f67806d = cVar3;
        this.f67807e = cVar4;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public kotlin.f get() {
        return a(this.f67803a, (Context) this.f67804b.get(), (n0) this.f67805c.get(), (d7) this.f67806d.get(), (dd) this.f67807e.get());
    }

    public static t8 a(r8 r8Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        return new t8(r8Var, cVar, cVar2, cVar3, cVar4);
    }

    public static kotlin.f a(r8 r8Var, Context context, n0 n0Var, d7 d7Var, dd ddVar) {
        return (kotlin.f) Preconditions.checkNotNullFromProvides(r8Var.a(context, n0Var, d7Var, ddVar));
    }
}
