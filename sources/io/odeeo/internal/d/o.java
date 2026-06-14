package io.odeeo.internal.d;

import android.content.Context;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import com.google.android.material.color.utilities.Contrast;
import io.odeeo.internal.d.i;
import io.odeeo.internal.d.l0;
import io.odeeo.internal.d.m0;
import io.odeeo.internal.d.o;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public interface o extends l0 {

    @Deprecated
    public interface a {
        @Deprecated
        void clearAuxEffectInfo();

        @Deprecated
        io.odeeo.internal.f.d getAudioAttributes();

        @Deprecated
        int getAudioSessionId();

        @Deprecated
        boolean getSkipSilenceEnabled();

        @Deprecated
        float getVolume();

        @Deprecated
        void setAudioAttributes(io.odeeo.internal.f.d dVar, boolean z10);

        @Deprecated
        void setAudioSessionId(int i10);

        @Deprecated
        void setAuxEffectInfo(io.odeeo.internal.f.k kVar);

        @Deprecated
        void setSkipSilenceEnabled(boolean z10);

        @Deprecated
        void setVolume(float f10);
    }

    public interface b {
        default void onExperimentalOffloadSchedulingEnabledChanged(boolean z10) {
        }

        default void onExperimentalSleepingForOffloadChanged(boolean z10) {
        }
    }

    public static final class c {
        public boolean A;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f71124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public io.odeeo.internal.s0.d f71125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f71126c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public io.odeeo.internal.v0.b0<s0> f71127d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public io.odeeo.internal.v0.b0<io.odeeo.internal.c0.v> f71128e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public io.odeeo.internal.v0.b0<io.odeeo.internal.p0.k> f71129f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public io.odeeo.internal.v0.b0<y> f71130g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public io.odeeo.internal.v0.b0<io.odeeo.internal.r0.d> f71131h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public io.odeeo.internal.v0.b0<io.odeeo.internal.e.a> f71132i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Looper f71133j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Nullable
        public io.odeeo.internal.s0.z f71134k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public io.odeeo.internal.f.d f71135l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f71136m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f71137n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f71138o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f71139p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f71140q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f71141r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f71142s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public t0 f71143t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public long f71144u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public long f71145v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public x f71146w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public long f71147x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public long f71148y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public boolean f71149z;

        public c(final Context context) {
            this(context, (io.odeeo.internal.v0.b0<s0>) new io.odeeo.internal.v0.b0() { // from class: za.c0
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.a(context);
                }
            }, (io.odeeo.internal.v0.b0<io.odeeo.internal.c0.v>) new io.odeeo.internal.v0.b0() { // from class: za.d0
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.b(context);
                }
            });
        }

        public static /* synthetic */ io.odeeo.internal.c0.v b(io.odeeo.internal.c0.v vVar) {
            return vVar;
        }

        public static /* synthetic */ io.odeeo.internal.c0.v c(io.odeeo.internal.c0.v vVar) {
            return vVar;
        }

        public static /* synthetic */ io.odeeo.internal.c0.v d(io.odeeo.internal.c0.v vVar) {
            return vVar;
        }

        public static /* synthetic */ io.odeeo.internal.c0.v e(Context context) {
            return new io.odeeo.internal.c0.j(context, new io.odeeo.internal.i.f());
        }

        public static /* synthetic */ s0 f(Context context) {
            return new l(context);
        }

        public o build() {
            return a();
        }

        public c experimentalSetForegroundModeTimeoutMs(long j10) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71126c = j10;
            return this;
        }

        public c setAnalyticsCollector(final io.odeeo.internal.e.a aVar) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71132i = new io.odeeo.internal.v0.b0() { // from class: za.b0
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.b(aVar);
                }
            };
            return this;
        }

        public c setAudioAttributes(io.odeeo.internal.f.d dVar, boolean z10) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71135l = dVar;
            this.f71136m = z10;
            return this;
        }

        public c setBandwidthMeter(final io.odeeo.internal.r0.d dVar) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71131h = new io.odeeo.internal.v0.b0() { // from class: za.y
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.b(dVar);
                }
            };
            return this;
        }

        @VisibleForTesting
        public c setClock(io.odeeo.internal.s0.d dVar) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71125b = dVar;
            return this;
        }

        public c setDetachSurfaceTimeoutMs(long j10) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71148y = j10;
            return this;
        }

        public c setHandleAudioBecomingNoisy(boolean z10) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71138o = z10;
            return this;
        }

        public c setLivePlaybackSpeedControl(x xVar) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71146w = xVar;
            return this;
        }

        public c setLoadControl(final y yVar) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71130g = new io.odeeo.internal.v0.b0() { // from class: za.x
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.b(yVar);
                }
            };
            return this;
        }

        public c setLooper(Looper looper) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71133j = looper;
            return this;
        }

        public c setMediaSourceFactory(final io.odeeo.internal.c0.v vVar) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71128e = new io.odeeo.internal.v0.b0() { // from class: za.v
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.d(vVar);
                }
            };
            return this;
        }

        public c setPauseAtEndOfMediaItems(boolean z10) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71149z = z10;
            return this;
        }

        public c setPriorityTaskManager(@Nullable io.odeeo.internal.s0.z zVar) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71134k = zVar;
            return this;
        }

        public c setReleaseTimeoutMs(long j10) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71147x = j10;
            return this;
        }

        public c setRenderersFactory(final s0 s0Var) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71127d = new io.odeeo.internal.v0.b0() { // from class: za.u
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.d(s0Var);
                }
            };
            return this;
        }

        public c setSeekBackIncrementMs(@IntRange(from = 1) long j10) {
            io.odeeo.internal.s0.a.checkArgument(j10 > 0);
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71144u = j10;
            return this;
        }

        public c setSeekForwardIncrementMs(@IntRange(from = 1) long j10) {
            io.odeeo.internal.s0.a.checkArgument(j10 > 0);
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71145v = j10;
            return this;
        }

        public c setSeekParameters(t0 t0Var) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71143t = t0Var;
            return this;
        }

        public c setSkipSilenceEnabled(boolean z10) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71139p = z10;
            return this;
        }

        public c setTrackSelector(final io.odeeo.internal.p0.k kVar) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71129f = new io.odeeo.internal.v0.b0() { // from class: za.m
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.b(kVar);
                }
            };
            return this;
        }

        public c setUseLazyPreparation(boolean z10) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71142s = z10;
            return this;
        }

        public c setVideoChangeFrameRateStrategy(int i10) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71141r = i10;
            return this;
        }

        public c setVideoScalingMode(int i10) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71140q = i10;
            return this;
        }

        public c setWakeMode(int i10) {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.f71137n = i10;
            return this;
        }

        public c(final Context context, final s0 s0Var) {
            this(context, (io.odeeo.internal.v0.b0<s0>) new io.odeeo.internal.v0.b0() { // from class: za.h0
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.a(s0Var);
                }
            }, (io.odeeo.internal.v0.b0<io.odeeo.internal.c0.v>) new io.odeeo.internal.v0.b0() { // from class: za.i0
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.e(context);
                }
            });
        }

        public static /* synthetic */ io.odeeo.internal.c0.v a(io.odeeo.internal.c0.v vVar) {
            return vVar;
        }

        public static /* synthetic */ s0 b(s0 s0Var) {
            return s0Var;
        }

        public static /* synthetic */ s0 c(s0 s0Var) {
            return s0Var;
        }

        public static /* synthetic */ s0 d(s0 s0Var) {
            return s0Var;
        }

        public c(final Context context, final io.odeeo.internal.c0.v vVar) {
            this(context, (io.odeeo.internal.v0.b0<s0>) new io.odeeo.internal.v0.b0() { // from class: za.l
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.f(context);
                }
            }, (io.odeeo.internal.v0.b0<io.odeeo.internal.c0.v>) new io.odeeo.internal.v0.b0() { // from class: za.w
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.a(vVar);
                }
            });
        }

        public static /* synthetic */ s0 a(s0 s0Var) {
            return s0Var;
        }

        public static /* synthetic */ y b(y yVar) {
            return yVar;
        }

        public static /* synthetic */ io.odeeo.internal.p0.k c(Context context) {
            return new io.odeeo.internal.p0.c(context);
        }

        public c(Context context, final s0 s0Var, final io.odeeo.internal.c0.v vVar) {
            this(context, (io.odeeo.internal.v0.b0<s0>) new io.odeeo.internal.v0.b0() { // from class: za.z
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.b(s0Var);
                }
            }, (io.odeeo.internal.v0.b0<io.odeeo.internal.c0.v>) new io.odeeo.internal.v0.b0() { // from class: za.a0
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.b(vVar);
                }
            });
        }

        public static /* synthetic */ y a(y yVar) {
            return yVar;
        }

        public static /* synthetic */ io.odeeo.internal.e.a b(io.odeeo.internal.e.a aVar) {
            return aVar;
        }

        public c(Context context, final s0 s0Var, final io.odeeo.internal.c0.v vVar, final io.odeeo.internal.p0.k kVar, final y yVar, final io.odeeo.internal.r0.d dVar, final io.odeeo.internal.e.a aVar) {
            this(context, (io.odeeo.internal.v0.b0<s0>) new io.odeeo.internal.v0.b0() { // from class: za.n
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.c(s0Var);
                }
            }, (io.odeeo.internal.v0.b0<io.odeeo.internal.c0.v>) new io.odeeo.internal.v0.b0() { // from class: za.o
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.c(vVar);
                }
            }, (io.odeeo.internal.v0.b0<io.odeeo.internal.p0.k>) new io.odeeo.internal.v0.b0() { // from class: za.p
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.a(kVar);
                }
            }, (io.odeeo.internal.v0.b0<y>) new io.odeeo.internal.v0.b0() { // from class: za.q
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.a(yVar);
                }
            }, (io.odeeo.internal.v0.b0<io.odeeo.internal.r0.d>) new io.odeeo.internal.v0.b0() { // from class: za.r
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.a(dVar);
                }
            }, (io.odeeo.internal.v0.b0<io.odeeo.internal.e.a>) new io.odeeo.internal.v0.b0() { // from class: za.s
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.a(aVar);
                }
            });
        }

        public static /* synthetic */ io.odeeo.internal.e.a a(io.odeeo.internal.e.a aVar) {
            return aVar;
        }

        public static /* synthetic */ io.odeeo.internal.p0.k b(io.odeeo.internal.p0.k kVar) {
            return kVar;
        }

        public c(final Context context, io.odeeo.internal.v0.b0<s0> b0Var, io.odeeo.internal.v0.b0<io.odeeo.internal.c0.v> b0Var2) {
            this(context, b0Var, b0Var2, (io.odeeo.internal.v0.b0<io.odeeo.internal.p0.k>) new io.odeeo.internal.v0.b0() { // from class: za.e0
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return o.c.c(context);
                }
            }, (io.odeeo.internal.v0.b0<y>) new io.odeeo.internal.v0.b0() { // from class: za.f0
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return new io.odeeo.internal.d.j();
                }
            }, (io.odeeo.internal.v0.b0<io.odeeo.internal.r0.d>) new io.odeeo.internal.v0.b0() { // from class: za.g0
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return io.odeeo.internal.r0.o.getSingletonInstance(context);
                }
            }, (io.odeeo.internal.v0.b0<io.odeeo.internal.e.a>) null);
        }

        public static /* synthetic */ io.odeeo.internal.p0.k a(io.odeeo.internal.p0.k kVar) {
            return kVar;
        }

        public static /* synthetic */ io.odeeo.internal.r0.d b(io.odeeo.internal.r0.d dVar) {
            return dVar;
        }

        public c(Context context, io.odeeo.internal.v0.b0<s0> b0Var, io.odeeo.internal.v0.b0<io.odeeo.internal.c0.v> b0Var2, io.odeeo.internal.v0.b0<io.odeeo.internal.p0.k> b0Var3, io.odeeo.internal.v0.b0<y> b0Var4, io.odeeo.internal.v0.b0<io.odeeo.internal.r0.d> b0Var5, @Nullable io.odeeo.internal.v0.b0<io.odeeo.internal.e.a> b0Var6) {
            this.f71124a = context;
            this.f71127d = b0Var;
            this.f71128e = b0Var2;
            this.f71129f = b0Var3;
            this.f71130g = b0Var4;
            this.f71131h = b0Var5;
            this.f71132i = b0Var6 == null ? new io.odeeo.internal.v0.b0() { // from class: za.t
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return this.f83623a.b();
                }
            } : b0Var6;
            this.f71133j = io.odeeo.internal.s0.g0.getCurrentOrMainLooper();
            this.f71135l = io.odeeo.internal.f.d.f71665f;
            this.f71137n = 0;
            this.f71140q = 1;
            this.f71141r = 0;
            this.f71142s = true;
            this.f71143t = t0.f71293g;
            this.f71144u = 5000L;
            this.f71145v = 15000L;
            this.f71146w = new i.b().build();
            this.f71125b = io.odeeo.internal.s0.d.f74864a;
            this.f71147x = 500L;
            this.f71148y = 2000L;
        }

        public static /* synthetic */ io.odeeo.internal.r0.d a(io.odeeo.internal.r0.d dVar) {
            return dVar;
        }

        public static /* synthetic */ io.odeeo.internal.c0.v b(Context context) {
            return new io.odeeo.internal.c0.j(context, new io.odeeo.internal.i.f());
        }

        public static /* synthetic */ s0 a(Context context) {
            return new l(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ io.odeeo.internal.e.a b() {
            return new io.odeeo.internal.e.a((io.odeeo.internal.s0.d) io.odeeo.internal.s0.a.checkNotNull(this.f71125b));
        }

        public u0 a() {
            io.odeeo.internal.s0.a.checkState(!this.A);
            this.A = true;
            return new u0(this);
        }
    }

    @Deprecated
    public interface d {
        @Deprecated
        void decreaseDeviceVolume();

        @Deprecated
        m getDeviceInfo();

        @Deprecated
        int getDeviceVolume();

        @Deprecated
        void increaseDeviceVolume();

        @Deprecated
        boolean isDeviceMuted();

        @Deprecated
        void setDeviceMuted(boolean z10);

        @Deprecated
        void setDeviceVolume(int i10);
    }

    @Deprecated
    public interface e {
        @Deprecated
        List<io.odeeo.internal.f0.a> getCurrentCues();
    }

    @Deprecated
    public interface f {
        @Deprecated
        void clearCameraMotionListener(io.odeeo.internal.u0.a aVar);

        @Deprecated
        void clearVideoFrameMetadataListener(io.odeeo.internal.t0.j jVar);

        @Deprecated
        void clearVideoSurface();

        @Deprecated
        void clearVideoSurface(@Nullable Surface surface);

        @Deprecated
        void clearVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

        @Deprecated
        void clearVideoSurfaceView(@Nullable SurfaceView surfaceView);

        @Deprecated
        void clearVideoTextureView(@Nullable TextureView textureView);

        @Deprecated
        int getVideoChangeFrameRateStrategy();

        @Deprecated
        int getVideoScalingMode();

        @Deprecated
        io.odeeo.internal.t0.m getVideoSize();

        @Deprecated
        void setCameraMotionListener(io.odeeo.internal.u0.a aVar);

        @Deprecated
        void setVideoChangeFrameRateStrategy(int i10);

        @Deprecated
        void setVideoFrameMetadataListener(io.odeeo.internal.t0.j jVar);

        @Deprecated
        void setVideoScalingMode(int i10);

        @Deprecated
        void setVideoSurface(@Nullable Surface surface);

        @Deprecated
        void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

        @Deprecated
        void setVideoSurfaceView(@Nullable SurfaceView surfaceView);

        @Deprecated
        void setVideoTextureView(@Nullable TextureView textureView);
    }

    void addAnalyticsListener(io.odeeo.internal.e.b bVar);

    void addAudioOffloadListener(b bVar);

    @Deprecated
    void addListener(l0.c cVar);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void addListener(l0.e eVar);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void addMediaItem(int i10, z zVar);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void addMediaItem(z zVar);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void addMediaItems(int i10, List list);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void addMediaItems(List list);

    void addMediaSource(int i10, io.odeeo.internal.c0.t tVar);

    void addMediaSource(io.odeeo.internal.c0.t tVar);

    void addMediaSources(int i10, List<io.odeeo.internal.c0.t> list);

    void addMediaSources(List<io.odeeo.internal.c0.t> list);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ boolean canAdvertiseSession();

    void clearAuxEffectInfo();

    void clearCameraMotionListener(io.odeeo.internal.u0.a aVar);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void clearMediaItems();

    void clearVideoFrameMetadataListener(io.odeeo.internal.t0.j jVar);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void clearVideoSurface();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void clearVideoSurface(@Nullable Surface surface);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void clearVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void clearVideoSurfaceView(@Nullable SurfaceView surfaceView);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void clearVideoTextureView(@Nullable TextureView textureView);

    m0 createMessage(m0.b bVar);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void decreaseDeviceVolume();

    boolean experimentalIsSleepingForOffload();

    void experimentalSetOffloadSchedulingEnabled(boolean z10);

    io.odeeo.internal.e.a getAnalyticsCollector();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ Looper getApplicationLooper();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ io.odeeo.internal.f.d getAudioAttributes();

    @Nullable
    @Deprecated
    a getAudioComponent();

    @Nullable
    io.odeeo.internal.g.e getAudioDecoderCounters();

    @Nullable
    t getAudioFormat();

    int getAudioSessionId();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ l0.b getAvailableCommands();

    @Override // io.odeeo.internal.d.l0
    @IntRange(from = 0, to = AndroidComposeViewAccessibilityDelegateCompat.SendRecurringAccessibilityEventsIntervalMillis)
    /* synthetic */ int getBufferedPercentage();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ long getBufferedPosition();

    io.odeeo.internal.s0.d getClock();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ long getContentBufferedPosition();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ long getContentDuration();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ long getContentPosition();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ int getCurrentAdGroupIndex();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ int getCurrentAdIndexInAdGroup();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ List getCurrentCues();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ long getCurrentLiveOffset();

    @Override // io.odeeo.internal.d.l0
    @Nullable
    /* synthetic */ Object getCurrentManifest();

    @Override // io.odeeo.internal.d.l0
    @Nullable
    /* synthetic */ z getCurrentMediaItem();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ int getCurrentMediaItemIndex();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ int getCurrentPeriodIndex();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ long getCurrentPosition();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ y0 getCurrentTimeline();

    @Override // io.odeeo.internal.d.l0
    @Deprecated
    /* synthetic */ io.odeeo.internal.c0.l0 getCurrentTrackGroups();

    @Override // io.odeeo.internal.d.l0
    @Deprecated
    /* synthetic */ io.odeeo.internal.p0.h getCurrentTrackSelections();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ z0 getCurrentTracksInfo();

    @Override // io.odeeo.internal.d.l0
    @Deprecated
    /* synthetic */ int getCurrentWindowIndex();

    @Nullable
    @Deprecated
    d getDeviceComponent();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ m getDeviceInfo();

    @Override // io.odeeo.internal.d.l0
    @IntRange(from = 0)
    /* synthetic */ int getDeviceVolume();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ long getDuration();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ long getMaxSeekToPreviousPosition();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ z getMediaItemAt(int i10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ int getMediaItemCount();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ a0 getMediaMetadata();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ int getNextMediaItemIndex();

    @Override // io.odeeo.internal.d.l0
    @Deprecated
    /* synthetic */ int getNextWindowIndex();

    boolean getPauseAtEndOfMediaItems();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ boolean getPlayWhenReady();

    Looper getPlaybackLooper();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ k0 getPlaybackParameters();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ int getPlaybackState();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ int getPlaybackSuppressionReason();

    @Override // io.odeeo.internal.d.l0
    @Nullable
    n getPlayerError();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ a0 getPlaylistMetadata();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ int getPreviousMediaItemIndex();

    @Override // io.odeeo.internal.d.l0
    @Deprecated
    /* synthetic */ int getPreviousWindowIndex();

    int getRendererCount();

    int getRendererType(int i10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ int getRepeatMode();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ long getSeekBackIncrement();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ long getSeekForwardIncrement();

    t0 getSeekParameters();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ boolean getShuffleModeEnabled();

    boolean getSkipSilenceEnabled();

    @Nullable
    @Deprecated
    e getTextComponent();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ long getTotalBufferedDuration();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ io.odeeo.internal.p0.j getTrackSelectionParameters();

    @Nullable
    io.odeeo.internal.p0.k getTrackSelector();

    int getVideoChangeFrameRateStrategy();

    @Nullable
    @Deprecated
    f getVideoComponent();

    @Nullable
    io.odeeo.internal.g.e getVideoDecoderCounters();

    @Nullable
    t getVideoFormat();

    int getVideoScalingMode();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ io.odeeo.internal.t0.m getVideoSize();

    @Override // io.odeeo.internal.d.l0
    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    /* synthetic */ float getVolume();

    @Override // io.odeeo.internal.d.l0
    @Deprecated
    /* synthetic */ boolean hasNext();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ boolean hasNextMediaItem();

    @Override // io.odeeo.internal.d.l0
    @Deprecated
    /* synthetic */ boolean hasNextWindow();

    @Override // io.odeeo.internal.d.l0
    @Deprecated
    /* synthetic */ boolean hasPrevious();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ boolean hasPreviousMediaItem();

    @Override // io.odeeo.internal.d.l0
    @Deprecated
    /* synthetic */ boolean hasPreviousWindow();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void increaseDeviceVolume();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ boolean isCommandAvailable(int i10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ boolean isCurrentMediaItemDynamic();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ boolean isCurrentMediaItemLive();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ boolean isCurrentMediaItemSeekable();

    @Override // io.odeeo.internal.d.l0
    @Deprecated
    /* synthetic */ boolean isCurrentWindowDynamic();

    @Override // io.odeeo.internal.d.l0
    @Deprecated
    /* synthetic */ boolean isCurrentWindowLive();

    @Override // io.odeeo.internal.d.l0
    @Deprecated
    /* synthetic */ boolean isCurrentWindowSeekable();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ boolean isDeviceMuted();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ boolean isLoading();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ boolean isPlaying();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ boolean isPlayingAd();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void moveMediaItem(int i10, int i11);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void moveMediaItems(int i10, int i11, int i12);

    @Override // io.odeeo.internal.d.l0
    @Deprecated
    /* synthetic */ void next();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void pause();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void play();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void prepare();

    @Deprecated
    void prepare(io.odeeo.internal.c0.t tVar);

    @Deprecated
    void prepare(io.odeeo.internal.c0.t tVar, boolean z10, boolean z11);

    @Override // io.odeeo.internal.d.l0
    @Deprecated
    /* synthetic */ void previous();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void release();

    void removeAnalyticsListener(io.odeeo.internal.e.b bVar);

    void removeAudioOffloadListener(b bVar);

    @Deprecated
    void removeListener(l0.c cVar);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void removeListener(l0.e eVar);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void removeMediaItem(int i10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void removeMediaItems(int i10, int i11);

    @Deprecated
    void retry();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void seekBack();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void seekForward();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void seekTo(int i10, long j10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void seekTo(long j10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void seekToDefaultPosition();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void seekToDefaultPosition(int i10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void seekToNext();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void seekToNextMediaItem();

    @Override // io.odeeo.internal.d.l0
    @Deprecated
    /* synthetic */ void seekToNextWindow();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void seekToPrevious();

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void seekToPreviousMediaItem();

    @Override // io.odeeo.internal.d.l0
    @Deprecated
    /* synthetic */ void seekToPreviousWindow();

    void setAudioAttributes(io.odeeo.internal.f.d dVar, boolean z10);

    void setAudioSessionId(int i10);

    void setAuxEffectInfo(io.odeeo.internal.f.k kVar);

    void setCameraMotionListener(io.odeeo.internal.u0.a aVar);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setDeviceMuted(boolean z10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setDeviceVolume(@IntRange(from = 0) int i10);

    void setForegroundMode(boolean z10);

    void setHandleAudioBecomingNoisy(boolean z10);

    @Deprecated
    void setHandleWakeLock(boolean z10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setMediaItem(z zVar);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setMediaItem(z zVar, long j10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setMediaItem(z zVar, boolean z10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setMediaItems(List list);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setMediaItems(List list, int i10, long j10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setMediaItems(List list, boolean z10);

    void setMediaSource(io.odeeo.internal.c0.t tVar);

    void setMediaSource(io.odeeo.internal.c0.t tVar, long j10);

    void setMediaSource(io.odeeo.internal.c0.t tVar, boolean z10);

    void setMediaSources(List<io.odeeo.internal.c0.t> list);

    void setMediaSources(List<io.odeeo.internal.c0.t> list, int i10, long j10);

    void setMediaSources(List<io.odeeo.internal.c0.t> list, boolean z10);

    void setPauseAtEndOfMediaItems(boolean z10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setPlayWhenReady(boolean z10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setPlaybackParameters(k0 k0Var);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setPlaybackSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float f10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setPlaylistMetadata(a0 a0Var);

    void setPriorityTaskManager(@Nullable io.odeeo.internal.s0.z zVar);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setRepeatMode(int i10);

    void setSeekParameters(@Nullable t0 t0Var);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setShuffleModeEnabled(boolean z10);

    void setShuffleOrder(io.odeeo.internal.c0.f0 f0Var);

    void setSkipSilenceEnabled(boolean z10);

    @Deprecated
    void setThrowsWhenUsingWrongThread(boolean z10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setTrackSelectionParameters(io.odeeo.internal.p0.j jVar);

    void setVideoChangeFrameRateStrategy(int i10);

    void setVideoFrameMetadataListener(io.odeeo.internal.t0.j jVar);

    void setVideoScalingMode(int i10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setVideoSurface(@Nullable Surface surface);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setVideoSurfaceView(@Nullable SurfaceView surfaceView);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setVideoTextureView(@Nullable TextureView textureView);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void setVolume(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10);

    void setWakeMode(int i10);

    @Override // io.odeeo.internal.d.l0
    /* synthetic */ void stop();

    @Override // io.odeeo.internal.d.l0
    @Deprecated
    /* synthetic */ void stop(boolean z10);
}
