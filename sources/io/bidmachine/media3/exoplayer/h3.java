package io.bidmachine.media3.exoplayer;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.MediaPeriodQueue;
import androidx.work.WorkRequest;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.PlaybackParameters;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.ExoPlayer;
import io.bidmachine.media3.exoplayer.RendererCapabilities;
import io.bidmachine.media3.exoplayer.f4;
import io.bidmachine.media3.exoplayer.g;
import io.bidmachine.media3.exoplayer.h4;
import io.bidmachine.media3.exoplayer.j4;
import io.bidmachine.media3.exoplayer.k3;
import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.m;
import io.bidmachine.media3.exoplayer.n3;
import io.bidmachine.media3.exoplayer.source.TrackGroupArray;
import io.bidmachine.media3.exoplayer.source.y;
import io.bidmachine.media3.exoplayer.source.z;
import io.bidmachine.media3.exoplayer.trackselection.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
final class h3 implements Handler.Callback, y.a, y.a, f4.d, m.a, h4.a, g.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final long f59423f0 = Util.usToMs(WorkRequest.MIN_BACKOFF_MILLIS);
    private final io.bidmachine.media3.common.util.l A;
    private final boolean B;
    private final io.bidmachine.media3.exoplayer.g C;
    private o4 D;
    private PlaybackInfo E;
    private e F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean L;
    private int M;
    private boolean N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private int R;
    private h S;
    private long T;
    private long U;
    private int V;
    private boolean W;
    private ExoPlaybackException X;
    private long Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m4[] f59424a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private ExoPlayer.c f59425a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RendererCapabilities[] f59426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean[] f59428c;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f59430d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.trackselection.y f59431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.trackselection.z f59433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final k3 f59434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.upstream.b f59435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.l f59436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final g4 f59437j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Looper f59438k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Timeline.Window f59439l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Timeline.Period f59440m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f59441n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f59442o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final m f59443p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ArrayList f59444q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.f f59445r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final f f59446s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final q3 f59447t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final f4 f59448u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final j3 f59449v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f59450w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final r7.b2 f59451x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f59452y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final r7.a f59453z;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private long f59429c0 = -9223372036854775807L;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private float f59432e0 = 1.0f;
    private long Z = -9223372036854775807L;
    private long K = -9223372036854775807L;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private Timeline f59427b0 = Timeline.f57639a;

    class a implements j4.a {
        a() {
        }

        @Override // io.bidmachine.media3.exoplayer.j4.a
        public void onSleep() {
            h3.this.P = true;
        }

        @Override // io.bidmachine.media3.exoplayer.j4.a
        public void onWakeup() {
            if (h3.this.f59452y || h3.this.Q) {
                h3.this.f59436i.sendEmptyMessage(2);
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f59455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.bidmachine.media3.exoplayer.source.y0 f59456b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f59457c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f59458d;

        /* synthetic */ b(List list, io.bidmachine.media3.exoplayer.source.y0 y0Var, int i10, long j10, a aVar) {
            this(list, y0Var, i10, j10);
        }

        private b(List list, io.bidmachine.media3.exoplayer.source.y0 y0Var, int i10, long j10) {
            this.f59455a = list;
            this.f59456b = y0Var;
            this.f59457c = i10;
            this.f59458d = j10;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f59459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f59460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f59461c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final io.bidmachine.media3.exoplayer.source.y0 f59462d;

        public c(int i10, int i11, int i12, io.bidmachine.media3.exoplayer.source.y0 y0Var) {
            this.f59459a = i10;
            this.f59460b = i11;
            this.f59461c = i12;
            this.f59462d = y0Var;
        }
    }

    private static final class d implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h4 f59463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f59464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f59465c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f59466e;

        public d(h4 h4Var) {
            this.f59463a = h4Var;
        }

        public void setResolvedPosition(int i10, long j10, Object obj) {
            this.f59464b = i10;
            this.f59465c = j10;
            this.f59466e = obj;
        }

        @Override // java.lang.Comparable
        public int compareTo(d dVar) {
            Object obj = this.f59466e;
            if ((obj == null) != (dVar.f59466e == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i10 = this.f59464b - dVar.f59464b;
            return i10 != 0 ? i10 : Util.compareLong(this.f59465c, dVar.f59465c);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f59467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public PlaybackInfo f59468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f59469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f59470d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f59471e;

        public e(PlaybackInfo playbackInfo) {
            this.f59468b = playbackInfo;
        }

        public void incrementPendingOperationAcks(int i10) {
            this.f59467a |= i10 > 0;
            this.f59469c += i10;
        }

        public void setPlaybackInfo(PlaybackInfo playbackInfo) {
            this.f59467a |= this.f59468b != playbackInfo;
            this.f59468b = playbackInfo;
        }

        public void setPositionDiscontinuity(int i10) {
            if (this.f59470d && this.f59471e != 5) {
                Assertions.checkArgument(i10 == 5);
                return;
            }
            this.f59467a = true;
            this.f59470d = true;
            this.f59471e = i10;
        }
    }

    public interface f {
        void onPlaybackInfoUpdate(e eVar);
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z.b f59472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f59473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f59474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f59475d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f59476e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f59477f;

        public g(z.b bVar, long j10, long j11, boolean z10, boolean z11, boolean z12) {
            this.f59472a = bVar;
            this.f59473b = j10;
            this.f59474c = j11;
            this.f59475d = z10;
            this.f59476e = z11;
            this.f59477f = z12;
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Timeline f59478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f59479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f59480c;

        public h(Timeline timeline, int i10, long j10) {
            this.f59478a = timeline;
            this.f59479b = i10;
            this.f59480c = j10;
        }
    }

    public h3(Context context, j4[] j4VarArr, j4[] j4VarArr2, io.bidmachine.media3.exoplayer.trackselection.y yVar, io.bidmachine.media3.exoplayer.trackselection.z zVar, k3 k3Var, io.bidmachine.media3.exoplayer.upstream.b bVar, int i10, boolean z10, r7.a aVar, o4 o4Var, j3 j3Var, long j10, boolean z11, boolean z12, Looper looper, io.bidmachine.media3.common.util.f fVar, f fVar2, r7.b2 b2Var, @Nullable g4 g4Var, ExoPlayer.c cVar) {
        this.f59446s = fVar2;
        this.f59431e = yVar;
        this.f59433f = zVar;
        this.f59434g = k3Var;
        this.f59435h = bVar;
        this.M = i10;
        this.N = z10;
        this.D = o4Var;
        this.f59449v = j3Var;
        this.f59450w = j10;
        this.Y = j10;
        this.H = z11;
        this.f59452y = z12;
        this.f59445r = fVar;
        this.f59451x = b2Var;
        this.f59425a0 = cVar;
        this.f59453z = aVar;
        this.f59441n = k3Var.getBackBufferDurationUs(b2Var);
        this.f59442o = k3Var.retainBackBufferFromKeyframe(b2Var);
        PlaybackInfo playbackInfoCreateDummy = PlaybackInfo.createDummy(zVar);
        this.E = playbackInfoCreateDummy;
        this.F = new e(playbackInfoCreateDummy);
        this.f59426b = new RendererCapabilities[j4VarArr.length];
        this.f59428c = new boolean[j4VarArr.length];
        RendererCapabilities.a rendererCapabilitiesListener = yVar.getRendererCapabilitiesListener();
        this.f59424a = new m4[j4VarArr.length];
        boolean z13 = false;
        for (int i11 = 0; i11 < j4VarArr.length; i11++) {
            j4VarArr[i11].init(i11, b2Var, fVar);
            this.f59426b[i11] = j4VarArr[i11].getCapabilities();
            if (rendererCapabilitiesListener != null) {
                this.f59426b[i11].setListener(rendererCapabilitiesListener);
            }
            j4 j4Var = j4VarArr2[i11];
            if (j4Var != null) {
                j4Var.init(j4VarArr.length + i11, b2Var, fVar);
                z13 = true;
            }
            this.f59424a[i11] = new m4(j4VarArr[i11], j4VarArr2[i11], i11);
        }
        this.B = z13;
        this.f59443p = new m(this, fVar);
        this.f59444q = new ArrayList();
        this.f59439l = new Timeline.Window();
        this.f59440m = new Timeline.Period();
        yVar.init(this, bVar);
        this.W = true;
        io.bidmachine.media3.common.util.l lVarCreateHandler = fVar.createHandler(looper, null);
        this.A = lVarCreateHandler;
        this.f59447t = new q3(aVar, lVarCreateHandler, new n3.a() { // from class: io.bidmachine.media3.exoplayer.g3
            @Override // io.bidmachine.media3.exoplayer.n3.a
            public final n3 create(o3 o3Var, long j11) {
                return this.f59399a.m(o3Var, j11);
            }
        }, cVar);
        this.f59448u = new f4(this, aVar, lVarCreateHandler, b2Var);
        g4 g4Var2 = g4Var == null ? new g4() : g4Var;
        this.f59437j = g4Var2;
        Looper looperObtainLooper = g4Var2.obtainLooper();
        this.f59438k = looperObtainLooper;
        this.f59436i = fVar.createHandler(looperObtainLooper, this);
        this.C = new io.bidmachine.media3.exoplayer.g(context, looperObtainLooper, this);
    }

    private long A() {
        return B(this.E.f58585q);
    }

    private void A0(Timeline timeline, Timeline timeline2) {
        if (timeline.isEmpty() && timeline2.isEmpty()) {
            return;
        }
        for (int size = this.f59444q.size() - 1; size >= 0; size--) {
            if (!z0((d) this.f59444q.get(size), timeline, timeline2, this.M, this.N, this.f59439l, this.f59440m)) {
                ((d) this.f59444q.get(size)).f59463a.markAsProcessed(false);
                this.f59444q.remove(size);
            }
        }
        Collections.sort(this.f59444q);
    }

    private long B(long j10) {
        n3 loadingPeriod = this.f59447t.getLoadingPeriod();
        if (loadingPeriod == null) {
            return 0L;
        }
        return Math.max(0L, j10 - loadingPeriod.toPeriodTime(this.T));
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static io.bidmachine.media3.exoplayer.h3.g B0(io.bidmachine.media3.common.Timeline r30, io.bidmachine.media3.exoplayer.PlaybackInfo r31, io.bidmachine.media3.exoplayer.h3.h r32, io.bidmachine.media3.exoplayer.q3 r33, int r34, boolean r35, io.bidmachine.media3.common.Timeline.Window r36, io.bidmachine.media3.common.Timeline.Period r37) {
        /*
            Method dump skipped, instruction units count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.h3.B0(io.bidmachine.media3.common.Timeline, io.bidmachine.media3.exoplayer.PlaybackInfo, io.bidmachine.media3.exoplayer.h3$h, io.bidmachine.media3.exoplayer.q3, int, boolean, io.bidmachine.media3.common.Timeline$Window, io.bidmachine.media3.common.Timeline$Period):io.bidmachine.media3.exoplayer.h3$g");
    }

    private void C(int i10) throws ExoPlaybackException {
        PlaybackInfo playbackInfo = this.E;
        s1(playbackInfo.f58580l, i10, playbackInfo.f58582n, playbackInfo.f58581m);
    }

    private static Pair C0(Timeline timeline, h hVar, boolean z10, int i10, boolean z11, Timeline.Window window, Timeline.Period period) {
        Pair<Object, Long> periodPositionUs;
        int iD0;
        Timeline timeline2 = hVar.f59478a;
        if (timeline.isEmpty()) {
            return null;
        }
        Timeline timeline3 = timeline2.isEmpty() ? timeline : timeline2;
        try {
            periodPositionUs = timeline3.getPeriodPositionUs(window, period, hVar.f59479b, hVar.f59480c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (timeline.equals(timeline3)) {
            return periodPositionUs;
        }
        if (timeline.getIndexOfPeriod(periodPositionUs.first) != -1) {
            return (timeline3.getPeriodByUid(periodPositionUs.first, period).f57653f && timeline3.getWindow(period.f57650c, window).f57678n == timeline3.getIndexOfPeriod(periodPositionUs.first)) ? timeline.getPeriodPositionUs(window, period, timeline.getPeriodByUid(periodPositionUs.first, period).f57650c, hVar.f59480c) : periodPositionUs;
        }
        if (z10 && (iD0 = D0(window, period, i10, z11, periodPositionUs.first, timeline3, timeline)) != -1) {
            return timeline.getPeriodPositionUs(window, period, iD0, -9223372036854775807L);
        }
        return null;
    }

    private void D() throws ExoPlaybackException {
        c1(this.f59432e0);
    }

    static int D0(Timeline.Window window, Timeline.Period period, int i10, boolean z10, Object obj, Timeline timeline, Timeline timeline2) {
        Object obj2 = timeline.getWindow(timeline.getPeriodByUid(obj, period).f57650c, window).f57665a;
        for (int i11 = 0; i11 < timeline2.getWindowCount(); i11++) {
            if (timeline2.getWindow(i11, window).f57665a.equals(obj2)) {
                return i11;
            }
        }
        int indexOfPeriod = timeline.getIndexOfPeriod(obj);
        int periodCount = timeline.getPeriodCount();
        int nextPeriodIndex = indexOfPeriod;
        int indexOfPeriod2 = -1;
        for (int i12 = 0; i12 < periodCount && indexOfPeriod2 == -1; i12++) {
            nextPeriodIndex = timeline.getNextPeriodIndex(nextPeriodIndex, period, window, i10, z10);
            if (nextPeriodIndex == -1) {
                break;
            }
            indexOfPeriod2 = timeline2.getIndexOfPeriod(timeline.getUidOfPeriod(nextPeriodIndex));
        }
        if (indexOfPeriod2 == -1) {
            return -1;
        }
        return timeline2.getPeriod(indexOfPeriod2, period).f57650c;
    }

    private void E(io.bidmachine.media3.exoplayer.source.y yVar) {
        if (this.f59447t.isLoading(yVar)) {
            this.f59447t.reevaluateBuffer(this.T);
            V();
        } else if (this.f59447t.isPreloading(yVar)) {
            W();
        }
    }

    private void E0(long j10) {
        long jMin = (this.E.f58573e != 3 || (!this.f59452y && f1())) ? f59423f0 : 1000L;
        if (this.f59452y && f1()) {
            for (m4 m4Var : this.f59424a) {
                jMin = Math.min(jMin, Util.usToMs(m4Var.getMinDurationToProgressUs(this.T, this.U)));
            }
            if ((this.f59447t.getPlayingPeriod() != null ? this.f59447t.getPlayingPeriod().getNext() : null) != null && this.T + (Util.msToUs(jMin) * this.E.f58583o.f57594a) >= r2.getStartPositionRendererTime()) {
                jMin = Math.min(jMin, f59423f0);
            }
        }
        this.f59436i.sendEmptyMessageAtTime(2, j10 + jMin);
    }

    private void F(IOException iOException, int i10) {
        ExoPlaybackException exoPlaybackExceptionCreateForSource = ExoPlaybackException.createForSource(iOException, i10);
        n3 playingPeriod = this.f59447t.getPlayingPeriod();
        if (playingPeriod != null) {
            exoPlaybackExceptionCreateForSource = exoPlaybackExceptionCreateForSource.e(playingPeriod.f60136h.f60149a);
        }
        Log.e("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionCreateForSource);
        j1(false, false);
        this.E = this.E.copyWithPlaybackError(exoPlaybackExceptionCreateForSource);
    }

    private void F0(boolean z10) throws ExoPlaybackException {
        z.b bVar = this.f59447t.getPlayingPeriod().f60136h.f60149a;
        long jI0 = I0(bVar, this.E.f58587s, true, false);
        if (jI0 != this.E.f58587s) {
            PlaybackInfo playbackInfo = this.E;
            this.E = M(bVar, jI0, playbackInfo.f58571c, playbackInfo.f58572d, z10, 5);
        }
    }

    private void G(boolean z10) {
        n3 loadingPeriod = this.f59447t.getLoadingPeriod();
        z.b bVar = loadingPeriod == null ? this.E.f58570b : loadingPeriod.f60136h.f60149a;
        boolean zEquals = this.E.f58579k.equals(bVar);
        if (!zEquals) {
            this.E = this.E.copyWithLoadingMediaPeriodId(bVar);
        }
        PlaybackInfo playbackInfo = this.E;
        playbackInfo.f58585q = loadingPeriod == null ? playbackInfo.f58587s : loadingPeriod.getBufferedPositionUs();
        this.E.f58586r = A();
        if ((!zEquals || z10) && loadingPeriod != null && loadingPeriod.f60134f) {
            m1(loadingPeriod.f60136h.f60149a, loadingPeriod.getTrackGroups(), loadingPeriod.getTrackSelectorResult());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ac A[Catch: all -> 0x00af, TryCatch #1 {all -> 0x00af, blocks: (B:22:0x00a2, B:24:0x00ac, B:29:0x00b6, B:31:0x00bc, B:32:0x00bf, B:34:0x00c5, B:36:0x00cf, B:38:0x00d7, B:42:0x00df, B:44:0x00e9, B:46:0x00f9, B:50:0x0103, B:54:0x0115, B:58:0x011e), top: B:74:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void G0(io.bidmachine.media3.exoplayer.h3.h r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.h3.G0(io.bidmachine.media3.exoplayer.h3$h):void");
    }

    private void H(n3 n3Var) throws ExoPlaybackException {
        if (!n3Var.f60134f) {
            float f10 = this.f59443p.getPlaybackParameters().f57594a;
            PlaybackInfo playbackInfo = this.E;
            n3Var.handlePrepared(f10, playbackInfo.f58569a, playbackInfo.f58580l);
        }
        m1(n3Var.f60136h.f60149a, n3Var.getTrackGroups(), n3Var.getTrackSelectorResult());
        if (n3Var == this.f59447t.getPlayingPeriod()) {
            x0(n3Var.f60136h.f60150b);
            t();
            n3Var.f60137i = true;
            PlaybackInfo playbackInfo2 = this.E;
            z.b bVar = playbackInfo2.f58570b;
            long j10 = n3Var.f60136h.f60150b;
            this.E = M(bVar, j10, playbackInfo2.f58571c, j10, false, 5);
        }
        V();
    }

    private long H0(z.b bVar, long j10, boolean z10) {
        return I0(bVar, j10, this.f59447t.getPlayingPeriod() != this.f59447t.getReadingPeriod(), z10);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void I(io.bidmachine.media3.common.Timeline r26, boolean r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.h3.I(io.bidmachine.media3.common.Timeline, boolean):void");
    }

    private long I0(z.b bVar, long j10, boolean z10, boolean z11) throws ExoPlaybackException {
        k1();
        w1(false, true);
        if (z11 || this.E.f58573e == 3) {
            a1(2);
        }
        n3 playingPeriod = this.f59447t.getPlayingPeriod();
        n3 next = playingPeriod;
        while (next != null && !bVar.equals(next.f60136h.f60149a)) {
            next = next.getNext();
        }
        if (z10 || playingPeriod != next || (next != null && next.toRendererTime(j10) < 0)) {
            q();
            if (next != null) {
                while (this.f59447t.getPlayingPeriod() != next) {
                    this.f59447t.advancePlayingPeriod();
                }
                this.f59447t.removeAfter(next);
                next.setRendererOffset(MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US);
                t();
                next.f60137i = true;
            }
        }
        o();
        if (next != null) {
            this.f59447t.removeAfter(next);
            if (!next.f60134f) {
                next.f60136h = next.f60136h.copyWithStartPositionUs(j10);
            } else if (next.f60135g) {
                j10 = next.f60129a.seekToUs(j10);
                next.f60129a.discardBuffer(j10 - this.f59441n, this.f59442o);
            }
            x0(j10);
            V();
        } else {
            this.f59447t.clear();
            x0(j10);
        }
        G(false);
        this.f59436i.sendEmptyMessage(2);
        return j10;
    }

    private void J(io.bidmachine.media3.exoplayer.source.y yVar) throws ExoPlaybackException {
        if (this.f59447t.isLoading(yVar)) {
            H((n3) Assertions.checkNotNull(this.f59447t.getLoadingPeriod()));
            return;
        }
        n3 preloadHolderByMediaPeriod = this.f59447t.getPreloadHolderByMediaPeriod(yVar);
        if (preloadHolderByMediaPeriod != null) {
            Assertions.checkState(!preloadHolderByMediaPeriod.f60134f);
            float f10 = this.f59443p.getPlaybackParameters().f57594a;
            PlaybackInfo playbackInfo = this.E;
            preloadHolderByMediaPeriod.handlePrepared(f10, playbackInfo.f58569a, playbackInfo.f58580l);
            if (this.f59447t.isPreloading(yVar)) {
                W();
            }
        }
    }

    private void J0(h4 h4Var) {
        if (h4Var.getPositionMs() == -9223372036854775807L) {
            K0(h4Var);
            return;
        }
        if (this.E.f58569a.isEmpty()) {
            this.f59444q.add(new d(h4Var));
            return;
        }
        d dVar = new d(h4Var);
        Timeline timeline = this.E.f58569a;
        if (!z0(dVar, timeline, timeline, this.M, this.N, this.f59439l, this.f59440m)) {
            h4Var.markAsProcessed(false);
        } else {
            this.f59444q.add(dVar);
            Collections.sort(this.f59444q);
        }
    }

    private void K(PlaybackParameters playbackParameters, float f10, boolean z10, boolean z11) throws ExoPlaybackException {
        if (z10) {
            if (z11) {
                this.F.incrementPendingOperationAcks(1);
            }
            this.E = this.E.copyWithPlaybackParameters(playbackParameters);
        }
        y1(playbackParameters.f57594a);
        for (m4 m4Var : this.f59424a) {
            m4Var.setPlaybackSpeed(f10, playbackParameters.f57594a);
        }
    }

    private void K0(h4 h4Var) {
        if (h4Var.getLooper() != this.f59438k) {
            this.f59436i.obtainMessage(15, h4Var).sendToTarget();
            return;
        }
        n(h4Var);
        int i10 = this.E.f58573e;
        if (i10 == 3 || i10 == 2) {
            this.f59436i.sendEmptyMessage(2);
        }
    }

    private void L(PlaybackParameters playbackParameters, boolean z10) throws ExoPlaybackException {
        K(playbackParameters, playbackParameters.f57594a, true, z10);
    }

    private void L0(final h4 h4Var) {
        Looper looper = h4Var.getLooper();
        if (looper.getThread().isAlive()) {
            this.f59445r.createHandler(looper, null).post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.d3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58982a.U(h4Var);
                }
            });
        } else {
            Log.w("TAG", "Trying to send message on a dead thread.");
            h4Var.markAsProcessed(false);
        }
    }

    private PlaybackInfo M(z.b bVar, long j10, long j11, long j12, boolean z10, int i10) {
        List<io.bidmachine.media3.common.r> listOf;
        TrackGroupArray trackGroupArray;
        io.bidmachine.media3.exoplayer.trackselection.z zVar;
        this.W = (!this.W && j10 == this.E.f58587s && bVar.equals(this.E.f58570b)) ? false : true;
        w0();
        PlaybackInfo playbackInfo = this.E;
        TrackGroupArray trackGroupArray2 = playbackInfo.f58576h;
        io.bidmachine.media3.exoplayer.trackselection.z zVar2 = playbackInfo.f58577i;
        List<io.bidmachine.media3.common.r> list = playbackInfo.f58578j;
        if (this.f59448u.isPrepared()) {
            n3 playingPeriod = this.f59447t.getPlayingPeriod();
            TrackGroupArray trackGroups = playingPeriod == null ? TrackGroupArray.f60508d : playingPeriod.getTrackGroups();
            io.bidmachine.media3.exoplayer.trackselection.z trackSelectorResult = playingPeriod == null ? this.f59433f : playingPeriod.getTrackSelectorResult();
            ImmutableList immutableListV = v(trackSelectorResult.f60984c);
            if (playingPeriod != null) {
                o3 o3Var = playingPeriod.f60136h;
                if (o3Var.f60151c != j11) {
                    playingPeriod.f60136h = o3Var.copyWithRequestedContentPositionUs(j11);
                }
            }
            e0();
            trackGroupArray = trackGroups;
            zVar = trackSelectorResult;
            listOf = immutableListV;
        } else if (bVar.equals(this.E.f58570b)) {
            listOf = list;
            trackGroupArray = trackGroupArray2;
            zVar = zVar2;
        } else {
            trackGroupArray = TrackGroupArray.f60508d;
            zVar = this.f59433f;
            listOf = ImmutableList.of();
        }
        if (z10) {
            this.F.setPositionDiscontinuity(i10);
        }
        return this.E.copyWithNewPosition(bVar, j10, j11, j12, A(), trackGroupArray, zVar, listOf);
    }

    private void M0(long j10) {
        for (m4 m4Var : this.f59424a) {
            m4Var.setAllNonPrewarmingRendererStreamsFinal(j10);
        }
    }

    private boolean N() {
        n3 readingPeriod = this.f59447t.getReadingPeriod();
        if (!readingPeriod.f60134f) {
            return false;
        }
        int i10 = 0;
        while (true) {
            m4[] m4VarArr = this.f59424a;
            if (i10 >= m4VarArr.length) {
                return true;
            }
            if (!m4VarArr[i10].hasFinishedReadingFromPeriod(readingPeriod)) {
                return false;
            }
            i10++;
        }
    }

    private void N0(AudioAttributes audioAttributes, boolean z10) throws ExoPlaybackException {
        this.f59431e.setAudioAttributes(audioAttributes);
        io.bidmachine.media3.exoplayer.g gVar = this.C;
        if (!z10) {
            audioAttributes = null;
        }
        gVar.setAudioAttributes(audioAttributes);
        q1();
    }

    private static boolean O(boolean z10, z.b bVar, long j10, z.b bVar2, Timeline.Period period, long j11) {
        if (!z10 && j10 == j11 && bVar.f60800a.equals(bVar2.f60800a)) {
            return (bVar.isAd() && period.isServerSideInsertedAdGroup(bVar.f60801b)) ? (period.getAdState(bVar.f60801b, bVar.f60802c) == 4 || period.getAdState(bVar.f60801b, bVar.f60802c) == 2) ? false : true : bVar2.isAd() && period.isServerSideInsertedAdGroup(bVar2.f60801b);
        }
        return false;
    }

    private void O0(boolean z10, AtomicBoolean atomicBoolean) {
        if (this.O != z10) {
            this.O = z10;
            if (!z10) {
                for (m4 m4Var : this.f59424a) {
                    m4Var.reset();
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    private boolean P(n3 n3Var) {
        return (n3Var == null || n3Var.hasLoadingError() || n3Var.getNextLoadPositionUs() == Long.MIN_VALUE) ? false : true;
    }

    private void P0(PlaybackParameters playbackParameters) {
        this.f59436i.removeMessages(16);
        this.f59443p.setPlaybackParameters(playbackParameters);
    }

    private boolean Q() {
        n3 playingPeriod = this.f59447t.getPlayingPeriod();
        long j10 = playingPeriod.f60136h.f60153e;
        return playingPeriod.f60134f && (j10 == -9223372036854775807L || this.E.f58587s < j10 || !f1());
    }

    private void Q0(b bVar) throws Throwable {
        this.F.incrementPendingOperationAcks(1);
        if (bVar.f59457c != -1) {
            this.S = new h(new i4(bVar.f59455a, bVar.f59456b), bVar.f59457c, bVar.f59458d);
        }
        I(this.f59448u.setMediaSources(bVar.f59455a, bVar.f59456b), false);
    }

    private static boolean R(PlaybackInfo playbackInfo, Timeline.Period period) {
        z.b bVar = playbackInfo.f58570b;
        Timeline timeline = playbackInfo.f58569a;
        return timeline.isEmpty() || timeline.getPeriodByUid(bVar.f60800a, period).f57653f;
    }

    private void R0(boolean z10) {
        if (z10 == this.Q) {
            return;
        }
        this.Q = z10;
        if (z10 || !this.E.f58584p) {
            return;
        }
        this.f59436i.sendEmptyMessage(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(int i10, boolean z10) {
        this.f59453z.onRendererReadyChanged(i10, this.f59424a[i10].getTrackType(), z10);
    }

    private void S0(boolean z10) throws ExoPlaybackException {
        this.H = z10;
        w0();
        if (!this.I || this.f59447t.getReadingPeriod() == this.f59447t.getPlayingPeriod()) {
            return;
        }
        F0(true);
        G(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean T() {
        return Boolean.valueOf(this.G);
    }

    private void T0(boolean z10, int i10, boolean z11, int i11) throws ExoPlaybackException {
        this.F.incrementPendingOperationAcks(z11 ? 1 : 0);
        r1(z10, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(h4 h4Var) {
        try {
            n(h4Var);
        } catch (ExoPlaybackException e10) {
            Log.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e10);
            throw new RuntimeException(e10);
        }
    }

    private void U0(PlaybackParameters playbackParameters) throws ExoPlaybackException {
        P0(playbackParameters);
        L(this.f59443p.getPlaybackParameters(), true);
    }

    private void V() {
        boolean zE1 = e1();
        this.L = zE1;
        if (zE1) {
            n3 n3Var = (n3) Assertions.checkNotNull(this.f59447t.getLoadingPeriod());
            n3Var.continueLoading(new l3.b().setPlaybackPositionUs(n3Var.toPeriodTime(this.T)).setPlaybackSpeed(this.f59443p.getPlaybackParameters().f57594a).setLastRebufferRealtimeMs(this.K).build());
        }
        l1();
    }

    private void V0(ExoPlayer.c cVar) {
        this.f59425a0 = cVar;
        this.f59447t.updatePreloadConfiguration(this.E.f58569a, cVar);
    }

    private void W() {
        this.f59447t.maybeUpdatePreloadMediaPeriodHolder();
        n3 preloadingPeriod = this.f59447t.getPreloadingPeriod();
        if (preloadingPeriod != null) {
            if ((!preloadingPeriod.f60133e || preloadingPeriod.f60134f) && !preloadingPeriod.f60129a.isLoading()) {
                if (this.f59434g.shouldContinuePreloading(this.E.f58569a, preloadingPeriod.f60136h.f60149a, preloadingPeriod.f60134f ? preloadingPeriod.f60129a.getBufferedPositionUs() : 0L)) {
                    if (preloadingPeriod.f60133e) {
                        preloadingPeriod.continueLoading(new l3.b().setPlaybackPositionUs(preloadingPeriod.toPeriodTime(this.T)).setPlaybackSpeed(this.f59443p.getPlaybackParameters().f57594a).setLastRebufferRealtimeMs(this.K).build());
                    } else {
                        preloadingPeriod.prepare(this, preloadingPeriod.f60136h.f60150b);
                    }
                }
            }
        }
    }

    private void W0(int i10) throws ExoPlaybackException {
        this.M = i10;
        int iUpdateRepeatMode = this.f59447t.updateRepeatMode(this.E.f58569a, i10);
        if ((iUpdateRepeatMode & 1) != 0) {
            F0(true);
        } else if ((iUpdateRepeatMode & 2) != 0) {
            o();
        }
        G(false);
    }

    private void X() throws ExoPlaybackException {
        for (m4 m4Var : this.f59424a) {
            m4Var.maybeHandlePrewarmingTransition();
        }
    }

    private void X0(o4 o4Var) {
        this.D = o4Var;
    }

    private void Y() {
        this.F.setPlaybackInfo(this.E);
        if (this.F.f59467a) {
            this.f59446s.onPlaybackInfoUpdate(this.F);
            this.F = new e(this.E);
        }
    }

    private void Y0(boolean z10) throws ExoPlaybackException {
        this.N = z10;
        int iUpdateShuffleModeEnabled = this.f59447t.updateShuffleModeEnabled(this.E.f58569a, z10);
        if ((iUpdateShuffleModeEnabled & 1) != 0) {
            F0(true);
        } else if ((iUpdateShuffleModeEnabled & 2) != 0) {
            o();
        }
        G(false);
    }

    private void Z() throws ExoPlaybackException {
        n3 prewarmingPeriod = this.f59447t.getPrewarmingPeriod();
        if (prewarmingPeriod == null) {
            return;
        }
        io.bidmachine.media3.exoplayer.trackselection.z trackSelectorResult = prewarmingPeriod.getTrackSelectorResult();
        for (int i10 = 0; i10 < this.f59424a.length; i10++) {
            if (trackSelectorResult.isRendererEnabled(i10) && this.f59424a[i10].hasSecondary() && !this.f59424a[i10].isPrewarming()) {
                this.f59424a[i10].startPrewarming();
                s(prewarmingPeriod, i10, false, prewarmingPeriod.getStartPositionRendererTime());
            }
        }
        if (k()) {
            this.f59429c0 = prewarmingPeriod.f60129a.readDiscontinuity();
            if (prewarmingPeriod.isFullyBuffered()) {
                return;
            }
            this.f59447t.removeAfter(prewarmingPeriod);
            G(false);
            V();
        }
    }

    private void Z0(io.bidmachine.media3.exoplayer.source.y0 y0Var) throws Throwable {
        this.F.incrementPendingOperationAcks(1);
        I(this.f59448u.setShuffleOrder(y0Var), false);
    }

    private void a0(int i10) throws ExoPlaybackException {
        m4 m4Var = this.f59424a[i10];
        try {
            m4Var.maybeThrowStreamError((n3) Assertions.checkNotNull(this.f59447t.getPlayingPeriod()));
        } catch (IOException | RuntimeException e10) {
            int trackType = m4Var.getTrackType();
            if (trackType != 3 && trackType != 5) {
                throw e10;
            }
            io.bidmachine.media3.exoplayer.trackselection.z trackSelectorResult = this.f59447t.getPlayingPeriod().getTrackSelectorResult();
            Log.e("ExoPlayerImplInternal", "Disabling track due to error: " + Format.toLogString(trackSelectorResult.f60984c[i10].getSelectedFormat()), e10);
            io.bidmachine.media3.exoplayer.trackselection.z zVar = new io.bidmachine.media3.exoplayer.trackselection.z((l4[]) trackSelectorResult.f60983b.clone(), (io.bidmachine.media3.exoplayer.trackselection.t[]) trackSelectorResult.f60984c.clone(), trackSelectorResult.f60985d, trackSelectorResult.f60986e);
            zVar.f60983b[i10] = null;
            zVar.f60984c[i10] = null;
            p(i10);
            this.f59447t.getPlayingPeriod().applyTrackSelection(zVar, this.E.f58587s, false);
        }
    }

    private void a1(int i10) {
        PlaybackInfo playbackInfo = this.E;
        if (playbackInfo.f58573e != i10) {
            if (i10 != 2) {
                this.Z = -9223372036854775807L;
            }
            this.E = playbackInfo.copyWithPlaybackState(i10);
        }
    }

    private void b0(final int i10, final boolean z10) {
        boolean[] zArr = this.f59428c;
        if (zArr[i10] != z10) {
            zArr[i10] = z10;
            this.A.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.e3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59342a.S(i10, z10);
                }
            });
        }
    }

    private void b1(Object obj, AtomicBoolean atomicBoolean) throws ExoPlaybackException {
        for (m4 m4Var : this.f59424a) {
            m4Var.setVideoOutput(obj);
        }
        int i10 = this.E.f58573e;
        if (i10 == 3 || i10 == 2) {
            this.f59436i.sendEmptyMessage(2);
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c0(long r9, long r11) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.h3.c0(long, long):void");
    }

    private void c1(float f10) throws ExoPlaybackException {
        this.f59432e0 = f10;
        float volumeMultiplier = f10 * this.C.getVolumeMultiplier();
        for (m4 m4Var : this.f59424a) {
            m4Var.setVolume(volumeMultiplier);
        }
    }

    private boolean d0() throws ExoPlaybackException {
        o3 nextMediaPeriodInfo;
        this.f59447t.reevaluateBuffer(this.T);
        boolean z10 = false;
        if (this.f59447t.shouldLoadNextMediaPeriod() && (nextMediaPeriodInfo = this.f59447t.getNextMediaPeriodInfo(this.T, this.E)) != null) {
            n3 n3VarEnqueueNextMediaPeriodHolder = this.f59447t.enqueueNextMediaPeriodHolder(nextMediaPeriodInfo);
            if (!n3VarEnqueueNextMediaPeriodHolder.f60133e) {
                n3VarEnqueueNextMediaPeriodHolder.prepare(this, nextMediaPeriodInfo.f60150b);
            } else if (n3VarEnqueueNextMediaPeriodHolder.f60134f) {
                this.f59436i.obtainMessage(8, n3VarEnqueueNextMediaPeriodHolder.f60129a).sendToTarget();
            }
            if (this.f59447t.getPlayingPeriod() == n3VarEnqueueNextMediaPeriodHolder) {
                x0(nextMediaPeriodInfo.f60150b);
            }
            G(false);
            z10 = true;
        }
        if (this.L) {
            this.L = P(this.f59447t.getLoadingPeriod());
            l1();
        } else {
            V();
        }
        return z10;
    }

    private boolean d1() {
        n3 playingPeriod;
        n3 next;
        return f1() && !this.I && (playingPeriod = this.f59447t.getPlayingPeriod()) != null && (next = playingPeriod.getNext()) != null && this.T >= next.getStartPositionRendererTime() && next.f60137i;
    }

    private void e0() {
        n3 playingPeriod;
        boolean z10;
        if (this.f59447t.getPlayingPeriod() == this.f59447t.getReadingPeriod() && (playingPeriod = this.f59447t.getPlayingPeriod()) != null) {
            io.bidmachine.media3.exoplayer.trackselection.z trackSelectorResult = playingPeriod.getTrackSelectorResult();
            boolean z11 = false;
            int i10 = 0;
            boolean z12 = false;
            while (true) {
                if (i10 >= this.f59424a.length) {
                    z10 = true;
                    break;
                }
                if (trackSelectorResult.isRendererEnabled(i10)) {
                    if (this.f59424a[i10].getTrackType() != 1) {
                        z10 = false;
                        break;
                    } else if (trackSelectorResult.f60983b[i10].f59963a != 0) {
                        z12 = true;
                    }
                }
                i10++;
            }
            if (z12 && z10) {
                z11 = true;
            }
            R0(z11);
        }
    }

    private boolean e1() {
        if (!P(this.f59447t.getLoadingPeriod())) {
            return false;
        }
        n3 loadingPeriod = this.f59447t.getLoadingPeriod();
        long jB = B(loadingPeriod.getNextLoadPositionUs());
        k3.a aVar = new k3.a(this.f59451x, this.E.f58569a, loadingPeriod.f60136h.f60149a, loadingPeriod == this.f59447t.getPlayingPeriod() ? loadingPeriod.toPeriodTime(this.T) : loadingPeriod.toPeriodTime(this.T) - loadingPeriod.f60136h.f60150b, jB, this.f59443p.getPlaybackParameters().f57594a, this.E.f58580l, this.J, h1(this.E.f58569a, loadingPeriod.f60136h.f60149a) ? this.f59449v.getTargetLiveOffsetUs() : -9223372036854775807L, this.K);
        boolean zShouldContinueLoading = this.f59434g.shouldContinueLoading(aVar);
        n3 playingPeriod = this.f59447t.getPlayingPeriod();
        if (zShouldContinueLoading || !playingPeriod.f60134f || jB >= 500000) {
            return zShouldContinueLoading;
        }
        if (this.f59441n <= 0 && !this.f59442o) {
            return zShouldContinueLoading;
        }
        playingPeriod.f60129a.discardBuffer(this.E.f58587s, false);
        return this.f59434g.shouldContinueLoading(aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void f0() throws io.bidmachine.media3.exoplayer.ExoPlaybackException {
        /*
            r15 = this;
            r0 = 0
            r1 = r0
        L2:
            boolean r2 = r15.d1()
            if (r2 == 0) goto L81
            if (r1 == 0) goto Ld
            r15.Y()
        Ld:
            r15.f59430d0 = r0
            io.bidmachine.media3.exoplayer.q3 r1 = r15.f59447t
            io.bidmachine.media3.exoplayer.n3 r1 = r1.advancePlayingPeriod()
            java.lang.Object r1 = io.bidmachine.media3.common.util.Assertions.checkNotNull(r1)
            io.bidmachine.media3.exoplayer.n3 r1 = (io.bidmachine.media3.exoplayer.n3) r1
            io.bidmachine.media3.exoplayer.PlaybackInfo r2 = r15.E
            io.bidmachine.media3.exoplayer.source.z$b r2 = r2.f58570b
            java.lang.Object r2 = r2.f60800a
            io.bidmachine.media3.exoplayer.o3 r3 = r1.f60136h
            io.bidmachine.media3.exoplayer.source.z$b r3 = r3.f60149a
            java.lang.Object r3 = r3.f60800a
            boolean r2 = r2.equals(r3)
            r3 = 1
            if (r2 == 0) goto L47
            io.bidmachine.media3.exoplayer.PlaybackInfo r2 = r15.E
            io.bidmachine.media3.exoplayer.source.z$b r2 = r2.f58570b
            int r4 = r2.f60801b
            r5 = -1
            if (r4 != r5) goto L47
            io.bidmachine.media3.exoplayer.o3 r4 = r1.f60136h
            io.bidmachine.media3.exoplayer.source.z$b r4 = r4.f60149a
            int r6 = r4.f60801b
            if (r6 != r5) goto L47
            int r2 = r2.f60804e
            int r4 = r4.f60804e
            if (r2 == r4) goto L47
            r2 = r3
            goto L48
        L47:
            r2 = r0
        L48:
            io.bidmachine.media3.exoplayer.o3 r4 = r1.f60136h
            io.bidmachine.media3.exoplayer.source.z$b r6 = r4.f60149a
            long r11 = r4.f60150b
            long r9 = r4.f60151c
            r13 = r2 ^ 1
            r14 = 0
            r5 = r15
            r7 = r11
            io.bidmachine.media3.exoplayer.PlaybackInfo r2 = r5.M(r6, r7, r9, r11, r13, r14)
            r15.E = r2
            r15.w0()
            r15.t1()
            boolean r2 = r15.k()
            if (r2 == 0) goto L72
            io.bidmachine.media3.exoplayer.q3 r2 = r15.f59447t
            io.bidmachine.media3.exoplayer.n3 r2 = r2.getPrewarmingPeriod()
            if (r1 != r2) goto L72
            r15.X()
        L72:
            io.bidmachine.media3.exoplayer.PlaybackInfo r1 = r15.E
            int r1 = r1.f58573e
            r2 = 3
            if (r1 != r2) goto L7c
            r15.i1()
        L7c:
            r15.j()
            r1 = r3
            goto L2
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.h3.f0():void");
    }

    private boolean f1() {
        PlaybackInfo playbackInfo = this.E;
        return playbackInfo.f58580l && playbackInfo.f58582n == 0;
    }

    private void g0(boolean z10) {
        if (this.f59425a0.f58490a == -9223372036854775807L) {
            return;
        }
        if (z10 || !this.E.f58569a.equals(this.f59427b0)) {
            Timeline timeline = this.E.f58569a;
            this.f59427b0 = timeline;
            this.f59447t.invalidatePreloadPool(timeline);
        }
        W();
    }

    private boolean g1(boolean z10) {
        if (this.R == 0) {
            return Q();
        }
        boolean z11 = false;
        if (!z10) {
            return false;
        }
        if (!this.E.f58575g) {
            return true;
        }
        n3 playingPeriod = this.f59447t.getPlayingPeriod();
        long targetLiveOffsetUs = h1(this.E.f58569a, playingPeriod.f60136h.f60149a) ? this.f59449v.getTargetLiveOffsetUs() : -9223372036854775807L;
        n3 loadingPeriod = this.f59447t.getLoadingPeriod();
        boolean z12 = loadingPeriod.isFullyBuffered() && loadingPeriod.f60136h.f60158j;
        if (loadingPeriod.f60136h.f60149a.isAd() && !loadingPeriod.f60134f) {
            z11 = true;
        }
        if (z12 || z11) {
            return true;
        }
        return this.f59434g.shouldStartPlayback(new k3.a(this.f59451x, this.E.f58569a, playingPeriod.f60136h.f60149a, playingPeriod.toPeriodTime(this.T), B(loadingPeriod.getBufferedPositionUs()), this.f59443p.getPlaybackParameters().f57594a, this.E.f58580l, this.J, targetLiveOffsetUs, this.K));
    }

    private void h0() throws ExoPlaybackException {
        n3 prewarmingPeriod;
        if (this.I || !this.B || this.f59430d0 || k() || (prewarmingPeriod = this.f59447t.getPrewarmingPeriod()) == null || prewarmingPeriod != this.f59447t.getReadingPeriod() || prewarmingPeriod.getNext() == null || !prewarmingPeriod.getNext().f60134f) {
            return;
        }
        this.f59447t.advancePrewarmingPeriod();
        Z();
    }

    private boolean h1(Timeline timeline, z.b bVar) {
        if (bVar.isAd() || timeline.isEmpty()) {
            return false;
        }
        timeline.getWindow(timeline.getPeriodByUid(bVar.f60800a, this.f59440m).f57650c, this.f59439l);
        if (!this.f59439l.isLive()) {
            return false;
        }
        Timeline.Window window = this.f59439l;
        return window.f57673i && window.f57670f != -9223372036854775807L;
    }

    private void i(b bVar, int i10) throws Throwable {
        this.F.incrementPendingOperationAcks(1);
        f4 f4Var = this.f59448u;
        if (i10 == -1) {
            i10 = f4Var.getSize();
        }
        I(f4Var.addMediaSources(i10, bVar.f59455a, bVar.f59456b), false);
    }

    private void i0() throws ExoPlaybackException {
        n3 readingPeriod = this.f59447t.getReadingPeriod();
        if (readingPeriod == null) {
            return;
        }
        int i10 = 0;
        if (readingPeriod.getNext() == null || this.I) {
            if (readingPeriod.f60136h.f60158j || this.I) {
                m4[] m4VarArr = this.f59424a;
                int length = m4VarArr.length;
                while (i10 < length) {
                    m4 m4Var = m4VarArr[i10];
                    if (m4Var.isReadingFromPeriod(readingPeriod) && m4Var.hasReadPeriodToEnd(readingPeriod)) {
                        long j10 = readingPeriod.f60136h.f60153e;
                        m4Var.setCurrentStreamFinal(readingPeriod, (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? -9223372036854775807L : readingPeriod.getRendererOffset() + readingPeriod.f60136h.f60153e);
                    }
                    i10++;
                }
                return;
            }
            return;
        }
        if (N()) {
            if (k() && this.f59447t.getPrewarmingPeriod() == this.f59447t.getReadingPeriod()) {
                return;
            }
            if (readingPeriod.getNext().f60134f || this.T >= readingPeriod.getNext().getStartPositionRendererTime()) {
                io.bidmachine.media3.exoplayer.trackselection.z trackSelectorResult = readingPeriod.getTrackSelectorResult();
                n3 n3VarAdvanceReadingPeriod = this.f59447t.advanceReadingPeriod();
                io.bidmachine.media3.exoplayer.trackselection.z trackSelectorResult2 = n3VarAdvanceReadingPeriod.getTrackSelectorResult();
                Timeline timeline = this.E.f58569a;
                u1(timeline, n3VarAdvanceReadingPeriod.f60136h.f60149a, timeline, readingPeriod.f60136h.f60149a, -9223372036854775807L, false);
                if (n3VarAdvanceReadingPeriod.f60134f && ((this.B && this.f59429c0 != -9223372036854775807L) || n3VarAdvanceReadingPeriod.f60129a.readDiscontinuity() != -9223372036854775807L)) {
                    this.f59429c0 = -9223372036854775807L;
                    boolean z10 = this.B && !this.f59430d0;
                    if (z10) {
                        int i11 = 0;
                        while (true) {
                            if (i11 >= this.f59424a.length) {
                                break;
                            }
                            if (trackSelectorResult2.isRendererEnabled(i11) && !MimeTypes.allSamplesAreSyncSamples(trackSelectorResult2.f60984c[i11].getSelectedFormat().f57309o, trackSelectorResult2.f60984c[i11].getSelectedFormat().f57305k) && !this.f59424a[i11].isPrewarming()) {
                                z10 = false;
                                break;
                            }
                            i11++;
                        }
                    }
                    if (!z10) {
                        M0(n3VarAdvanceReadingPeriod.getStartPositionRendererTime());
                        if (n3VarAdvanceReadingPeriod.isFullyBuffered()) {
                            return;
                        }
                        this.f59447t.removeAfter(n3VarAdvanceReadingPeriod);
                        G(false);
                        V();
                        return;
                    }
                }
                m4[] m4VarArr2 = this.f59424a;
                int length2 = m4VarArr2.length;
                while (i10 < length2) {
                    m4VarArr2[i10].maybeSetOldStreamToFinal(trackSelectorResult, trackSelectorResult2, n3VarAdvanceReadingPeriod.getStartPositionRendererTime());
                    i10++;
                }
            }
        }
    }

    private void i1() throws ExoPlaybackException {
        n3 playingPeriod = this.f59447t.getPlayingPeriod();
        if (playingPeriod == null) {
            return;
        }
        io.bidmachine.media3.exoplayer.trackselection.z trackSelectorResult = playingPeriod.getTrackSelectorResult();
        for (int i10 = 0; i10 < this.f59424a.length; i10++) {
            if (trackSelectorResult.isRendererEnabled(i10)) {
                this.f59424a[i10].start();
            }
        }
    }

    private void j() {
        io.bidmachine.media3.exoplayer.trackselection.z trackSelectorResult = this.f59447t.getPlayingPeriod().getTrackSelectorResult();
        for (int i10 = 0; i10 < this.f59424a.length; i10++) {
            if (trackSelectorResult.isRendererEnabled(i10)) {
                this.f59424a[i10].enableMayRenderStartOfStream();
            }
        }
    }

    private void j0() {
        n3 readingPeriod = this.f59447t.getReadingPeriod();
        if (readingPeriod == null || this.f59447t.getPlayingPeriod() == readingPeriod || readingPeriod.f60137i || !x1()) {
            return;
        }
        this.f59447t.getReadingPeriod().f60137i = true;
    }

    private void j1(boolean z10, boolean z11) {
        v0(z10 || !this.O, false, true, false);
        this.F.incrementPendingOperationAcks(z11 ? 1 : 0);
        this.f59434g.onStopped(this.f59451x);
        this.C.updateAudioFocus(this.E.f58580l, 1);
        a1(1);
    }

    private boolean k() {
        if (!this.B) {
            return false;
        }
        for (m4 m4Var : this.f59424a) {
            if (m4Var.isPrewarming()) {
                return true;
            }
        }
        return false;
    }

    private void k0() throws Throwable {
        I(this.f59448u.createTimeline(), true);
    }

    private void k1() {
        this.f59443p.stop();
        for (m4 m4Var : this.f59424a) {
            m4Var.stop();
        }
    }

    private void l() throws ExoPlaybackException {
        u0();
    }

    private void l0(c cVar) throws Throwable {
        this.F.incrementPendingOperationAcks(1);
        I(this.f59448u.moveMediaSourceRange(cVar.f59459a, cVar.f59460b, cVar.f59461c, cVar.f59462d), false);
    }

    private void l1() {
        n3 loadingPeriod = this.f59447t.getLoadingPeriod();
        boolean z10 = this.L || (loadingPeriod != null && loadingPeriod.f60129a.isLoading());
        PlaybackInfo playbackInfo = this.E;
        if (z10 != playbackInfo.f58575g) {
            this.E = playbackInfo.copyWithIsLoading(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public n3 m(o3 o3Var, long j10) {
        return new n3(this.f59426b, j10, this.f59431e, this.f59434g.getAllocator(), this.f59448u, o3Var, this.f59433f, this.f59425a0.f58490a);
    }

    private void m0() {
        for (n3 playingPeriod = this.f59447t.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (io.bidmachine.media3.exoplayer.trackselection.t tVar : playingPeriod.getTrackSelectorResult().f60984c) {
                if (tVar != null) {
                    tVar.onDiscontinuity();
                }
            }
        }
    }

    private void m1(z.b bVar, TrackGroupArray trackGroupArray, io.bidmachine.media3.exoplayer.trackselection.z zVar) {
        n3 n3Var = (n3) Assertions.checkNotNull(this.f59447t.getLoadingPeriod());
        this.f59434g.onTracksSelected(new k3.a(this.f59451x, this.E.f58569a, bVar, n3Var == this.f59447t.getPlayingPeriod() ? n3Var.toPeriodTime(this.T) : n3Var.toPeriodTime(this.T) - n3Var.f60136h.f60150b, B(n3Var.getBufferedPositionUs()), this.f59443p.getPlaybackParameters().f57594a, this.E.f58580l, this.J, h1(this.E.f58569a, n3Var.f60136h.f60149a) ? this.f59449v.getTargetLiveOffsetUs() : -9223372036854775807L, this.K), trackGroupArray, zVar.f60984c);
    }

    private void n(h4 h4Var) {
        if (h4Var.isCanceled()) {
            return;
        }
        try {
            h4Var.getTarget().handleMessage(h4Var.getType(), h4Var.getPayload());
        } finally {
            h4Var.markAsProcessed(true);
        }
    }

    private void n0(boolean z10) {
        for (n3 playingPeriod = this.f59447t.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (io.bidmachine.media3.exoplayer.trackselection.t tVar : playingPeriod.getTrackSelectorResult().f60984c) {
                if (tVar != null) {
                    tVar.onPlayWhenReadyChanged(z10);
                }
            }
        }
    }

    private void n1(int i10, int i11, List list) throws Throwable {
        this.F.incrementPendingOperationAcks(1);
        I(this.f59448u.updateMediaSourcesWithMediaItems(i10, i11, list), false);
    }

    private void o() {
        if (this.B && k()) {
            for (m4 m4Var : this.f59424a) {
                int enabledRendererCount = m4Var.getEnabledRendererCount();
                m4Var.disablePrewarming(this.f59443p);
                this.R -= enabledRendererCount - m4Var.getEnabledRendererCount();
            }
            this.f59429c0 = -9223372036854775807L;
        }
    }

    private void o0() {
        for (n3 playingPeriod = this.f59447t.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (io.bidmachine.media3.exoplayer.trackselection.t tVar : playingPeriod.getTrackSelectorResult().f60984c) {
                if (tVar != null) {
                    tVar.onRebuffer();
                }
            }
        }
    }

    private void o1() throws ExoPlaybackException {
        if (this.E.f58569a.isEmpty() || !this.f59448u.isPrepared()) {
            return;
        }
        boolean zD0 = d0();
        h0();
        i0();
        j0();
        f0();
        g0(zD0);
    }

    private void p(int i10) throws ExoPlaybackException {
        int enabledRendererCount = this.f59424a[i10].getEnabledRendererCount();
        this.f59424a[i10].disable(this.f59443p);
        b0(i10, false);
        this.R -= enabledRendererCount;
    }

    private void p0() throws ExoPlaybackException {
        this.F.incrementPendingOperationAcks(1);
        v0(false, false, false, true);
        this.f59434g.onPrepared(this.f59451x);
        a1(this.E.f58569a.isEmpty() ? 4 : 2);
        q1();
        this.f59448u.prepare(this.f59435h.getTransferListener());
        this.f59436i.sendEmptyMessage(2);
    }

    private static int p1(int i10, int i11) {
        if (i10 == -1) {
            return 2;
        }
        if (i11 == 2) {
            return 1;
        }
        return i11;
    }

    private void q() throws ExoPlaybackException {
        for (int i10 = 0; i10 < this.f59424a.length; i10++) {
            p(i10);
        }
        this.f59429c0 = -9223372036854775807L;
    }

    private void q0() {
        try {
            v0(true, false, true, false);
            r0();
            this.f59434g.onReleased(this.f59451x);
            this.C.release();
            this.f59431e.release();
            a1(1);
            this.f59437j.releaseLooper();
            synchronized (this) {
                this.G = true;
                notifyAll();
            }
        } catch (Throwable th) {
            this.f59437j.releaseLooper();
            synchronized (this) {
                this.G = true;
                notifyAll();
                throw th;
            }
        }
    }

    private void q1() throws ExoPlaybackException {
        PlaybackInfo playbackInfo = this.E;
        r1(playbackInfo.f58580l, playbackInfo.f58582n, playbackInfo.f58581m);
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void r() throws io.bidmachine.media3.exoplayer.ExoPlaybackException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.h3.r():void");
    }

    private void r0() {
        for (int i10 = 0; i10 < this.f59424a.length; i10++) {
            this.f59426b[i10].clearListener();
            this.f59424a[i10].release();
        }
    }

    private void r1(boolean z10, int i10, int i11) throws ExoPlaybackException {
        s1(z10, this.C.updateAudioFocus(z10, this.E.f58573e), i10, i11);
    }

    private void s(n3 n3Var, int i10, boolean z10, long j10) throws ExoPlaybackException {
        m4 m4Var = this.f59424a[i10];
        if (m4Var.isRendererEnabled()) {
            return;
        }
        boolean z11 = n3Var == this.f59447t.getPlayingPeriod();
        io.bidmachine.media3.exoplayer.trackselection.z trackSelectorResult = n3Var.getTrackSelectorResult();
        l4 l4Var = trackSelectorResult.f60983b[i10];
        io.bidmachine.media3.exoplayer.trackselection.t tVar = trackSelectorResult.f60984c[i10];
        boolean z12 = f1() && this.E.f58573e == 3;
        boolean z13 = !z10 && z12;
        this.R++;
        m4Var.enable(l4Var, tVar, n3Var.f60131c[i10], this.T, z13, z11, j10, n3Var.getRendererOffset(), n3Var.f60136h.f60149a, this.f59443p);
        m4Var.handleMessage(11, new a(), n3Var);
        if (z12 && z11) {
            m4Var.start();
        }
    }

    private void s0(int i10, int i11, io.bidmachine.media3.exoplayer.source.y0 y0Var) throws Throwable {
        this.F.incrementPendingOperationAcks(1);
        I(this.f59448u.removeMediaSourceRange(i10, i11, y0Var), false);
    }

    private void s1(boolean z10, int i10, int i11, int i12) throws ExoPlaybackException {
        boolean z11 = z10 && i10 != -1;
        int iP1 = p1(i10, i12);
        int iV1 = v1(i10, i11);
        PlaybackInfo playbackInfo = this.E;
        if (playbackInfo.f58580l == z11 && playbackInfo.f58582n == iV1 && playbackInfo.f58581m == iP1) {
            return;
        }
        this.E = playbackInfo.copyWithPlayWhenReady(z11, iP1, iV1);
        w1(false, false);
        n0(z11);
        if (!f1()) {
            k1();
            t1();
            this.f59447t.reevaluateBuffer(this.T);
            return;
        }
        int i13 = this.E.f58573e;
        if (i13 == 3) {
            this.f59443p.start();
            i1();
            this.f59436i.sendEmptyMessage(2);
        } else if (i13 == 2) {
            this.f59436i.sendEmptyMessage(2);
        }
    }

    private void t() throws ExoPlaybackException {
        u(new boolean[this.f59424a.length], this.f59447t.getReadingPeriod().getStartPositionRendererTime());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void t0() throws ExoPlaybackException {
        boolean z10;
        float f10 = this.f59443p.getPlaybackParameters().f57594a;
        n3 playingPeriod = this.f59447t.getPlayingPeriod();
        n3 readingPeriod = this.f59447t.getReadingPeriod();
        int i10 = 1;
        io.bidmachine.media3.exoplayer.trackselection.z zVar = null;
        boolean z11 = true;
        while (playingPeriod != null && playingPeriod.f60134f) {
            PlaybackInfo playbackInfo = this.E;
            io.bidmachine.media3.exoplayer.trackselection.z zVarSelectTracks = playingPeriod.selectTracks(f10, playbackInfo.f58569a, playbackInfo.f58580l);
            if (playingPeriod == this.f59447t.getPlayingPeriod()) {
                zVar = zVarSelectTracks;
            }
            if (!zVarSelectTracks.isEquivalent(playingPeriod.getTrackSelectorResult())) {
                if (z11) {
                    n3 playingPeriod2 = this.f59447t.getPlayingPeriod();
                    boolean z12 = (this.f59447t.removeAfter(playingPeriod2) & i10) != 0 ? i10 : false;
                    boolean[] zArr = new boolean[this.f59424a.length];
                    long jApplyTrackSelection = playingPeriod2.applyTrackSelection((io.bidmachine.media3.exoplayer.trackselection.z) Assertions.checkNotNull(zVar), this.E.f58587s, z12, zArr);
                    PlaybackInfo playbackInfo2 = this.E;
                    int i11 = (playbackInfo2.f58573e == 4 || jApplyTrackSelection == playbackInfo2.f58587s) ? 0 : i10;
                    PlaybackInfo playbackInfo3 = this.E;
                    this.E = M(playbackInfo3.f58570b, jApplyTrackSelection, playbackInfo3.f58571c, playbackInfo3.f58572d, i11, 5);
                    if (i11 != 0) {
                        x0(jApplyTrackSelection);
                    }
                    o();
                    boolean[] zArr2 = new boolean[this.f59424a.length];
                    int i12 = 0;
                    while (true) {
                        m4[] m4VarArr = this.f59424a;
                        if (i12 >= m4VarArr.length) {
                            break;
                        }
                        int enabledRendererCount = m4VarArr[i12].getEnabledRendererCount();
                        zArr2[i12] = this.f59424a[i12].isRendererEnabled();
                        this.f59424a[i12].maybeDisableOrResetPosition(playingPeriod2.f60131c[i12], this.f59443p, this.T, zArr[i12]);
                        if (enabledRendererCount - this.f59424a[i12].getEnabledRendererCount() > 0) {
                            b0(i12, false);
                        }
                        this.R -= enabledRendererCount - this.f59424a[i12].getEnabledRendererCount();
                        i12++;
                    }
                    u(zArr2, this.T);
                    playingPeriod2.f60137i = true;
                    z10 = true;
                } else {
                    this.f59447t.removeAfter(playingPeriod);
                    if (playingPeriod.f60134f) {
                        long jMax = Math.max(playingPeriod.f60136h.f60150b, playingPeriod.toPeriodTime(this.T));
                        if (this.B && k() && this.f59447t.getPrewarmingPeriod() == playingPeriod) {
                            o();
                        }
                        playingPeriod.applyTrackSelection(zVarSelectTracks, jMax, false);
                    }
                    z10 = true;
                }
                G(z10);
                if (this.E.f58573e != 4) {
                    V();
                    t1();
                    this.f59436i.sendEmptyMessage(2);
                    return;
                }
                return;
            }
            int i13 = i10;
            if (playingPeriod == readingPeriod) {
                z11 = false;
            }
            playingPeriod = playingPeriod.getNext();
            i10 = i13;
        }
    }

    private void t1() throws ExoPlaybackException {
        n3 playingPeriod = this.f59447t.getPlayingPeriod();
        if (playingPeriod == null) {
            return;
        }
        long discontinuity = playingPeriod.f60134f ? playingPeriod.f60129a.readDiscontinuity() : -9223372036854775807L;
        if (discontinuity != -9223372036854775807L) {
            if (!playingPeriod.isFullyBuffered()) {
                this.f59447t.removeAfter(playingPeriod);
                G(false);
                V();
            }
            x0(discontinuity);
            if (discontinuity != this.E.f58587s) {
                PlaybackInfo playbackInfo = this.E;
                this.E = M(playbackInfo.f58570b, discontinuity, playbackInfo.f58571c, discontinuity, true, 5);
            }
        } else {
            long jSyncAndGetPositionUs = this.f59443p.syncAndGetPositionUs(playingPeriod != this.f59447t.getReadingPeriod());
            this.T = jSyncAndGetPositionUs;
            long periodTime = playingPeriod.toPeriodTime(jSyncAndGetPositionUs);
            c0(this.E.f58587s, periodTime);
            if (this.f59443p.hasSkippedSilenceSinceLastCall()) {
                boolean z10 = !this.F.f59470d;
                PlaybackInfo playbackInfo2 = this.E;
                this.E = M(playbackInfo2.f58570b, periodTime, playbackInfo2.f58571c, periodTime, z10, 6);
            } else {
                this.E.updatePositionUs(periodTime);
            }
        }
        this.E.f58585q = this.f59447t.getLoadingPeriod().getBufferedPositionUs();
        this.E.f58586r = A();
        PlaybackInfo playbackInfo3 = this.E;
        if (playbackInfo3.f58580l && playbackInfo3.f58573e == 3 && h1(playbackInfo3.f58569a, playbackInfo3.f58570b) && this.E.f58583o.f57594a == 1.0f) {
            float adjustedPlaybackSpeed = this.f59449v.getAdjustedPlaybackSpeed(w(), this.E.f58586r);
            if (this.f59443p.getPlaybackParameters().f57594a != adjustedPlaybackSpeed) {
                P0(this.E.f58583o.withSpeed(adjustedPlaybackSpeed));
                K(this.E.f58583o, this.f59443p.getPlaybackParameters().f57594a, false, false);
            }
        }
    }

    private void u(boolean[] zArr, long j10) throws ExoPlaybackException {
        n3 readingPeriod = this.f59447t.getReadingPeriod();
        io.bidmachine.media3.exoplayer.trackselection.z trackSelectorResult = readingPeriod.getTrackSelectorResult();
        for (int i10 = 0; i10 < this.f59424a.length; i10++) {
            if (!trackSelectorResult.isRendererEnabled(i10)) {
                this.f59424a[i10].reset();
            }
        }
        for (int i11 = 0; i11 < this.f59424a.length; i11++) {
            if (trackSelectorResult.isRendererEnabled(i11) && !this.f59424a[i11].isReadingFromPeriod(readingPeriod)) {
                s(readingPeriod, i11, zArr[i11], j10);
            }
        }
    }

    private void u0() throws ExoPlaybackException {
        t0();
        F0(true);
    }

    private void u1(Timeline timeline, z.b bVar, Timeline timeline2, z.b bVar2, long j10, boolean z10) throws ExoPlaybackException {
        if (!h1(timeline, bVar)) {
            PlaybackParameters playbackParameters = bVar.isAd() ? PlaybackParameters.f57591d : this.E.f58583o;
            if (this.f59443p.getPlaybackParameters().equals(playbackParameters)) {
                return;
            }
            P0(playbackParameters);
            K(this.E.f58583o, playbackParameters.f57594a, false, false);
            return;
        }
        timeline.getWindow(timeline.getPeriodByUid(bVar.f60800a, this.f59440m).f57650c, this.f59439l);
        this.f59449v.setLiveConfiguration((MediaItem.LiveConfiguration) Util.castNonNull(this.f59439l.f57674j));
        if (j10 != -9223372036854775807L) {
            this.f59449v.setTargetLiveOffsetOverrideUs(x(timeline, bVar.f60800a, j10));
            return;
        }
        if (!Objects.equals(!timeline2.isEmpty() ? timeline2.getWindow(timeline2.getPeriodByUid(bVar2.f60800a, this.f59440m).f57650c, this.f59439l).f57665a : null, this.f59439l.f57665a) || z10) {
            this.f59449v.setTargetLiveOffsetOverrideUs(-9223372036854775807L);
        }
    }

    private ImmutableList v(io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr) {
        ImmutableList.a aVar = new ImmutableList.a();
        boolean z10 = false;
        for (io.bidmachine.media3.exoplayer.trackselection.t tVar : tVarArr) {
            if (tVar != null) {
                io.bidmachine.media3.common.r rVar = tVar.getFormat(0).f57306l;
                if (rVar == null) {
                    aVar.add((Object) new io.bidmachine.media3.common.r(new r.a[0]));
                } else {
                    aVar.add((Object) rVar);
                    z10 = true;
                }
            }
        }
        return z10 ? aVar.build() : ImmutableList.of();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0093 A[PHI: r2 r6 r8
      0x0093: PHI (r2v2 io.bidmachine.media3.exoplayer.source.z$b) = (r2v1 io.bidmachine.media3.exoplayer.source.z$b), (r2v11 io.bidmachine.media3.exoplayer.source.z$b) binds: [B:25:0x0068, B:27:0x008d] A[DONT_GENERATE, DONT_INLINE]
      0x0093: PHI (r6v3 long) = (r6v2 long), (r6v10 long) binds: [B:25:0x0068, B:27:0x008d] A[DONT_GENERATE, DONT_INLINE]
      0x0093: PHI (r8v2 long) = (r8v1 long), (r8v5 long) binds: [B:25:0x0068, B:27:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00db A[PHI: r0
      0x00db: PHI (r0v11 io.bidmachine.media3.common.Timeline) = 
      (r0v10 io.bidmachine.media3.common.Timeline)
      (r0v10 io.bidmachine.media3.common.Timeline)
      (r0v16 io.bidmachine.media3.common.Timeline)
      (r0v16 io.bidmachine.media3.common.Timeline)
     binds: [B:31:0x00a0, B:33:0x00a4, B:35:0x00b5, B:37:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void v0(boolean r34, boolean r35, boolean r36, boolean r37) {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.h3.v0(boolean, boolean, boolean, boolean):void");
    }

    private static int v1(int i10, int i11) {
        if (i10 == 0) {
            return 1;
        }
        if (i11 == 1) {
            return 0;
        }
        return i11;
    }

    private long w() {
        PlaybackInfo playbackInfo = this.E;
        return x(playbackInfo.f58569a, playbackInfo.f58570b.f60800a, playbackInfo.f58587s);
    }

    private void w0() {
        n3 playingPeriod = this.f59447t.getPlayingPeriod();
        this.I = playingPeriod != null && playingPeriod.f60136h.f60157i && this.H;
    }

    private void w1(boolean z10, boolean z11) {
        this.J = z10;
        this.K = (!z10 || z11) ? -9223372036854775807L : this.f59445r.elapsedRealtime();
    }

    private long x(Timeline timeline, Object obj, long j10) {
        timeline.getWindow(timeline.getPeriodByUid(obj, this.f59440m).f57650c, this.f59439l);
        Timeline.Window window = this.f59439l;
        if (window.f57670f != -9223372036854775807L && window.isLive()) {
            Timeline.Window window2 = this.f59439l;
            if (window2.f57673i) {
                return Util.msToUs(window2.getCurrentUnixTimeMs() - this.f59439l.f57670f) - (j10 + this.f59440m.getPositionInWindowUs());
            }
        }
        return -9223372036854775807L;
    }

    private void x0(long j10) throws ExoPlaybackException {
        n3 playingPeriod = this.f59447t.getPlayingPeriod();
        long rendererTime = playingPeriod == null ? j10 + MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US : playingPeriod.toRendererTime(j10);
        this.T = rendererTime;
        this.f59443p.resetPosition(rendererTime);
        for (m4 m4Var : this.f59424a) {
            m4Var.resetPosition(playingPeriod, this.T);
        }
        m0();
    }

    private boolean x1() throws ExoPlaybackException {
        n3 readingPeriod = this.f59447t.getReadingPeriod();
        io.bidmachine.media3.exoplayer.trackselection.z trackSelectorResult = readingPeriod.getTrackSelectorResult();
        boolean z10 = true;
        int i10 = 0;
        while (true) {
            m4[] m4VarArr = this.f59424a;
            if (i10 >= m4VarArr.length) {
                break;
            }
            int enabledRendererCount = m4VarArr[i10].getEnabledRendererCount();
            int iReplaceStreamsOrDisableRendererForTransition = this.f59424a[i10].replaceStreamsOrDisableRendererForTransition(readingPeriod, trackSelectorResult, this.f59443p);
            if ((iReplaceStreamsOrDisableRendererForTransition & 2) != 0 && this.Q) {
                R0(false);
            }
            this.R -= enabledRendererCount - this.f59424a[i10].getEnabledRendererCount();
            z10 &= (iReplaceStreamsOrDisableRendererForTransition & 1) != 0;
            i10++;
        }
        if (z10) {
            for (int i11 = 0; i11 < this.f59424a.length; i11++) {
                if (trackSelectorResult.isRendererEnabled(i11) && !this.f59424a[i11].isReadingFromPeriod(readingPeriod)) {
                    s(readingPeriod, i11, false, readingPeriod.getStartPositionRendererTime());
                }
            }
        }
        return z10;
    }

    private long y(n3 n3Var) {
        if (n3Var == null) {
            return 0L;
        }
        long rendererOffset = n3Var.getRendererOffset();
        if (!n3Var.f60134f) {
            return rendererOffset;
        }
        int i10 = 0;
        while (true) {
            m4[] m4VarArr = this.f59424a;
            if (i10 >= m4VarArr.length) {
                return rendererOffset;
            }
            if (m4VarArr[i10].isReadingFromPeriod(n3Var)) {
                long readingPositionUs = this.f59424a[i10].getReadingPositionUs(n3Var);
                if (readingPositionUs == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                rendererOffset = Math.max(readingPositionUs, rendererOffset);
            }
            i10++;
        }
    }

    private static void y0(Timeline timeline, d dVar, Timeline.Window window, Timeline.Period period) {
        int i10 = timeline.getWindow(timeline.getPeriodByUid(dVar.f59466e, period).f57650c, window).f57679o;
        Object obj = timeline.getPeriod(i10, period, true).f57649b;
        long j10 = period.f57651d;
        dVar.setResolvedPosition(i10, j10 != -9223372036854775807L ? j10 - 1 : Long.MAX_VALUE, obj);
    }

    private void y1(float f10) {
        for (n3 playingPeriod = this.f59447t.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (io.bidmachine.media3.exoplayer.trackselection.t tVar : playingPeriod.getTrackSelectorResult().f60984c) {
                if (tVar != null) {
                    tVar.onPlaybackSpeed(f10);
                }
            }
        }
    }

    private Pair z(Timeline timeline) {
        if (timeline.isEmpty()) {
            return Pair.create(PlaybackInfo.getDummyPeriodForEmptyTimeline(), 0L);
        }
        Pair<Object, Long> periodPositionUs = timeline.getPeriodPositionUs(this.f59439l, this.f59440m, timeline.getFirstWindowIndex(this.N), -9223372036854775807L);
        z.b bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange = this.f59447t.resolveMediaPeriodIdForAdsAfterPeriodPositionChange(timeline, periodPositionUs.first, 0L);
        long jLongValue = ((Long) periodPositionUs.second).longValue();
        if (bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.isAd()) {
            timeline.getPeriodByUid(bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.f60800a, this.f59440m);
            jLongValue = bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.f60802c == this.f59440m.getFirstAdIndexToPlay(bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.f60801b) ? this.f59440m.getAdResumePositionUs() : 0L;
        }
        return Pair.create(bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange, Long.valueOf(jLongValue));
    }

    private static boolean z0(d dVar, Timeline timeline, Timeline timeline2, int i10, boolean z10, Timeline.Window window, Timeline.Period period) {
        Object obj = dVar.f59466e;
        if (obj == null) {
            Pair pairC0 = C0(timeline, new h(dVar.f59463a.getTimeline(), dVar.f59463a.getMediaItemIndex(), dVar.f59463a.getPositionMs() == Long.MIN_VALUE ? -9223372036854775807L : Util.msToUs(dVar.f59463a.getPositionMs())), false, i10, z10, window, period);
            if (pairC0 == null) {
                return false;
            }
            dVar.setResolvedPosition(timeline.getIndexOfPeriod(pairC0.first), ((Long) pairC0.second).longValue(), pairC0.first);
            if (dVar.f59463a.getPositionMs() == Long.MIN_VALUE) {
                y0(timeline, dVar, window, period);
            }
            return true;
        }
        int indexOfPeriod = timeline.getIndexOfPeriod(obj);
        if (indexOfPeriod == -1) {
            return false;
        }
        if (dVar.f59463a.getPositionMs() == Long.MIN_VALUE) {
            y0(timeline, dVar, window, period);
            return true;
        }
        dVar.f59464b = indexOfPeriod;
        timeline2.getPeriodByUid(dVar.f59466e, period);
        if (period.f57653f && timeline2.getWindow(period.f57650c, window).f57678n == timeline2.getIndexOfPeriod(dVar.f59466e)) {
            Pair<Object, Long> periodPositionUs = timeline.getPeriodPositionUs(window, period, timeline.getPeriodByUid(dVar.f59466e, period).f57650c, dVar.f59465c + period.getPositionInWindowUs());
            dVar.setResolvedPosition(timeline.getIndexOfPeriod(periodPositionUs.first), ((Long) periodPositionUs.second).longValue(), periodPositionUs.first);
        }
        return true;
    }

    private synchronized void z1(com.google.common.base.k kVar, long j10) {
        long jElapsedRealtime = this.f59445r.elapsedRealtime() + j10;
        boolean z10 = false;
        while (!((Boolean) kVar.get()).booleanValue() && j10 > 0) {
            try {
                this.f59445r.onThreadBlocked();
                wait(j10);
            } catch (InterruptedException unused) {
                z10 = true;
            }
            j10 = jElapsedRealtime - this.f59445r.elapsedRealtime();
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public void addMediaSources(int i10, List<f4.c> list, io.bidmachine.media3.exoplayer.source.y0 y0Var) {
        this.f59436i.obtainMessage(18, i10, 0, new b(list, y0Var, -1, -9223372036854775807L, null)).sendToTarget();
    }

    @Override // io.bidmachine.media3.exoplayer.g.a
    public void executePlayerCommand(int i10) {
        this.f59436i.obtainMessage(33, i10, 0).sendToTarget();
    }

    public void experimentalSetForegroundModeTimeoutMs(long j10) {
        this.Y = j10;
    }

    public Looper getPlaybackLooper() {
        return this.f59438k;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0239  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handleMessage(android.os.Message r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 790
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.h3.handleMessage(android.os.Message):boolean");
    }

    public void moveMediaSources(int i10, int i11, int i12, io.bidmachine.media3.exoplayer.source.y0 y0Var) {
        this.f59436i.obtainMessage(19, new c(i10, i11, i12, y0Var)).sendToTarget();
    }

    @Override // io.bidmachine.media3.exoplayer.m.a
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        this.f59436i.obtainMessage(16, playbackParameters).sendToTarget();
    }

    @Override // io.bidmachine.media3.exoplayer.f4.d
    public void onPlaylistUpdateRequested() {
        this.f59436i.removeMessages(2);
        this.f59436i.sendEmptyMessage(22);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y.a
    public void onPrepared(io.bidmachine.media3.exoplayer.source.y yVar) {
        this.f59436i.obtainMessage(8, yVar).sendToTarget();
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.y.a
    public void onRendererCapabilitiesChanged(j4 j4Var) {
        this.f59436i.sendEmptyMessage(26);
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.y.a
    public void onTrackSelectionsInvalidated() {
        this.f59436i.sendEmptyMessage(10);
    }

    public void prepare() {
        this.f59436i.obtainMessage(29).sendToTarget();
    }

    public synchronized boolean release() {
        if (!this.G && this.f59438k.getThread().isAlive()) {
            this.f59436i.sendEmptyMessage(7);
            z1(new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.f3
                @Override // com.google.common.base.k
                public final Object get() {
                    return this.f59364a.T();
                }
            }, this.f59450w);
            return this.G;
        }
        return true;
    }

    public void removeMediaSources(int i10, int i11, io.bidmachine.media3.exoplayer.source.y0 y0Var) {
        this.f59436i.obtainMessage(20, i10, i11, y0Var).sendToTarget();
    }

    public void seekTo(Timeline timeline, int i10, long j10) {
        this.f59436i.obtainMessage(3, new h(timeline, i10, j10)).sendToTarget();
    }

    @Override // io.bidmachine.media3.exoplayer.h4.a
    public synchronized void sendMessage(h4 h4Var) {
        if (!this.G && this.f59438k.getThread().isAlive()) {
            this.f59436i.obtainMessage(14, h4Var).sendToTarget();
            return;
        }
        Log.w("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        h4Var.markAsProcessed(false);
    }

    public void setAudioAttributes(AudioAttributes audioAttributes, boolean z10) {
        this.f59436i.obtainMessage(31, z10 ? 1 : 0, 0, audioAttributes).sendToTarget();
    }

    public synchronized boolean setForegroundMode(boolean z10) {
        if (!this.G && this.f59438k.getThread().isAlive()) {
            if (z10) {
                this.f59436i.obtainMessage(13, 1, 0).sendToTarget();
                return true;
            }
            AtomicBoolean atomicBoolean = new AtomicBoolean();
            this.f59436i.obtainMessage(13, 0, 0, atomicBoolean).sendToTarget();
            z1(new androidx.media3.exoplayer.x1(atomicBoolean), this.Y);
            return atomicBoolean.get();
        }
        return true;
    }

    public void setMediaSources(List<f4.c> list, int i10, long j10, io.bidmachine.media3.exoplayer.source.y0 y0Var) {
        this.f59436i.obtainMessage(17, new b(list, y0Var, i10, j10, null)).sendToTarget();
    }

    public void setPauseAtEndOfWindow(boolean z10) {
        this.f59436i.obtainMessage(23, z10 ? 1 : 0, 0).sendToTarget();
    }

    public void setPlayWhenReady(boolean z10, int i10, int i11) {
        this.f59436i.obtainMessage(1, z10 ? 1 : 0, i10 | (i11 << 4)).sendToTarget();
    }

    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        this.f59436i.obtainMessage(4, playbackParameters).sendToTarget();
    }

    public void setPreloadConfiguration(ExoPlayer.c cVar) {
        this.f59436i.obtainMessage(28, cVar).sendToTarget();
    }

    public void setRepeatMode(int i10) {
        this.f59436i.obtainMessage(11, i10, 0).sendToTarget();
    }

    public void setSeekParameters(o4 o4Var) {
        this.f59436i.obtainMessage(5, o4Var).sendToTarget();
    }

    public void setShuffleModeEnabled(boolean z10) {
        this.f59436i.obtainMessage(12, z10 ? 1 : 0, 0).sendToTarget();
    }

    public void setShuffleOrder(io.bidmachine.media3.exoplayer.source.y0 y0Var) {
        this.f59436i.obtainMessage(21, y0Var).sendToTarget();
    }

    public synchronized boolean setVideoOutput(@Nullable Object obj, long j10) {
        if (!this.G && this.f59438k.getThread().isAlive()) {
            AtomicBoolean atomicBoolean = new AtomicBoolean();
            this.f59436i.obtainMessage(30, new Pair(obj, atomicBoolean)).sendToTarget();
            if (j10 == -9223372036854775807L) {
                return true;
            }
            z1(new androidx.media3.exoplayer.x1(atomicBoolean), j10);
            return atomicBoolean.get();
        }
        return true;
    }

    public void setVolume(float f10) {
        this.f59436i.obtainMessage(32, Float.valueOf(f10)).sendToTarget();
    }

    @Override // io.bidmachine.media3.exoplayer.g.a
    public void setVolumeMultiplier(float f10) {
        this.f59436i.sendEmptyMessage(34);
    }

    public void stop() {
        this.f59436i.obtainMessage(6).sendToTarget();
    }

    public void updateMediaSourcesWithMediaItems(int i10, int i11, List<MediaItem> list) {
        this.f59436i.obtainMessage(27, i10, i11, list).sendToTarget();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y.a, io.bidmachine.media3.exoplayer.source.x0.a
    public void onContinueLoadingRequested(io.bidmachine.media3.exoplayer.source.y yVar) {
        this.f59436i.obtainMessage(9, yVar).sendToTarget();
    }
}
