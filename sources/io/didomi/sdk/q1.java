package io.didomi.sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public final class q1 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f67326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f67327b;

    private q1(dagger.internal.c cVar, dagger.internal.c cVar2) {
        this.f67326a = cVar;
        this.f67327b = cVar2;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public p1 get() {
        return a((Context) this.f67326a.get(), (c9) this.f67327b.get());
    }

    public static q1 a(dagger.internal.c cVar, dagger.internal.c cVar2) {
        return new q1(cVar, cVar2);
    }

    public static p1 a(Context context, c9 c9Var) {
        return new p1(context, c9Var);
    }
}
