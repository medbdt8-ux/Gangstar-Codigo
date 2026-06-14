package io.didomi.sdk;

import android.content.SharedPreferences;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
public final class v9 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f68199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f68200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f68201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f68202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f68203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dagger.internal.c f68204f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final dagger.internal.c f68205g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dagger.internal.c f68206h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final dagger.internal.c f68207i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final dagger.internal.c f68208j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final dagger.internal.c f68209k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final dagger.internal.c f68210l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final dagger.internal.c f68211m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final dagger.internal.c f68212n;

    private v9(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9, dagger.internal.c cVar10, dagger.internal.c cVar11, dagger.internal.c cVar12, dagger.internal.c cVar13, dagger.internal.c cVar14) {
        this.f68199a = cVar;
        this.f68200b = cVar2;
        this.f68201c = cVar3;
        this.f68202d = cVar4;
        this.f68203e = cVar5;
        this.f68204f = cVar6;
        this.f68205g = cVar7;
        this.f68206h = cVar8;
        this.f68207i = cVar9;
        this.f68208j = cVar10;
        this.f68209k = cVar11;
        this.f68210l = cVar12;
        this.f68211m = cVar13;
        this.f68212n = cVar14;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public u9 get() {
        return a((n0) this.f68199a.get(), (ja) this.f68200b.get(), (b1) this.f68201c.get(), (rk) this.f68202d.get(), (g1) this.f68203e.get(), (ll) this.f68204f.get(), (wk) this.f68205g.get(), (il) this.f68206h.get(), (y9) this.f68207i.get(), (r1) this.f68208j.get(), (pl) this.f68209k.get(), (SharedPreferences) this.f68210l.get(), (CoroutineDispatcher) this.f68211m.get(), (CoroutineDispatcher) this.f68212n.get());
    }

    public static v9 a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9, dagger.internal.c cVar10, dagger.internal.c cVar11, dagger.internal.c cVar12, dagger.internal.c cVar13, dagger.internal.c cVar14) {
        return new v9(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10, cVar11, cVar12, cVar13, cVar14);
    }

    public static u9 a(n0 n0Var, ja jaVar, b1 b1Var, rk rkVar, g1 g1Var, ll llVar, wk wkVar, il ilVar, y9 y9Var, r1 r1Var, pl plVar, SharedPreferences sharedPreferences, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2) {
        return new u9(n0Var, jaVar, b1Var, rkVar, g1Var, llVar, wkVar, ilVar, y9Var, r1Var, plVar, sharedPreferences, coroutineDispatcher, coroutineDispatcher2);
    }
}
