package io.didomi.sdk;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes10.dex */
public final class s1 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f67584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f67585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f67586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f67587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f67588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dagger.internal.c f67589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final dagger.internal.c f67590g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dagger.internal.c f67591h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final dagger.internal.c f67592i;

    private s1(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9) {
        this.f67584a = cVar;
        this.f67585b = cVar2;
        this.f67586c = cVar3;
        this.f67587d = cVar4;
        this.f67588e = cVar5;
        this.f67589f = cVar6;
        this.f67590g = cVar7;
        this.f67591h = cVar8;
        this.f67592i = cVar9;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return a((n0) this.f67584a.get(), (d7) this.f67585b.get(), (ja) this.f67586c.get(), (rk) this.f67587d.get(), (il) this.f67588e.get(), (p1) this.f67589f.get(), (SharedPreferences) this.f67590g.get(), (g1) this.f67591h.get(), (z7) this.f67592i.get());
    }

    public static s1 a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9) {
        return new s1(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9);
    }

    public static r1 a(n0 n0Var, d7 d7Var, ja jaVar, rk rkVar, il ilVar, p1 p1Var, SharedPreferences sharedPreferences, g1 g1Var, z7 z7Var) {
        return new r1(n0Var, d7Var, jaVar, rkVar, ilVar, p1Var, sharedPreferences, g1Var, z7Var);
    }
}
