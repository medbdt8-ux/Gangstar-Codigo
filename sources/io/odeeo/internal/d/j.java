package io.odeeo.internal.d;

import androidx.media3.exoplayer.DefaultLoadControl;

/* JADX INFO: loaded from: classes10.dex */
public class j implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.r0.n f71022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f71023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f71024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f71025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f71026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f71027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f71028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f71029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f71030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f71031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f71032k;

    public j() {
        this(new io.odeeo.internal.r0.n(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    public int a(p0[] p0VarArr, io.odeeo.internal.p0.d[] dVarArr) {
        int iA = 0;
        for (int i10 = 0; i10 < p0VarArr.length; i10++) {
            if (dVarArr[i10] != null) {
                iA += a(p0VarArr[i10].getTrackType());
            }
        }
        return Math.max(13107200, iA);
    }

    @Override // io.odeeo.internal.d.y
    public io.odeeo.internal.r0.b getAllocator() {
        return this.f71022a;
    }

    @Override // io.odeeo.internal.d.y
    public long getBackBufferDurationUs() {
        return this.f71029h;
    }

    @Override // io.odeeo.internal.d.y
    public void onPrepared() {
        a(false);
    }

    @Override // io.odeeo.internal.d.y
    public void onReleased() {
        a(true);
    }

    @Override // io.odeeo.internal.d.y
    public void onStopped() {
        a(true);
    }

    @Override // io.odeeo.internal.d.y
    public void onTracksSelected(p0[] p0VarArr, io.odeeo.internal.c0.l0 l0Var, io.odeeo.internal.p0.d[] dVarArr) {
        int iA = this.f71027f;
        if (iA == -1) {
            iA = a(p0VarArr, dVarArr);
        }
        this.f71031j = iA;
        this.f71022a.setTargetBufferSize(iA);
    }

    @Override // io.odeeo.internal.d.y
    public boolean retainBackBufferFromKeyframe() {
        return this.f71030i;
    }

    @Override // io.odeeo.internal.d.y
    public boolean shouldContinueLoading(long j10, long j11, float f10) {
        boolean z10 = true;
        boolean z11 = this.f71022a.getTotalBytesAllocated() >= this.f71031j;
        long jMin = this.f71023b;
        if (f10 > 1.0f) {
            jMin = Math.min(io.odeeo.internal.s0.g0.getMediaDurationForPlayoutDuration(jMin, f10), this.f71024c);
        }
        if (j11 < Math.max(jMin, 500000L)) {
            if (!this.f71028g && z11) {
                z10 = false;
            }
            this.f71032k = z10;
            if (!z10 && j11 < 500000) {
                io.odeeo.internal.s0.p.w("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j11 >= this.f71024c || z11) {
            this.f71032k = false;
        }
        return this.f71032k;
    }

    @Override // io.odeeo.internal.d.y
    public boolean shouldStartPlayback(long j10, float f10, boolean z10, long j11) {
        long playoutDurationForMediaDuration = io.odeeo.internal.s0.g0.getPlayoutDurationForMediaDuration(j10, f10);
        long jMin = z10 ? this.f71026e : this.f71025d;
        if (j11 != -9223372036854775807L) {
            jMin = Math.min(j11 / 2, jMin);
        }
        return jMin <= 0 || playoutDurationForMediaDuration >= jMin || (!this.f71028g && this.f71022a.getTotalBytesAllocated() >= this.f71031j);
    }

    public j(io.odeeo.internal.r0.n nVar, int i10, int i11, int i12, int i13, int i14, boolean z10, int i15, boolean z11) {
        a(i12, 0, "bufferForPlaybackMs", "0");
        a(i13, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(i10, i12, "minBufferMs", "bufferForPlaybackMs");
        a(i10, i13, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(i11, i10, "maxBufferMs", "minBufferMs");
        a(i15, 0, "backBufferDurationMs", "0");
        this.f71022a = nVar;
        this.f71023b = io.odeeo.internal.s0.g0.msToUs(i10);
        this.f71024c = io.odeeo.internal.s0.g0.msToUs(i11);
        this.f71025d = io.odeeo.internal.s0.g0.msToUs(i12);
        this.f71026e = io.odeeo.internal.s0.g0.msToUs(i13);
        this.f71027f = i14;
        this.f71031j = i14 == -1 ? 13107200 : i14;
        this.f71028g = z10;
        this.f71029h = io.odeeo.internal.s0.g0.msToUs(i15);
        this.f71030i = z11;
    }

    public final void a(boolean z10) {
        int i10 = this.f71027f;
        if (i10 == -1) {
            i10 = 13107200;
        }
        this.f71031j = i10;
        this.f71032k = false;
        if (z10) {
            this.f71022a.reset();
        }
    }

    public static int a(int i10) {
        switch (i10) {
            case -2:
                return 0;
            case -1:
            default:
                throw new IllegalArgumentException();
            case 0:
                return DefaultLoadControl.DEFAULT_MUXED_BUFFER_SIZE;
            case 1:
                return 13107200;
            case 2:
                return DefaultLoadControl.DEFAULT_VIDEO_BUFFER_SIZE;
            case 3:
            case 4:
            case 5:
            case 6:
                return 131072;
        }
    }

    public static void a(int i10, int i11, String str, String str2) {
        io.odeeo.internal.s0.a.checkArgument(i10 >= i11, str + " cannot be less than " + str2);
    }
}
