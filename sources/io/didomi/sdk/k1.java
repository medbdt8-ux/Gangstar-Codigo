package io.didomi.sdk;

import android.content.SharedPreferences;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class k1 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i1 f66290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f66291b;

    private k1(i1 i1Var, dagger.internal.c cVar) {
        this.f66290a = i1Var;
        this.f66291b = cVar;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SharedPreferences get() {
        return a(this.f66290a, (pl) this.f66291b.get());
    }

    public static k1 a(i1 i1Var, dagger.internal.c cVar) {
        return new k1(i1Var, cVar);
    }

    public static SharedPreferences a(i1 i1Var, pl plVar) {
        return (SharedPreferences) Preconditions.checkNotNullFromProvides(i1Var.a(plVar));
    }
}
