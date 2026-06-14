package io.odeeo.internal.d;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import androidx.media3.common.C;
import com.ironsource.C3411b4;
import io.odeeo.internal.c0.f0;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.d.f0;
import io.odeeo.internal.d.l0;
import io.odeeo.internal.d.m0;
import io.odeeo.internal.d.o;
import io.odeeo.internal.d.q;
import io.odeeo.internal.d.y0;
import io.odeeo.internal.s0.o;
import io.odeeo.internal.w0.h1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes10.dex */
public final class p extends d {
    public boolean A;
    public t0 B;
    public io.odeeo.internal.c0.f0 C;
    public boolean D;
    public l0.b E;
    public a0 F;
    public a0 G;
    public a0 H;
    public j0 I;
    public int J;
    public int K;
    public long L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.p0.l f71151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l0.b f71152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p0[] f71153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.p0.k f71154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.odeeo.internal.s0.n f71155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q.f f71156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q f71157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.odeeo.internal.s0.o<l0.c> f71158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CopyOnWriteArraySet<o.b> f71159j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final y0.b f71160k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List<a> f71161l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f71162m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final io.odeeo.internal.c0.v f71163n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final io.odeeo.internal.e.a f71164o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Looper f71165p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final io.odeeo.internal.r0.d f71166q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f71167r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f71168s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final io.odeeo.internal.s0.d f71169t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f71170u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f71171v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f71172w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f71173x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f71174y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f71175z;

    public static final class a implements e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f71176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public y0 f71177b;

        public a(Object obj, y0 y0Var) {
            this.f71176a = obj;
            this.f71177b = y0Var;
        }

        @Override // io.odeeo.internal.d.e0
        public y0 getTimeline() {
            return this.f71177b;
        }

