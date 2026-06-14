package io.bidmachine.media3.exoplayer;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.exoplayer.source.TrackGroupArray;
import io.bidmachine.media3.exoplayer.source.y;
import io.bidmachine.media3.exoplayer.source.z;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.bidmachine.media3.exoplayer.source.y f60129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f60130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.bidmachine.media3.exoplayer.source.w0[] f60131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f60132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f60133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f60134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f60135g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o3 f60136h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f60137i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean[] f60138j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final RendererCapabilities[] f60139k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.trackselection.y f60140l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final f4 f60141m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private n3 f60142n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TrackGroupArray f60143o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private io.bidmachine.media3.exoplayer.trackselection.z f60144p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f60145q;

    interface a {
        n3 create(o3 o3Var, long j10);
    }

    public n3(RendererCapabilities[] rendererCapabilitiesArr, long j10, io.bidmachine.media3.exoplayer.trackselection.y yVar, c8.b bVar, f4 f4Var, o3 o3Var, io.bidmachine.media3.exoplayer.trackselection.z zVar, long j11) {
        this.f60139k = rendererCapabilitiesArr;
        this.f60145q = j10;
        this.f60140l = yVar;
        this.f60141m = f4Var;
        z.b bVar2 = o3Var.f60149a;
        this.f60130b = bVar2.f60800a;
        this.f60136h = o3Var;
        this.f60132d = j11;
        this.f60143o = TrackGroupArray.f60508d;
        this.f60144p = zVar;
        this.f60131c = new io.bidmachine.media3.exoplayer.source.w0[rendererCapabilitiesArr.length];
        this.f60138j = new boolean[rendererCapabilitiesArr.length];
        this.f60129a = b(bVar2, f4Var, bVar, o3Var.f60150b, o3Var.f60152d, o3Var.f60154f);
    }

    private void a(io.bidmachine.media3.exoplayer.source.w0[] w0VarArr) {
        int i10 = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.f60139k;
            if (i10 >= rendererCapabilitiesArr.length) {
                return;
            }
            if (rendererCapabilitiesArr[i10].getTrackType() == -2 && this.f60144p.isRendererEnabled(i10)) {
                w0VarArr[i10] = new io.bidmachine.media3.exoplayer.source.q();
            }
            i10++;
        }
    }

    private static io.bidmachine.media3.exoplayer.source.y b(z.b bVar, f4 f4Var, c8.b bVar2, long j10, long j11, boolean z10) {
        io.bidmachine.media3.exoplayer.source.y yVarCreatePeriod = f4Var.createPeriod(bVar, bVar2, j10);
        return j11 != -9223372036854775807L ? new io.bidmachine.media3.exoplayer.source.d(yVarCreatePeriod, !z10, 0L, j11) : yVarCreatePeriod;
    }

    private void c() {
        if (!f()) {
            return;
        }
        int i10 = 0;
        while (true) {
            io.bidmachine.media3.exoplayer.trackselection.z zVar = this.f60144p;
            if (i10 >= zVar.f60982a) {
                return;
            }
            boolean zIsRendererEnabled = zVar.isRendererEnabled(i10);
            io.bidmachine.media3.exoplayer.trackselection.t tVar = this.f60144p.f60984c[i10];
            if (zIsRendererEnabled && tVar != null) {
                tVar.disable();
            }
            i10++;
        }
    }

    private void d(io.bidmachine.media3.exoplayer.source.w0[] w0VarArr) {
        int i10 = 0;
        while (true) {
            RendererCapabilities[] rendererCapabilitiesArr = this.f60139k;
            if (i10 >= rendererCapabilitiesArr.length) {
                return;
            }
            if (rendererCapabilitiesArr[i10].getTrackType() == -2) {
                w0VarArr[i10] = null;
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
            io.bidmachine.media3.exoplayer.trackselection.z zVar = this.f60144p;
            if (i10 >= zVar.f60982a) {
                return;
            }
            boolean zIsRendererEnabled = zVar.isRendererEnabled(i10);
            io.bidmachine.media3.exoplayer.trackselection.t tVar = this.f60144p.f60984c[i10];
            if (zIsRendererEnabled && tVar != null) {
                tVar.enable();
            }
            i10++;
        }
    }

    private boolean f() {
        return this.f60142n == null;
    }

    private static void g(f4 f4Var, io.bidmachine.media3.exoplayer.source.y yVar) {
        try {
            if (yVar instanceof io.bidmachine.media3.exoplayer.source.d) {
                f4Var.releasePeriod(((io.bidmachine.media3.exoplayer.source.d) yVar).f60574a);
            } else {
                f4Var.releasePeriod(yVar);
            }
        } catch (RuntimeException e10) {
            Log.e("MediaPeriodHolder", "Period release failed.", e10);
        }
    }

    public long applyTrackSelection(io.bidmachine.media3.exoplayer.trackselection.z zVar, long j10, boolean z10) {
        return applyTrackSelection(zVar, j10, z10, new boolean[this.f60139k.length]);
    }

    public boolean canBeUsedForMediaPeriodInfo(o3 o3Var) {
        if (q3.b(this.f60136h.f60153e, o3Var.f60153e)) {
            o3 o3Var2 = this.f60136h;
            if (o3Var2.f60150b == o3Var.f60150b && o3Var2.f60149a.equals(o3Var.f60149a)) {
                return true;
            }
        }
        return false;
    }

    public void continueLoading(l3 l3Var) {
        Assertions.checkState(f());
        this.f60129a.continueLoading(l3Var);
    }

    public long getBufferedPositionUs() {
        if (!this.f60134f) {
            return this.f60136h.f60150b;
        }
        long bufferedPositionUs = this.f60135g ? this.f60129a.getBufferedPositionUs() : Long.MIN_VALUE;
        return bufferedPositionUs == Long.MIN_VALUE ? this.f60136h.f60153e : bufferedPositionUs;
    }

    @Nullable
    public n3 getNext() {
        return this.f60142n;
    }

    public long getNextLoadPositionUs() {
        if (this.f60134f) {
            return this.f60129a.getNextLoadPositionUs();
        }
        return 0L;
    }

    public long getRendererOffset() {
        return this.f60145q;
    }

    public long getStartPositionRendererTime() {
        return this.f60136h.f60150b + this.f60145q;
    }

    public TrackGroupArray getTrackGroups() {
        return this.f60143o;
    }

    public io.bidmachine.media3.exoplayer.trackselection.z getTrackSelectorResult() {
        return this.f60144p;
    }

    public void handlePrepared(float f10, Timeline timeline, boolean z10) throws ExoPlaybackException {
        this.f60134f = true;
        this.f60143o = this.f60129a.getTrackGroups();
        io.bidmachine.media3.exoplayer.trackselection.z zVarSelectTracks = selectTracks(f10, timeline, z10);
        o3 o3Var = this.f60136h;
        long jMax = o3Var.f60150b;
        long j10 = o3Var.f60153e;
        if (j10 != -9223372036854775807L && jMax >= j10) {
            jMax = Math.max(0L, j10 - 1);
        }
        long jApplyTrackSelection = applyTrackSelection(zVarSelectTracks, jMax, false);
        long j11 = this.f60145q;
        o3 o3Var2 = this.f60136h;
        this.f60145q = j11 + (o3Var2.f60150b - jApplyTrackSelection);
        this.f60136h = o3Var2.copyWithStartPositionUs(jApplyTrackSelection);
    }

    public boolean hasLoadingError() {
        try {
            if (this.f60134f) {
                for (io.bidmachine.media3.exoplayer.source.w0 w0Var : this.f60131c) {
                    if (w0Var != null) {
                        w0Var.maybeThrowError();
                    }
                }
            } else {
                this.f60129a.maybeThrowPrepareError();
            }
            return false;
        } catch (IOException unused) {
            return true;
        }
    }

    public boolean isFullyBuffered() {
        return this.f60134f && (!this.f60135g || this.f60129a.getBufferedPositionUs() == Long.MIN_VALUE);
    }

    public boolean isFullyPreloaded() {
        return this.f60134f && (isFullyBuffered() || getBufferedPositionUs() - this.f60136h.f60150b >= this.f60132d);
    }

    public void prepare(y.a aVar, long j10) {
        this.f60133e = true;
        this.f60129a.prepare(aVar, j10);
    }

    public void reevaluateBuffer(long j10) {
        Assertions.checkState(f());
        if (this.f60134f) {
            this.f60129a.reevaluateBuffer(toPeriodTime(j10));
        }
    }

    public void release() {
        c();
        g(this.f60141m, this.f60129a);
    }

    public io.bidmachine.media3.exoplayer.trackselection.z selectTracks(float f10, Timeline timeline, boolean z10) throws ExoPlaybackException {
        io.bidmachine.media3.exoplayer.trackselection.z zVarSelectTracks = this.f60140l.selectTracks(this.f60139k, getTrackGroups(), this.f60136h.f60149a, timeline);
        for (int i10 = 0; i10 < zVarSelectTracks.f60982a; i10++) {
            if (zVarSelectTracks.isRendererEnabled(i10)) {
                if (zVarSelectTracks.f60984c[i10] == null && this.f60139k[i10].getTrackType() != -2) {
                    z = false;
                }
                Assertions.checkState(z);
            } else {
                Assertions.checkState(zVarSelectTracks.f60984c[i10] == null);
            }
        }
        for (io.bidmachine.media3.exoplayer.trackselection.t tVar : zVarSelectTracks.f60984c) {
            if (tVar != null) {
                tVar.onPlaybackSpeed(f10);
                tVar.onPlayWhenReadyChanged(z10);
            }
        }
        return zVarSelectTracks;
    }

    public void setNext(@Nullable n3 n3Var) {
        if (n3Var == this.f60142n) {
            return;
        }
        c();
        this.f60142n = n3Var;
        e();
    }

    public void setRendererOffset(long j10) {
        this.f60145q = j10;
    }

    public long toPeriodTime(long j10) {
        return j10 - getRendererOffset();
    }

    public long toRendererTime(long j10) {
        return j10 + getRendererOffset();
    }

    public void updateClipping() {
        io.bidmachine.media3.exoplayer.source.y yVar = this.f60129a;
        if (yVar instanceof io.bidmachine.media3.exoplayer.source.d) {
            long j10 = this.f60136h.f60152d;
            if (j10 == -9223372036854775807L) {
                j10 = Long.MIN_VALUE;
            }
            ((io.bidmachine.media3.exoplayer.source.d) yVar).updateClipping(0L, j10);
        }
    }

    public long applyTrackSelection(io.bidmachine.media3.exoplayer.trackselection.z zVar, long j10, boolean z10, boolean[] zArr) {
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= zVar.f60982a) {
                break;
            }
            boolean[] zArr2 = this.f60138j;
            if (z10 || !zVar.isEquivalent(this.f60144p, i10)) {
                z11 = false;
            }
            zArr2[i10] = z11;
            i10++;
        }
        d(this.f60131c);
        c();
        this.f60144p = zVar;
        e();
        long jSelectTracks = this.f60129a.selectTracks(zVar.f60984c, this.f60138j, this.f60131c, zArr, j10);
        a(this.f60131c);
        this.f60135g = false;
        int i11 = 0;
        while (true) {
            io.bidmachine.media3.exoplayer.source.w0[] w0VarArr = this.f60131c;
            if (i11 >= w0VarArr.length) {
                return jSelectTracks;
            }
            if (w0VarArr[i11] != null) {
                Assertions.checkState(zVar.isRendererEnabled(i11));
                if (this.f60139k[i11].getTrackType() != -2) {
                    this.f60135g = true;
                }
            } else {
                Assertions.checkState(zVar.f60984c[i11] == null);
            }
            i11++;
        }
    }
}
