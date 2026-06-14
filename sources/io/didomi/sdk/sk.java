package io.didomi.sdk;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes10.dex */
public final class sk implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f67692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f67693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f67694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f67695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f67696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dagger.internal.c f67697f;

    private sk(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6) {
        this.f67692a = cVar;
        this.f67693b = cVar2;
        this.f67694c = cVar3;
        this.f67695d = cVar4;
        this.f67696e = cVar5;
        this.f67697f = cVar6;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public rk get() {
        return a((n0) this.f67692a.get(), (h8) this.f67693b.get(), (ja) this.f67694c.get(), (wl) this.f67695d.get(), (i7) this.f67696e.get(), (SharedPreferences) this.f67697f.get());
    }

    public static sk a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6) {
        return new sk(cVar, cVar2, cVar3, cVar4, cVar5, cVar6);
    }

    public static rk a(n0 n0Var, h8 h8Var, ja jaVar, wl wlVar, i7 i7Var, SharedPreferences sharedPreferences) {
        return new rk(n0Var, h8Var, jaVar, wlVar, i7Var, sharedPreferences);
    }
}
