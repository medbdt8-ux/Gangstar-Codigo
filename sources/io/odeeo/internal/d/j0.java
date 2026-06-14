package io.odeeo.internal.d;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.w0.h1;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class j0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final t.a f71033t = new t.a(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y0 f71034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t.a f71035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f71036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f71037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f71038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final n f71039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f71040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.odeeo.internal.c0.l0 f71041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.odeeo.internal.p0.l f71042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<io.odeeo.internal.u.a> f71043j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final t.a f71044k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f71045l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f71046m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final k0 f71047n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f71048o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f71049p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f71050q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile long f71051r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile long f71052s;

    public j0(y0 y0Var, t.a aVar, long j10, long j11, int i10, @Nullable n nVar, boolean z10, io.odeeo.internal.c0.l0 l0Var, io.odeeo.internal.p0.l lVar, List<io.odeeo.internal.u.a> list, t.a aVar2, boolean z11, int i11, k0 k0Var, long j12, long j13, long j14, boolean z12, boolean z13) {
        this.f71034a = y0Var;
        this.f71035b = aVar;
        this.f71036c = j10;
        this.f71037d = j11;
        this.f71038e = i10;
        this.f71039f = nVar;
        this.f71040g = z10;
        this.f71041h = l0Var;
        this.f71042i = lVar;
        this.f71043j = list;
        this.f71044k = aVar2;
        this.f71045l = z11;
        this.f71046m = i11;
        this.f71047n = k0Var;
        this.f71050q = j12;
        this.f71051r = j13;
        this.f71052s = j14;
        this.f71048o = z12;
        this.f71049p = z13;
    }

    public static j0 createDummy(io.odeeo.internal.p0.l lVar) {
        y0 y0Var = y0.f71349a;
        t.a aVar = f71033t;
        return new j0(y0Var, aVar, -9223372036854775807L, 0L, 1, null, false, io.odeeo.internal.c0.l0.f70616d, lVar, h1.of(), aVar, false, 0, k0.f71059d, 0L, 0L, 0L, false, false);
    }

    public static t.a getDummyPeriodForEmptyTimeline() {
        return f71033t;
    }

    @CheckResult
    public j0 copyWithIsLoading(boolean z10) {
        return new j0(this.f71034a, this.f71035b, this.f71036c, this.f71037d, this.f71038e, this.f71039f, z10, this.f71041h, this.f71042i, this.f71043j, this.f71044k, this.f71045l, this.f71046m, this.f71047n, this.f71050q, this.f71051r, this.f71052s, this.f71048o, this.f71049p);
    }

    @CheckResult
    public j0 copyWithLoadingMediaPeriodId(t.a aVar) {
        return new j0(this.f71034a, this.f71035b, this.f71036c, this.f71037d, this.f71038e, this.f71039f, this.f71040g, this.f71041h, this.f71042i, this.f71043j, aVar, this.f71045l, this.f71046m, this.f71047n, this.f71050q, this.f71051r, this.f71052s, this.f71048o, this.f71049p);
    }

    @CheckResult
    public j0 copyWithNewPosition(t.a aVar, long j10, long j11, long j12, long j13, io.odeeo.internal.c0.l0 l0Var, io.odeeo.internal.p0.l lVar, List<io.odeeo.internal.u.a> list) {
        return new j0(this.f71034a, aVar, j11, j12, this.f71038e, this.f71039f, this.f71040g, l0Var, lVar, list, this.f71044k, this.f71045l, this.f71046m, this.f71047n, this.f71050q, j13, j10, this.f71048o, this.f71049p);
    }

    @CheckResult
    public j0 copyWithOffloadSchedulingEnabled(boolean z10) {
        return new j0(this.f71034a, this.f71035b, this.f71036c, this.f71037d, this.f71038e, this.f71039f, this.f71040g, this.f71041h, this.f71042i, this.f71043j, this.f71044k, this.f71045l, this.f71046m, this.f71047n, this.f71050q, this.f71051r, this.f71052s, z10, this.f71049p);
    }

    @CheckResult
    public j0 copyWithPlayWhenReady(boolean z10, int i10) {
        return new j0(this.f71034a, this.f71035b, this.f71036c, this.f71037d, this.f71038e, this.f71039f, this.f71040g, this.f71041h, this.f71042i, this.f71043j, this.f71044k, z10, i10, this.f71047n, this.f71050q, this.f71051r, this.f71052s, this.f71048o, this.f71049p);
    }

    @CheckResult
    public j0 copyWithPlaybackError(@Nullable n nVar) {
        return new j0(this.f71034a, this.f71035b, this.f71036c, this.f71037d, this.f71038e, nVar, this.f71040g, this.f71041h, this.f71042i, this.f71043j, this.f71044k, this.f71045l, this.f71046m, this.f71047n, this.f71050q, this.f71051r, this.f71052s, this.f71048o, this.f71049p);
    }

    @CheckResult
    public j0 copyWithPlaybackParameters(k0 k0Var) {
        return new j0(this.f71034a, this.f71035b, this.f71036c, this.f71037d, this.f71038e, this.f71039f, this.f71040g, this.f71041h, this.f71042i, this.f71043j, this.f71044k, this.f71045l, this.f71046m, k0Var, this.f71050q, this.f71051r, this.f71052s, this.f71048o, this.f71049p);
    }

    @CheckResult
    public j0 copyWithPlaybackState(int i10) {
        return new j0(this.f71034a, this.f71035b, this.f71036c, this.f71037d, i10, this.f71039f, this.f71040g, this.f71041h, this.f71042i, this.f71043j, this.f71044k, this.f71045l, this.f71046m, this.f71047n, this.f71050q, this.f71051r, this.f71052s, this.f71048o, this.f71049p);
    }

    @CheckResult
    public j0 copyWithSleepingForOffload(boolean z10) {
        return new j0(this.f71034a, this.f71035b, this.f71036c, this.f71037d, this.f71038e, this.f71039f, this.f71040g, this.f71041h, this.f71042i, this.f71043j, this.f71044k, this.f71045l, this.f71046m, this.f71047n, this.f71050q, this.f71051r, this.f71052s, this.f71048o, z10);
    }

    @CheckResult
    public j0 copyWithTimeline(y0 y0Var) {
        return new j0(y0Var, this.f71035b, this.f71036c, this.f71037d, this.f71038e, this.f71039f, this.f71040g, this.f71041h, this.f71042i, this.f71043j, this.f71044k, this.f71045l, this.f71046m, this.f71047n, this.f71050q, this.f71051r, this.f71052s, this.f71048o, this.f71049p);
    }
}
