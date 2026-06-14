package io.didomi.sdk;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes10.dex */
public final class nl implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f66941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f66942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f66943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f66944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f66945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dagger.internal.c f66946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final dagger.internal.c f66947g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dagger.internal.c f66948h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final dagger.internal.c f66949i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final dagger.internal.c f66950j;

    private nl(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9, dagger.internal.c cVar10) {
        this.f66941a = cVar;
        this.f66942b = cVar2;
        this.f66943c = cVar3;
        this.f66944d = cVar4;
        this.f66945e = cVar5;
        this.f66946f = cVar6;
        this.f66947g = cVar7;
        this.f66948h = cVar8;
        this.f66949i = cVar9;
        this.f66950j = cVar10;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ll get() {
        return a((n0) this.f66941a.get(), (d) this.f66942b.get(), (r1) this.f66943c.get(), (p7) this.f66944d.get(), (h8) this.f66945e.get(), (dc) this.f66946f.get(), (rk) this.f66947g.get(), (il) this.f66948h.get(), (wl) this.f66949i.get(), (SharedPreferences) this.f66950j.get());
    }

    public static nl a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9, dagger.internal.c cVar10) {
        return new nl(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10);
    }

    public static ll a(n0 n0Var, d dVar, r1 r1Var, p7 p7Var, h8 h8Var, dc dcVar, rk rkVar, il ilVar, wl wlVar, SharedPreferences sharedPreferences) {
        return new ll(n0Var, dVar, r1Var, p7Var, h8Var, dcVar, rkVar, ilVar, wlVar, sharedPreferences);
    }
}
