package io.bidmachine.media3.exoplayer;

import androidx.media3.exoplayer.DefaultLoadControl;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.k3;
import io.bidmachine.media3.exoplayer.source.TrackGroupArray;
import io.bidmachine.media3.exoplayer.source.z;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public class l implements k3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c8.e f59940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f59941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f59942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f59943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f59944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f59945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f59946h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f59947i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f59948j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final HashMap f59949k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f59950l;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f59951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f59952b;

        private b() {
        }
    }

    public l() {
        this(new c8.e(true, 65536), 50000, 50000, 1000, 2000, -1, false, 0, false);
    }

    private static void a(int i10, int i11, String str, String str2) {
        Assertions.checkArgument(i10 >= i11, str + " cannot be less than " + str2);
    }

    private static int d(int i10) {
        switch (i10) {
            case -2:
                return 0;
            case -1:
                return 13107200;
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
            default:
                throw new IllegalArgumentException();
        }
    }

    private void e(r7.b2 b2Var) {
        if (this.f59949k.remove(b2Var) != null) {
            g();
        }
    }

    private void f(r7.b2 b2Var) {
        b bVar = (b) Assertions.checkNotNull((b) this.f59949k.get(b2Var));
        int i10 = this.f59945g;
        if (i10 == -1) {
            i10 = 13107200;
        }
        bVar.f59952b = i10;
        bVar.f59951a = false;
    }

    private void g() {
        if (this.f59949k.isEmpty()) {
            this.f59940b.reset();
        } else {
            this.f59940b.setTargetBufferSize(c());
        }
    }

    protected int b(io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr) {
        int iD = 0;
        for (io.bidmachine.media3.exoplayer.trackselection.t tVar : tVarArr) {
            if (tVar != null) {
                iD += d(tVar.getTrackGroup().f57689c);
            }
        }
        return Math.max(13107200, iD);
    }

    int c() {
        Iterator it = this.f59949k.values().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += ((b) it.next()).f59952b;
        }
        return i10;
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    public c8.b getAllocator() {
        return this.f59940b;
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    @Deprecated
    public /* bridge */ /* synthetic */ long getBackBufferDurationUs() {
        return super.getBackBufferDurationUs();
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    @Deprecated
    public /* bridge */ /* synthetic */ void onPrepared() {
        super.onPrepared();
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    @Deprecated
    public /* bridge */ /* synthetic */ void onReleased() {
        super.onReleased();
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    @Deprecated
    public /* bridge */ /* synthetic */ void onStopped() {
        super.onStopped();
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    @Deprecated
    public /* bridge */ /* synthetic */ void onTracksSelected(Timeline timeline, z.b bVar, j4[] j4VarArr, TrackGroupArray trackGroupArray, io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr) {
        super.onTracksSelected(timeline, bVar, j4VarArr, trackGroupArray, tVarArr);
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    @Deprecated
    public /* bridge */ /* synthetic */ boolean retainBackBufferFromKeyframe() {
        return super.retainBackBufferFromKeyframe();
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    @Deprecated
    public /* bridge */ /* synthetic */ boolean shouldContinueLoading(long j10, long j11, float f10) {
        return super.shouldContinueLoading(j10, j11, f10);
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    public boolean shouldContinuePreloading(Timeline timeline, z.b bVar, long j10) {
        Iterator it = this.f59949k.values().iterator();
        while (it.hasNext()) {
            if (((b) it.next()).f59951a) {
                return false;
            }
        }
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    @Deprecated
    public /* bridge */ /* synthetic */ boolean shouldStartPlayback(long j10, float f10, boolean z10, long j11) {
        return super.shouldStartPlayback(j10, f10, z10, j11);
    }

    protected l(c8.e eVar, int i10, int i11, int i12, int i13, int i14, boolean z10, int i15, boolean z11) {
        a(i12, 0, "bufferForPlaybackMs", "0");
        a(i13, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(i10, i12, "minBufferMs", "bufferForPlaybackMs");
        a(i10, i13, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(i11, i10, "maxBufferMs", "minBufferMs");
        a(i15, 0, "backBufferDurationMs", "0");
        this.f59940b = eVar;
        this.f59941c = Util.msToUs(i10);
        this.f59942d = Util.msToUs(i11);
        this.f59943e = Util.msToUs(i12);
        this.f59944f = Util.msToUs(i13);
        this.f59945g = i14;
        this.f59946h = z10;
        this.f59947i = Util.msToUs(i15);
        this.f59948j = z11;
        this.f59949k = new HashMap();
        this.f59950l = -1L;
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    public long getBackBufferDurationUs(r7.b2 b2Var) {
        return this.f59947i;
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    public void onPrepared(r7.b2 b2Var) {
        long id2 = Thread.currentThread().getId();
        long j10 = this.f59950l;
        Assertions.checkState(j10 == -1 || j10 == id2, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.f59950l = id2;
        if (!this.f59949k.containsKey(b2Var)) {
            this.f59949k.put(b2Var, new b());
        }
        f(b2Var);
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    public void onReleased(r7.b2 b2Var) {
        e(b2Var);
        if (this.f59949k.isEmpty()) {
            this.f59950l = -1L;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    public void onStopped(r7.b2 b2Var) {
        e(b2Var);
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    @Deprecated
    public /* bridge */ /* synthetic */ void onTracksSelected(r7.b2 b2Var, Timeline timeline, z.b bVar, j4[] j4VarArr, TrackGroupArray trackGroupArray, io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr) {
        super.onTracksSelected(b2Var, timeline, bVar, j4VarArr, trackGroupArray, tVarArr);
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    public boolean retainBackBufferFromKeyframe(r7.b2 b2Var) {
        return this.f59948j;
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    public boolean shouldContinueLoading(k3.a aVar) {
        b bVar = (b) Assertions.checkNotNull((b) this.f59949k.get(aVar.f59927a));
        boolean z10 = true;
        boolean z11 = this.f59940b.getTotalBytesAllocated() >= c();
        long jMin = this.f59941c;
        float f10 = aVar.f59932f;
        if (f10 > 1.0f) {
            jMin = Math.min(Util.getMediaDurationForPlayoutDuration(jMin, f10), this.f59942d);
        }
        long jMax = Math.max(jMin, 500000L);
        long j10 = aVar.f59931e;
        if (j10 < jMax) {
            if (!this.f59946h && z11) {
                z10 = false;
            }
            bVar.f59951a = z10;
            if (!z10 && j10 < 500000) {
                Log.w("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j10 >= this.f59942d || z11) {
            bVar.f59951a = false;
        }
        return bVar.f59951a;
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    @Deprecated
    public /* bridge */ /* synthetic */ boolean shouldStartPlayback(Timeline timeline, z.b bVar, long j10, float f10, boolean z10, long j11) {
        return super.shouldStartPlayback(timeline, bVar, j10, f10, z10, j11);
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    @Deprecated
    public /* bridge */ /* synthetic */ void onTracksSelected(j4[] j4VarArr, TrackGroupArray trackGroupArray, io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr) {
        super.onTracksSelected(j4VarArr, trackGroupArray, tVarArr);
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    public boolean shouldStartPlayback(k3.a aVar) {
        long playoutDurationForMediaDuration = Util.getPlayoutDurationForMediaDuration(aVar.f59931e, aVar.f59932f);
        long jMin = aVar.f59934h ? this.f59944f : this.f59943e;
        long j10 = aVar.f59935i;
        if (j10 != -9223372036854775807L) {
            jMin = Math.min(j10 / 2, jMin);
        }
        return jMin <= 0 || playoutDurationForMediaDuration >= jMin || (!this.f59946h && this.f59940b.getTotalBytesAllocated() >= c());
    }

    @Override // io.bidmachine.media3.exoplayer.k3
    public void onTracksSelected(k3.a aVar, TrackGroupArray trackGroupArray, io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr) {
        b bVar = (b) Assertions.checkNotNull((b) this.f59949k.get(aVar.f59927a));
        int iB = this.f59945g;
        if (iB == -1) {
            iB = b(tVarArr);
        }
        bVar.f59952b = iB;
        g();
    }
}
