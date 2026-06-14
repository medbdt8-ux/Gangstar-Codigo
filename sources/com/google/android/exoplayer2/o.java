package com.google.android.exoplayer2;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import com.google.android.exoplayer2.a3;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.d3;
import com.google.android.exoplayer2.h;
import com.google.android.exoplayer2.o;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.Util;
import com.google.android.material.color.utilities.Contrast;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface o extends a3 {

    public interface a {
        @Deprecated
        void clearAuxEffectInfo();

        @Deprecated
        AudioAttributes getAudioAttributes();

        @Deprecated
        int getAudioSessionId();

        @Deprecated
        boolean getSkipSilenceEnabled();

        @Deprecated
        float getVolume();

        @Deprecated
        void setAudioAttributes(AudioAttributes audioAttributes, boolean z10);

        @Deprecated
        void setAudioSessionId(int i10);

        @Deprecated
        void setAuxEffectInfo(com.google.android.exoplayer2.audio.p pVar);

        @Deprecated
        void setSkipSilenceEnabled(boolean z10);

        @Deprecated
        void setVolume(float f10);
    }

    public interface b {
        default void onExperimentalOffloadSchedulingEnabledChanged(boolean z10) {
        }

        default void onExperimentalOffloadedPlayback(boolean z10) {
        }

        default void onExperimentalSleepingForOffloadChanged(boolean z10) {
        }
    }

    public static final class c {
        boolean A;
        boolean B;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f23323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        com.google.android.exoplayer2.util.b f23324b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f23325c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        com.google.common.base.k f23326d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        com.google.common.base.k f23327e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        com.google.common.base.k f23328f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        com.google.common.base.k f23329g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        com.google.common.base.k f23330h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        com.google.common.base.d f23331i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Looper f23332j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        PriorityTaskManager f23333k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        AudioAttributes f23334l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f23335m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f23336n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f23337o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f23338p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f23339q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f23340r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f23341s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        k3 f23342t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        long f23343u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        long f23344v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        g2 f23345w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        long f23346x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        long f23347y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        boolean f23348z;

        public c(final Context context) {
            this(context, new com.google.common.base.k() { // from class: com.google.android.exoplayer2.a0
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.w(context);
                }
            }, new com.google.common.base.k() { // from class: com.google.android.exoplayer2.f0
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.x(context);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.google.android.exoplayer2.upstream.b A(com.google.android.exoplayer2.upstream.b bVar) {
            return bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.google.android.exoplayer2.trackselection.y C(Context context) {
            return new DefaultTrackSelector(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ j3 E(j3 j3Var) {
            return j3Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ w.a F(Context context) {
            return new com.google.android.exoplayer2.source.o(context, new l2.d());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ j3 G(Context context) {
            return new k(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ w.a H(w.a aVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ j3 I(j3 j3Var) {
            return j3Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ w.a J(w.a aVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ j3 K(j3 j3Var) {
            return j3Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ w.a L(w.a aVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.google.android.exoplayer2.upstream.b N(com.google.android.exoplayer2.upstream.b bVar) {
            return bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ h2 O(h2 h2Var) {
            return h2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ w.a P(w.a aVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ j3 Q(j3 j3Var) {
            return j3Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.google.android.exoplayer2.trackselection.y R(com.google.android.exoplayer2.trackselection.y yVar) {
            return yVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ j3 w(Context context) {
            return new k(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ w.a x(Context context) {
            return new com.google.android.exoplayer2.source.o(context, new l2.d());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ com.google.android.exoplayer2.trackselection.y y(com.google.android.exoplayer2.trackselection.y yVar) {
            return yVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ h2 z(h2 h2Var) {
            return h2Var;
        }

        public o build() {
            Assertions.checkState(!this.B);
            this.B = true;
            return new ExoPlayerImpl(this, null);
        }

        public c experimentalSetForegroundModeTimeoutMs(long j10) {
            Assertions.checkState(!this.B);
            this.f23325c = j10;
            return this;
        }

        public c setAnalyticsCollector(final i2.a aVar) {
            Assertions.checkState(!this.B);
            Assertions.checkNotNull(aVar);
            this.f23331i = new com.google.common.base.d() { // from class: com.google.android.exoplayer2.x
                @Override // com.google.common.base.d
                public final Object apply(Object obj) {
                    return o.c.M(aVar, (com.google.android.exoplayer2.util.b) obj);
                }
            };
            return this;
        }

        public c setAudioAttributes(AudioAttributes audioAttributes, boolean z10) {
            Assertions.checkState(!this.B);
            this.f23334l = (AudioAttributes) Assertions.checkNotNull(audioAttributes);
            this.f23335m = z10;
            return this;
        }

        public c setBandwidthMeter(final com.google.android.exoplayer2.upstream.b bVar) {
            Assertions.checkState(!this.B);
            Assertions.checkNotNull(bVar);
            this.f23330h = new com.google.common.base.k() { // from class: com.google.android.exoplayer2.i0
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.N(bVar);
                }
            };
            return this;
        }

        @VisibleForTesting
        public c setClock(com.google.android.exoplayer2.util.b bVar) {
            Assertions.checkState(!this.B);
            this.f23324b = bVar;
            return this;
        }

        public c setDetachSurfaceTimeoutMs(long j10) {
            Assertions.checkState(!this.B);
            this.f23347y = j10;
            return this;
        }

        public c setHandleAudioBecomingNoisy(boolean z10) {
            Assertions.checkState(!this.B);
            this.f23337o = z10;
            return this;
        }

        public c setLivePlaybackSpeedControl(g2 g2Var) {
            Assertions.checkState(!this.B);
            this.f23345w = (g2) Assertions.checkNotNull(g2Var);
            return this;
        }

        public c setLoadControl(final h2 h2Var) {
            Assertions.checkState(!this.B);
            Assertions.checkNotNull(h2Var);
            this.f23329g = new com.google.common.base.k() { // from class: com.google.android.exoplayer2.p
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.O(h2Var);
                }
            };
            return this;
        }

        public c setLooper(Looper looper) {
            Assertions.checkState(!this.B);
            Assertions.checkNotNull(looper);
            this.f23332j = looper;
            return this;
        }

        public c setMediaSourceFactory(final w.a aVar) {
            Assertions.checkState(!this.B);
            Assertions.checkNotNull(aVar);
            this.f23327e = new com.google.common.base.k() { // from class: com.google.android.exoplayer2.z
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.P(aVar);
                }
            };
            return this;
        }

        public c setPauseAtEndOfMediaItems(boolean z10) {
            Assertions.checkState(!this.B);
            this.f23348z = z10;
            return this;
        }

        public c setPriorityTaskManager(@Nullable PriorityTaskManager priorityTaskManager) {
            Assertions.checkState(!this.B);
            this.f23333k = priorityTaskManager;
            return this;
        }

        public c setReleaseTimeoutMs(long j10) {
            Assertions.checkState(!this.B);
            this.f23346x = j10;
            return this;
        }

        public c setRenderersFactory(final j3 j3Var) {
            Assertions.checkState(!this.B);
            Assertions.checkNotNull(j3Var);
            this.f23326d = new com.google.common.base.k() { // from class: com.google.android.exoplayer2.y
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.Q(j3Var);
                }
            };
            return this;
        }

        public c setSeekBackIncrementMs(@IntRange(from = 1) long j10) {
            Assertions.checkArgument(j10 > 0);
            Assertions.checkState(!this.B);
            this.f23343u = j10;
            return this;
        }

        public c setSeekForwardIncrementMs(@IntRange(from = 1) long j10) {
            Assertions.checkArgument(j10 > 0);
            Assertions.checkState(!this.B);
            this.f23344v = j10;
            return this;
        }

        public c setSeekParameters(k3 k3Var) {
            Assertions.checkState(!this.B);
            this.f23342t = (k3) Assertions.checkNotNull(k3Var);
            return this;
        }

        public c setSkipSilenceEnabled(boolean z10) {
            Assertions.checkState(!this.B);
            this.f23338p = z10;
            return this;
        }

        public c setTrackSelector(final com.google.android.exoplayer2.trackselection.y yVar) {
            Assertions.checkState(!this.B);
            Assertions.checkNotNull(yVar);
            this.f23328f = new com.google.common.base.k() { // from class: com.google.android.exoplayer2.s
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.R(yVar);
                }
            };
            return this;
        }

        public c setUseLazyPreparation(boolean z10) {
            Assertions.checkState(!this.B);
            this.f23341s = z10;
            return this;
        }

        public c setUsePlatformDiagnostics(boolean z10) {
            Assertions.checkState(!this.B);
            this.A = z10;
            return this;
        }

        public c setVideoChangeFrameRateStrategy(int i10) {
            Assertions.checkState(!this.B);
            this.f23340r = i10;
            return this;
        }

        public c setVideoScalingMode(int i10) {
            Assertions.checkState(!this.B);
            this.f23339q = i10;
            return this;
        }

        public c setWakeMode(int i10) {
            Assertions.checkState(!this.B);
            this.f23336n = i10;
            return this;
        }

        public c(final Context context, final j3 j3Var) {
            this(context, new com.google.common.base.k() { // from class: com.google.android.exoplayer2.t
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.E(j3Var);
                }
            }, new com.google.common.base.k() { // from class: com.google.android.exoplayer2.u
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.F(context);
                }
            });
            Assertions.checkNotNull(j3Var);
        }

        public c(final Context context, final w.a aVar) {
            this(context, new com.google.common.base.k() { // from class: com.google.android.exoplayer2.v
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.G(context);
                }
            }, new com.google.common.base.k() { // from class: com.google.android.exoplayer2.w
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.H(aVar);
                }
            });
            Assertions.checkNotNull(aVar);
        }

        public c(Context context, final j3 j3Var, final w.a aVar) {
            this(context, new com.google.common.base.k() { // from class: com.google.android.exoplayer2.g0
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.I(j3Var);
                }
            }, new com.google.common.base.k() { // from class: com.google.android.exoplayer2.h0
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.J(aVar);
                }
            });
            Assertions.checkNotNull(j3Var);
            Assertions.checkNotNull(aVar);
        }

        public c(Context context, final j3 j3Var, final w.a aVar, final com.google.android.exoplayer2.trackselection.y yVar, final h2 h2Var, final com.google.android.exoplayer2.upstream.b bVar, final i2.a aVar2) {
            this(context, new com.google.common.base.k() { // from class: com.google.android.exoplayer2.j0
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.K(j3Var);
                }
            }, new com.google.common.base.k() { // from class: com.google.android.exoplayer2.k0
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.L(aVar);
                }
            }, new com.google.common.base.k() { // from class: com.google.android.exoplayer2.l0
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.y(yVar);
                }
            }, new com.google.common.base.k() { // from class: com.google.android.exoplayer2.m0
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.z(h2Var);
                }
            }, new com.google.common.base.k() { // from class: com.google.android.exoplayer2.q
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.A(bVar);
                }
            }, new com.google.common.base.d() { // from class: com.google.android.exoplayer2.r
                @Override // com.google.common.base.d
                public final Object apply(Object obj) {
                    return o.c.B(aVar2, (com.google.android.exoplayer2.util.b) obj);
                }
            });
            Assertions.checkNotNull(j3Var);
            Assertions.checkNotNull(aVar);
            Assertions.checkNotNull(yVar);
            Assertions.checkNotNull(bVar);
            Assertions.checkNotNull(aVar2);
        }

        private c(final Context context, com.google.common.base.k kVar, com.google.common.base.k kVar2) {
            this(context, kVar, kVar2, new com.google.common.base.k() { // from class: com.google.android.exoplayer2.b0
                @Override // com.google.common.base.k
                public final Object get() {
                    return o.c.C(context);
                }
            }, new com.google.common.base.k() { // from class: com.google.android.exoplayer2.c0
                @Override // com.google.common.base.k
                public final Object get() {
                    return new i();
                }
            }, new com.google.common.base.k() { // from class: com.google.android.exoplayer2.d0
                @Override // com.google.common.base.k
                public final Object get() {
                    return DefaultBandwidthMeter.getSingletonInstance(context);
                }
            }, new com.google.common.base.d() { // from class: com.google.android.exoplayer2.e0
                @Override // com.google.common.base.d
                public final Object apply(Object obj) {
                    return new com.google.android.exoplayer2.analytics.b((com.google.android.exoplayer2.util.b) obj);
                }
            });
        }

        private c(Context context, com.google.common.base.k kVar, com.google.common.base.k kVar2, com.google.common.base.k kVar3, com.google.common.base.k kVar4, com.google.common.base.k kVar5, com.google.common.base.d dVar) {
            this.f23323a = (Context) Assertions.checkNotNull(context);
            this.f23326d = kVar;
            this.f23327e = kVar2;
            this.f23328f = kVar3;
            this.f23329g = kVar4;
            this.f23330h = kVar5;
            this.f23331i = dVar;
            this.f23332j = Util.getCurrentOrMainLooper();
            this.f23334l = AudioAttributes.f21425h;
            this.f23336n = 0;
            this.f23339q = 1;
            this.f23340r = 0;
            this.f23341s = true;
            this.f23342t = k3.f22983g;
            this.f23343u = 5000L;
            this.f23344v = 15000L;
            this.f23345w = new h.b().build();
            this.f23324b = com.google.android.exoplayer2.util.b.f25307a;
            this.f23346x = 500L;
            this.f23347y = 2000L;
            this.A = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ i2.a B(i2.a aVar, com.google.android.exoplayer2.util.b bVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ i2.a M(i2.a aVar, com.google.android.exoplayer2.util.b bVar) {
            return aVar;
        }
    }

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

    public interface e {
        @Deprecated
        z2.f getCurrentCues();
    }

    public interface f {
        @Deprecated
        void clearCameraMotionListener(com.google.android.exoplayer2.video.spherical.a aVar);

        @Deprecated
        void clearVideoFrameMetadataListener(com.google.android.exoplayer2.video.d dVar);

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
        com.google.android.exoplayer2.video.r getVideoSize();

        @Deprecated
        void setCameraMotionListener(com.google.android.exoplayer2.video.spherical.a aVar);

        @Deprecated
        void setVideoChangeFrameRateStrategy(int i10);

        @Deprecated
        void setVideoFrameMetadataListener(com.google.android.exoplayer2.video.d dVar);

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

    void addAnalyticsListener(com.google.android.exoplayer2.analytics.a aVar);

    void addAudioOffloadListener(b bVar);

    /* synthetic */ void addListener(a3.d dVar);

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void addMediaItem(int i10, MediaItem mediaItem);

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void addMediaItem(MediaItem mediaItem);

    /* synthetic */ void addMediaItems(int i10, List list);

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void addMediaItems(List list);

    void addMediaSource(int i10, com.google.android.exoplayer2.source.w wVar);

    void addMediaSource(com.google.android.exoplayer2.source.w wVar);

    void addMediaSources(int i10, List<com.google.android.exoplayer2.source.w> list);

    void addMediaSources(List<com.google.android.exoplayer2.source.w> list);

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ boolean canAdvertiseSession();

    void clearAuxEffectInfo();

    void clearCameraMotionListener(com.google.android.exoplayer2.video.spherical.a aVar);

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void clearMediaItems();

    void clearVideoFrameMetadataListener(com.google.android.exoplayer2.video.d dVar);

    /* synthetic */ void clearVideoSurface();

    /* synthetic */ void clearVideoSurface(@Nullable Surface surface);

    /* synthetic */ void clearVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

    /* synthetic */ void clearVideoSurfaceView(@Nullable SurfaceView surfaceView);

    /* synthetic */ void clearVideoTextureView(@Nullable TextureView textureView);

    d3 createMessage(d3.b bVar);

    /* synthetic */ void decreaseDeviceVolume();

    boolean experimentalIsSleepingForOffload();

    void experimentalSetOffloadSchedulingEnabled(boolean z10);

    i2.a getAnalyticsCollector();

    /* synthetic */ Looper getApplicationLooper();

    /* synthetic */ AudioAttributes getAudioAttributes();

    @Nullable
    @Deprecated
    a getAudioComponent();

    @Nullable
    k2.e getAudioDecoderCounters();

    @Nullable
    Format getAudioFormat();

    int getAudioSessionId();

    /* synthetic */ a3.b getAvailableCommands();

    @Override // com.google.android.exoplayer2.a3
    @IntRange(from = 0, to = AndroidComposeViewAccessibilityDelegateCompat.SendRecurringAccessibilityEventsIntervalMillis)
    /* synthetic */ int getBufferedPercentage();

    /* synthetic */ long getBufferedPosition();

    com.google.android.exoplayer2.util.b getClock();

    /* synthetic */ long getContentBufferedPosition();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ long getContentDuration();

    /* synthetic */ long getContentPosition();

    /* synthetic */ int getCurrentAdGroupIndex();

    /* synthetic */ int getCurrentAdIndexInAdGroup();

    /* synthetic */ z2.f getCurrentCues();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ long getCurrentLiveOffset();

    @Override // com.google.android.exoplayer2.a3
    @Nullable
    /* synthetic */ Object getCurrentManifest();

    @Override // com.google.android.exoplayer2.a3
    @Nullable
    /* synthetic */ MediaItem getCurrentMediaItem();

    /* synthetic */ int getCurrentMediaItemIndex();

    /* synthetic */ int getCurrentPeriodIndex();

    /* synthetic */ long getCurrentPosition();

    /* synthetic */ s3 getCurrentTimeline();

    @Deprecated
    com.google.android.exoplayer2.source.b1 getCurrentTrackGroups();

    @Deprecated
    com.google.android.exoplayer2.trackselection.u getCurrentTrackSelections();

    /* synthetic */ x3 getCurrentTracks();

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    /* synthetic */ int getCurrentWindowIndex();

    @Nullable
    @Deprecated
    d getDeviceComponent();

    /* synthetic */ m getDeviceInfo();

    @IntRange(from = 0)
    /* synthetic */ int getDeviceVolume();

    /* synthetic */ long getDuration();

    /* synthetic */ long getMaxSeekToPreviousPosition();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ MediaItem getMediaItemAt(int i10);

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ int getMediaItemCount();

    /* synthetic */ n2 getMediaMetadata();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ int getNextMediaItemIndex();

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    /* synthetic */ int getNextWindowIndex();

    boolean getPauseAtEndOfMediaItems();

    /* synthetic */ boolean getPlayWhenReady();

    Looper getPlaybackLooper();

    /* synthetic */ z2 getPlaybackParameters();

    /* synthetic */ int getPlaybackState();

    /* synthetic */ int getPlaybackSuppressionReason();

    @Nullable
    ExoPlaybackException getPlayerError();

    /* synthetic */ n2 getPlaylistMetadata();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ int getPreviousMediaItemIndex();

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    /* synthetic */ int getPreviousWindowIndex();

    h3 getRenderer(int i10);

    int getRendererCount();

    int getRendererType(int i10);

    /* synthetic */ int getRepeatMode();

    /* synthetic */ long getSeekBackIncrement();

    /* synthetic */ long getSeekForwardIncrement();

    k3 getSeekParameters();

    /* synthetic */ boolean getShuffleModeEnabled();

    boolean getSkipSilenceEnabled();

    /* synthetic */ com.google.android.exoplayer2.util.t getSurfaceSize();

    @Nullable
    @Deprecated
    e getTextComponent();

    /* synthetic */ long getTotalBufferedDuration();

    /* synthetic */ TrackSelectionParameters getTrackSelectionParameters();

    @Nullable
    com.google.android.exoplayer2.trackselection.y getTrackSelector();

    int getVideoChangeFrameRateStrategy();

    @Nullable
    @Deprecated
    f getVideoComponent();

    @Nullable
    k2.e getVideoDecoderCounters();

    @Nullable
    Format getVideoFormat();

    int getVideoScalingMode();

    /* synthetic */ com.google.android.exoplayer2.video.r getVideoSize();

    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    /* synthetic */ float getVolume();

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    /* synthetic */ boolean hasNext();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ boolean hasNextMediaItem();

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    /* synthetic */ boolean hasNextWindow();

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    /* synthetic */ boolean hasPrevious();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ boolean hasPreviousMediaItem();

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    /* synthetic */ boolean hasPreviousWindow();

    /* synthetic */ void increaseDeviceVolume();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ boolean isCommandAvailable(int i10);

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ boolean isCurrentMediaItemDynamic();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ boolean isCurrentMediaItemLive();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ boolean isCurrentMediaItemSeekable();

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    /* synthetic */ boolean isCurrentWindowDynamic();

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    /* synthetic */ boolean isCurrentWindowLive();

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    /* synthetic */ boolean isCurrentWindowSeekable();

    /* synthetic */ boolean isDeviceMuted();

    /* synthetic */ boolean isLoading();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ boolean isPlaying();

    /* synthetic */ boolean isPlayingAd();

    boolean isTunnelingEnabled();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void moveMediaItem(int i10, int i11);

    /* synthetic */ void moveMediaItems(int i10, int i11, int i12);

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    /* synthetic */ void next();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void pause();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void play();

    /* synthetic */ void prepare();

    @Deprecated
    void prepare(com.google.android.exoplayer2.source.w wVar);

    @Deprecated
    void prepare(com.google.android.exoplayer2.source.w wVar, boolean z10, boolean z11);

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    /* synthetic */ void previous();

    /* synthetic */ void release();

    void removeAnalyticsListener(com.google.android.exoplayer2.analytics.a aVar);

    void removeAudioOffloadListener(b bVar);

    /* synthetic */ void removeListener(a3.d dVar);

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void removeMediaItem(int i10);

    /* synthetic */ void removeMediaItems(int i10, int i11);

    @Deprecated
    void retry();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void seekBack();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void seekForward();

    /* synthetic */ void seekTo(int i10, long j10);

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void seekTo(long j10);

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void seekToDefaultPosition();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void seekToDefaultPosition(int i10);

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void seekToNext();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void seekToNextMediaItem();

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    /* synthetic */ void seekToNextWindow();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void seekToPrevious();

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void seekToPreviousMediaItem();

    @Override // com.google.android.exoplayer2.a3
    @Deprecated
    /* synthetic */ void seekToPreviousWindow();

    void setAudioAttributes(AudioAttributes audioAttributes, boolean z10);

    void setAudioSessionId(int i10);

    void setAuxEffectInfo(com.google.android.exoplayer2.audio.p pVar);

    void setCameraMotionListener(com.google.android.exoplayer2.video.spherical.a aVar);

    /* synthetic */ void setDeviceMuted(boolean z10);

    /* synthetic */ void setDeviceVolume(@IntRange(from = 0) int i10);

    void setForegroundMode(boolean z10);

    void setHandleAudioBecomingNoisy(boolean z10);

    @Deprecated
    void setHandleWakeLock(boolean z10);

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void setMediaItem(MediaItem mediaItem);

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void setMediaItem(MediaItem mediaItem, long j10);

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void setMediaItem(MediaItem mediaItem, boolean z10);

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void setMediaItems(List list);

    /* synthetic */ void setMediaItems(List list, int i10, long j10);

    /* synthetic */ void setMediaItems(List list, boolean z10);

    void setMediaSource(com.google.android.exoplayer2.source.w wVar);

    void setMediaSource(com.google.android.exoplayer2.source.w wVar, long j10);

    void setMediaSource(com.google.android.exoplayer2.source.w wVar, boolean z10);

    void setMediaSources(List<com.google.android.exoplayer2.source.w> list);

    void setMediaSources(List<com.google.android.exoplayer2.source.w> list, int i10, long j10);

    void setMediaSources(List<com.google.android.exoplayer2.source.w> list, boolean z10);

    void setPauseAtEndOfMediaItems(boolean z10);

    /* synthetic */ void setPlayWhenReady(boolean z10);

    /* synthetic */ void setPlaybackParameters(z2 z2Var);

    @Override // com.google.android.exoplayer2.a3
    /* synthetic */ void setPlaybackSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float f10);

    /* synthetic */ void setPlaylistMetadata(n2 n2Var);

    @RequiresApi(23)
    void setPreferredAudioDevice(@Nullable AudioDeviceInfo audioDeviceInfo);

    void setPriorityTaskManager(@Nullable PriorityTaskManager priorityTaskManager);

    /* synthetic */ void setRepeatMode(int i10);

    void setSeekParameters(@Nullable k3 k3Var);

    /* synthetic */ void setShuffleModeEnabled(boolean z10);

    void setShuffleOrder(com.google.android.exoplayer2.source.s0 s0Var);

    void setSkipSilenceEnabled(boolean z10);

    /* synthetic */ void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters);

    void setVideoChangeFrameRateStrategy(int i10);

    void setVideoFrameMetadataListener(com.google.android.exoplayer2.video.d dVar);

    void setVideoScalingMode(int i10);

    /* synthetic */ void setVideoSurface(@Nullable Surface surface);

    /* synthetic */ void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

    /* synthetic */ void setVideoSurfaceView(@Nullable SurfaceView surfaceView);

    /* synthetic */ void setVideoTextureView(@Nullable TextureView textureView);

    /* synthetic */ void setVolume(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10);

    void setWakeMode(int i10);

    /* synthetic */ void stop();

    @Deprecated
    /* synthetic */ void stop(boolean z10);
}
