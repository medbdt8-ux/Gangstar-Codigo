package io.didomi.sdk;

import android.content.Context;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class u8 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r8 f67975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f67976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f67977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f67978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f67979e;

    private u8(r8 r8Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        this.f67975a = r8Var;
        this.f67976b = cVar;
        this.f67977c = cVar2;
        this.f67978d = cVar3;
        this.f67979e = cVar4;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public kotlin.f get() {
        return a(this.f67975a, (Context) this.f67976b.get(), (n0) this.f67977c.get(), (d7) this.f67978d.get(), (dd) this.f67979e.get());
    }

    public static u8 a(r8 r8Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        return new u8(r8Var, cVar, cVar2, cVar3, cVar4);
    }

    public static kotlin.f a(r8 r8Var, Context context, n0 n0Var, d7 d7Var, dd ddVar) {
        return (kotlin.f) Preconditions.checkNotNullFromProvides(r8Var.b(context, n0Var, d7Var, ddVar));
    }
}
