package io.odeeo.internal.d;

import androidx.annotation.Nullable;
import io.odeeo.internal.c0.t;

/* JADX INFO: loaded from: classes10.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.c0.r f70894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f70895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.c0.d0[] f70896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f70897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f70898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c0 f70899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f70900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f70901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0[] f70902i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final io.odeeo.internal.p0.k f70903j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f0 f70904k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public b0 f70905l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public io.odeeo.internal.c0.l0 f70906m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public io.odeeo.internal.p0.l f70907n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f70908o;

    public b0(q0[] q0VarArr, long j10, io.odeeo.internal.p0.k kVar, io.odeeo.internal.r0.b bVar, f0 f0Var, c0 c0Var, io.odeeo.internal.p0.l lVar) {
        this.f70902i = q0VarArr;
        this.f70908o = j10;
        this.f70903j = kVar;
        this.f70904k = f0Var;
        t.a aVar = c0Var.f70924a;
        this.f70895b = aVar.f70664a;
        this.f70899f = c0Var;
        this.f70906m = io.odeeo.internal.c0.l0.f70616d;
        this.f70907n = lVar;
        this.f70896c = new io.odeeo.internal.c0.d0[q0VarArr.length];
        this.f70901h = new boolean[q0VarArr.length];
        this.f70894a = a(aVar, f0Var, bVar, c0Var.f70925b, c0Var.f70927d);
    }

    public final void a() {
        if (!c()) {
            return;
        }
        int i10 = 0;
        while (true) {
            io.odeeo.internal.p0.l lVar = this.f70907n;
            if (i10 >= lVar.f73945a) {
                return;
            }
            boolean zIsRendererEnabled = lVar.isRendererEnabled(i10);
            io.odeeo.internal.p0.d dVar = this.f70907n.f73947c[i10];
            if (zIsRendererEnabled && dVar != null) {
                dVar.disable();
            }
            i10++;
        }
    }

    public long applyTrackSelection(io.odeeo.internal.p0.l lVar, long j10, boolean z10) {
        return applyTrackSelection(lVar, j10, z10, new boolean[this.f70902i.length]);
    }

    public final void b() {
        if (!c()) {
            return;
        }
        int i10 = 0;
        while (true) {
            io.odeeo.internal.p0.l lVar = this.f70907n;
            if (i10 >= lVar.f73945a) {
                return;
            }
            boolean zIsRendererEnabled = lVar.isRendererEnabled(i10);
            io.odeeo.internal.p0.d dVar = this.f70907n.f73947c[i10];
            if (zIsRendererEnabled && dVar != null) {
                dVar.enable();
            }
            i10++;
        }
    }

    public final boolean c() {
        return this.f70905l == null;
    }

    public void continueLoading(long j10) {
        io.odeeo.internal.s0.a.checkState(c());
        this.f70894a.continueLoading(toPeriodTime(j10));
    }

    public long getBufferedPositionUs() {
        if (!this.f70897d) {
            return this.f70899f.f70925b;
        }
        long bufferedPositionUs = this.f70898e ? this.f70894a.getBufferedPositionUs() : Long.MIN_VALUE;
        return bufferedPositionUs == Long.MIN_VALUE ? this.f70899f.f70928e : bufferedPositionUs;
    }

    @Nullable
    public b0 getNext() {
        return this.f70905l;
    }

    public long getNextLoadPositionUs() {
        if (this.f70897d) {
            return this.f70894a.getNextLoadPositionUs();
        }
        return 0L;
    }

    public long getRendererOffset() {
        return this.f70908o;
    }

    public long getStartPositionRendererTime() {
        return this.f70899f.f70925b + this.f70908o;
    }

    public io.odeeo.internal.c0.l0 getTrackGroups() {
        return this.f70906m;
    }

    public io.odeeo.internal.p0.l getTrackSelectorResult() {
        return this.f70907n;
    }

    public void handlePrepared(float f10, y0 y0Var) throws n {
        this.f70897d = true;
        this.f70906m = this.f70894a.getTrackGroups();
        io.odeeo.internal.p0.l lVarSelectTracks = selectTracks(f10, y0Var);
        c0 c0Var = this.f70899f;
        long jMax = c0Var.f70925b;
        long j10 = c0Var.f70928e;
        if (j10 != -9223372036854775807L && jMax >= j10) {
            jMax = Math.max(0L, j10 - 1);
        }
        long jApplyTrackSelection = applyTrackSelection(lVarSelectTracks, jMax, false);
        long j11 = this.f70908o;
        c0 c0Var2 = this.f70899f;
        this.f70908o = j11 + (c0Var2.f70925b - jApplyTrackSelection);
        this.f70899f = c0Var2.copyWithStartPositionUs(jApplyTrackSelection);
    }

    public boolean isFullyBuffered() {
        return this.f70897d && (!this.f70898e || this.f70894a.getBufferedPositionUs() == Long.MIN_VALUE);
    }

    public void reevaluateBuffer(long j10) {
        io.odeeo.internal.s0.a.checkState(c());
        if (this.f70897d) {
            this.f70894a.reevaluateBuffer(toPeriodTime(j10));
        }
    }

    public void release() {
        a();
        a(this.f70904k, this.f70894a);
    }

    public io.odeeo.internal.p0.l selectTracks(float f10, y0 y0Var) throws n {
        io.odeeo.internal.p0.l lVarSelectTracks = this.f70903j.selectTracks(this.f70902i, getTrackGroups(), this.f70899f.f70924a, y0Var);
        for (io.odeeo.internal.p0.d dVar : lVarSelectTracks.f73947c) {
            if (dVar != null) {
                dVar.onPlaybackSpeed(f10);
            }
        }
        return lVarSelectTracks;
    }

    public void setNext(@Nullable b0 b0Var) {
        if (b0Var == this.f70905l) {
            return;
        }
        a();
        this.f70905l = b0Var;
        b();
    }

    public void setRendererOffset(long j10) {
        this.f70908o = j10;
    }

    public long toPeriodTime(long j10) {
        return j10 - getRendererOffset();
    }

    public long toRendererTime(long j10) {
        return j10 + getRendererOffset();
    }

    public void updateClipping() {
        io.odeeo.internal.c0.r rVar = this.f70894a;
        if (rVar instanceof io.odeeo.internal.c0.d) {
            long j10 = this.f70899f.f70927d;
            if (j10 == -9223372036854775807L) {
                j10 = Long.MIN_VALUE;
            }
            ((io.odeeo.internal.c0.d) rVar).updateClipping(0L, j10);
        }
    }

    public long applyTrackSelection(io.odeeo.internal.p0.l lVar, long j10, boolean z10, boolean[] zArr) {
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= lVar.f73945a) {
                break;
            }
            boolean[] zArr2 = this.f70901h;
            if (z10 || !lVar.isEquivalent(this.f70907n, i10)) {
                z11 = false;
            }
            zArr2[i10] = z11;
            i10++;
        }
        b(this.f70896c);
        a();
        this.f70907n = lVar;
        b();
        long jSelectTracks = this.f70894a.selectTracks(lVar.f73947c, this.f70901h, this.f70896c, zArr, j10);
        a(this.f70896c);
        this.f70898e = false;
        int i11 = 0;
        while (true) {
            io.odeeo.internal.c0.d0[] d0VarArr = this.f70896c;
            if (i11 >= d0VarArr.length) {
                return jSelectTracks;
            }
            if (d0VarArr[i11] != null) {
                io.odeeo.internal.s0.a.checkState(lVar.isRendererEnabled(i11));
                if (this.f70902i[i11].getTrackType() != -2) {
                    this.f70898e = true;
                }
            } else {
                io.odeeo.internal.s0.a.checkState(lVar.f73947c[i11] == null);
            }
            i11++;
        }
    }

    public final void a(io.odeeo.internal.c0.d0[] d0VarArr) {
        int i10 = 0;
        while (true) {
            q0[] q0VarArr = this.f70902i;
            if (i10 >= q0VarArr.length) {
                return;
            }
            if (q0VarArr[i10].getTrackType() == -2 && this.f70907n.isRendererEnabled(i10)) {
                d0VarArr[i10] = new io.odeeo.internal.c0.k();
            }
            i10++;
        }
    }

    public final void b(io.odeeo.internal.c0.d0[] d0VarArr) {
        int i10 = 0;
        while (true) {
            q0[] q0VarArr = this.f70902i;
            if (i10 >= q0VarArr.length) {
                return;
            }
            if (q0VarArr[i10].getTrackType() == -2) {
                d0VarArr[i10] = null;
            }
            i10++;
        }
    }

    public static io.odeeo.internal.c0.r a(t.a aVar, f0 f0Var, io.odeeo.internal.r0.b bVar, long j10, long j11) {
        io.odeeo.internal.c0.r rVarCreatePeriod = f0Var.createPeriod(aVar, bVar, j10);
        return j11 != -9223372036854775807L ? new io.odeeo.internal.c0.d(rVarCreatePeriod, true, 0L, j11) : rVarCreatePeriod;
    }

    public static void a(f0 f0Var, io.odeeo.internal.c0.r rVar) {
        try {
            if (rVar instanceof io.odeeo.internal.c0.d) {
                f0Var.releasePeriod(((io.odeeo.internal.c0.d) rVar).f70494a);
            } else {
                f0Var.releasePeriod(rVar);
            }
        } catch (RuntimeException e10) {
            io.odeeo.internal.s0.p.e("MediaPeriodHolder", "Period release failed.", e10);
        }
    }
}