        @Override // io.odeeo.internal.d.e0
        public Object getUid() {
            return this.f71176a;
        }
    }

    static {
        r.registerModule("goog.exo.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public p(p0[] p0VarArr, io.odeeo.internal.p0.k kVar, io.odeeo.internal.c0.v vVar, y yVar, io.odeeo.internal.r0.d dVar, @Nullable io.odeeo.internal.e.a aVar, boolean z10, t0 t0Var, long j10, long j11, x xVar, long j12, boolean z11, io.odeeo.internal.s0.d dVar2, Looper looper, @Nullable l0 l0Var, l0.b bVar) {
        io.odeeo.internal.s0.p.i("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.16.1] [" + io.odeeo.internal.s0.g0.f74885e + C3411b4.j.f36702e);
        io.odeeo.internal.s0.a.checkState(p0VarArr.length > 0);
        this.f71153d = (p0[]) io.odeeo.internal.s0.a.checkNotNull(p0VarArr);
        this.f71154e = (io.odeeo.internal.p0.k) io.odeeo.internal.s0.a.checkNotNull(kVar);
        this.f71163n = vVar;
        this.f71166q = dVar;
        this.f71164o = aVar;
        this.f71162m = z10;
        this.B = t0Var;
        this.f71167r = j10;
        this.f71168s = j11;
        this.D = z11;
        this.f71165p = looper;
        this.f71169t = dVar2;
        this.f71170u = 0;
        final l0 l0Var2 = l0Var != null ? l0Var : this;
        this.f71158i = new io.odeeo.internal.s0.o<>(looper, dVar2, new o.b() { // from class: za.y0
            @Override // io.odeeo.internal.s0.o.b
            public final void invoke(Object obj, io.odeeo.internal.s0.l lVar) {
                ((l0.c) obj).onEvents(l0Var2, new l0.d(lVar));
            }
        });
        this.f71159j = new CopyOnWriteArraySet<>();
        this.f71161l = new ArrayList();
        this.C = new f0.a(0);
        io.odeeo.internal.p0.l lVar = new io.odeeo.internal.p0.l(new r0[p0VarArr.length], new io.odeeo.internal.p0.d[p0VarArr.length], z0.f71474b, null);
        this.f71151b = lVar;
        this.f71160k = new y0.b();
        l0.b bVarBuild = new l0.b.a().addAll(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 20, 30).addIf(29, kVar.isSetParametersSupported()).addAll(bVar).build();
        this.f71152c = bVarBuild;
        this.E = new l0.b.a().addAll(bVarBuild).add(4).add(10).build();
        a0 a0Var = a0.H;
        this.F = a0Var;
        this.G = a0Var;
        this.H = a0Var;
        this.J = -1;
        this.f71155f = dVar2.createHandler(looper, null);
        q.f fVar = new q.f() { // from class: za.z0
            @Override // io.odeeo.internal.d.q.f
            public final void onPlaybackInfoUpdate(q.e eVar) {
                this.f83636a.c(eVar);
            }
        };
        this.f71156g = fVar;
        this.I = j0.createDummy(lVar);
        if (aVar != null) {
            aVar.setPlayer(l0Var2, looper);
            addListener(aVar);
            dVar.addEventListener(new Handler(looper), aVar);
        }
        this.f71157h = new q(p0VarArr, kVar, lVar, yVar, dVar, this.f71170u, this.f71171v, aVar, t0Var, xVar, j12, z11, looper, dVar2, fVar);
    }

    public void addAudioOffloadListener(o.b bVar) {
        this.f71159j.add(bVar);
    }

    public void addEventListener(l0.c cVar) {
        this.f71158i.add(cVar);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void addListener(l0.e eVar) {
        addEventListener(eVar);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void addMediaItems(int i10, List<z> list) {
        addMediaSources(Math.min(i10, this.f71161l.size()), a(list));
    }

    public void addMediaSource(io.odeeo.internal.c0.t tVar) {
        addMediaSources(Collections.singletonList(tVar));
    }

    public void addMediaSources(List<io.odeeo.internal.c0.t> list) {
        addMediaSources(this.f71161l.size(), list);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void clearVideoSurface() {
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void clearVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder) {
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void clearVideoSurfaceView(@Nullable SurfaceView surfaceView) {
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void clearVideoTextureView(@Nullable TextureView textureView) {
    }

    public m0 createMessage(m0.b bVar) {
        return new m0(this.f71157h, bVar, this.I.f71034a, getCurrentMediaItemIndex(), this.f71169t, this.f71157h.getPlaybackLooper());
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void decreaseDeviceVolume() {
    }

    public boolean experimentalIsSleepingForOffload() {
        return this.I.f71049p;
    }

    public void experimentalSetForegroundModeTimeoutMs(long j10) {
        this.f71157h.experimentalSetForegroundModeTimeoutMs(j10);
    }

    public void experimentalSetOffloadSchedulingEnabled(boolean z10) {
        this.f71157h.experimentalSetOffloadSchedulingEnabled(z10);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public Looper getApplicationLooper() {
        return this.f71165p;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public io.odeeo.internal.f.d getAudioAttributes() {
        return io.odeeo.internal.f.d.f71665f;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public l0.b getAvailableCommands() {
        return this.E;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getBufferedPosition() {
        if (!isPlayingAd()) {
            return getContentBufferedPosition();
        }
        j0 j0Var = this.I;
        return j0Var.f71044k.equals(j0Var.f71035b) ? io.odeeo.internal.s0.g0.usToMs(this.I.f71050q) : getDuration();
    }

    public io.odeeo.internal.s0.d getClock() {
        return this.f71169t;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getContentBufferedPosition() {
        if (this.I.f71034a.isEmpty()) {
            return this.L;
        }
        j0 j0Var = this.I;
        if (j0Var.f71044k.f70667d != j0Var.f71035b.f70667d) {
            return j0Var.f71034a.getWindow(getCurrentMediaItemIndex(), this.f70933a).getDurationMs();
        }
        long j10 = j0Var.f71050q;
        if (this.I.f71044k.isAd()) {
            j0 j0Var2 = this.I;
            y0.b periodByUid = j0Var2.f71034a.getPeriodByUid(j0Var2.f71044k.f70664a, this.f71160k);
            long adGroupTimeUs = periodByUid.getAdGroupTimeUs(this.I.f71044k.f70665b);
            j10 = adGroupTimeUs == Long.MIN_VALUE ? periodByUid.f71355d : adGroupTimeUs;
        }
        j0 j0Var3 = this.I;
        return io.odeeo.internal.s0.g0.usToMs(a(j0Var3.f71034a, j0Var3.f71044k, j10));
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getContentPosition() {
        if (!isPlayingAd()) {
            return getCurrentPosition();
        }
        j0 j0Var = this.I;
        j0Var.f71034a.getPeriodByUid(j0Var.f71035b.f70664a, this.f71160k);
        j0 j0Var2 = this.I;
        return j0Var2.f71036c == -9223372036854775807L ? j0Var2.f71034a.getWindow(getCurrentMediaItemIndex(), this.f70933a).getDefaultPositionMs() : this.f71160k.getPositionInWindowMs() + io.odeeo.internal.s0.g0.usToMs(this.I.f71036c);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public int getCurrentAdGroupIndex() {
        if (isPlayingAd()) {
            return this.I.f71035b.f70665b;
        }
        return -1;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public int getCurrentAdIndexInAdGroup() {
        if (isPlayingAd()) {
            return this.I.f71035b.f70666c;
        }
        return -1;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public int getCurrentMediaItemIndex() {
        int iD = d();
        if (iD == -1) {
            return 0;
        }
        return iD;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public int getCurrentPeriodIndex() {
        if (this.I.f71034a.isEmpty()) {
            return this.K;
        }
        j0 j0Var = this.I;
        return j0Var.f71034a.getIndexOfPeriod(j0Var.f71035b.f70664a);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getCurrentPosition() {
        return io.odeeo.internal.s0.g0.usToMs(a(this.I));
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public y0 getCurrentTimeline() {
        return this.I.f71034a;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public io.odeeo.internal.c0.l0 getCurrentTrackGroups() {
        return this.I.f71041h;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public io.odeeo.internal.p0.h getCurrentTrackSelections() {
        return new io.odeeo.internal.p0.h(this.I.f71042i.f73947c);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public z0 getCurrentTracksInfo() {
        return this.I.f71042i.f73948d;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public m getDeviceInfo() {
        return m.f71090d;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public int getDeviceVolume() {
        return 0;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getDuration() {
        if (!isPlayingAd()) {
            return getContentDuration();
        }
        j0 j0Var = this.I;
        t.a aVar = j0Var.f71035b;
        j0Var.f71034a.getPeriodByUid(aVar.f70664a, this.f71160k);
        return io.odeeo.internal.s0.g0.usToMs(this.f71160k.getAdDurationUs(aVar.f70665b, aVar.f70666c));
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getMaxSeekToPreviousPosition() {
        return C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public a0 getMediaMetadata() {
        return this.F;
    }

    public boolean getPauseAtEndOfMediaItems() {
        return this.D;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public boolean getPlayWhenReady() {
        return this.I.f71045l;
    }

    public Looper getPlaybackLooper() {
        return this.f71157h.getPlaybackLooper();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public k0 getPlaybackParameters() {
        return this.I.f71047n;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public int getPlaybackState() {
        return this.I.f71038e;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public int getPlaybackSuppressionReason() {
        return this.I.f71046m;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public a0 getPlaylistMetadata() {
        return this.G;
    }

    public int getRendererCount() {
        return this.f71153d.length;
    }

    public int getRendererType(int i10) {
        return this.f71153d[i10].getTrackType();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public int getRepeatMode() {
        return this.f71170u;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getSeekBackIncrement() {
        return this.f71167r;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getSeekForwardIncrement() {
        return this.f71168s;
    }

    public t0 getSeekParameters() {
        return this.B;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public boolean getShuffleModeEnabled() {
        return this.f71171v;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getTotalBufferedDuration() {
        return io.odeeo.internal.s0.g0.usToMs(this.I.f71051r);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public io.odeeo.internal.p0.j getTrackSelectionParameters() {
        return this.f71154e.getParameters();
    }

    @Nullable
    public io.odeeo.internal.p0.k getTrackSelector() {
        return this.f71154e;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public io.odeeo.internal.t0.m getVideoSize() {
        return io.odeeo.internal.t0.m.f75232e;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public float getVolume() {
        return 1.0f;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void increaseDeviceVolume() {
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public boolean isDeviceMuted() {
        return false;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public boolean isLoading() {
        return this.I.f71040g;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public boolean isPlayingAd() {
        return this.I.f71035b.isAd();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void moveMediaItems(int i10, int i11, int i12) {
        io.odeeo.internal.s0.a.checkArgument(i10 >= 0 && i10 <= i11 && i11 <= this.f71161l.size() && i12 >= 0);
        y0 currentTimeline = getCurrentTimeline();
        this.f71172w++;
        int iMin = Math.min(i12, this.f71161l.size() - (i11 - i10));
        io.odeeo.internal.s0.g0.moveItems(this.f71161l, i10, i11, iMin);
        y0 y0VarC = c();
        j0 j0VarA = a(this.I, y0VarC, a(currentTimeline, y0VarC));
        this.f71157h.moveMediaSources(i10, i11, iMin, this.C);
        a(j0VarA, 0, 1, false, false, 5, -9223372036854775807L, -1);
    }

    public void onMetadata(io.odeeo.internal.u.a aVar) {
        this.H = this.H.buildUpon().populateFromMetadata(aVar).build();
        a0 a0VarB = b();
        if (a0VarB.equals(this.F)) {
            return;
        }
        this.F = a0VarB;
        this.f71158i.sendEvent(14, new o.a() { // from class: za.c1
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                this.f83583a.a((l0.c) obj);
            }
        });
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void prepare() {
        j0 j0Var = this.I;
        if (j0Var.f71038e != 1) {
            return;
        }
        j0 j0VarCopyWithPlaybackError = j0Var.copyWithPlaybackError(null);
        j0 j0VarCopyWithPlaybackState = j0VarCopyWithPlaybackError.copyWithPlaybackState(j0VarCopyWithPlaybackError.f71034a.isEmpty() ? 4 : 2);
        this.f71172w++;
        this.f71157h.prepare();
        a(j0VarCopyWithPlaybackState, 1, 1, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void release() {
        io.odeeo.internal.s0.p.i("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.16.1] [" + io.odeeo.internal.s0.g0.f74885e + "] [" + r.registeredModules() + C3411b4.j.f36702e);
        if (!this.f71157h.release()) {
            this.f71158i.sendEvent(10, new o.a() { // from class: za.e1
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    ((l0.c) obj).onPlayerError(io.odeeo.internal.d.n.createForUnexpected(new io.odeeo.internal.d.s(1), 1003));
                }
            });
        }
        this.f71158i.release();
        this.f71155f.removeCallbacksAndMessages(null);
        io.odeeo.internal.e.a aVar = this.f71164o;
        if (aVar != null) {
            this.f71166q.removeEventListener(aVar);
        }
        j0 j0VarCopyWithPlaybackState = this.I.copyWithPlaybackState(1);
        this.I = j0VarCopyWithPlaybackState;
        j0 j0VarCopyWithLoadingMediaPeriodId = j0VarCopyWithPlaybackState.copyWithLoadingMediaPeriodId(j0VarCopyWithPlaybackState.f71035b);
        this.I = j0VarCopyWithLoadingMediaPeriodId;
        j0VarCopyWithLoadingMediaPeriodId.f71050q = j0VarCopyWithLoadingMediaPeriodId.f71052s;
        this.I.f71051r = 0L;
    }

    public void removeAudioOffloadListener(o.b bVar) {
        this.f71159j.remove(bVar);
    }

    public void removeEventListener(l0.c cVar) {
        this.f71158i.remove(cVar);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void removeListener(l0.e eVar) {
        removeEventListener(eVar);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void removeMediaItems(int i10, int i11) {
        j0 j0VarA = a(i10, Math.min(i11, this.f71161l.size()));
        a(j0VarA, 0, 1, false, !j0VarA.f71035b.f70664a.equals(this.I.f71035b.f70664a), 4, a(j0VarA), -1);
    }

    @Deprecated
    public void retry() {
        prepare();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void seekTo(int i10, long j10) {
        y0 y0Var = this.I.f71034a;
        if (i10 < 0 || (!y0Var.isEmpty() && i10 >= y0Var.getWindowCount())) {
            throw new w(y0Var, i10, j10);
        }
        this.f71172w++;
        if (isPlayingAd()) {
            io.odeeo.internal.s0.p.w("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            q.e eVar = new q.e(this.I);
            eVar.incrementPendingOperationAcks(1);
            this.f71156g.onPlaybackInfoUpdate(eVar);
            return;
        }
        int i11 = getPlaybackState() != 1 ? 2 : 1;
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        j0 j0VarA = a(this.I.copyWithPlaybackState(i11), y0Var, a(y0Var, i10, j10));
        this.f71157h.seekTo(y0Var, i10, io.odeeo.internal.s0.g0.msToUs(j10));
        a(j0VarA, 0, 1, true, true, 1, a(j0VarA), currentMediaItemIndex);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setDeviceMuted(boolean z10) {
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setDeviceVolume(int i10) {
    }

    public void setForegroundMode(boolean z10) {
        if (this.A != z10) {
            this.A = z10;
            if (this.f71157h.setForegroundMode(z10)) {
                return;
            }
            stop(false, n.createForUnexpected(new s(2), 1003));
        }
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setMediaItems(List<z> list, boolean z10) {
        setMediaSources(a(list), z10);
    }

    public void setMediaSource(io.odeeo.internal.c0.t tVar) {
        setMediaSources(Collections.singletonList(tVar));
    }

    public void setMediaSources(List<io.odeeo.internal.c0.t> list) {
        setMediaSources(list, true);
    }

    public void setPauseAtEndOfMediaItems(boolean z10) {
        if (this.D == z10) {
            return;
        }
        this.D = z10;
        this.f71157h.setPauseAtEndOfWindow(z10);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setPlayWhenReady(boolean z10) {
        setPlayWhenReady(z10, 0, 1);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setPlaybackParameters(k0 k0Var) {
        if (k0Var == null) {
            k0Var = k0.f71059d;
        }
        if (this.I.f71047n.equals(k0Var)) {
            return;
        }
        j0 j0VarCopyWithPlaybackParameters = this.I.copyWithPlaybackParameters(k0Var);
        this.f71172w++;
        this.f71157h.setPlaybackParameters(k0Var);
        a(j0VarCopyWithPlaybackParameters, 0, 1, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setPlaylistMetadata(a0 a0Var) {
        io.odeeo.internal.s0.a.checkNotNull(a0Var);
        if (a0Var.equals(this.G)) {
            return;
        }
        this.G = a0Var;
        this.f71158i.sendEvent(15, new o.a() { // from class: za.f1
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                this.f83588a.c((l0.c) obj);
            }
        });
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setRepeatMode(final int i10) {
        if (this.f71170u != i10) {
            this.f71170u = i10;
            this.f71157h.setRepeatMode(i10);
            this.f71158i.queueEvent(8, new o.a() { // from class: za.d1
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    ((l0.c) obj).onRepeatModeChanged(i10);
                }
            });
            e();
            this.f71158i.flushEvents();
        }
    }

    public void setSeekParameters(@Nullable t0 t0Var) {
        if (t0Var == null) {
            t0Var = t0.f71293g;
        }
        if (this.B.equals(t0Var)) {
            return;
        }
        this.B = t0Var;
        this.f71157h.setSeekParameters(t0Var);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setShuffleModeEnabled(final boolean z10) {
        if (this.f71171v != z10) {
            this.f71171v = z10;
            this.f71157h.setShuffleModeEnabled(z10);
            this.f71158i.queueEvent(9, new o.a() { // from class: za.k0
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    ((l0.c) obj).onShuffleModeEnabledChanged(z10);
                }
            });
            e();
            this.f71158i.flushEvents();
        }
    }

    public void setShuffleOrder(io.odeeo.internal.c0.f0 f0Var) {
        y0 y0VarC = c();
        j0 j0VarA = a(this.I, y0VarC, a(y0VarC, getCurrentMediaItemIndex(), getCurrentPosition()));
        this.f71172w++;
        this.C = f0Var;
        this.f71157h.setShuffleOrder(f0Var);
        a(j0VarA, 0, 1, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setTrackSelectionParameters(final io.odeeo.internal.p0.j jVar) {
        if (!this.f71154e.isSetParametersSupported() || jVar.equals(this.f71154e.getParameters())) {
            return;
        }
        this.f71154e.setParameters(jVar);
        this.f71158i.queueEvent(19, new o.a() { // from class: za.v0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((l0.c) obj).onTrackSelectionParametersChanged(jVar);
            }
        });
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setVideoSurface(@Nullable Surface surface) {
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder) {
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setVideoSurfaceView(@Nullable SurfaceView surfaceView) {
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setVideoTextureView(@Nullable TextureView textureView) {
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setVolume(float f10) {
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void stop() {
        stop(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(final q.e eVar) {
        this.f71155f.post(new Runnable() { // from class: za.a1
            @Override // java.lang.Runnable
            public final void run() {
                this.f83573a.b(eVar);
            }
        });
    }

    public void addMediaSource(int i10, io.odeeo.internal.c0.t tVar) {
        addMediaSources(i10, Collections.singletonList(tVar));
    }

    public void addMediaSources(int i10, List<io.odeeo.internal.c0.t> list) {
        io.odeeo.internal.s0.a.checkArgument(i10 >= 0);
        y0 currentTimeline = getCurrentTimeline();
        this.f71172w++;
        List<f0.c> listA = a(i10, list);
        y0 y0VarC = c();
        j0 j0VarA = a(this.I, y0VarC, a(currentTimeline, y0VarC));
        this.f71157h.addMediaSources(i10, listA, this.C);
        a(j0VarA, 0, 1, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void clearVideoSurface(@Nullable Surface surface) {
    }

    public final int d() {
        if (this.I.f71034a.isEmpty()) {
            return this.J;
        }
        j0 j0Var = this.I;
        return j0Var.f71034a.getPeriodByUid(j0Var.f71035b.f70664a, this.f71160k).f71354c;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public h1<io.odeeo.internal.f0.a> getCurrentCues() {
        return h1.of();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    @Nullable
    public n getPlayerError() {
        return this.I.f71039f;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setMediaItems(List<z> list, int i10, long j10) {
        setMediaSources(a(list), i10, j10);
    }

    public void setMediaSource(io.odeeo.internal.c0.t tVar, long j10) {
        setMediaSources(Collections.singletonList(tVar), 0, j10);
    }

    public void setMediaSources(List<io.odeeo.internal.c0.t> list, boolean z10) {
        a(list, -1, -9223372036854775807L, z10);
    }

    public void setPlayWhenReady(boolean z10, int i10, int i11) {
        j0 j0Var = this.I;
        if (j0Var.f71045l == z10 && j0Var.f71046m == i10) {
            return;
        }
        this.f71172w++;
        j0 j0VarCopyWithPlayWhenReady = j0Var.copyWithPlayWhenReady(z10, i10);
        this.f71157h.setPlayWhenReady(z10, i10);
        a(j0VarCopyWithPlayWhenReady, 0, i11, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    @Deprecated
    public void stop(boolean z10) {
        stop(z10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(l0.c cVar) {
        cVar.onPlaylistMetadataChanged(this.G);
    }

    public final void e() {
        l0.b bVar = this.E;
        l0.b bVarA = a(this.f71152c);
        this.E = bVarA;
        if (bVarA.equals(bVar)) {
            return;
        }
        this.f71158i.queueEvent(13, new o.a() { // from class: za.b1
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                this.f83578a.d((l0.c) obj);
            }
        });
    }

    public void setMediaSources(List<io.odeeo.internal.c0.t> list, int i10, long j10) {
        a(list, i10, j10, false);
    }

    public void stop(boolean z10, @Nullable n nVar) {
        j0 j0VarCopyWithLoadingMediaPeriodId;
        if (z10) {
            j0VarCopyWithLoadingMediaPeriodId = a(0, this.f71161l.size()).copyWithPlaybackError(null);
        } else {
            j0 j0Var = this.I;
            j0VarCopyWithLoadingMediaPeriodId = j0Var.copyWithLoadingMediaPeriodId(j0Var.f71035b);
            j0VarCopyWithLoadingMediaPeriodId.f71050q = j0VarCopyWithLoadingMediaPeriodId.f71052s;
            j0VarCopyWithLoadingMediaPeriodId.f71051r = 0L;
        }
        j0 j0VarCopyWithPlaybackState = j0VarCopyWithLoadingMediaPeriodId.copyWithPlaybackState(1);
        if (nVar != null) {
            j0VarCopyWithPlaybackState = j0VarCopyWithPlaybackState.copyWithPlaybackError(nVar);
        }
        j0 j0Var2 = j0VarCopyWithPlaybackState;
        this.f71172w++;
        this.f71157h.stop();
        a(j0Var2, 0, 1, false, j0Var2.f71034a.isEmpty() && !this.I.f71034a.isEmpty(), 4, a(j0Var2), -1);
    }

    public void setMediaSource(io.odeeo.internal.c0.t tVar, boolean z10) {
        setMediaSources(Collections.singletonList(tVar), z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(l0.c cVar) {
        cVar.onMediaMetadataChanged(this.F);
    }

    public static /* synthetic */ void d(j0 j0Var, l0.c cVar) {
        cVar.onLoadingChanged(j0Var.f71040g);
        cVar.onIsLoadingChanged(j0Var.f71040g);
    }

    public final y0 c() {
        return new n0(this.f71161l, this.C);
    }

    public static boolean c(j0 j0Var) {
        return j0Var.f71038e == 3 && j0Var.f71045l && j0Var.f71046m == 0;
    }

    public final long a(j0 j0Var) {
        if (j0Var.f71034a.isEmpty()) {
            return io.odeeo.internal.s0.g0.msToUs(this.L);
        }
        if (j0Var.f71035b.isAd()) {
            return j0Var.f71052s;
        }
        return a(j0Var.f71034a, j0Var.f71035b, j0Var.f71052s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(l0.c cVar) {
        cVar.onAvailableCommandsChanged(this.E);
    }

    public final l0.f b(long j10) {
        z zVar;
        Object obj;
        int indexOfPeriod;
        Object obj2;
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        if (this.I.f71034a.isEmpty()) {
            zVar = null;
            obj = null;
            indexOfPeriod = -1;
            obj2 = null;
        } else {
            j0 j0Var = this.I;
            Object obj3 = j0Var.f71035b.f70664a;
            j0Var.f71034a.getPeriodByUid(obj3, this.f71160k);
            indexOfPeriod = this.I.f71034a.getIndexOfPeriod(obj3);
            obj = obj3;
            obj2 = this.I.f71034a.getWindow(currentMediaItemIndex, this.f70933a).f71367a;
            zVar = this.f70933a.f71369c;
        }
        long jUsToMs = io.odeeo.internal.s0.g0.usToMs(j10);
        long jUsToMs2 = this.I.f71035b.isAd() ? io.odeeo.internal.s0.g0.usToMs(b(this.I)) : jUsToMs;
        t.a aVar = this.I.f71035b;
        return new l0.f(obj2, currentMediaItemIndex, zVar, obj, indexOfPeriod, jUsToMs, jUsToMs2, aVar.f70665b, aVar.f70666c);
    }

    @Deprecated
    public void prepare(io.odeeo.internal.c0.t tVar) {
        setMediaSource(tVar);
        prepare();
    }

    @Deprecated
    public void prepare(io.odeeo.internal.c0.t tVar, boolean z10, boolean z11) {
        setMediaSource(tVar, z10);
        prepare();
    }

    public final List<io.odeeo.internal.c0.t> a(List<z> list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            arrayList.add(this.f71163n.createMediaSource(list.get(i10)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void b(q.e eVar) {
        long j10;
        boolean z10;
        long jA;
        int i10 = this.f71172w - eVar.f71218c;
        this.f71172w = i10;
        boolean z11 = true;
        if (eVar.f71219d) {
            this.f71173x = eVar.f71220e;
            this.f71174y = true;
        }
        if (eVar.f71221f) {
            this.f71175z = eVar.f71222g;
        }
        if (i10 == 0) {
            y0 y0Var = eVar.f71217b.f71034a;
            if (!this.I.f71034a.isEmpty() && y0Var.isEmpty()) {
                this.J = -1;
                this.L = 0L;
                this.K = 0;
            }
            if (!y0Var.isEmpty()) {
                List<y0> listA = ((n0) y0Var).a();
                io.odeeo.internal.s0.a.checkState(listA.size() == this.f71161l.size());
                for (int i11 = 0; i11 < listA.size(); i11++) {
                    this.f71161l.get(i11).f71177b = listA.get(i11);
                }
            }
            if (this.f71174y) {
                if (eVar.f71217b.f71035b.equals(this.I.f71035b) && eVar.f71217b.f71037d == this.I.f71052s) {
                    z11 = false;
                }
                if (z11) {
                    if (!y0Var.isEmpty() && !eVar.f71217b.f71035b.isAd()) {
                        j0 j0Var = eVar.f71217b;
                        jA = a(y0Var, j0Var.f71035b, j0Var.f71037d);
                    } else {
                        jA = eVar.f71217b.f71037d;
                    }
                    j10 = jA;
                } else {
                    j10 = -9223372036854775807L;
                }
                z10 = z11;
            } else {
                j10 = -9223372036854775807L;
                z10 = false;
            }
            this.f71174y = false;
            a(eVar.f71217b, 1, this.f71175z, false, z10, this.f71173x, j10, -1);
        }
    }

    public static long b(j0 j0Var) {
        y0.d dVar = new y0.d();
        y0.b bVar = new y0.b();
        j0Var.f71034a.getPeriodByUid(j0Var.f71035b.f70664a, bVar);
        if (j0Var.f71036c == -9223372036854775807L) {
            return j0Var.f71034a.getWindow(bVar.f71354c, dVar).getDefaultPositionUs();
        }
        return bVar.getPositionInWindowUs() + j0Var.f71036c;
    }

    public final void b(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            this.f71161l.remove(i12);
        }
        this.C = this.C.cloneAndRemove(i10, i11);
    }

    public final a0 b() {
        z currentMediaItem = getCurrentMediaItem();
        if (currentMediaItem == null) {
            return this.H;
        }
        return this.H.buildUpon().populate(currentMediaItem.f71390e).build();
    }

    public final void a(final j0 j0Var, final int i10, final int i11, boolean z10, boolean z11, final int i12, long j10, int i13) {
        j0 j0Var2 = this.I;
        this.I = j0Var;
        Pair<Boolean, Integer> pairA = a(j0Var, j0Var2, z11, i12, !j0Var2.f71034a.equals(j0Var.f71034a));
        boolean zBooleanValue = ((Boolean) pairA.first).booleanValue();
        final int iIntValue = ((Integer) pairA.second).intValue();
        a0 a0VarB = this.F;
        final z zVar = null;
        if (zBooleanValue) {
            if (!j0Var.f71034a.isEmpty()) {
                zVar = j0Var.f71034a.getWindow(j0Var.f71034a.getPeriodByUid(j0Var.f71035b.f70664a, this.f71160k).f71354c, this.f70933a).f71369c;
            }
            this.H = a0.H;
        }
        if (zBooleanValue || !j0Var2.f71043j.equals(j0Var.f71043j)) {
            this.H = this.H.buildUpon().populateFromMetadata(j0Var.f71043j).build();
            a0VarB = b();
        }
        boolean zEquals = a0VarB.equals(this.F);
        this.F = a0VarB;
        if (!j0Var2.f71034a.equals(j0Var.f71034a)) {
            this.f71158i.queueEvent(0, new o.a() { // from class: za.g1
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    l0.c cVar = (l0.c) obj;
                    cVar.onTimelineChanged(j0Var.f71034a, i10);
                }
            });
        }
        if (z11) {
            final l0.f fVarA = a(i12, j0Var2, i13);
            final l0.f fVarB = b(j10);
            this.f71158i.queueEvent(11, new o.a() { // from class: za.o0
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    io.odeeo.internal.d.p.a(i12, fVarA, fVarB, (l0.c) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f71158i.queueEvent(1, new o.a() { // from class: za.p0
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    ((l0.c) obj).onMediaItemTransition(zVar, iIntValue);
                }
            });
        }
        if (j0Var2.f71039f != j0Var.f71039f) {
            this.f71158i.queueEvent(10, new o.a() { // from class: za.q0
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    ((l0.c) obj).onPlayerErrorChanged(j0Var.f71039f);
                }
            });
            if (j0Var.f71039f != null) {
                this.f71158i.queueEvent(10, new o.a() { // from class: za.r0
                    @Override // io.odeeo.internal.s0.o.a
                    public final void invoke(Object obj) {
                        ((l0.c) obj).onPlayerError(j0Var.f71039f);
                    }
                });
            }
        }
        io.odeeo.internal.p0.l lVar = j0Var2.f71042i;
        io.odeeo.internal.p0.l lVar2 = j0Var.f71042i;
        if (lVar != lVar2) {
            this.f71154e.onSelectionActivated(lVar2.f73949e);
            final io.odeeo.internal.p0.h hVar = new io.odeeo.internal.p0.h(j0Var.f71042i.f73947c);
            this.f71158i.queueEvent(2, new o.a() { // from class: za.s0
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    l0.c cVar = (l0.c) obj;
                    cVar.onTracksChanged(j0Var.f71041h, hVar);
                }
            });
            this.f71158i.queueEvent(2, new o.a() { // from class: za.t0
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    ((l0.c) obj).onTracksInfoChanged(j0Var.f71042i.f73948d);
                }
            });
        }
        if (!zEquals) {
            final a0 a0Var = this.F;
            this.f71158i.queueEvent(14, new o.a() { // from class: za.u0
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    ((l0.c) obj).onMediaMetadataChanged(a0Var);
                }
            });
        }
        if (j0Var2.f71040g != j0Var.f71040g) {
            this.f71158i.queueEvent(3, new o.a() { // from class: za.w0
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    io.odeeo.internal.d.p.d(j0Var, (l0.c) obj);
                }
            });
        }
        if (j0Var2.f71038e != j0Var.f71038e || j0Var2.f71045l != j0Var.f71045l) {
            this.f71158i.queueEvent(-1, new o.a() { // from class: za.x0
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    io.odeeo.internal.d.j0 j0Var3 = j0Var;
                    ((l0.c) obj).onPlayerStateChanged(j0Var3.f71045l, j0Var3.f71038e);
                }
            });
        }
        if (j0Var2.f71038e != j0Var.f71038e) {
            this.f71158i.queueEvent(4, new o.a() { // from class: za.h1
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    ((l0.c) obj).onPlaybackStateChanged(j0Var.f71038e);
                }
            });
        }
        if (j0Var2.f71045l != j0Var.f71045l) {
            this.f71158i.queueEvent(5, new o.a() { // from class: za.i1
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    l0.c cVar = (l0.c) obj;
                    cVar.onPlayWhenReadyChanged(j0Var.f71045l, i11);
                }
            });
        }
        if (j0Var2.f71046m != j0Var.f71046m) {
            this.f71158i.queueEvent(6, new o.a() { // from class: za.j1
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    ((l0.c) obj).onPlaybackSuppressionReasonChanged(j0Var.f71046m);
                }
            });
        }
        if (c(j0Var2) != c(j0Var)) {
            this.f71158i.queueEvent(7, new o.a() { // from class: za.l0
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    ((l0.c) obj).onIsPlayingChanged(io.odeeo.internal.d.p.c(j0Var));
                }
            });
        }
        if (!j0Var2.f71047n.equals(j0Var.f71047n)) {
            this.f71158i.queueEvent(12, new o.a() { // from class: za.m0
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    ((l0.c) obj).onPlaybackParametersChanged(j0Var.f71047n);
                }
            });
        }
        if (z10) {
            this.f71158i.queueEvent(-1, new o.a() { // from class: za.n0
                @Override // io.odeeo.internal.s0.o.a
                public final void invoke(Object obj) {
                    ((l0.c) obj).onSeekProcessed();
                }
            });
        }
        e();
        this.f71158i.flushEvents();
        if (j0Var2.f71048o != j0Var.f71048o) {
            Iterator<o.b> it = this.f71159j.iterator();
            while (it.hasNext()) {
                it.next().onExperimentalOffloadSchedulingEnabledChanged(j0Var.f71048o);
            }
        }
        if (j0Var2.f71049p != j0Var.f71049p) {
            Iterator<o.b> it2 = this.f71159j.iterator();
            while (it2.hasNext()) {
                it2.next().onExperimentalSleepingForOffloadChanged(j0Var.f71049p);
            }
        }
    }

    public static /* synthetic */ void a(int i10, l0.f fVar, l0.f fVar2, l0.c cVar) {
        cVar.onPositionDiscontinuity(i10);
        cVar.onPositionDiscontinuity(fVar, fVar2, i10);
    }

    public final l0.f a(int i10, j0 j0Var, int i11) {
        int i12;
        Object obj;
        z zVar;
        Object obj2;
        int i13;
        long jB;
        long adDurationUs;
        long jB2;
        long j10;
        y0.b bVar = new y0.b();
        if (j0Var.f71034a.isEmpty()) {
            i12 = i11;
            obj = null;
            zVar = null;
            obj2 = null;
            i13 = -1;
        } else {
            Object obj3 = j0Var.f71035b.f70664a;
            j0Var.f71034a.getPeriodByUid(obj3, bVar);
            int i14 = bVar.f71354c;
            int indexOfPeriod = j0Var.f71034a.getIndexOfPeriod(obj3);
            Object obj4 = j0Var.f71034a.getWindow(i14, this.f70933a).f71367a;
            zVar = this.f70933a.f71369c;
            obj2 = obj3;
            i13 = indexOfPeriod;
            obj = obj4;
            i12 = i14;
        }
        if (i10 == 0) {
            jB = bVar.f71356e + bVar.f71355d;
            if (j0Var.f71035b.isAd()) {
                t.a aVar = j0Var.f71035b;
                adDurationUs = bVar.getAdDurationUs(aVar.f70665b, aVar.f70666c);
                jB2 = b(j0Var);
                long j11 = jB2;
                j10 = adDurationUs;
                jB = j11;
            } else {
                if (j0Var.f71035b.f70668e != -1 && this.I.f71035b.isAd()) {
                    jB = b(this.I);
                }
                j10 = jB;
            }
        } else if (j0Var.f71035b.isAd()) {
            adDurationUs = j0Var.f71052s;
            jB2 = b(j0Var);
            long j112 = jB2;
            j10 = adDurationUs;
            jB = j112;
        } else {
            jB = bVar.f71356e + j0Var.f71052s;
            j10 = jB;
        }
        long jUsToMs = io.odeeo.internal.s0.g0.usToMs(j10);
        long jUsToMs2 = io.odeeo.internal.s0.g0.usToMs(jB);
        t.a aVar2 = j0Var.f71035b;
        return new l0.f(obj, i12, zVar, obj2, i13, jUsToMs, jUsToMs2, aVar2.f70665b, aVar2.f70666c);
    }

    public final Pair<Boolean, Integer> a(j0 j0Var, j0 j0Var2, boolean z10, int i10, boolean z11) {
        y0 y0Var = j0Var2.f71034a;
        y0 y0Var2 = j0Var.f71034a;
        if (y0Var2.isEmpty() && y0Var.isEmpty()) {
            return new Pair<>(Boolean.FALSE, -1);
        }
        int i11 = 3;
        if (y0Var2.isEmpty() != y0Var.isEmpty()) {
            return new Pair<>(Boolean.TRUE, 3);
        }
        if (y0Var.getWindow(y0Var.getPeriodByUid(j0Var2.f71035b.f70664a, this.f71160k).f71354c, this.f70933a).f71367a.equals(y0Var2.getWindow(y0Var2.getPeriodByUid(j0Var.f71035b.f70664a, this.f71160k).f71354c, this.f70933a).f71367a)) {
            if (z10 && i10 == 0 && j0Var2.f71035b.f70667d < j0Var.f71035b.f70667d) {
                return new Pair<>(Boolean.TRUE, 0);
            }
            return new Pair<>(Boolean.FALSE, -1);
        }
        if (z10 && i10 == 0) {
            i11 = 1;
        } else if (z10 && i10 == 1) {
            i11 = 2;
        } else if (!z11) {
            throw new IllegalStateException();
        }
        return new Pair<>(Boolean.TRUE, Integer.valueOf(i11));
    }

    public final void a(List<io.odeeo.internal.c0.t> list, int i10, long j10, boolean z10) {
        int firstWindowIndex;
        long j11;
        int iD = d();
        long currentPosition = getCurrentPosition();
        this.f71172w++;
        if (!this.f71161l.isEmpty()) {
            b(0, this.f71161l.size());
        }
        List<f0.c> listA = a(0, list);
        y0 y0VarC = c();
        if (!y0VarC.isEmpty() && i10 >= y0VarC.getWindowCount()) {
            throw new w(y0VarC, i10, j10);
        }
        if (z10) {
            j11 = -9223372036854775807L;
            firstWindowIndex = y0VarC.getFirstWindowIndex(this.f71171v);
        } else if (i10 == -1) {
            firstWindowIndex = iD;
            j11 = currentPosition;
        } else {
            firstWindowIndex = i10;
            j11 = j10;
        }
        j0 j0VarA = a(this.I, y0VarC, a(y0VarC, firstWindowIndex, j11));
        int i11 = j0VarA.f71038e;
        if (firstWindowIndex != -1 && i11 != 1) {
            i11 = (y0VarC.isEmpty() || firstWindowIndex >= y0VarC.getWindowCount()) ? 4 : 2;
        }
        j0 j0VarCopyWithPlaybackState = j0VarA.copyWithPlaybackState(i11);
        this.f71157h.setMediaSources(listA, firstWindowIndex, io.odeeo.internal.s0.g0.msToUs(j11), this.C);
        a(j0VarCopyWithPlaybackState, 0, 1, false, (this.I.f71035b.f70664a.equals(j0VarCopyWithPlaybackState.f71035b.f70664a) || this.I.f71034a.isEmpty()) ? false : true, 4, a(j0VarCopyWithPlaybackState), -1);
    }

    public final List<f0.c> a(int i10, List<io.odeeo.internal.c0.t> list) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            f0.c cVar = new f0.c(list.get(i11), this.f71162m);
            arrayList.add(cVar);
            this.f71161l.add(i11 + i10, new a(cVar.f70980b, cVar.f70979a.getTimeline()));
        }
        this.C = this.C.cloneAndInsert(i10, arrayList.size());
        return arrayList;
    }

    public final j0 a(int i10, int i11) {
        io.odeeo.internal.s0.a.checkArgument(i10 >= 0 && i11 >= i10 && i11 <= this.f71161l.size());
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        y0 currentTimeline = getCurrentTimeline();
        int size = this.f71161l.size();
        this.f71172w++;
        b(i10, i11);
        y0 y0VarC = c();
        j0 j0VarA = a(this.I, y0VarC, a(currentTimeline, y0VarC));
        int i12 = j0VarA.f71038e;
        if (i12 != 1 && i12 != 4 && i10 < i11 && i11 == size && currentMediaItemIndex >= j0VarA.f71034a.getWindowCount()) {
            j0VarA = j0VarA.copyWithPlaybackState(4);
        }
        this.f71157h.removeMediaSources(i10, i11, this.C);
        return j0VarA;
    }

    public final j0 a(j0 j0Var, y0 y0Var, @Nullable Pair<Object, Long> pair) {
        t.a aVar;
        io.odeeo.internal.p0.l lVar;
        j0 j0VarCopyWithNewPosition;
        long adDurationUs;
        io.odeeo.internal.s0.a.checkArgument(y0Var.isEmpty() || pair != null);
        y0 y0Var2 = j0Var.f71034a;
        j0 j0VarCopyWithTimeline = j0Var.copyWithTimeline(y0Var);
        if (y0Var.isEmpty()) {
            t.a dummyPeriodForEmptyTimeline = j0.getDummyPeriodForEmptyTimeline();
            long jMsToUs = io.odeeo.internal.s0.g0.msToUs(this.L);
            j0 j0VarCopyWithLoadingMediaPeriodId = j0VarCopyWithTimeline.copyWithNewPosition(dummyPeriodForEmptyTimeline, jMsToUs, jMsToUs, jMsToUs, 0L, io.odeeo.internal.c0.l0.f70616d, this.f71151b, h1.of()).copyWithLoadingMediaPeriodId(dummyPeriodForEmptyTimeline);
            j0VarCopyWithLoadingMediaPeriodId.f71050q = j0VarCopyWithLoadingMediaPeriodId.f71052s;
            return j0VarCopyWithLoadingMediaPeriodId;
        }
        Object obj = j0VarCopyWithTimeline.f71035b.f70664a;
        boolean zEquals = obj.equals(((Pair) io.odeeo.internal.s0.g0.castNonNull(pair)).first);
        t.a aVar2 = !zEquals ? new t.a(pair.first) : j0VarCopyWithTimeline.f71035b;
        long jLongValue = ((Long) pair.second).longValue();
        long jMsToUs2 = io.odeeo.internal.s0.g0.msToUs(getContentPosition());
        if (!y0Var2.isEmpty()) {
            jMsToUs2 -= y0Var2.getPeriodByUid(obj, this.f71160k).getPositionInWindowUs();
        }
        if (!zEquals || jLongValue < jMsToUs2) {
            io.odeeo.internal.s0.a.checkState(!aVar2.isAd());
            io.odeeo.internal.c0.l0 l0Var = !zEquals ? io.odeeo.internal.c0.l0.f70616d : j0VarCopyWithTimeline.f71041h;
            if (zEquals) {
                aVar = aVar2;
                lVar = j0VarCopyWithTimeline.f71042i;
            } else {
                aVar = aVar2;
                lVar = this.f71151b;
            }
            j0 j0VarCopyWithLoadingMediaPeriodId2 = j0VarCopyWithTimeline.copyWithNewPosition(aVar, jLongValue, jLongValue, jLongValue, 0L, l0Var, lVar, !zEquals ? h1.of() : j0VarCopyWithTimeline.f71043j).copyWithLoadingMediaPeriodId(aVar);
            j0VarCopyWithLoadingMediaPeriodId2.f71050q = jLongValue;
            return j0VarCopyWithLoadingMediaPeriodId2;
        }
        if (jLongValue == jMsToUs2) {
            int indexOfPeriod = y0Var.getIndexOfPeriod(j0VarCopyWithTimeline.f71044k.f70664a);
            if (indexOfPeriod != -1 && y0Var.getPeriod(indexOfPeriod, this.f71160k).f71354c == y0Var.getPeriodByUid(aVar2.f70664a, this.f71160k).f71354c) {
                return j0VarCopyWithTimeline;
            }
            y0Var.getPeriodByUid(aVar2.f70664a, this.f71160k);
            if (aVar2.isAd()) {
                adDurationUs = this.f71160k.getAdDurationUs(aVar2.f70665b, aVar2.f70666c);
            } else {
                adDurationUs = this.f71160k.f71355d;
            }
            j0VarCopyWithNewPosition = j0VarCopyWithTimeline.copyWithNewPosition(aVar2, j0VarCopyWithTimeline.f71052s, j0VarCopyWithTimeline.f71052s, j0VarCopyWithTimeline.f71037d, adDurationUs - j0VarCopyWithTimeline.f71052s, j0VarCopyWithTimeline.f71041h, j0VarCopyWithTimeline.f71042i, j0VarCopyWithTimeline.f71043j).copyWithLoadingMediaPeriodId(aVar2);
            j0VarCopyWithNewPosition.f71050q = adDurationUs;
        } else {
            io.odeeo.internal.s0.a.checkState(!aVar2.isAd());
            long jMax = Math.max(0L, j0VarCopyWithTimeline.f71051r - (jLongValue - jMsToUs2));
            long j10 = j0VarCopyWithTimeline.f71050q;
            if (j0VarCopyWithTimeline.f71044k.equals(j0VarCopyWithTimeline.f71035b)) {
                j10 = jLongValue + jMax;
            }
            j0VarCopyWithNewPosition = j0VarCopyWithTimeline.copyWithNewPosition(aVar2, jLongValue, jLongValue, jLongValue, jMax, j0VarCopyWithTimeline.f71041h, j0VarCopyWithTimeline.f71042i, j0VarCopyWithTimeline.f71043j);
            j0VarCopyWithNewPosition.f71050q = j10;
        }
        return j0VarCopyWithNewPosition;
    }

    @Nullable
    public final Pair<Object, Long> a(y0 y0Var, y0 y0Var2) {
        long contentPosition = getContentPosition();
        if (!y0Var.isEmpty() && !y0Var2.isEmpty()) {
            Pair<Object, Long> periodPosition = y0Var.getPeriodPosition(this.f70933a, this.f71160k, getCurrentMediaItemIndex(), io.odeeo.internal.s0.g0.msToUs(contentPosition));
            Object obj = ((Pair) io.odeeo.internal.s0.g0.castNonNull(periodPosition)).first;
            if (y0Var2.getIndexOfPeriod(obj) != -1) {
                return periodPosition;
            }
            Object objA = q.a(this.f70933a, this.f71160k, this.f71170u, this.f71171v, obj, y0Var, y0Var2);
            if (objA != null) {
                y0Var2.getPeriodByUid(objA, this.f71160k);
                int i10 = this.f71160k.f71354c;
                return a(y0Var2, i10, y0Var2.getWindow(i10, this.f70933a).getDefaultPositionMs());
            }
            return a(y0Var2, -1, -9223372036854775807L);
        }
        boolean z10 = !y0Var.isEmpty() && y0Var2.isEmpty();
        int iD = z10 ? -1 : d();
        if (z10) {
            contentPosition = -9223372036854775807L;
        }
        return a(y0Var2, iD, contentPosition);
    }

    @Nullable
    public final Pair<Object, Long> a(y0 y0Var, int i10, long j10) {
        if (y0Var.isEmpty()) {
            this.J = i10;
            if (j10 == -9223372036854775807L) {
                j10 = 0;
            }
            this.L = j10;
            this.K = 0;
            return null;
        }
        if (i10 == -1 || i10 >= y0Var.getWindowCount()) {
            i10 = y0Var.getFirstWindowIndex(this.f71171v);
            j10 = y0Var.getWindow(i10, this.f70933a).getDefaultPositionMs();
        }
        return y0Var.getPeriodPosition(this.f70933a, this.f71160k, i10, io.odeeo.internal.s0.g0.msToUs(j10));
    }

    public final long a(y0 y0Var, t.a aVar, long j10) {
        y0Var.getPeriodByUid(aVar.f70664a, this.f71160k);
        return j10 + this.f71160k.getPositionInWindowUs();
    }
}
