package io.didomi.sdk;

import android.content.SharedPreferences;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
public final class t0 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f67719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f67720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f67721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f67722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f67723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dagger.internal.c f67724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final dagger.internal.c f67725g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dagger.internal.c f67726h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final dagger.internal.c f67727i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final dagger.internal.c f67728j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final dagger.internal.c f67729k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final dagger.internal.c f67730l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final dagger.internal.c f67731m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final dagger.internal.c f67732n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final dagger.internal.c f67733o;

    private t0(s0 s0Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9, dagger.internal.c cVar10, dagger.internal.c cVar11, dagger.internal.c cVar12, dagger.internal.c cVar13, dagger.internal.c cVar14) {
        this.f67719a = s0Var;
        this.f67720b = cVar;
        this.f67721c = cVar2;
        this.f67722d = cVar3;
        this.f67723e = cVar4;
        this.f67724f = cVar5;
        this.f67725g = cVar6;
        this.f67726h = cVar7;
        this.f67727i = cVar8;
        this.f67728j = cVar9;
        this.f67729k = cVar10;
        this.f67730l = cVar11;
        this.f67731m = cVar12;
        this.f67732n = cVar13;
        this.f67733o = cVar14;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b1 get() {
        return a(this.f67719a, (io.didomi.sdk.apiEvents.b) this.f67720b.get(), (n0) this.f67721c.get(), (r1) this.f67722d.get(), (d7) this.f67723e.get(), (m7) this.f67724f.get(), (p7) this.f67725g.get(), (h8) this.f67726h.get(), (dc) this.f67727i.get(), (rk) this.f67728j.get(), (ll) this.f67729k.get(), (wl) this.f67730l.get(), (h9) this.f67731m.get(), (SharedPreferences) this.f67732n.get(), (CoroutineDispatcher) this.f67733o.get());
    }

    public static t0 a(s0 s0Var, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9, dagger.internal.c cVar10, dagger.internal.c cVar11, dagger.internal.c cVar12, dagger.internal.c cVar13, dagger.internal.c cVar14) {
        return new t0(s0Var, cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10, cVar11, cVar12, cVar13, cVar14);
    }

    public static b1 a(s0 s0Var, io.didomi.sdk.apiEvents.b bVar, n0 n0Var, r1 r1Var, d7 d7Var, m7 m7Var, p7 p7Var, h8 h8Var, dc dcVar, rk rkVar, ll llVar, wl wlVar, h9 h9Var, SharedPreferences sharedPreferences, CoroutineDispatcher coroutineDispatcher) {
        return (b1) Preconditions.checkNotNullFromProvides(s0Var.a(bVar, n0Var, r1Var, d7Var, m7Var, p7Var, h8Var, dcVar, rkVar, llVar, wlVar, h9Var, sharedPreferences, coroutineDispatcher));
    }
}
