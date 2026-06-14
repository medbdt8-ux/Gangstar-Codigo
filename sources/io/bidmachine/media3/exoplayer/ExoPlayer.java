package io.bidmachine.media3.exoplayer;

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
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.media3.common.C;
import com.google.android.material.color.utilities.Contrast;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.DeviceInfo;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.PlaybackParameters;
import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.PriorityTaskManager;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.TrackSelectionParameters;
import io.bidmachine.media3.common.Tracks;
import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.common.text.CueGroup;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.ExoPlayer;
import io.bidmachine.media3.exoplayer.h4;
import io.bidmachine.media3.exoplayer.image.ImageOutput;
import io.bidmachine.media3.exoplayer.k;
import io.bidmachine.media3.exoplayer.source.TrackGroupArray;
import io.bidmachine.media3.exoplayer.source.z;
import io.bidmachine.media3.exoplayer.trackselection.DefaultTrackSelector;
import io.bidmachine.media3.exoplayer.upstream.DefaultBandwidthMeter;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface ExoPlayer extends Player {

    public interface a {
        default void onOffloadedPlayback(boolean z10) {
        }

        default void onSleepingForOffloadChanged(boolean z10) {
        }
    }

    public static final class b {
        long A;
        long B;
        boolean C;
        boolean D;
        g4 E;
        boolean F;
        boolean G;
        String H;
        boolean I;
        g5 J;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f58463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.bidmachine.media3.common.util.f f58464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f58465c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        com.google.common.base.k f58466d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        com.google.common.base.k f58467e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        com.google.common.base.k f58468f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        com.google.common.base.k f58469g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        com.google.common.base.k f58470h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        com.google.common.base.d f58471i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Looper f58472j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f58473k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        PriorityTaskManager f58474l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        AudioAttributes f58475m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f58476n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f58477o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f58478p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f58479q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f58480r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f58481s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f58482t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f58483u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        o4 f58484v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        long f58485w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        long f58486x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        long f58487y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        j3 f58488z;

        public b(final Context context) {
            this(context, new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.v0
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.w(context);
                }
            }, new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.w0
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.x(context);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ io.bidmachine.media3.exoplayer.upstream.b A(io.bidmachine.media3.exoplayer.upstream.b bVar) {
            return bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ io.bidmachine.media3.exoplayer.trackselection.y C(Context context) {
            return new DefaultTrackSelector(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ n4 E(n4 n4Var) {
            return n4Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ z.a F(Context context) {
            return new io.bidmachine.media3.exoplayer.source.p(context, new e8.d());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ n4 G(Context context) {
            return new q(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ z.a H(z.a aVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ n4 I(n4 n4Var) {
            return n4Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ z.a J(z.a aVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ n4 K(n4 n4Var) {
            return n4Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ z.a L(z.a aVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ io.bidmachine.media3.exoplayer.upstream.b N(io.bidmachine.media3.exoplayer.upstream.b bVar) {
            return bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ k3 O(k3 k3Var) {
            return k3Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ z.a P(z.a aVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ n4 Q(n4 n4Var) {
            return n4Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ io.bidmachine.media3.exoplayer.trackselection.y R(io.bidmachine.media3.exoplayer.trackselection.y yVar) {
            return yVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ n4 w(Context context) {
            return new q(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ z.a x(Context context) {
            return new io.bidmachine.media3.exoplayer.source.p(context, new e8.d());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ io.bidmachine.media3.exoplayer.trackselection.y y(io.bidmachine.media3.exoplayer.trackselection.y yVar) {
            return yVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ k3 z(k3 k3Var) {
            return k3Var;
        }

        public ExoPlayer build() {
            Assertions.checkState(!this.F);
            this.F = true;
            return new ExoPlayerImpl(this, null);
        }

        public b experimentalSetDynamicSchedulingEnabled(boolean z10) {
            Assertions.checkState(!this.F);
            this.I = z10;
            return this;
        }

        public b experimentalSetForegroundModeTimeoutMs(long j10) {
            Assertions.checkState(!this.F);
            this.f58465c = j10;
            return this;
        }

        public b setAnalyticsCollector(final r7.a aVar) {
            Assertions.checkState(!this.F);
            Assertions.checkNotNull(aVar);
            this.f58471i = new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.z0
                @Override // com.google.common.base.d
                public final Object apply(Object obj) {
                    return ExoPlayer.b.M(aVar, (io.bidmachine.media3.common.util.f) obj);
                }
            };
            return this;
        }

        public b setAudioAttributes(AudioAttributes audioAttributes, boolean z10) {
            Assertions.checkState(!this.F);
            this.f58475m = (AudioAttributes) Assertions.checkNotNull(audioAttributes);
            this.f58476n = z10;
            return this;
        }

        public b setBandwidthMeter(final io.bidmachine.media3.exoplayer.upstream.b bVar) {
            Assertions.checkState(!this.F);
            Assertions.checkNotNull(bVar);
            this.f58470h = new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.u0
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.N(bVar);
                }
            };
            return this;
        }

        @VisibleForTesting
        public b setClock(io.bidmachine.media3.common.util.f fVar) {
            Assertions.checkState(!this.F);
            this.f58464b = fVar;
            return this;
        }

        public b setDetachSurfaceTimeoutMs(long j10) {
            Assertions.checkState(!this.F);
            this.B = j10;
            return this;
        }

        public b setDeviceVolumeControlEnabled(boolean z10) {
            Assertions.checkState(!this.F);
            this.f58480r = z10;
            return this;
        }

        public b setHandleAudioBecomingNoisy(boolean z10) {
            Assertions.checkState(!this.F);
            this.f58478p = z10;
            return this;
        }

        public b setLivePlaybackSpeedControl(j3 j3Var) {
            Assertions.checkState(!this.F);
            this.f58488z = (j3) Assertions.checkNotNull(j3Var);
            return this;
        }

        public b setLoadControl(final k3 k3Var) {
            Assertions.checkState(!this.F);
            Assertions.checkNotNull(k3Var);
            this.f58469g = new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.q0
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.O(k3Var);
                }
            };
            return this;
        }

        public b setLooper(Looper looper) {
            Assertions.checkState(!this.F);
            Assertions.checkNotNull(looper);
            this.f58472j = looper;
            return this;
        }

        public b setMaxSeekToPreviousPositionMs(@IntRange(from = 0) long j10) {
            Assertions.checkArgument(j10 >= 0);
            Assertions.checkState(!this.F);
            this.f58487y = j10;
            return this;
        }

        public b setMediaSourceFactory(final z.a aVar) {
            Assertions.checkState(!this.F);
            Assertions.checkNotNull(aVar);
            this.f58467e = new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.e1
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.P(aVar);
                }
            };
            return this;
        }

        public b setName(String str) {
            Assertions.checkState(!this.F);
            this.H = str;
            return this;
        }

        public b setPauseAtEndOfMediaItems(boolean z10) {
            Assertions.checkState(!this.F);
            this.C = z10;
            return this;
        }

        public b setPlaybackLooper(Looper looper) {
            Assertions.checkState(!this.F);
            this.E = new g4(looper);
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public b setPlaybackLooperProvider(g4 g4Var) {
            Assertions.checkState(!this.F);
            this.E = g4Var;
            return this;
        }

        public b setPriority(int i10) {
            Assertions.checkState(!this.F);
            this.f58473k = i10;
            return this;
        }

        public b setPriorityTaskManager(@Nullable PriorityTaskManager priorityTaskManager) {
            Assertions.checkState(!this.F);
            this.f58474l = priorityTaskManager;
            return this;
        }

        public b setReleaseTimeoutMs(long j10) {
            Assertions.checkState(!this.F);
            this.A = j10;
            return this;
        }

        public b setRenderersFactory(final n4 n4Var) {
            Assertions.checkState(!this.F);
            Assertions.checkNotNull(n4Var);
            this.f58466d = new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.o0
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.Q(n4Var);
                }
            };
            return this;
        }

        public b setSeekBackIncrementMs(@IntRange(from = 1) long j10) {
            Assertions.checkArgument(j10 > 0);
            Assertions.checkState(!this.F);
            this.f58485w = j10;
            return this;
        }

        public b setSeekForwardIncrementMs(@IntRange(from = 1) long j10) {
            Assertions.checkArgument(j10 > 0);
            Assertions.checkState(!this.F);
            this.f58486x = j10;
            return this;
        }

        public b setSeekParameters(o4 o4Var) {
            Assertions.checkState(!this.F);
            this.f58484v = (o4) Assertions.checkNotNull(o4Var);
            return this;
        }

        public b setSkipSilenceEnabled(boolean z10) {
            Assertions.checkState(!this.F);
            this.f58479q = z10;
            return this;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @VisibleForTesting
        public b setSuitableOutputChecker(g5 g5Var) {
            Assertions.checkState(!this.F);
            this.J = g5Var;
            return this;
        }

        public b setSuppressPlaybackOnUnsuitableOutput(boolean z10) {
            Assertions.checkState(!this.F);
            this.G = z10;
            return this;
        }

        public b setTrackSelector(final io.bidmachine.media3.exoplayer.trackselection.y yVar) {
            Assertions.checkState(!this.F);
            Assertions.checkNotNull(yVar);
            this.f58468f = new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.r0
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.R(yVar);
                }
            };
            return this;
        }

        public b setUseLazyPreparation(boolean z10) {
            Assertions.checkState(!this.F);
            this.f58483u = z10;
            return this;
        }

        public b setUsePlatformDiagnostics(boolean z10) {
            Assertions.checkState(!this.F);
            this.D = z10;
            return this;
        }

        public b setVideoChangeFrameRateStrategy(int i10) {
            Assertions.checkState(!this.F);
            this.f58482t = i10;
            return this;
        }

        public b setVideoScalingMode(int i10) {
            Assertions.checkState(!this.F);
            this.f58481s = i10;
            return this;
        }

        public b setWakeMode(int i10) {
            Assertions.checkState(!this.F);
            this.f58477o = i10;
            return this;
        }

        public b(final Context context, final n4 n4Var) {
            this(context, new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.x0
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.E(n4Var);
                }
            }, new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.y0
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.F(context);
                }
            });
            Assertions.checkNotNull(n4Var);
        }

        public b(final Context context, final z.a aVar) {
            this(context, new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.f1
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.G(context);
                }
            }, new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.g1
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.H(aVar);
                }
            });
            Assertions.checkNotNull(aVar);
        }

        public b(Context context, final n4 n4Var, final z.a aVar) {
            this(context, new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.s0
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.I(n4Var);
                }
            }, new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.t0
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.J(aVar);
                }
            });
            Assertions.checkNotNull(n4Var);
            Assertions.checkNotNull(aVar);
        }

        public b(Context context, final n4 n4Var, final z.a aVar, final io.bidmachine.media3.exoplayer.trackselection.y yVar, final k3 k3Var, final io.bidmachine.media3.exoplayer.upstream.b bVar, final r7.a aVar2) {
            this(context, new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.h1
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.K(n4Var);
                }
            }, new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.i1
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.L(aVar);
                }
            }, new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.j1
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.y(yVar);
                }
            }, new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.k1
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.z(k3Var);
                }
            }, new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.l1
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.A(bVar);
                }
            }, new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.p0
                @Override // com.google.common.base.d
                public final Object apply(Object obj) {
                    return ExoPlayer.b.B(aVar2, (io.bidmachine.media3.common.util.f) obj);
                }
            });
            Assertions.checkNotNull(n4Var);
            Assertions.checkNotNull(aVar);
            Assertions.checkNotNull(yVar);
            Assertions.checkNotNull(bVar);
            Assertions.checkNotNull(aVar2);
        }

        private b(final Context context, com.google.common.base.k kVar, com.google.common.base.k kVar2) {
            this(context, kVar, kVar2, new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.a1
                @Override // com.google.common.base.k
                public final Object get() {
                    return ExoPlayer.b.C(context);
                }
            }, new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.b1
                @Override // com.google.common.base.k
                public final Object get() {
                    return new l();
                }
            }, new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.c1
                @Override // com.google.common.base.k
                public final Object get() {
                    return DefaultBandwidthMeter.getSingletonInstance(context);
                }
            }, new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.d1
                @Override // com.google.common.base.d
                public final Object apply(Object obj) {
                    return new io.bidmachine.media3.exoplayer.analytics.b((io.bidmachine.media3.common.util.f) obj);
                }
            });
        }

        private b(Context context, com.google.common.base.k kVar, com.google.common.base.k kVar2, com.google.common.base.k kVar3, com.google.common.base.k kVar4, com.google.common.base.k kVar5, com.google.common.base.d dVar) {
            this.f58463a = (Context) Assertions.checkNotNull(context);
            this.f58466d = kVar;
            this.f58467e = kVar2;
            this.f58468f = kVar3;
            this.f58469g = kVar4;
            this.f58470h = kVar5;
            this.f58471i = dVar;
            this.f58472j = Util.getCurrentOrMainLooper();
            this.f58475m = AudioAttributes.f57202g;
            this.f58477o = 0;
            this.f58481s = 1;
            this.f58482t = 0;
            this.f58483u = true;
            this.f58484v = o4.f60163g;
            this.f58485w = 5000L;
            this.f58486x = 15000L;
            this.f58487y = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
            this.f58488z = new k.b().build();
            this.f58464b = io.bidmachine.media3.common.util.f.f58065a;
            this.A = 500L;
            this.B = 2000L;
            this.D = true;
            this.H = "";
            this.f58473k = -1000;
            this.J = new r();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ r7.a B(r7.a aVar, io.bidmachine.media3.common.util.f fVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ r7.a M(r7.a aVar, io.bidmachine.media3.common.util.f fVar) {
            return aVar;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f58489b = new c(-9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f58490a;

        public c(long j10) {
            this.f58490a = j10;
        }
    }

    void addAnalyticsListener(io.bidmachine.media3.exoplayer.analytics.a aVar);

    void addAudioOffloadListener(a aVar);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void addListener(Player.c cVar);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void addMediaItem(int i10, MediaItem mediaItem);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void addMediaItem(MediaItem mediaItem);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void addMediaItems(int i10, List list);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void addMediaItems(List list);

    void addMediaSource(int i10, io.bidmachine.media3.exoplayer.source.z zVar);

    void addMediaSource(io.bidmachine.media3.exoplayer.source.z zVar);

    void addMediaSources(int i10, List<io.bidmachine.media3.exoplayer.source.z> list);

    void addMediaSources(List<io.bidmachine.media3.exoplayer.source.z> list);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ boolean canAdvertiseSession();

    void clearAuxEffectInfo();

    void clearCameraMotionListener(io.bidmachine.media3.exoplayer.video.spherical.a aVar);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void clearMediaItems();

    void clearVideoFrameMetadataListener(io.bidmachine.media3.exoplayer.video.s sVar);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void clearVideoSurface();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void clearVideoSurface(@Nullable Surface surface);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void clearVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void clearVideoSurfaceView(@Nullable SurfaceView surfaceView);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void clearVideoTextureView(@Nullable TextureView textureView);

    h4 createMessage(h4.b bVar);

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    /* synthetic */ void decreaseDeviceVolume();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void decreaseDeviceVolume(int i10);

    r7.a getAnalyticsCollector();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ Looper getApplicationLooper();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ AudioAttributes getAudioAttributes();

    @Nullable
    i getAudioDecoderCounters();

    @Nullable
    Format getAudioFormat();

    int getAudioSessionId();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ Player.Commands getAvailableCommands();

    @Override // io.bidmachine.media3.common.Player
    @IntRange(from = 0, to = AndroidComposeViewAccessibilityDelegateCompat.SendRecurringAccessibilityEventsIntervalMillis)
    /* synthetic */ int getBufferedPercentage();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ long getBufferedPosition();

    io.bidmachine.media3.common.util.f getClock();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ long getContentBufferedPosition();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ long getContentDuration();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ long getContentPosition();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ int getCurrentAdGroupIndex();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ int getCurrentAdIndexInAdGroup();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ CueGroup getCurrentCues();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ long getCurrentLiveOffset();

    @Override // io.bidmachine.media3.common.Player
    @Nullable
    /* synthetic */ Object getCurrentManifest();

    @Override // io.bidmachine.media3.common.Player
    @Nullable
    /* synthetic */ MediaItem getCurrentMediaItem();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ int getCurrentMediaItemIndex();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ int getCurrentPeriodIndex();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ long getCurrentPosition();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ Timeline getCurrentTimeline();

    @Deprecated
    TrackGroupArray getCurrentTrackGroups();

    @Deprecated
    io.bidmachine.media3.exoplayer.trackselection.x getCurrentTrackSelections();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ Tracks getCurrentTracks();

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    /* synthetic */ int getCurrentWindowIndex();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ DeviceInfo getDeviceInfo();

    @Override // io.bidmachine.media3.common.Player
    @IntRange(from = 0)
    /* synthetic */ int getDeviceVolume();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ long getDuration();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ long getMaxSeekToPreviousPosition();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ MediaItem getMediaItemAt(int i10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ int getMediaItemCount();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ MediaMetadata getMediaMetadata();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ int getNextMediaItemIndex();

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    /* synthetic */ int getNextWindowIndex();

    boolean getPauseAtEndOfMediaItems();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ boolean getPlayWhenReady();

    Looper getPlaybackLooper();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ PlaybackParameters getPlaybackParameters();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ int getPlaybackState();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ int getPlaybackSuppressionReason();

    @Override // io.bidmachine.media3.common.Player
    @Nullable
    ExoPlaybackException getPlayerError();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ MediaMetadata getPlaylistMetadata();

    c getPreloadConfiguration();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ int getPreviousMediaItemIndex();

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    /* synthetic */ int getPreviousWindowIndex();

    j4 getRenderer(int i10);

    int getRendererCount();

    int getRendererType(int i10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ int getRepeatMode();

    @Nullable
    default j4 getSecondaryRenderer(int i10) {
        return null;
    }

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ long getSeekBackIncrement();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ long getSeekForwardIncrement();

    o4 getSeekParameters();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ boolean getShuffleModeEnabled();

    boolean getSkipSilenceEnabled();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ io.bidmachine.media3.common.util.x getSurfaceSize();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ long getTotalBufferedDuration();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ TrackSelectionParameters getTrackSelectionParameters();

    @Nullable
    io.bidmachine.media3.exoplayer.trackselection.y getTrackSelector();

    int getVideoChangeFrameRateStrategy();

    @Nullable
    i getVideoDecoderCounters();

    @Nullable
    Format getVideoFormat();

    int getVideoScalingMode();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ VideoSize getVideoSize();

    @Override // io.bidmachine.media3.common.Player
    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    /* synthetic */ float getVolume();

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    /* synthetic */ boolean hasNext();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ boolean hasNextMediaItem();

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    /* synthetic */ boolean hasNextWindow();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ boolean hasPreviousMediaItem();

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    /* synthetic */ void increaseDeviceVolume();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void increaseDeviceVolume(int i10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ boolean isCommandAvailable(int i10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ boolean isCurrentMediaItemDynamic();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ boolean isCurrentMediaItemLive();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ boolean isCurrentMediaItemSeekable();

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    /* synthetic */ boolean isCurrentWindowDynamic();

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    /* synthetic */ boolean isCurrentWindowLive();

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    /* synthetic */ boolean isCurrentWindowSeekable();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ boolean isDeviceMuted();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ boolean isLoading();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ boolean isPlaying();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ boolean isPlayingAd();

    boolean isReleased();

    boolean isSleepingForOffload();

    boolean isTunnelingEnabled();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void moveMediaItem(int i10, int i11);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void moveMediaItems(int i10, int i11, int i12);

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    /* synthetic */ void next();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void pause();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void play();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void prepare();

    @Deprecated
    void prepare(io.bidmachine.media3.exoplayer.source.z zVar);

    @Deprecated
    void prepare(io.bidmachine.media3.exoplayer.source.z zVar, boolean z10, boolean z11);

    @Override // io.bidmachine.media3.common.Player
    void release();

    void removeAnalyticsListener(io.bidmachine.media3.exoplayer.analytics.a aVar);

    void removeAudioOffloadListener(a aVar);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void removeListener(Player.c cVar);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void removeMediaItem(int i10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void removeMediaItems(int i10, int i11);

    @Override // io.bidmachine.media3.common.Player
    void replaceMediaItem(int i10, MediaItem mediaItem);

    @Override // io.bidmachine.media3.common.Player
    void replaceMediaItems(int i10, int i11, List<MediaItem> list);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void seekBack();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void seekForward();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void seekTo(int i10, long j10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void seekTo(long j10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void seekToDefaultPosition();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void seekToDefaultPosition(int i10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void seekToNext();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void seekToNextMediaItem();

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    /* synthetic */ void seekToNextWindow();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void seekToPrevious();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void seekToPreviousMediaItem();

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    /* synthetic */ void seekToPreviousWindow();

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setAudioAttributes(AudioAttributes audioAttributes, boolean z10);

    void setAudioSessionId(int i10);

    void setAuxEffectInfo(io.bidmachine.media3.common.d dVar);

    void setCameraMotionListener(io.bidmachine.media3.exoplayer.video.spherical.a aVar);

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    /* synthetic */ void setDeviceMuted(boolean z10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setDeviceMuted(boolean z10, int i10);

    @Override // io.bidmachine.media3.common.Player
    @Deprecated
    /* synthetic */ void setDeviceVolume(@IntRange(from = 0) int i10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setDeviceVolume(@IntRange(from = 0) int i10, int i11);

    void setForegroundMode(boolean z10);

    void setHandleAudioBecomingNoisy(boolean z10);

    void setImageOutput(@Nullable ImageOutput imageOutput);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setMediaItem(MediaItem mediaItem);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setMediaItem(MediaItem mediaItem, long j10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setMediaItem(MediaItem mediaItem, boolean z10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setMediaItems(List list);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setMediaItems(List list, int i10, long j10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setMediaItems(List list, boolean z10);

    void setMediaSource(io.bidmachine.media3.exoplayer.source.z zVar);

    void setMediaSource(io.bidmachine.media3.exoplayer.source.z zVar, long j10);

    void setMediaSource(io.bidmachine.media3.exoplayer.source.z zVar, boolean z10);

    void setMediaSources(List<io.bidmachine.media3.exoplayer.source.z> list);

    void setMediaSources(List<io.bidmachine.media3.exoplayer.source.z> list, int i10, long j10);

    void setMediaSources(List<io.bidmachine.media3.exoplayer.source.z> list, boolean z10);

    void setPauseAtEndOfMediaItems(boolean z10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setPlayWhenReady(boolean z10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setPlaybackParameters(PlaybackParameters playbackParameters);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setPlaybackSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float f10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setPlaylistMetadata(MediaMetadata mediaMetadata);

    @RequiresApi(23)
    void setPreferredAudioDevice(@Nullable AudioDeviceInfo audioDeviceInfo);

    void setPreloadConfiguration(c cVar);

    void setPriority(int i10);

    void setPriorityTaskManager(@Nullable PriorityTaskManager priorityTaskManager);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setRepeatMode(int i10);

    void setSeekParameters(@Nullable o4 o4Var);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setShuffleModeEnabled(boolean z10);

    void setShuffleOrder(io.bidmachine.media3.exoplayer.source.y0 y0Var);

    void setSkipSilenceEnabled(boolean z10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters);

    void setVideoChangeFrameRateStrategy(int i10);

    void setVideoEffects(List<Object> list);

    void setVideoFrameMetadataListener(io.bidmachine.media3.exoplayer.video.s sVar);

    void setVideoScalingMode(int i10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setVideoSurface(@Nullable Surface surface);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setVideoSurfaceView(@Nullable SurfaceView surfaceView);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setVideoTextureView(@Nullable TextureView textureView);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void setVolume(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10);

    void setWakeMode(int i10);

    @Override // io.bidmachine.media3.common.Player
    /* synthetic */ void stop();
}
