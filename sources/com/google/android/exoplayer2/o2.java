package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.c;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: loaded from: classes5.dex */
final class o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.u f23350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f23351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.q0[] f23352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f23353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f23354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p2 f23355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f23356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f23357h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RendererCapabilities[] f23358i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.exoplayer2.trackselection.y f23359j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final u2 f23360k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private o2 f23361l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.google.android.exoplayer2.source.b1 f23362m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.google.android.exoplayer2.trackselection.z f23363n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f23364o;

    public o2(RendererCapabilities[] rendererCapabilitiesArr, long j10, com.google.android.exoplayer2.trackselection.y yVar, f3.b bVar, u2 u2Var, p2 p2Var, com.google.android.exoplayer2.trackselection.z zVar) {
        this.f23358i = rendererCapabilitiesArr;
        this.f23364o = j10;
        this.f23359j = yVar;
        this.f23360k = u2Var;
        w.b bVar2 = p2Var.f23506a;
        this.f23351b = bVar2.f23924a;
        this.f23355f = p2Var;
        this.f23362m = com.google.android.exoplayer2.source.b1.f23696e;
        this.f23363n = zVar;
        this.f23352c = new com.google.android.exoplayer2.source.q0[rendererCapabilitiesArr.length];
        this.f23357h = new boolean[rendererCapabilitiesArr.length];
        this.f23350a = b(bVar2, u2Var, bVar, p2Var.f23507b, p2Var.f23509d);
    }

    private void a(com.google.android.exoplayer2.source.q0[] q0VarArr) {
        int i10 = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.f23358i;
            if (i10 >= rendererCapabilitiesArr.length) {
                return;
            }
            if (rendererCapabilitiesArr[i10].getTrackType() == -2 && this.f23363n.isRendererEnabled(i10)) {
                q0VarArr[i10] = new com.google.android.exoplayer2.source.p();
            }
            i10++;
        }
    }

    private static com.google.android.exoplayer2.source.u b(w.b bVar, u2 u2Var, f3.b bVar2, long j10, long j11) {
        com.google.android.exoplayer2.source.u uVarCreatePeriod = u2Var.createPeriod(bVar, bVar2, j10);
        return j11 != -9223372036854775807L ? new c(uVarCreatePeriod, true, 0L, j11) : uVarCreatePeriod;
    }

    private void c() {
        if (!f()) {
            return;
        }
        int i10 = 0;
        while (true) {
            com.google.android.exoplayer2.trackselection.z zVar = this.f23363n;
            if (i10 >= zVar.f24401a) {
                return;
            }
            boolean zIsRendererEnabled = zVar.isRendererEnabled(i10);
            com.google.android.exoplayer2.trackselection.q qVar = this.f23363n.f24403c[i10];
            if (zIsRendererEnabled && qVar != null) {
                qVar.disable();
            }
            i10++;
        }
    }

    private void d(com.google.android.exoplayer2.source.q0[] q0VarArr) {
        int i10 = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.f23358i;
            if (i10 >= rendererCapabilitiesArr.length) {
                return;
            }
            if (rendererCapabilitiesArr[i10].getTrackType() == -2) {
                q0VarArr[i10] = null;
            }
            i10++;
        }
    }

    private void e() {
        if (!f()) {
            return;
        }
        int i10 = 0;
        while (true) {
            com.google.android.exoplayer2.trackselection.z zVar = this.f23363n;
            if (i10 >= zVar.f24401a) {
                return;
            }
            boolean zIsRendererEnabled = zVar.isRendererEnabled(i10);
            com.google.android.exoplayer2.trackselection.q qVar = this.f23363n.f24403c[i10];
            if (zIsRendererEnabled && qVar != null) {
                qVar.enable();
            }
            i10++;
        }
    }

    private boolean f() {
        return this.f23361l == null;
    }

    private static void g(u2 u2Var, com.google.android.exoplayer2.source.u uVar) {
        try {
            if (uVar instanceof c) {
                u2Var.releasePeriod(((c) uVar).f23701a);
            } else {
                u2Var.releasePeriod(uVar);
            }
        } catch (RuntimeException e10) {
            Log.e("MediaPeriodHolder", "Period release failed.", e10);
        }
    }

    public long applyTrackSelection(com.google.android.exoplayer2.trackselection.z zVar, long j10, boolean z10) {
        return applyTrackSelection(zVar, j10, z10, new boolean[this.f23358i.length]);
    }

    public void continueLoading(long j10) {
        Assertions.checkState(f());
        this.f23350a.continueLoading(toPeriodTime(j10));
    }

    public long getBufferedPositionUs() {
        if (!this.f23353d) {
            return this.f23355f.f23507b;
        }
        long bufferedPositionUs = this.f23354e ? this.f23350a.getBufferedPositionUs() : Long.MIN_VALUE;
        return bufferedPositionUs == Long.MIN_VALUE ? this.f23355f.f23510e : bufferedPositionUs;
    }

    @Nullable
    public o2 getNext() {
        return this.f23361l;
    }

    public long getNextLoadPositionUs() {
        if (this.f23353d) {
            return this.f23350a.getNextLoadPositionUs();
        }
        return 0L;
    }

    public long getRendererOffset() {
        return this.f23364o;
    }

    public long getStartPositionRendererTime() {
        return this.f23355f.f23507b + this.f23364o;
    }

    public com.google.android.exoplayer2.source.b1 getTrackGroups() {
        return this.f23362m;
    }

    public com.google.android.exoplayer2.trackselection.z getTrackSelectorResult() {
        return this.f23363n;
    }

    public void handlePrepared(float f10, s3 s3Var) throws ExoPlaybackException {
        this.f23353d = true;
        this.f23362m = this.f23350a.getTrackGroups();
        com.google.android.exoplayer2.trackselection.z zVarSelectTracks = selectTracks(f10, s3Var);
        p2 p2Var = this.f23355f;
        long jMax = p2Var.f23507b;
        long j10 = p2Var.f23510e;
        if (j10 != -9223372036854775807L && jMax >= j10) {
            jMax = Math.max(0L, j10 - 1);
        }
        long jApplyTrackSelection = applyTrackSelection(zVarSelectTracks, jMax, false);
        long j11 = this.f23364o;
        p2 p2Var2 = this.f23355f;
        this.f23364o = j11 + (p2Var2.f23507b - jApplyTrackSelection);
        this.f23355f = p2Var2.copyWithStartPositionUs(jApplyTrackSelection);
    }

    public boolean isFullyBuffered() {
        return this.f23353d && (!this.f23354e || this.f23350a.getBufferedPositionUs() == Long.MIN_VALUE);
    }

    public void reevaluateBuffer(long j10) {
        Assertions.checkState(f());
        if (this.f23353d) {
            this.f23350a.reevaluateBuffer(toPeriodTime(j10));
        }
    }

    public void release() {
        c();
        g(this.f23360k, this.f23350a);
    }

    public com.google.android.exoplayer2.trackselection.z selectTracks(float f10, s3 s3Var) throws ExoPlaybackException {
        com.google.android.exoplayer2.trackselection.z zVarSelectTracks = this.f23359j.selectTracks(this.f23358i, getTrackGroups(), this.f23355f.f23506a, s3Var);
        for (com.google.android.exoplayer2.trackselection.q qVar : zVarSelectTracks.f24403c) {
            if (qVar != null) {
                qVar.onPlaybackSpeed(f10);
            }
        }
        return zVarSelectTracks;
    }

    public void setNext(@Nullable o2 o2Var) {
        if (o2Var == this.f23361l) {
            return;
        }
        c();
        this.f23361l = o2Var;
        e();
    }

    public void setRendererOffset(long j10) {
        this.f23364o = j10;
    }

    public long toPeriodTime(long j10) {
        return j10 - getRendererOffset();
    }

    public long toRendererTime(long j10) {
        return j10 + getRendererOffset();
    }

    public void updateClipping() {
        com.google.android.exoplayer2.source.u uVar = this.f23350a;
        if (uVar instanceof c) {
            long j10 = this.f23355f.f23509d;
            if (j10 == -9223372036854775807L) {
                j10 = Long.MIN_VALUE;
            }
            ((c) uVar).updateClipping(0L, j10);
        }
    }

    public long applyTrackSelection(com.google.android.exoplayer2.trackselection.z zVar, long j10, boolean z10, boolean[] zArr) {
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= zVar.f24401a) {
                break;
            }
            boolean[] zArr2 = this.f23357h;
            if (z10 || !zVar.isEquivalent(this.f23363n, i10)) {
                z11 = false;
            }
            zArr2[i10] = z11;
            i10++;
        }
        d(this.f23352c);
        c();
        this.f23363n = zVar;
        e();
        long jSelectTracks = this.f23350a.selectTracks(zVar.f24403c, this.f23357h, this.f23352c, zArr, j10);
        a(this.f23352c);
        this.f23354e = false;
        int i11 = 0;
        while (true) {
            com.google.android.exoplayer2.source.q0[] q0VarArr = this.f23352c;
            if (i11 >= q0VarArr.length) {
                return jSelectTracks;
            }
            if (q0VarArr[i11] != null) {
                Assertions.checkState(zVar.isRendererEnabled(i11));
                if (this.f23358i[i11].getTrackType() != -2) {
                    this.f23354e = true;
                }
            } else {
                Assertions.checkState(zVar.f24403c[i11] == null);
            }
            i11++;
        }
    }
}
