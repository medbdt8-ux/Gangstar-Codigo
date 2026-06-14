package io.bidmachine.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioDeviceInfo;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.common.collect.ImmutableList;
import com.ironsource.C3411b4;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.DeviceInfo;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.IllegalSeekPositionException;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.MediaLibraryInfo;
import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.PlaybackParameters;
import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.PriorityTaskManager;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.TrackSelectionParameters;
import io.bidmachine.media3.common.Tracks;
import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.common.e0;
import io.bidmachine.media3.common.text.Cue;
import io.bidmachine.media3.common.text.CueGroup;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.e;
import io.bidmachine.media3.common.util.o;
import io.bidmachine.media3.exoplayer.ExoPlayer;
import io.bidmachine.media3.exoplayer.ExoPlayerImpl;
import io.bidmachine.media3.exoplayer.analytics.MediaMetricsListener;
import io.bidmachine.media3.exoplayer.audio.AudioSink;
import io.bidmachine.media3.exoplayer.d;
import io.bidmachine.media3.exoplayer.e5;
import io.bidmachine.media3.exoplayer.f4;
import io.bidmachine.media3.exoplayer.g5;
import io.bidmachine.media3.exoplayer.h3;
import io.bidmachine.media3.exoplayer.h4;
import io.bidmachine.media3.exoplayer.image.ImageOutput;
import io.bidmachine.media3.exoplayer.source.MaskingMediaSource;
import io.bidmachine.media3.exoplayer.source.TrackGroupArray;
import io.bidmachine.media3.exoplayer.source.y0;
import io.bidmachine.media3.exoplayer.source.z;
import io.bidmachine.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes9.dex */
final class ExoPlayerImpl extends io.bidmachine.media3.common.e implements ExoPlayer {
    private final c A;
    private long A0;
    private final io.bidmachine.media3.exoplayer.d B;
    private final e5 C;
    private final j5 D;
    private final m5 E;
    private final long F;
    private final g5 G;
    private final io.bidmachine.media3.common.util.e H;
    private int I;
    private boolean J;
    private int K;
    private int L;
    private boolean M;
    private boolean N;
    private o4 O;
    private io.bidmachine.media3.exoplayer.source.y0 P;
    private ExoPlayer.c Q;
    private boolean R;
    private Player.Commands S;
    private MediaMetadata T;
    private MediaMetadata U;
    private Format V;
    private Format W;
    private Object X;
    private Surface Y;
    private SurfaceHolder Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private SphericalGLSurfaceView f58491a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.bidmachine.media3.exoplayer.trackselection.z f58492b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f58493b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Player.Commands f58494c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private TextureView f58495c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.g f58496d = new io.bidmachine.media3.common.util.g();

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f58497d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f58498e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f58499e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Player f58500f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private io.bidmachine.media3.common.util.x f58501f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j4[] f58502g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private i f58503g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j4[] f58504h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private i f58505h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.trackselection.y f58506i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private AudioAttributes f58507i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.l f58508j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private float f58509j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final h3.f f58510k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f58511k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final h3 f58512l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private CueGroup f58513l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.o f58514m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private io.bidmachine.media3.exoplayer.video.s f58515m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final CopyOnWriteArraySet f58516n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private io.bidmachine.media3.exoplayer.video.spherical.a f58517n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Timeline.Period f58518o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f58519o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f58520p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f58521p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f58522q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f58523q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final z.a f58524r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private PriorityTaskManager f58525r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final r7.a f58526s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f58527s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Looper f58528t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f58529t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.upstream.b f58530u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private DeviceInfo f58531u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f58532v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private VideoSize f58533v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f58534w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private MediaMetadata f58535w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final long f58536x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private PlaybackInfo f58537x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.f f58538y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f58539y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final b f58540z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f58541z0;

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(31)
    static final class Api31 {
        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b(Context context, boolean z10, ExoPlayerImpl exoPlayerImpl, r7.b2 b2Var) {
            MediaMetricsListener mediaMetricsListenerCreate = MediaMetricsListener.create(context);
            if (mediaMetricsListenerCreate == null) {
                Log.w("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return;
            }
            if (z10) {
                exoPlayerImpl.addAnalyticsListener(mediaMetricsListenerCreate);
            }
            b2Var.setLogSessionId(mediaMetricsListenerCreate.getLogSessionId());
        }

        public static void registerMediaMetricsListener(final Context context, final ExoPlayerImpl exoPlayerImpl, final boolean z10, final r7.b2 b2Var) {
            exoPlayerImpl.getClock().createHandler(exoPlayerImpl.getPlaybackLooper(), null).post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.t2
                @Override // java.lang.Runnable
                public final void run() {
                    ExoPlayerImpl.Api31.b(context, z10, exoPlayerImpl, b2Var);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class b implements io.bidmachine.media3.exoplayer.video.f0, io.bidmachine.media3.exoplayer.audio.o, b8.h, x7.b, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.b, d.b, e5.b, ExoPlayer.a {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(Player.c cVar) {
            cVar.onMediaMetadataChanged(ExoPlayerImpl.this.T);
        }

        @Override // io.bidmachine.media3.exoplayer.d.b
        public void onAudioBecomingNoisy() {
            ExoPlayerImpl.this.G1(false, 3);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.o
        public void onAudioCodecError(Exception exc) {
            ExoPlayerImpl.this.f58526s.onAudioCodecError(exc);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.o
        public void onAudioDecoderInitialized(String str, long j10, long j11) {
            ExoPlayerImpl.this.f58526s.onAudioDecoderInitialized(str, j10, j11);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.o
        public void onAudioDecoderReleased(String str) {
            ExoPlayerImpl.this.f58526s.onAudioDecoderReleased(str);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.o
        public void onAudioDisabled(i iVar) {
            ExoPlayerImpl.this.f58526s.onAudioDisabled(iVar);
            ExoPlayerImpl.this.W = null;
            ExoPlayerImpl.this.f58505h0 = null;
        }

        @Override // io.bidmachine.media3.exoplayer.audio.o
        public void onAudioEnabled(i iVar) {
            ExoPlayerImpl.this.f58505h0 = iVar;
            ExoPlayerImpl.this.f58526s.onAudioEnabled(iVar);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.o
        public void onAudioInputFormatChanged(Format format, @Nullable j jVar) {
            ExoPlayerImpl.this.W = format;
            ExoPlayerImpl.this.f58526s.onAudioInputFormatChanged(format, jVar);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.o
        public void onAudioPositionAdvancing(long j10) {
            ExoPlayerImpl.this.f58526s.onAudioPositionAdvancing(j10);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.o
        public void onAudioSinkError(Exception exc) {
            ExoPlayerImpl.this.f58526s.onAudioSinkError(exc);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.o
        public void onAudioTrackInitialized(AudioSink.a aVar) {
            ExoPlayerImpl.this.f58526s.onAudioTrackInitialized(aVar);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.o
        public void onAudioTrackReleased(AudioSink.a aVar) {
            ExoPlayerImpl.this.f58526s.onAudioTrackReleased(aVar);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.o
        public void onAudioUnderrun(int i10, long j10, long j11) {
            ExoPlayerImpl.this.f58526s.onAudioUnderrun(i10, j10, j11);
        }

        @Override // b8.h
        public void onCues(final List<Cue> list) {
            ExoPlayerImpl.this.f58514m.sendEvent(27, new o.a() { // from class: io.bidmachine.media3.exoplayer.c3
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ((Player.c) obj).onCues((List<Cue>) list);
                }
            });
        }

        @Override // io.bidmachine.media3.exoplayer.video.f0
        public void onDroppedFrames(int i10, long j10) {
            ExoPlayerImpl.this.f58526s.onDroppedFrames(i10, j10);
        }

        @Override // x7.b
        public void onMetadata(final io.bidmachine.media3.common.r rVar) {
            ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
            exoPlayerImpl.f58535w0 = exoPlayerImpl.f58535w0.buildUpon().populateFromMetadata(rVar).build();
            MediaMetadata mediaMetadataS0 = ExoPlayerImpl.this.s0();
            if (!mediaMetadataS0.equals(ExoPlayerImpl.this.T)) {
                ExoPlayerImpl.this.T = mediaMetadataS0;
                ExoPlayerImpl.this.f58514m.queueEvent(14, new o.a() { // from class: io.bidmachine.media3.exoplayer.z2
                    @Override // io.bidmachine.media3.common.util.o.a
                    public final void invoke(Object obj) {
                        this.f61458a.k((Player.c) obj);
                    }
                });
            }
            ExoPlayerImpl.this.f58514m.queueEvent(28, new o.a() { // from class: io.bidmachine.media3.exoplayer.a3
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ((Player.c) obj).onMetadata(rVar);
                }
            });
            ExoPlayerImpl.this.f58514m.flushEvents();
        }

        @Override // io.bidmachine.media3.exoplayer.ExoPlayer.a
        public /* bridge */ /* synthetic */ void onOffloadedPlayback(boolean z10) {
            super.onOffloadedPlayback(z10);
        }

        @Override // io.bidmachine.media3.exoplayer.video.f0
        public void onRenderedFirstFrame(Object obj, long j10) {
            ExoPlayerImpl.this.f58526s.onRenderedFirstFrame(obj, j10);
            if (ExoPlayerImpl.this.X == obj) {
                ExoPlayerImpl.this.f58514m.sendEvent(26, new o.a() { // from class: io.bidmachine.media3.exoplayer.w2
                    @Override // io.bidmachine.media3.common.util.o.a
                    public final void invoke(Object obj2) {
                        ((Player.c) obj2).onRenderedFirstFrame();
                    }
                });
            }
        }

        @Override // io.bidmachine.media3.exoplayer.audio.o
        public void onSkipSilenceEnabledChanged(final boolean z10) {
            if (ExoPlayerImpl.this.f58511k0 == z10) {
                return;
            }
            ExoPlayerImpl.this.f58511k0 = z10;
            ExoPlayerImpl.this.f58514m.sendEvent(23, new o.a() { // from class: io.bidmachine.media3.exoplayer.x2
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ((Player.c) obj).onSkipSilenceEnabledChanged(z10);
                }
            });
        }

        @Override // io.bidmachine.media3.exoplayer.ExoPlayer.a
        public void onSleepingForOffloadChanged(boolean z10) {
            ExoPlayerImpl.this.J1();
        }

        @Override // io.bidmachine.media3.exoplayer.e5.b
        public void onStreamTypeChanged(int i10) {
            final DeviceInfo deviceInfoV0 = ExoPlayerImpl.v0(ExoPlayerImpl.this.C);
            if (deviceInfoV0.equals(ExoPlayerImpl.this.f58531u0)) {
                return;
            }
            ExoPlayerImpl.this.f58531u0 = deviceInfoV0;
            ExoPlayerImpl.this.f58514m.sendEvent(29, new o.a() { // from class: io.bidmachine.media3.exoplayer.v2
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ((Player.c) obj).onDeviceInfoChanged(deviceInfoV0);
                }
            });
        }

        @Override // io.bidmachine.media3.exoplayer.e5.b
        public void onStreamVolumeChanged(final int i10, final boolean z10) {
            ExoPlayerImpl.this.f58514m.sendEvent(30, new o.a() { // from class: io.bidmachine.media3.exoplayer.u2
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ((Player.c) obj).onDeviceVolumeChanged(i10, z10);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            ExoPlayerImpl.this.B1(surfaceTexture);
            ExoPlayerImpl.this.q1(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            ExoPlayerImpl.this.C1(null);
            ExoPlayerImpl.this.q1(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            ExoPlayerImpl.this.q1(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // io.bidmachine.media3.exoplayer.video.f0
        public void onVideoCodecError(Exception exc) {
            ExoPlayerImpl.this.f58526s.onVideoCodecError(exc);
        }

        @Override // io.bidmachine.media3.exoplayer.video.f0
        public void onVideoDecoderInitialized(String str, long j10, long j11) {
            ExoPlayerImpl.this.f58526s.onVideoDecoderInitialized(str, j10, j11);
        }

        @Override // io.bidmachine.media3.exoplayer.video.f0
        public void onVideoDecoderReleased(String str) {
            ExoPlayerImpl.this.f58526s.onVideoDecoderReleased(str);
        }

        @Override // io.bidmachine.media3.exoplayer.video.f0
        public void onVideoDisabled(i iVar) {
            ExoPlayerImpl.this.f58526s.onVideoDisabled(iVar);
            ExoPlayerImpl.this.V = null;
            ExoPlayerImpl.this.f58503g0 = null;
        }

        @Override // io.bidmachine.media3.exoplayer.video.f0
        public void onVideoEnabled(i iVar) {
            ExoPlayerImpl.this.f58503g0 = iVar;
            ExoPlayerImpl.this.f58526s.onVideoEnabled(iVar);
        }

        @Override // io.bidmachine.media3.exoplayer.video.f0
        public void onVideoFrameProcessingOffset(long j10, int i10) {
            ExoPlayerImpl.this.f58526s.onVideoFrameProcessingOffset(j10, i10);
        }

        @Override // io.bidmachine.media3.exoplayer.video.f0
        public void onVideoInputFormatChanged(Format format, @Nullable j jVar) {
            ExoPlayerImpl.this.V = format;
            ExoPlayerImpl.this.f58526s.onVideoInputFormatChanged(format, jVar);
        }

        @Override // io.bidmachine.media3.exoplayer.video.f0
        public void onVideoSizeChanged(final VideoSize videoSize) {
            ExoPlayerImpl.this.f58533v0 = videoSize;
            ExoPlayerImpl.this.f58514m.sendEvent(25, new o.a() { // from class: io.bidmachine.media3.exoplayer.b3
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ((Player.c) obj).onVideoSizeChanged(videoSize);
                }
            });
        }

        @Override // io.bidmachine.media3.exoplayer.video.spherical.SphericalGLSurfaceView.b
        public void onVideoSurfaceCreated(Surface surface) {
            ExoPlayerImpl.this.C1(surface);
        }

        @Override // io.bidmachine.media3.exoplayer.video.spherical.SphericalGLSurfaceView.b
        public void onVideoSurfaceDestroyed(Surface surface) {
            ExoPlayerImpl.this.C1(null);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            ExoPlayerImpl.this.q1(i11, i12);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (ExoPlayerImpl.this.f58493b0) {
                ExoPlayerImpl.this.C1(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (ExoPlayerImpl.this.f58493b0) {
                ExoPlayerImpl.this.C1(null);
            }
            ExoPlayerImpl.this.q1(0, 0);
        }

        @Override // b8.h
        public void onCues(final CueGroup cueGroup) {
            ExoPlayerImpl.this.f58513l0 = cueGroup;
            ExoPlayerImpl.this.f58514m.sendEvent(27, new o.a() { // from class: io.bidmachine.media3.exoplayer.y2
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ((Player.c) obj).onCues(cueGroup);
                }
            });
        }
    }

    private static final class c implements io.bidmachine.media3.exoplayer.video.s, io.bidmachine.media3.exoplayer.video.spherical.a, h4.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private io.bidmachine.media3.exoplayer.video.s f58543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private io.bidmachine.media3.exoplayer.video.spherical.a f58544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private io.bidmachine.media3.exoplayer.video.s f58545c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private io.bidmachine.media3.exoplayer.video.spherical.a f58546e;

        private c() {
        }

        @Override // io.bidmachine.media3.exoplayer.h4.b
        public void handleMessage(int i10, @Nullable Object obj) {
            if (i10 == 7) {
                this.f58543a = (io.bidmachine.media3.exoplayer.video.s) obj;
                return;
            }
            if (i10 == 8) {
                this.f58544b = (io.bidmachine.media3.exoplayer.video.spherical.a) obj;
                return;
            }
            if (i10 != 10000) {
                return;
            }
            SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
            if (sphericalGLSurfaceView == null) {
                this.f58545c = null;
                this.f58546e = null;
            } else {
                this.f58545c = sphericalGLSurfaceView.getVideoFrameMetadataListener();
                this.f58546e = sphericalGLSurfaceView.getCameraMotionListener();
            }
        }

        @Override // io.bidmachine.media3.exoplayer.video.spherical.a
        public void onCameraMotion(long j10, float[] fArr) {
            io.bidmachine.media3.exoplayer.video.spherical.a aVar = this.f58546e;
            if (aVar != null) {
                aVar.onCameraMotion(j10, fArr);
            }
            io.bidmachine.media3.exoplayer.video.spherical.a aVar2 = this.f58544b;
            if (aVar2 != null) {
                aVar2.onCameraMotion(j10, fArr);
            }
        }

        @Override // io.bidmachine.media3.exoplayer.video.spherical.a
        public void onCameraMotionReset() {
            io.bidmachine.media3.exoplayer.video.spherical.a aVar = this.f58546e;
            if (aVar != null) {
                aVar.onCameraMotionReset();
            }
            io.bidmachine.media3.exoplayer.video.spherical.a aVar2 = this.f58544b;
            if (aVar2 != null) {
                aVar2.onCameraMotionReset();
            }
        }

        @Override // io.bidmachine.media3.exoplayer.video.s
        public void onVideoFrameAboutToBeRendered(long j10, long j11, Format format, @Nullable MediaFormat mediaFormat) {
            io.bidmachine.media3.exoplayer.video.s sVar = this.f58545c;
            if (sVar != null) {
                sVar.onVideoFrameAboutToBeRendered(j10, j11, format, mediaFormat);
            }
            io.bidmachine.media3.exoplayer.video.s sVar2 = this.f58543a;
            if (sVar2 != null) {
                sVar2.onVideoFrameAboutToBeRendered(j10, j11, format, mediaFormat);
            }
        }
    }

    private static final class d implements r3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f58547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.bidmachine.media3.exoplayer.source.z f58548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Timeline f58549c;

        public d(Object obj, MaskingMediaSource maskingMediaSource) {
            this.f58547a = obj;
            this.f58548b = maskingMediaSource;
            this.f58549c = maskingMediaSource.getTimeline();
        }

        @Override // io.bidmachine.media3.exoplayer.r3
        public Timeline getTimeline() {
            return this.f58549c;
        }

        @Override // io.bidmachine.media3.exoplayer.r3
        public Object getUid() {
            return this.f58547a;
        }

        public void updateTimeline(Timeline timeline) {
            this.f58549c = timeline;
        }
    }

    static {
        MediaLibraryInfo.registerModule("media3.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public ExoPlayerImpl(ExoPlayer.b bVar, @Nullable Player player) {
        try {
            Log.i("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.7.1] [" + Util.f58030e + C3411b4.j.f36702e);
            this.f58498e = bVar.f58463a.getApplicationContext();
            this.f58526s = (r7.a) bVar.f58471i.apply(bVar.f58464b);
            this.f58523q0 = bVar.f58473k;
            this.f58525r0 = bVar.f58474l;
            this.f58507i0 = bVar.f58475m;
            this.f58497d0 = bVar.f58481s;
            this.f58499e0 = bVar.f58482t;
            this.f58511k0 = bVar.f58479q;
            this.F = bVar.B;
            b bVar2 = new b();
            this.f58540z = bVar2;
            this.A = new c();
            Handler handler = new Handler(bVar.f58472j);
            n4 n4Var = (n4) bVar.f58466d.get();
            j4[] j4VarArrCreateRenderers = n4Var.createRenderers(handler, bVar2, bVar2, bVar2, bVar2);
            this.f58502g = j4VarArrCreateRenderers;
            Assertions.checkState(j4VarArrCreateRenderers.length > 0);
            this.f58504h = new j4[j4VarArrCreateRenderers.length];
            int i10 = 0;
            while (true) {
                j4[] j4VarArr = this.f58504h;
                if (i10 >= j4VarArr.length) {
                    break;
                }
                j4 j4Var = this.f58502g[i10];
                b bVar3 = this.f58540z;
                j4VarArr[i10] = n4Var.createSecondaryRenderer(j4Var, handler, bVar3, bVar3, bVar3, bVar3);
                i10++;
            }
            io.bidmachine.media3.exoplayer.trackselection.y yVar = (io.bidmachine.media3.exoplayer.trackselection.y) bVar.f58468f.get();
            this.f58506i = yVar;
            this.f58524r = (z.a) bVar.f58467e.get();
            io.bidmachine.media3.exoplayer.upstream.b bVar4 = (io.bidmachine.media3.exoplayer.upstream.b) bVar.f58470h.get();
            this.f58530u = bVar4;
            this.f58522q = bVar.f58483u;
            this.O = bVar.f58484v;
            this.f58532v = bVar.f58485w;
            this.f58534w = bVar.f58486x;
            this.f58536x = bVar.f58487y;
            this.R = bVar.C;
            Looper looper = bVar.f58472j;
            this.f58528t = looper;
            io.bidmachine.media3.common.util.f fVar = bVar.f58464b;
            this.f58538y = fVar;
            Player player2 = player == null ? this : player;
            this.f58500f = player2;
            this.f58514m = new io.bidmachine.media3.common.util.o(looper, fVar, new o.b() { // from class: io.bidmachine.media3.exoplayer.d2
                @Override // io.bidmachine.media3.common.util.o.b
                public final void invoke(Object obj, io.bidmachine.media3.common.j jVar) {
                    this.f58981a.J0((Player.c) obj, jVar);
                }
            });
            this.f58516n = new CopyOnWriteArraySet();
            this.f58520p = new ArrayList();
            this.P = new y0.a(0);
            this.Q = ExoPlayer.c.f58489b;
            j4[] j4VarArr2 = this.f58502g;
            io.bidmachine.media3.exoplayer.trackselection.z zVar = new io.bidmachine.media3.exoplayer.trackselection.z(new l4[j4VarArr2.length], new io.bidmachine.media3.exoplayer.trackselection.t[j4VarArr2.length], Tracks.f57773b, null);
            this.f58492b = zVar;
            this.f58518o = new Timeline.Period();
            Player.Commands commandsBuild = new Player.Commands.a().addAll(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32).addIf(29, yVar.isSetParametersSupported()).addIf(23, bVar.f58480r).addIf(25, bVar.f58480r).addIf(33, bVar.f58480r).addIf(26, bVar.f58480r).addIf(34, bVar.f58480r).build();
            this.f58494c = commandsBuild;
            this.S = new Player.Commands.a().addAll(commandsBuild).add(4).add(10).build();
            this.f58508j = fVar.createHandler(looper, null);
            h3.f fVar2 = new h3.f() { // from class: io.bidmachine.media3.exoplayer.e2
                @Override // io.bidmachine.media3.exoplayer.h3.f
                public final void onPlaybackInfoUpdate(h3.e eVar) {
                    this.f59341a.L0(eVar);
                }
            };
            this.f58510k = fVar2;
            this.f58537x0 = PlaybackInfo.createDummy(zVar);
            this.f58526s.setPlayer(player2, looper);
            r7.b2 b2Var = new r7.b2(bVar.H);
            h3 h3Var = new h3(this.f58498e, this.f58502g, this.f58504h, yVar, zVar, (k3) bVar.f58469g.get(), bVar4, this.I, this.J, this.f58526s, this.O, bVar.f58488z, bVar.A, this.R, bVar.I, looper, fVar, fVar2, b2Var, bVar.E, this.Q);
            this.f58512l = h3Var;
            Looper playbackLooper = h3Var.getPlaybackLooper();
            this.f58509j0 = 1.0f;
            this.I = 0;
            MediaMetadata mediaMetadata = MediaMetadata.K;
            this.T = mediaMetadata;
            this.U = mediaMetadata;
            this.f58535w0 = mediaMetadata;
            this.f58539y0 = -1;
            this.f58513l0 = CueGroup.f57952c;
            this.f58519o0 = true;
            addListener(this.f58526s);
            bVar4.addEventListener(new Handler(looper), this.f58526s);
            addAudioOffloadListener(this.f58540z);
            long j10 = bVar.f58465c;
            if (j10 > 0) {
                h3Var.experimentalSetForegroundModeTimeoutMs(j10);
            }
            if (Util.f58026a >= 31) {
                Api31.registerMediaMetricsListener(this.f58498e, this, bVar.D, b2Var);
            }
            io.bidmachine.media3.common.util.e eVar = new io.bidmachine.media3.common.util.e(0, playbackLooper, looper, fVar, new e.a() { // from class: io.bidmachine.media3.exoplayer.f2
                @Override // io.bidmachine.media3.common.util.e.a
                public final void onStateChanged(Object obj, Object obj2) {
                    this.f59363a.r1(((Integer) obj).intValue(), ((Integer) obj2).intValue());
                }
            });
            this.H = eVar;
            eVar.runInBackground(new Runnable() { // from class: io.bidmachine.media3.exoplayer.g2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f59398a.M0();
                }
            });
            io.bidmachine.media3.exoplayer.d dVar = new io.bidmachine.media3.exoplayer.d(bVar.f58463a, playbackLooper, bVar.f58472j, this.f58540z, fVar);
            this.B = dVar;
            dVar.setEnabled(bVar.f58478p);
            if (bVar.G) {
                g5 g5Var = bVar.J;
                this.G = g5Var;
                g5Var.enable(new g5.a() { // from class: io.bidmachine.media3.exoplayer.h2
                    @Override // io.bidmachine.media3.exoplayer.g5.a
                    public final void onSelectedOutputSuitabilityChanged(boolean z10) {
                        this.f59422a.s1(z10);
                    }
                }, this.f58498e, looper, playbackLooper, fVar);
            } else {
                this.G = null;
            }
            if (bVar.f58480r) {
                this.C = new e5(bVar.f58463a, this.f58540z, this.f58507i0.getStreamType(), playbackLooper, looper, fVar);
            } else {
                this.C = null;
            }
            j5 j5Var = new j5(bVar.f58463a, playbackLooper, fVar);
            this.D = j5Var;
            j5Var.setEnabled(bVar.f58477o != 0);
            m5 m5Var = new m5(bVar.f58463a, playbackLooper, fVar);
            this.E = m5Var;
            m5Var.setEnabled(bVar.f58477o == 2);
            this.f58531u0 = DeviceInfo.f57248e;
            this.f58533v0 = VideoSize.f57785e;
            this.f58501f0 = io.bidmachine.media3.common.util.x.f58137c;
            h3Var.setAudioAttributes(this.f58507i0, bVar.f58476n);
            x1(1, 3, this.f58507i0);
            x1(2, 4, Integer.valueOf(this.f58497d0));
            x1(2, 5, Integer.valueOf(this.f58499e0));
            x1(1, 9, Boolean.valueOf(this.f58511k0));
            x1(2, 7, this.A);
            x1(6, 8, this.A);
            y1(16, Integer.valueOf(this.f58523q0));
            this.f58496d.open();
        } catch (Throwable th) {
            this.f58496d.open();
            throw th;
        }
    }

    private long A0(PlaybackInfo playbackInfo) {
        if (!playbackInfo.f58570b.isAd()) {
            return Util.usToMs(B0(playbackInfo));
        }
        playbackInfo.f58569a.getPeriodByUid(playbackInfo.f58570b.f60800a, this.f58518o);
        return playbackInfo.f58571c == -9223372036854775807L ? playbackInfo.f58569a.getWindow(C0(playbackInfo), this.f57899a).getDefaultPositionMs() : this.f58518o.getPositionInWindowMs() + Util.usToMs(playbackInfo.f58571c);
    }

    private void A1(SurfaceHolder surfaceHolder) {
        this.f58493b0 = false;
        this.Z = surfaceHolder;
        surfaceHolder.addCallback(this.f58540z);
        Surface surface = this.Z.getSurface();
        if (surface == null || !surface.isValid()) {
            q1(0, 0);
        } else {
            Rect surfaceFrame = this.Z.getSurfaceFrame();
            q1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    private long B0(PlaybackInfo playbackInfo) {
        if (playbackInfo.f58569a.isEmpty()) {
            return Util.msToUs(this.A0);
        }
        long estimatedPositionUs = playbackInfo.f58584p ? playbackInfo.getEstimatedPositionUs() : playbackInfo.f58587s;
        return playbackInfo.f58570b.isAd() ? estimatedPositionUs : t1(playbackInfo.f58569a, playbackInfo.f58570b, estimatedPositionUs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B1(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        C1(surface);
        this.Y = surface;
    }

    private int C0(PlaybackInfo playbackInfo) {
        return playbackInfo.f58569a.isEmpty() ? this.f58539y0 : playbackInfo.f58569a.getPeriodByUid(playbackInfo.f58570b.f60800a, this.f58518o).f57650c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C1(Object obj) {
        Object obj2 = this.X;
        boolean z10 = (obj2 == null || obj2 == obj) ? false : true;
        boolean videoOutput = this.f58512l.setVideoOutput(obj, z10 ? this.F : -9223372036854775807L);
        if (z10) {
            Object obj3 = this.X;
            Surface surface = this.Y;
            if (obj3 == surface) {
                surface.release();
                this.Y = null;
            }
        }
        this.X = obj;
        if (videoOutput) {
            return;
        }
        D1(ExoPlaybackException.createForUnexpected(new ExoTimeoutException(3), 1003));
    }

    private Pair D0(Timeline timeline, Timeline timeline2, int i10, long j10) {
        if (timeline.isEmpty() || timeline2.isEmpty()) {
            boolean z10 = !timeline.isEmpty() && timeline2.isEmpty();
            return p1(timeline2, z10 ? -1 : i10, z10 ? -9223372036854775807L : j10);
        }
        Pair<Object, Long> periodPositionUs = timeline.getPeriodPositionUs(this.f57899a, this.f58518o, i10, Util.msToUs(j10));
        Object obj = ((Pair) Util.castNonNull(periodPositionUs)).first;
        if (timeline2.getIndexOfPeriod(obj) != -1) {
            return periodPositionUs;
        }
        int iD0 = h3.D0(this.f57899a, this.f58518o, this.I, this.J, obj, timeline, timeline2);
        return iD0 != -1 ? p1(timeline2, iD0, timeline2.getWindow(iD0, this.f57899a).getDefaultPositionMs()) : p1(timeline2, -1, -9223372036854775807L);
    }

    private void D1(ExoPlaybackException exoPlaybackException) {
        PlaybackInfo playbackInfo = this.f58537x0;
        PlaybackInfo playbackInfoCopyWithLoadingMediaPeriodId = playbackInfo.copyWithLoadingMediaPeriodId(playbackInfo.f58570b);
        playbackInfoCopyWithLoadingMediaPeriodId.f58585q = playbackInfoCopyWithLoadingMediaPeriodId.f58587s;
        playbackInfoCopyWithLoadingMediaPeriodId.f58586r = 0L;
        PlaybackInfo playbackInfoN1 = n1(playbackInfoCopyWithLoadingMediaPeriodId, 1);
        if (exoPlaybackException != null) {
            playbackInfoN1 = playbackInfoN1.copyWithPlaybackError(exoPlaybackException);
        }
        this.K++;
        this.f58512l.stop();
        H1(playbackInfoN1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    private Player.PositionInfo E0(long j10) {
        MediaItem mediaItem;
        Object obj;
        int indexOfPeriod;
        Object obj2;
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        if (this.f58537x0.f58569a.isEmpty()) {
            mediaItem = null;
            obj = null;
            indexOfPeriod = -1;
            obj2 = null;
        } else {
            PlaybackInfo playbackInfo = this.f58537x0;
            Object obj3 = playbackInfo.f58570b.f60800a;
            playbackInfo.f58569a.getPeriodByUid(obj3, this.f58518o);
            indexOfPeriod = this.f58537x0.f58569a.getIndexOfPeriod(obj3);
            obj = obj3;
            obj2 = this.f58537x0.f58569a.getWindow(currentMediaItemIndex, this.f57899a).f57665a;
            mediaItem = this.f57899a.f57667c;
        }
        long jUsToMs = Util.usToMs(j10);
        long jUsToMs2 = this.f58537x0.f58570b.isAd() ? Util.usToMs(G0(this.f58537x0)) : jUsToMs;
        z.b bVar = this.f58537x0.f58570b;
        return new Player.PositionInfo(obj2, currentMediaItemIndex, mediaItem, obj, indexOfPeriod, jUsToMs, jUsToMs2, bVar.f60801b, bVar.f60802c);
    }

    private void E1() {
        Player.Commands commands = this.S;
        Player.Commands availableCommands = Util.getAvailableCommands(this.f58500f, this.f58494c);
        this.S = availableCommands;
        if (availableCommands.equals(commands)) {
            return;
        }
        this.f58514m.queueEvent(13, new o.a() { // from class: io.bidmachine.media3.exoplayer.l2
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                this.f59955a.Y0((Player.c) obj);
            }
        });
    }

    private Player.PositionInfo F0(int i10, PlaybackInfo playbackInfo, int i11) {
        int i12;
        Object obj;
        MediaItem mediaItem;
        Object obj2;
        int i13;
        long jG0;
        long jG02;
        Timeline.Period period = new Timeline.Period();
        if (playbackInfo.f58569a.isEmpty()) {
            i12 = i11;
            obj = null;
            mediaItem = null;
            obj2 = null;
            i13 = -1;
        } else {
            Object obj3 = playbackInfo.f58570b.f60800a;
            playbackInfo.f58569a.getPeriodByUid(obj3, period);
            int i14 = period.f57650c;
            int indexOfPeriod = playbackInfo.f58569a.getIndexOfPeriod(obj3);
            Object obj4 = playbackInfo.f58569a.getWindow(i14, this.f57899a).f57665a;
            mediaItem = this.f57899a.f57667c;
            obj2 = obj3;
            i13 = indexOfPeriod;
            obj = obj4;
            i12 = i14;
        }
        if (i10 == 0) {
            if (playbackInfo.f58570b.isAd()) {
                z.b bVar = playbackInfo.f58570b;
                jG0 = period.getAdDurationUs(bVar.f60801b, bVar.f60802c);
                jG02 = G0(playbackInfo);
            } else {
                jG0 = playbackInfo.f58570b.f60804e != -1 ? G0(this.f58537x0) : period.f57652e + period.f57651d;
                jG02 = jG0;
            }
        } else if (playbackInfo.f58570b.isAd()) {
            jG0 = playbackInfo.f58587s;
            jG02 = G0(playbackInfo);
        } else {
            jG0 = period.f57652e + playbackInfo.f58587s;
            jG02 = jG0;
        }
        long jUsToMs = Util.usToMs(jG0);
        long jUsToMs2 = Util.usToMs(jG02);
        z.b bVar2 = playbackInfo.f58570b;
        return new Player.PositionInfo(obj, i12, mediaItem, obj2, i13, jUsToMs, jUsToMs2, bVar2.f60801b, bVar2.f60802c);
    }

    private void F1(int i10, int i11, List list) {
        this.K++;
        this.f58512l.updateMediaSourcesWithMediaItems(i10, i11, list);
        for (int i12 = i10; i12 < i11; i12++) {
            d dVar = (d) this.f58520p.get(i12);
            dVar.updateTimeline(new io.bidmachine.media3.exoplayer.source.g1(dVar.getTimeline(), (MediaItem) list.get(i12 - i10)));
        }
        H1(this.f58537x0.copyWithTimeline(w0()), 0, false, 4, -9223372036854775807L, -1, false);
    }

    private static long G0(PlaybackInfo playbackInfo) {
        Timeline.Window window = new Timeline.Window();
        Timeline.Period period = new Timeline.Period();
        playbackInfo.f58569a.getPeriodByUid(playbackInfo.f58570b.f60800a, period);
        return playbackInfo.f58571c == -9223372036854775807L ? playbackInfo.f58569a.getWindow(period.f57650c, window).getDefaultPositionUs() : period.getPositionInWindowUs() + playbackInfo.f58571c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G1(boolean z10, int i10) {
        int iU0 = u0(z10);
        PlaybackInfo playbackInfoCopyWithEstimatedPosition = this.f58537x0;
        if (playbackInfoCopyWithEstimatedPosition.f58580l == z10 && playbackInfoCopyWithEstimatedPosition.f58582n == iU0 && playbackInfoCopyWithEstimatedPosition.f58581m == i10) {
            return;
        }
        this.K++;
        if (playbackInfoCopyWithEstimatedPosition.f58584p) {
            playbackInfoCopyWithEstimatedPosition = playbackInfoCopyWithEstimatedPosition.copyWithEstimatedPosition();
        }
        PlaybackInfo playbackInfoCopyWithPlayWhenReady = playbackInfoCopyWithEstimatedPosition.copyWithPlayWhenReady(z10, i10, iU0);
        this.f58512l.setPlayWhenReady(z10, i10, iU0);
        H1(playbackInfoCopyWithPlayWhenReady, 0, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public void K0(h3.e eVar) {
        long jT1;
        int i10 = this.K - eVar.f59469c;
        this.K = i10;
        boolean z10 = true;
        if (eVar.f59470d) {
            this.L = eVar.f59471e;
            this.M = true;
        }
        if (i10 == 0) {
            Timeline timeline = eVar.f59468b.f58569a;
            if (!this.f58537x0.f58569a.isEmpty() && timeline.isEmpty()) {
                this.f58539y0 = -1;
                this.A0 = 0L;
                this.f58541z0 = 0;
            }
            if (!timeline.isEmpty()) {
                List listL = ((i4) timeline).l();
                Assertions.checkState(listL.size() == this.f58520p.size());
                for (int i11 = 0; i11 < listL.size(); i11++) {
                    ((d) this.f58520p.get(i11)).updateTimeline((Timeline) listL.get(i11));
                }
            }
            long j10 = -9223372036854775807L;
            if (this.M) {
                if (eVar.f59468b.f58570b.equals(this.f58537x0.f58570b) && eVar.f59468b.f58572d == this.f58537x0.f58587s) {
                    z10 = false;
                }
                if (z10) {
                    if (timeline.isEmpty() || eVar.f59468b.f58570b.isAd()) {
                        jT1 = eVar.f59468b.f58572d;
                    } else {
                        PlaybackInfo playbackInfo = eVar.f59468b;
                        jT1 = t1(timeline, playbackInfo.f58570b, playbackInfo.f58572d);
                    }
                    j10 = jT1;
                }
            } else {
                z10 = false;
            }
            this.M = false;
            H1(eVar.f59468b, 1, z10, this.L, j10, -1, false);
        }
    }

    private void H1(final PlaybackInfo playbackInfo, final int i10, boolean z10, final int i11, long j10, int i12, boolean z11) {
        PlaybackInfo playbackInfo2 = this.f58537x0;
        this.f58537x0 = playbackInfo;
        boolean zEquals = playbackInfo2.f58569a.equals(playbackInfo.f58569a);
        Pair pairZ0 = z0(playbackInfo, playbackInfo2, z10, i11, !zEquals, z11);
        boolean zBooleanValue = ((Boolean) pairZ0.first).booleanValue();
        final int iIntValue = ((Integer) pairZ0.second).intValue();
        if (zBooleanValue) {
            mediaItem = playbackInfo.f58569a.isEmpty() ? null : playbackInfo.f58569a.getWindow(playbackInfo.f58569a.getPeriodByUid(playbackInfo.f58570b.f60800a, this.f58518o).f57650c, this.f57899a).f57667c;
            this.f58535w0 = MediaMetadata.K;
        }
        if (zBooleanValue || !playbackInfo2.f58578j.equals(playbackInfo.f58578j)) {
            this.f58535w0 = this.f58535w0.buildUpon().populateFromMetadata(playbackInfo.f58578j).build();
        }
        MediaMetadata mediaMetadataS0 = s0();
        boolean zEquals2 = mediaMetadataS0.equals(this.T);
        this.T = mediaMetadataS0;
        boolean z12 = playbackInfo2.f58580l != playbackInfo.f58580l;
        boolean z13 = playbackInfo2.f58573e != playbackInfo.f58573e;
        if (z13 || z12) {
            J1();
        }
        boolean z14 = playbackInfo2.f58575g;
        boolean z15 = playbackInfo.f58575g;
        boolean z16 = z14 != z15;
        if (z16) {
            I1(z15);
        }
        if (!zEquals) {
            this.f58514m.queueEvent(0, new o.a() { // from class: io.bidmachine.media3.exoplayer.r2
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.Z0(playbackInfo, i10, (Player.c) obj);
                }
            });
        }
        if (z10) {
            final Player.PositionInfo positionInfoF0 = F0(i11, playbackInfo2, i12);
            final Player.PositionInfo positionInfoE0 = E0(j10);
            this.f58514m.queueEvent(11, new o.a() { // from class: io.bidmachine.media3.exoplayer.q1
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.a1(i11, positionInfoF0, positionInfoE0, (Player.c) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f58514m.queueEvent(1, new o.a() { // from class: io.bidmachine.media3.exoplayer.r1
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ((Player.c) obj).onMediaItemTransition(mediaItem, iIntValue);
                }
            });
        }
        if (playbackInfo2.f58574f != playbackInfo.f58574f) {
            this.f58514m.queueEvent(10, new o.a() { // from class: io.bidmachine.media3.exoplayer.s1
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.c1(playbackInfo, (Player.c) obj);
                }
            });
            if (playbackInfo.f58574f != null) {
                this.f58514m.queueEvent(10, new o.a() { // from class: io.bidmachine.media3.exoplayer.t1
                    @Override // io.bidmachine.media3.common.util.o.a
                    public final void invoke(Object obj) {
                        ExoPlayerImpl.d1(playbackInfo, (Player.c) obj);
                    }
                });
            }
        }
        io.bidmachine.media3.exoplayer.trackselection.z zVar = playbackInfo2.f58577i;
        io.bidmachine.media3.exoplayer.trackselection.z zVar2 = playbackInfo.f58577i;
        if (zVar != zVar2) {
            this.f58506i.onSelectionActivated(zVar2.f60986e);
            this.f58514m.queueEvent(2, new o.a() { // from class: io.bidmachine.media3.exoplayer.u1
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.e1(playbackInfo, (Player.c) obj);
                }
            });
        }
        if (!zEquals2) {
            final MediaMetadata mediaMetadata = this.T;
            this.f58514m.queueEvent(14, new o.a() { // from class: io.bidmachine.media3.exoplayer.v1
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ((Player.c) obj).onMediaMetadataChanged(mediaMetadata);
                }
            });
        }
        if (z16) {
            this.f58514m.queueEvent(3, new o.a() { // from class: io.bidmachine.media3.exoplayer.w1
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.g1(playbackInfo, (Player.c) obj);
                }
            });
        }
        if (z13 || z12) {
            this.f58514m.queueEvent(-1, new o.a() { // from class: io.bidmachine.media3.exoplayer.y1
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.h1(playbackInfo, (Player.c) obj);
                }
            });
        }
        if (z13) {
            this.f58514m.queueEvent(4, new o.a() { // from class: io.bidmachine.media3.exoplayer.z1
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.i1(playbackInfo, (Player.c) obj);
                }
            });
        }
        if (z12 || playbackInfo2.f58581m != playbackInfo.f58581m) {
            this.f58514m.queueEvent(5, new o.a() { // from class: io.bidmachine.media3.exoplayer.s2
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.j1(playbackInfo, (Player.c) obj);
                }
            });
        }
        if (playbackInfo2.f58582n != playbackInfo.f58582n) {
            this.f58514m.queueEvent(6, new o.a() { // from class: io.bidmachine.media3.exoplayer.n1
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.k1(playbackInfo, (Player.c) obj);
                }
            });
        }
        if (playbackInfo2.isPlaying() != playbackInfo.isPlaying()) {
            this.f58514m.queueEvent(7, new o.a() { // from class: io.bidmachine.media3.exoplayer.o1
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.l1(playbackInfo, (Player.c) obj);
                }
            });
        }
        if (!playbackInfo2.f58583o.equals(playbackInfo.f58583o)) {
            this.f58514m.queueEvent(12, new o.a() { // from class: io.bidmachine.media3.exoplayer.p1
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m1(playbackInfo, (Player.c) obj);
                }
            });
        }
        E1();
        this.f58514m.flushEvents();
        if (playbackInfo2.f58584p != playbackInfo.f58584p) {
            Iterator it = this.f58516n.iterator();
            while (it.hasNext()) {
                ((ExoPlayer.a) it.next()).onSleepingForOffloadChanged(playbackInfo.f58584p);
            }
        }
    }

    private void I1(boolean z10) {
        PriorityTaskManager priorityTaskManager = this.f58525r0;
        if (priorityTaskManager != null) {
            if (z10 && !this.f58527s0) {
                priorityTaskManager.add(this.f58523q0);
                this.f58527s0 = true;
            } else {
                if (z10 || !this.f58527s0) {
                    return;
                }
                priorityTaskManager.remove(this.f58523q0);
                this.f58527s0 = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J0(Player.c cVar, io.bidmachine.media3.common.j jVar) {
        cVar.onEvents(this.f58500f, new Player.b(jVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J1() {
        int playbackState = getPlaybackState();
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                this.D.setStayAwake(getPlayWhenReady() && !isSleepingForOffload());
                this.E.setStayAwake(getPlayWhenReady());
                return;
            } else if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        this.D.setStayAwake(false);
        this.E.setStayAwake(false);
    }

    private void K1() {
        this.f58496d.blockUninterruptible();
        if (Thread.currentThread() != getApplicationLooper().getThread()) {
            String invariant = Util.formatInvariant("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), getApplicationLooper().getThread().getName());
            if (this.f58519o0) {
                throw new IllegalStateException(invariant);
            }
            Log.w("ExoPlayerImpl", invariant, this.f58521p0 ? null : new IllegalStateException());
            this.f58521p0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0(final h3.e eVar) {
        this.f58508j.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.k2
            @Override // java.lang.Runnable
            public final void run() {
                this.f59924a.K0(eVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M0() {
        this.H.setStateInBackground(Integer.valueOf(Util.generateAudioSessionIdV21(this.f58498e)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void O0(Player.c cVar) {
        cVar.onPlayerError(ExoPlaybackException.createForUnexpected(new ExoTimeoutException(1), 1003));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer Q0(int i10, Integer num) {
        if (i10 == 0) {
            i10 = num.intValue();
        }
        return Integer.valueOf(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer R0(int i10, Integer num) {
        if (i10 == 0) {
            i10 = Util.generateAudioSessionIdV21(this.f58498e);
        }
        return Integer.valueOf(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S0(Player.c cVar) {
        cVar.onPlaylistMetadataChanged(this.U);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y0(Player.c cVar) {
        cVar.onAvailableCommandsChanged(this.S);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Z0(PlaybackInfo playbackInfo, int i10, Player.c cVar) {
        cVar.onTimelineChanged(playbackInfo.f58569a, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a1(int i10, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, Player.c cVar) {
        cVar.onPositionDiscontinuity(i10);
        cVar.onPositionDiscontinuity(positionInfo, positionInfo2, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c1(PlaybackInfo playbackInfo, Player.c cVar) {
        cVar.onPlayerErrorChanged(playbackInfo.f58574f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d1(PlaybackInfo playbackInfo, Player.c cVar) {
        cVar.onPlayerError(playbackInfo.f58574f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e1(PlaybackInfo playbackInfo, Player.c cVar) {
        cVar.onTracksChanged(playbackInfo.f58577i.f60985d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g1(PlaybackInfo playbackInfo, Player.c cVar) {
        cVar.onLoadingChanged(playbackInfo.f58575g);
        cVar.onIsLoadingChanged(playbackInfo.f58575g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h1(PlaybackInfo playbackInfo, Player.c cVar) {
        cVar.onPlayerStateChanged(playbackInfo.f58580l, playbackInfo.f58573e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i1(PlaybackInfo playbackInfo, Player.c cVar) {
        cVar.onPlaybackStateChanged(playbackInfo.f58573e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j1(PlaybackInfo playbackInfo, Player.c cVar) {
        cVar.onPlayWhenReadyChanged(playbackInfo.f58580l, playbackInfo.f58581m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k1(PlaybackInfo playbackInfo, Player.c cVar) {
        cVar.onPlaybackSuppressionReasonChanged(playbackInfo.f58582n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l1(PlaybackInfo playbackInfo, Player.c cVar) {
        cVar.onIsPlayingChanged(playbackInfo.isPlaying());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m1(PlaybackInfo playbackInfo, Player.c cVar) {
        cVar.onPlaybackParametersChanged(playbackInfo.f58583o);
    }

    private static PlaybackInfo n1(PlaybackInfo playbackInfo, int i10) {
        PlaybackInfo playbackInfoCopyWithPlaybackState = playbackInfo.copyWithPlaybackState(i10);
        return (i10 == 1 || i10 == 4) ? playbackInfoCopyWithPlaybackState.copyWithIsLoading(false) : playbackInfoCopyWithPlaybackState;
    }

    private PlaybackInfo o1(PlaybackInfo playbackInfo, Timeline timeline, Pair pair) {
        Assertions.checkArgument(timeline.isEmpty() || pair != null);
        Timeline timeline2 = playbackInfo.f58569a;
        long jA0 = A0(playbackInfo);
        PlaybackInfo playbackInfoCopyWithTimeline = playbackInfo.copyWithTimeline(timeline);
        if (timeline.isEmpty()) {
            z.b dummyPeriodForEmptyTimeline = PlaybackInfo.getDummyPeriodForEmptyTimeline();
            long jMsToUs = Util.msToUs(this.A0);
            PlaybackInfo playbackInfoCopyWithLoadingMediaPeriodId = playbackInfoCopyWithTimeline.copyWithNewPosition(dummyPeriodForEmptyTimeline, jMsToUs, jMsToUs, jMsToUs, 0L, TrackGroupArray.f60508d, this.f58492b, ImmutableList.of()).copyWithLoadingMediaPeriodId(dummyPeriodForEmptyTimeline);
            playbackInfoCopyWithLoadingMediaPeriodId.f58585q = playbackInfoCopyWithLoadingMediaPeriodId.f58587s;
            return playbackInfoCopyWithLoadingMediaPeriodId;
        }
        Object obj = playbackInfoCopyWithTimeline.f58570b.f60800a;
        boolean zEquals = obj.equals(((Pair) Util.castNonNull(pair)).first);
        z.b bVar = !zEquals ? new z.b(pair.first) : playbackInfoCopyWithTimeline.f58570b;
        long jLongValue = ((Long) pair.second).longValue();
        long jMsToUs2 = Util.msToUs(jA0);
        if (!timeline2.isEmpty()) {
            jMsToUs2 -= timeline2.getPeriodByUid(obj, this.f58518o).getPositionInWindowUs();
        }
        if (!zEquals || jLongValue < jMsToUs2) {
            Assertions.checkState(!bVar.isAd());
            PlaybackInfo playbackInfoCopyWithLoadingMediaPeriodId2 = playbackInfoCopyWithTimeline.copyWithNewPosition(bVar, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? TrackGroupArray.f60508d : playbackInfoCopyWithTimeline.f58576h, !zEquals ? this.f58492b : playbackInfoCopyWithTimeline.f58577i, !zEquals ? ImmutableList.of() : playbackInfoCopyWithTimeline.f58578j).copyWithLoadingMediaPeriodId(bVar);
            playbackInfoCopyWithLoadingMediaPeriodId2.f58585q = jLongValue;
            return playbackInfoCopyWithLoadingMediaPeriodId2;
        }
        if (jLongValue == jMsToUs2) {
            int indexOfPeriod = timeline.getIndexOfPeriod(playbackInfoCopyWithTimeline.f58579k.f60800a);
            if (indexOfPeriod == -1 || timeline.getPeriod(indexOfPeriod, this.f58518o).f57650c != timeline.getPeriodByUid(bVar.f60800a, this.f58518o).f57650c) {
                timeline.getPeriodByUid(bVar.f60800a, this.f58518o);
                long adDurationUs = bVar.isAd() ? this.f58518o.getAdDurationUs(bVar.f60801b, bVar.f60802c) : this.f58518o.f57651d;
                playbackInfoCopyWithTimeline = playbackInfoCopyWithTimeline.copyWithNewPosition(bVar, playbackInfoCopyWithTimeline.f58587s, playbackInfoCopyWithTimeline.f58587s, playbackInfoCopyWithTimeline.f58572d, adDurationUs - playbackInfoCopyWithTimeline.f58587s, playbackInfoCopyWithTimeline.f58576h, playbackInfoCopyWithTimeline.f58577i, playbackInfoCopyWithTimeline.f58578j).copyWithLoadingMediaPeriodId(bVar);
                playbackInfoCopyWithTimeline.f58585q = adDurationUs;
            }
        } else {
            Assertions.checkState(!bVar.isAd());
            long jMax = Math.max(0L, playbackInfoCopyWithTimeline.f58586r - (jLongValue - jMsToUs2));
            long j10 = playbackInfoCopyWithTimeline.f58585q;
            if (playbackInfoCopyWithTimeline.f58579k.equals(playbackInfoCopyWithTimeline.f58570b)) {
                j10 = jLongValue + jMax;
            }
            playbackInfoCopyWithTimeline = playbackInfoCopyWithTimeline.copyWithNewPosition(bVar, jLongValue, jLongValue, jLongValue, jMax, playbackInfoCopyWithTimeline.f58576h, playbackInfoCopyWithTimeline.f58577i, playbackInfoCopyWithTimeline.f58578j);
            playbackInfoCopyWithTimeline.f58585q = j10;
        }
        return playbackInfoCopyWithTimeline;
    }

    private Pair p1(Timeline timeline, int i10, long j10) {
        if (timeline.isEmpty()) {
            this.f58539y0 = i10;
            if (j10 == -9223372036854775807L) {
                j10 = 0;
            }
            this.A0 = j10;
            this.f58541z0 = 0;
            return null;
        }
        if (i10 == -1 || i10 >= timeline.getWindowCount()) {
            i10 = timeline.getFirstWindowIndex(this.J);
            j10 = timeline.getWindow(i10, this.f57899a).getDefaultPositionMs();
        }
        return timeline.getPeriodPositionUs(this.f57899a, this.f58518o, i10, Util.msToUs(j10));
    }

    private List q0(int i10, List list) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            f4.c cVar = new f4.c((io.bidmachine.media3.exoplayer.source.z) list.get(i11), this.f58522q);
            arrayList.add(cVar);
            this.f58520p.add(i11 + i10, new d(cVar.f59383b, cVar.f59382a));
        }
        this.P = this.P.cloneAndInsert(i10, arrayList.size());
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q1(final int i10, final int i11) {
        if (i10 == this.f58501f0.getWidth() && i11 == this.f58501f0.getHeight()) {
            return;
        }
        this.f58501f0 = new io.bidmachine.media3.common.util.x(i10, i11);
        this.f58514m.sendEvent(24, new o.a() { // from class: io.bidmachine.media3.exoplayer.p2
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((Player.c) obj).onSurfaceSizeChanged(i10, i11);
            }
        });
        x1(2, 14, new io.bidmachine.media3.common.util.x(i10, i11));
    }

    private PlaybackInfo r0(PlaybackInfo playbackInfo, int i10, List list) {
        Timeline timeline = playbackInfo.f58569a;
        this.K++;
        List<f4.c> listQ0 = q0(i10, list);
        Timeline timelineW0 = w0();
        PlaybackInfo playbackInfoO1 = o1(playbackInfo, timelineW0, D0(timeline, timelineW0, C0(playbackInfo), A0(playbackInfo)));
        this.f58512l.addMediaSources(i10, listQ0, this.P);
        return playbackInfoO1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r1(int i10, final int i11) {
        K1();
        x1(1, 10, Integer.valueOf(i11));
        x1(2, 10, Integer.valueOf(i11));
        this.f58514m.sendEvent(21, new o.a() { // from class: io.bidmachine.media3.exoplayer.j2
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((Player.c) obj).onAudioSessionIdChanged(i11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MediaMetadata s0() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return this.f58535w0;
        }
        return this.f58535w0.buildUpon().populate(currentTimeline.getWindow(getCurrentMediaItemIndex(), this.f57899a).f57667c.f57366e).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s1(boolean z10) {
        if (this.f58529t0) {
            return;
        }
        if (!z10) {
            G1(this.f58537x0.f58580l, 1);
            return;
        }
        PlaybackInfo playbackInfo = this.f58537x0;
        if (playbackInfo.f58582n == 3) {
            G1(playbackInfo.f58580l, 1);
        }
    }

    private boolean t0(int i10, int i11, List list) {
        if (i11 - i10 != list.size()) {
            return false;
        }
        for (int i12 = i10; i12 < i11; i12++) {
            if (!((d) this.f58520p.get(i12)).f58548b.canUpdateMediaItem((MediaItem) list.get(i12 - i10))) {
                return false;
            }
        }
        return true;
    }

    private long t1(Timeline timeline, z.b bVar, long j10) {
        timeline.getPeriodByUid(bVar.f60800a, this.f58518o);
        return j10 + this.f58518o.getPositionInWindowUs();
    }

    private int u0(boolean z10) {
        g5 g5Var = this.G;
        if (g5Var == null || g5Var.isSelectedOutputSuitableForPlayback()) {
            return (this.f58537x0.f58582n != 1 || z10) ? 0 : 1;
        }
        return 3;
    }

    private PlaybackInfo u1(PlaybackInfo playbackInfo, int i10, int i11) {
        int iC0 = C0(playbackInfo);
        long jA0 = A0(playbackInfo);
        Timeline timeline = playbackInfo.f58569a;
        int size = this.f58520p.size();
        this.K++;
        v1(i10, i11);
        Timeline timelineW0 = w0();
        PlaybackInfo playbackInfoO1 = o1(playbackInfo, timelineW0, D0(timeline, timelineW0, iC0, jA0));
        int i12 = playbackInfoO1.f58573e;
        if (i12 != 1 && i12 != 4 && i10 < i11 && i11 == size && iC0 >= playbackInfoO1.f58569a.getWindowCount()) {
            playbackInfoO1 = n1(playbackInfoO1, 4);
        }
        this.f58512l.removeMediaSources(i10, i11, this.P);
        return playbackInfoO1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static DeviceInfo v0(e5 e5Var) {
        return new DeviceInfo.b(0).setMinVolume(e5Var != null ? e5Var.getMinVolume() : 0).setMaxVolume(e5Var != null ? e5Var.getMaxVolume() : 0).build();
    }

    private void v1(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            this.f58520p.remove(i12);
        }
        this.P = this.P.cloneAndRemove(i10, i11);
    }

    private Timeline w0() {
        return new i4(this.f58520p, this.P);
    }

    private void w1() {
        if (this.f58491a0 != null) {
            y0(this.A).setType(10000).setPayload(null).send();
            this.f58491a0.removeVideoSurfaceListener(this.f58540z);
            this.f58491a0 = null;
        }
        TextureView textureView = this.f58495c0;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f58540z) {
                Log.w("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f58495c0.setSurfaceTextureListener(null);
            }
            this.f58495c0 = null;
        }
        SurfaceHolder surfaceHolder = this.Z;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f58540z);
            this.Z = null;
        }
    }

    private List x0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            arrayList.add(this.f58524r.createMediaSource((MediaItem) list.get(i10)));
        }
        return arrayList;
    }

    private void x1(int i10, int i11, Object obj) {
        for (j4 j4Var : this.f58502g) {
            if (i10 == -1 || j4Var.getTrackType() == i10) {
                y0(j4Var).setType(i11).setPayload(obj).send();
            }
        }
        for (j4 j4Var2 : this.f58504h) {
            if (j4Var2 != null && (i10 == -1 || j4Var2.getTrackType() == i10)) {
                y0(j4Var2).setType(i11).setPayload(obj).send();
            }
        }
    }

    private h4 y0(h4.b bVar) {
        int iC0 = C0(this.f58537x0);
        h3 h3Var = this.f58512l;
        Timeline timeline = this.f58537x0.f58569a;
        if (iC0 == -1) {
            iC0 = 0;
        }
        return new h4(h3Var, bVar, timeline, iC0, this.f58538y, h3Var.getPlaybackLooper());
    }

    private void y1(int i10, Object obj) {
        x1(-1, i10, obj);
    }

    private Pair z0(PlaybackInfo playbackInfo, PlaybackInfo playbackInfo2, boolean z10, int i10, boolean z11, boolean z12) {
        Timeline timeline = playbackInfo2.f58569a;
        Timeline timeline2 = playbackInfo.f58569a;
        if (timeline2.isEmpty() && timeline.isEmpty()) {
            return new Pair(Boolean.FALSE, -1);
        }
        int i11 = 3;
        if (timeline2.isEmpty() != timeline.isEmpty()) {
            return new Pair(Boolean.TRUE, 3);
        }
        if (timeline.getWindow(timeline.getPeriodByUid(playbackInfo2.f58570b.f60800a, this.f58518o).f57650c, this.f57899a).f57665a.equals(timeline2.getWindow(timeline2.getPeriodByUid(playbackInfo.f58570b.f60800a, this.f58518o).f57650c, this.f57899a).f57665a)) {
            return (z10 && i10 == 0 && playbackInfo2.f58570b.f60803d < playbackInfo.f58570b.f60803d) ? new Pair(Boolean.TRUE, 0) : (z10 && i10 == 1 && z12) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
        }
        if (z10 && i10 == 0) {
            i11 = 1;
        } else if (z10 && i10 == 1) {
            i11 = 2;
        } else if (!z11) {
            throw new IllegalStateException();
        }
        return new Pair(Boolean.TRUE, Integer.valueOf(i11));
    }

    private void z1(List list, int i10, long j10, boolean z10) {
        int firstWindowIndex;
        long j11;
        int iC0 = C0(this.f58537x0);
        long currentPosition = getCurrentPosition();
        this.K++;
        if (!this.f58520p.isEmpty()) {
            v1(0, this.f58520p.size());
        }
        List<f4.c> listQ0 = q0(0, list);
        Timeline timelineW0 = w0();
        if (!timelineW0.isEmpty() && i10 >= timelineW0.getWindowCount()) {
            throw new IllegalSeekPositionException(timelineW0, i10, j10);
        }
        if (z10) {
            j11 = -9223372036854775807L;
            firstWindowIndex = timelineW0.getFirstWindowIndex(this.J);
        } else if (i10 == -1) {
            firstWindowIndex = iC0;
            j11 = currentPosition;
        } else {
            firstWindowIndex = i10;
            j11 = j10;
        }
        PlaybackInfo playbackInfoO1 = o1(this.f58537x0, timelineW0, p1(timelineW0, firstWindowIndex, j11));
        int i11 = playbackInfoO1.f58573e;
        if (firstWindowIndex != -1 && i11 != 1) {
            i11 = (timelineW0.isEmpty() || firstWindowIndex >= timelineW0.getWindowCount()) ? 4 : 2;
        }
        PlaybackInfo playbackInfoN1 = n1(playbackInfoO1, i11);
        this.f58512l.setMediaSources(listQ0, firstWindowIndex, Util.msToUs(j11), this.P);
        H1(playbackInfoN1, 0, (this.f58537x0.f58570b.f60800a.equals(playbackInfoN1.f58570b.f60800a) || this.f58537x0.f58569a.isEmpty()) ? false : true, 4, B0(playbackInfoN1), -1, false);
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void addAnalyticsListener(io.bidmachine.media3.exoplayer.analytics.a aVar) {
        this.f58526s.addListener((io.bidmachine.media3.exoplayer.analytics.a) Assertions.checkNotNull(aVar));
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void addAudioOffloadListener(ExoPlayer.a aVar) {
        this.f58516n.add(aVar);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void addListener(Player.c cVar) {
        this.f58514m.add((Player.c) Assertions.checkNotNull(cVar));
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void addMediaItems(int i10, List<MediaItem> list) {
        K1();
        addMediaSources(i10, x0(list));
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void addMediaSource(io.bidmachine.media3.exoplayer.source.z zVar) {
        K1();
        addMediaSources(Collections.singletonList(zVar));
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void addMediaSources(List<io.bidmachine.media3.exoplayer.source.z> list) {
        K1();
        addMediaSources(this.f58520p.size(), list);
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void clearAuxEffectInfo() {
        K1();
        setAuxEffectInfo(new io.bidmachine.media3.common.d(0, 0.0f));
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void clearCameraMotionListener(io.bidmachine.media3.exoplayer.video.spherical.a aVar) {
        K1();
        if (this.f58517n0 != aVar) {
            return;
        }
        y0(this.A).setType(8).setPayload(null).send();
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void clearVideoFrameMetadataListener(io.bidmachine.media3.exoplayer.video.s sVar) {
        K1();
        if (this.f58515m0 != sVar) {
            return;
        }
        y0(this.A).setType(7).setPayload(null).send();
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void clearVideoSurface() {
        K1();
        w1();
        C1(null);
        q1(0, 0);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void clearVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder) {
        K1();
        if (surfaceHolder == null || surfaceHolder != this.Z) {
            return;
        }
        clearVideoSurface();
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void clearVideoSurfaceView(@Nullable SurfaceView surfaceView) {
        K1();
        clearVideoSurfaceHolder(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void clearVideoTextureView(@Nullable TextureView textureView) {
        K1();
        if (textureView == null || textureView != this.f58495c0) {
            return;
        }
        clearVideoSurface();
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public h4 createMessage(h4.b bVar) {
        K1();
        return y0(bVar);
    }

    @Override // io.bidmachine.media3.common.e
    protected void d(int i10, long j10, int i11, boolean z10) {
        K1();
        if (i10 == -1) {
            return;
        }
        Assertions.checkArgument(i10 >= 0);
        Timeline timeline = this.f58537x0.f58569a;
        if (timeline.isEmpty() || i10 < timeline.getWindowCount()) {
            this.f58526s.notifySeekStarted();
            this.K++;
            if (isPlayingAd()) {
                Log.w("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                h3.e eVar = new h3.e(this.f58537x0);
                eVar.incrementPendingOperationAcks(1);
                this.f58510k.onPlaybackInfoUpdate(eVar);
                return;
            }
            PlaybackInfo playbackInfoN1 = this.f58537x0;
            int i12 = playbackInfoN1.f58573e;
            if (i12 == 3 || (i12 == 4 && !timeline.isEmpty())) {
                playbackInfoN1 = n1(this.f58537x0, 2);
            }
            int currentMediaItemIndex = getCurrentMediaItemIndex();
            PlaybackInfo playbackInfoO1 = o1(playbackInfoN1, timeline, p1(timeline, i10, j10));
            this.f58512l.seekTo(timeline, i10, Util.msToUs(j10));
            H1(playbackInfoO1, 0, true, 1, B0(playbackInfoO1), currentMediaItemIndex, z10);
        }
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    @Deprecated
    public void decreaseDeviceVolume() {
        K1();
        e5 e5Var = this.C;
        if (e5Var != null) {
            e5Var.decreaseVolume(1);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public r7.a getAnalyticsCollector() {
        K1();
        return this.f58526s;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public Looper getApplicationLooper() {
        return this.f58528t;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public AudioAttributes getAudioAttributes() {
        K1();
        return this.f58507i0;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    @Nullable
    public i getAudioDecoderCounters() {
        K1();
        return this.f58505h0;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    @Nullable
    public Format getAudioFormat() {
        K1();
        return this.W;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public int getAudioSessionId() {
        K1();
        return ((Integer) this.H.get()).intValue();
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public Player.Commands getAvailableCommands() {
        K1();
        return this.S;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public long getBufferedPosition() {
        K1();
        if (!isPlayingAd()) {
            return getContentBufferedPosition();
        }
        PlaybackInfo playbackInfo = this.f58537x0;
        return playbackInfo.f58579k.equals(playbackInfo.f58570b) ? Util.usToMs(this.f58537x0.f58585q) : getDuration();
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public io.bidmachine.media3.common.util.f getClock() {
        return this.f58538y;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public long getContentBufferedPosition() {
        K1();
        if (this.f58537x0.f58569a.isEmpty()) {
            return this.A0;
        }
        PlaybackInfo playbackInfo = this.f58537x0;
        if (playbackInfo.f58579k.f60803d != playbackInfo.f58570b.f60803d) {
            return playbackInfo.f58569a.getWindow(getCurrentMediaItemIndex(), this.f57899a).getDurationMs();
        }
        long j10 = playbackInfo.f58585q;
        if (this.f58537x0.f58579k.isAd()) {
            PlaybackInfo playbackInfo2 = this.f58537x0;
            Timeline.Period periodByUid = playbackInfo2.f58569a.getPeriodByUid(playbackInfo2.f58579k.f60800a, this.f58518o);
            long adGroupTimeUs = periodByUid.getAdGroupTimeUs(this.f58537x0.f58579k.f60801b);
            j10 = adGroupTimeUs == Long.MIN_VALUE ? periodByUid.f57651d : adGroupTimeUs;
        }
        PlaybackInfo playbackInfo3 = this.f58537x0;
        return Util.usToMs(t1(playbackInfo3.f58569a, playbackInfo3.f58579k, j10));
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public long getContentPosition() {
        K1();
        return A0(this.f58537x0);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public int getCurrentAdGroupIndex() {
        K1();
        if (isPlayingAd()) {
            return this.f58537x0.f58570b.f60801b;
        }
        return -1;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public int getCurrentAdIndexInAdGroup() {
        K1();
        if (isPlayingAd()) {
            return this.f58537x0.f58570b.f60802c;
        }
        return -1;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public CueGroup getCurrentCues() {
        K1();
        return this.f58513l0;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public int getCurrentMediaItemIndex() {
        K1();
        int iC0 = C0(this.f58537x0);
        if (iC0 == -1) {
            return 0;
        }
        return iC0;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public int getCurrentPeriodIndex() {
        K1();
        if (this.f58537x0.f58569a.isEmpty()) {
            return this.f58541z0;
        }
        PlaybackInfo playbackInfo = this.f58537x0;
        return playbackInfo.f58569a.getIndexOfPeriod(playbackInfo.f58570b.f60800a);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public long getCurrentPosition() {
        K1();
        return Util.usToMs(B0(this.f58537x0));
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public Timeline getCurrentTimeline() {
        K1();
        return this.f58537x0.f58569a;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public TrackGroupArray getCurrentTrackGroups() {
        K1();
        return this.f58537x0.f58576h;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public io.bidmachine.media3.exoplayer.trackselection.x getCurrentTrackSelections() {
        K1();
        return new io.bidmachine.media3.exoplayer.trackselection.x(this.f58537x0.f58577i.f60984c);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public Tracks getCurrentTracks() {
        K1();
        return this.f58537x0.f58577i.f60985d;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public DeviceInfo getDeviceInfo() {
        K1();
        return this.f58531u0;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public int getDeviceVolume() {
        K1();
        e5 e5Var = this.C;
        if (e5Var != null) {
            return e5Var.getVolume();
        }
        return 0;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public long getDuration() {
        K1();
        if (!isPlayingAd()) {
            return getContentDuration();
        }
        PlaybackInfo playbackInfo = this.f58537x0;
        z.b bVar = playbackInfo.f58570b;
        playbackInfo.f58569a.getPeriodByUid(bVar.f60800a, this.f58518o);
        return Util.usToMs(this.f58518o.getAdDurationUs(bVar.f60801b, bVar.f60802c));
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public long getMaxSeekToPreviousPosition() {
        K1();
        return this.f58536x;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public MediaMetadata getMediaMetadata() {
        K1();
        return this.T;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public boolean getPauseAtEndOfMediaItems() {
        K1();
        return this.R;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public boolean getPlayWhenReady() {
        K1();
        return this.f58537x0.f58580l;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public Looper getPlaybackLooper() {
        return this.f58512l.getPlaybackLooper();
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public PlaybackParameters getPlaybackParameters() {
        K1();
        return this.f58537x0.f58583o;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public int getPlaybackState() {
        K1();
        return this.f58537x0.f58573e;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public int getPlaybackSuppressionReason() {
        K1();
        return this.f58537x0.f58582n;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public MediaMetadata getPlaylistMetadata() {
        K1();
        return this.U;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public ExoPlayer.c getPreloadConfiguration() {
        return this.Q;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public j4 getRenderer(int i10) {
        K1();
        return this.f58502g[i10];
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public int getRendererCount() {
        K1();
        return this.f58502g.length;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public int getRendererType(int i10) {
        K1();
        return this.f58502g[i10].getTrackType();
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public int getRepeatMode() {
        K1();
        return this.I;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    @Nullable
    public j4 getSecondaryRenderer(int i10) {
        K1();
        return this.f58504h[i10];
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public long getSeekBackIncrement() {
        K1();
        return this.f58532v;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public long getSeekForwardIncrement() {
        K1();
        return this.f58534w;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public o4 getSeekParameters() {
        K1();
        return this.O;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public boolean getShuffleModeEnabled() {
        K1();
        return this.J;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public boolean getSkipSilenceEnabled() {
        K1();
        return this.f58511k0;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public io.bidmachine.media3.common.util.x getSurfaceSize() {
        K1();
        return this.f58501f0;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public long getTotalBufferedDuration() {
        K1();
        return Util.usToMs(this.f58537x0.f58586r);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public TrackSelectionParameters getTrackSelectionParameters() {
        K1();
        return this.f58506i.getParameters();
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public io.bidmachine.media3.exoplayer.trackselection.y getTrackSelector() {
        K1();
        return this.f58506i;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public int getVideoChangeFrameRateStrategy() {
        K1();
        return this.f58499e0;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    @Nullable
    public i getVideoDecoderCounters() {
        K1();
        return this.f58503g0;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    @Nullable
    public Format getVideoFormat() {
        K1();
        return this.V;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public int getVideoScalingMode() {
        K1();
        return this.f58497d0;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public VideoSize getVideoSize() {
        K1();
        return this.f58533v0;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public float getVolume() {
        K1();
        return this.f58509j0;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    @Deprecated
    public void increaseDeviceVolume() {
        K1();
        e5 e5Var = this.C;
        if (e5Var != null) {
            e5Var.increaseVolume(1);
        }
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public boolean isDeviceMuted() {
        K1();
        e5 e5Var = this.C;
        if (e5Var != null) {
            return e5Var.isMuted();
        }
        return false;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public boolean isLoading() {
        K1();
        return this.f58537x0.f58575g;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public boolean isPlayingAd() {
        K1();
        return this.f58537x0.f58570b.isAd();
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public boolean isReleased() {
        K1();
        return this.f58529t0;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public boolean isSleepingForOffload() {
        K1();
        return this.f58537x0.f58584p;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public boolean isTunnelingEnabled() {
        K1();
        for (l4 l4Var : this.f58537x0.f58577i.f60983b) {
            if (l4Var != null && l4Var.f59964b) {
                return true;
            }
        }
        return false;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void moveMediaItems(int i10, int i11, int i12) {
        K1();
        Assertions.checkArgument(i10 >= 0 && i10 <= i11 && i12 >= 0);
        int size = this.f58520p.size();
        int iMin = Math.min(i11, size);
        int iMin2 = Math.min(i12, size - (iMin - i10));
        if (i10 >= size || i10 == iMin || i10 == iMin2) {
            return;
        }
        Timeline currentTimeline = getCurrentTimeline();
        this.K++;
        Util.moveItems(this.f58520p, i10, iMin, iMin2);
        Timeline timelineW0 = w0();
        PlaybackInfo playbackInfo = this.f58537x0;
        PlaybackInfo playbackInfoO1 = o1(playbackInfo, timelineW0, D0(currentTimeline, timelineW0, C0(playbackInfo), A0(this.f58537x0)));
        this.f58512l.moveMediaSources(i10, iMin, iMin2, this.P);
        H1(playbackInfoO1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void prepare() {
        K1();
        PlaybackInfo playbackInfo = this.f58537x0;
        if (playbackInfo.f58573e != 1) {
            return;
        }
        PlaybackInfo playbackInfoCopyWithPlaybackError = playbackInfo.copyWithPlaybackError(null);
        PlaybackInfo playbackInfoN1 = n1(playbackInfoCopyWithPlaybackError, playbackInfoCopyWithPlaybackError.f58569a.isEmpty() ? 4 : 2);
        this.K++;
        this.f58512l.prepare();
        H1(playbackInfoN1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void release() {
        Log.i("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.7.1] [" + Util.f58030e + "] [" + MediaLibraryInfo.registeredModules() + C3411b4.j.f36702e);
        K1();
        this.B.setEnabled(false);
        e5 e5Var = this.C;
        if (e5Var != null) {
            e5Var.release();
        }
        this.D.setStayAwake(false);
        this.E.setStayAwake(false);
        g5 g5Var = this.G;
        if (g5Var != null) {
            g5Var.disable();
        }
        if (!this.f58512l.release()) {
            this.f58514m.sendEvent(10, new o.a() { // from class: io.bidmachine.media3.exoplayer.m1
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.O0((Player.c) obj);
                }
            });
        }
        this.f58514m.release();
        this.f58508j.removeCallbacksAndMessages(null);
        this.f58530u.removeEventListener(this.f58526s);
        PlaybackInfo playbackInfo = this.f58537x0;
        if (playbackInfo.f58584p) {
            this.f58537x0 = playbackInfo.copyWithEstimatedPosition();
        }
        PlaybackInfo playbackInfoN1 = n1(this.f58537x0, 1);
        this.f58537x0 = playbackInfoN1;
        PlaybackInfo playbackInfoCopyWithLoadingMediaPeriodId = playbackInfoN1.copyWithLoadingMediaPeriodId(playbackInfoN1.f58570b);
        this.f58537x0 = playbackInfoCopyWithLoadingMediaPeriodId;
        playbackInfoCopyWithLoadingMediaPeriodId.f58585q = playbackInfoCopyWithLoadingMediaPeriodId.f58587s;
        this.f58537x0.f58586r = 0L;
        this.f58526s.release();
        w1();
        Surface surface = this.Y;
        if (surface != null) {
            surface.release();
            this.Y = null;
        }
        if (this.f58527s0) {
            ((PriorityTaskManager) Assertions.checkNotNull(this.f58525r0)).remove(this.f58523q0);
            this.f58527s0 = false;
        }
        this.f58513l0 = CueGroup.f57952c;
        this.f58529t0 = true;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void removeAnalyticsListener(io.bidmachine.media3.exoplayer.analytics.a aVar) {
        K1();
        this.f58526s.removeListener((io.bidmachine.media3.exoplayer.analytics.a) Assertions.checkNotNull(aVar));
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void removeAudioOffloadListener(ExoPlayer.a aVar) {
        K1();
        this.f58516n.remove(aVar);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void removeListener(Player.c cVar) {
        K1();
        this.f58514m.remove((Player.c) Assertions.checkNotNull(cVar));
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void removeMediaItems(int i10, int i11) {
        K1();
        Assertions.checkArgument(i10 >= 0 && i11 >= i10);
        int size = this.f58520p.size();
        int iMin = Math.min(i11, size);
        if (i10 >= size || i10 == iMin) {
            return;
        }
        PlaybackInfo playbackInfoU1 = u1(this.f58537x0, i10, iMin);
        H1(playbackInfoU1, 0, !playbackInfoU1.f58570b.f60800a.equals(this.f58537x0.f58570b.f60800a), 4, B0(playbackInfoU1), -1, false);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void replaceMediaItems(int i10, int i11, List<MediaItem> list) {
        K1();
        Assertions.checkArgument(i10 >= 0 && i11 >= i10);
        int size = this.f58520p.size();
        if (i10 > size) {
            return;
        }
        int iMin = Math.min(i11, size);
        if (t0(i10, iMin, list)) {
            F1(i10, iMin, list);
            return;
        }
        List listX0 = x0(list);
        if (this.f58520p.isEmpty()) {
            setMediaSources(listX0, this.f58539y0 == -1);
        } else {
            PlaybackInfo playbackInfoU1 = u1(r0(this.f58537x0, iMin, listX0), i10, iMin);
            H1(playbackInfoU1, 0, !playbackInfoU1.f58570b.f60800a.equals(this.f58537x0.f58570b.f60800a), 4, B0(playbackInfoU1), -1, false);
        }
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void setAudioAttributes(final AudioAttributes audioAttributes, boolean z10) {
        K1();
        if (this.f58529t0) {
            return;
        }
        if (!Objects.equals(this.f58507i0, audioAttributes)) {
            this.f58507i0 = audioAttributes;
            x1(1, 3, audioAttributes);
            e5 e5Var = this.C;
            if (e5Var != null) {
                e5Var.setStreamType(audioAttributes.getStreamType());
            }
            this.f58514m.queueEvent(20, new o.a() { // from class: io.bidmachine.media3.exoplayer.n2
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ((Player.c) obj).onAudioAttributesChanged(audioAttributes);
                }
            });
        }
        this.f58512l.setAudioAttributes(this.f58507i0, z10);
        this.f58514m.flushEvents();
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setAudioSessionId(final int i10) {
        K1();
        if (((Integer) this.H.get()).intValue() == i10) {
            return;
        }
        this.H.updateStateAsync(new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.b2
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return ExoPlayerImpl.Q0(i10, (Integer) obj);
            }
        }, new com.google.common.base.d() { // from class: io.bidmachine.media3.exoplayer.c2
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return this.f58964a.R0(i10, (Integer) obj);
            }
        });
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setAuxEffectInfo(io.bidmachine.media3.common.d dVar) {
        K1();
        x1(1, 6, dVar);
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setCameraMotionListener(io.bidmachine.media3.exoplayer.video.spherical.a aVar) {
        K1();
        this.f58517n0 = aVar;
        y0(this.A).setType(8).setPayload(aVar).send();
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    @Deprecated
    public void setDeviceMuted(boolean z10) {
        K1();
        e5 e5Var = this.C;
        if (e5Var != null) {
            e5Var.setMuted(z10, 1);
        }
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    @Deprecated
    public void setDeviceVolume(int i10) {
        K1();
        e5 e5Var = this.C;
        if (e5Var != null) {
            e5Var.setVolume(i10, 1);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setForegroundMode(boolean z10) {
        K1();
        if (this.N != z10) {
            this.N = z10;
            if (this.f58512l.setForegroundMode(z10)) {
                return;
            }
            D1(ExoPlaybackException.createForUnexpected(new ExoTimeoutException(2), 1003));
        }
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setHandleAudioBecomingNoisy(boolean z10) {
        K1();
        if (this.f58529t0) {
            return;
        }
        this.B.setEnabled(z10);
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setImageOutput(@Nullable ImageOutput imageOutput) {
        K1();
        x1(4, 15, imageOutput);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void setMediaItems(List<MediaItem> list, boolean z10) {
        K1();
        setMediaSources(x0(list), z10);
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setMediaSource(io.bidmachine.media3.exoplayer.source.z zVar) {
        K1();
        setMediaSources(Collections.singletonList(zVar));
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setMediaSources(List<io.bidmachine.media3.exoplayer.source.z> list) {
        K1();
        setMediaSources(list, true);
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setPauseAtEndOfMediaItems(boolean z10) {
        K1();
        if (this.R == z10) {
            return;
        }
        this.R = z10;
        this.f58512l.setPauseAtEndOfWindow(z10);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void setPlayWhenReady(boolean z10) {
        K1();
        G1(z10, 1);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        K1();
        if (playbackParameters == null) {
            playbackParameters = PlaybackParameters.f57591d;
        }
        if (this.f58537x0.f58583o.equals(playbackParameters)) {
            return;
        }
        PlaybackInfo playbackInfoCopyWithPlaybackParameters = this.f58537x0.copyWithPlaybackParameters(playbackParameters);
        this.K++;
        this.f58512l.setPlaybackParameters(playbackParameters);
        H1(playbackInfoCopyWithPlaybackParameters, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void setPlaylistMetadata(MediaMetadata mediaMetadata) {
        K1();
        Assertions.checkNotNull(mediaMetadata);
        if (mediaMetadata.equals(this.U)) {
            return;
        }
        this.U = mediaMetadata;
        this.f58514m.sendEvent(15, new o.a() { // from class: io.bidmachine.media3.exoplayer.i2
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                this.f59868a.S0((Player.c) obj);
            }
        });
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    @RequiresApi(23)
    public void setPreferredAudioDevice(@Nullable AudioDeviceInfo audioDeviceInfo) {
        K1();
        x1(1, 12, audioDeviceInfo);
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setPreloadConfiguration(ExoPlayer.c cVar) {
        K1();
        if (this.Q.equals(cVar)) {
            return;
        }
        this.Q = cVar;
        this.f58512l.setPreloadConfiguration(cVar);
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setPriority(int i10) {
        K1();
        if (this.f58523q0 == i10) {
            return;
        }
        if (this.f58527s0) {
            PriorityTaskManager priorityTaskManager = (PriorityTaskManager) Assertions.checkNotNull(this.f58525r0);
            priorityTaskManager.add(i10);
            priorityTaskManager.remove(this.f58523q0);
        }
        this.f58523q0 = i10;
        y1(16, Integer.valueOf(i10));
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setPriorityTaskManager(@Nullable PriorityTaskManager priorityTaskManager) {
        K1();
        if (Objects.equals(this.f58525r0, priorityTaskManager)) {
            return;
        }
        if (this.f58527s0) {
            ((PriorityTaskManager) Assertions.checkNotNull(this.f58525r0)).remove(this.f58523q0);
        }
        if (priorityTaskManager == null || !isLoading()) {
            this.f58527s0 = false;
        } else {
            priorityTaskManager.add(this.f58523q0);
            this.f58527s0 = true;
        }
        this.f58525r0 = priorityTaskManager;
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void setRepeatMode(final int i10) {
        K1();
        if (this.I != i10) {
            this.I = i10;
            this.f58512l.setRepeatMode(i10);
            this.f58514m.queueEvent(8, new o.a() { // from class: io.bidmachine.media3.exoplayer.x1
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ((Player.c) obj).onRepeatModeChanged(i10);
                }
            });
            E1();
            this.f58514m.flushEvents();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setSeekParameters(@Nullable o4 o4Var) {
        K1();
        if (o4Var == null) {
            o4Var = o4.f60163g;
        }
        if (this.O.equals(o4Var)) {
            return;
        }
        this.O = o4Var;
        this.f58512l.setSeekParameters(o4Var);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void setShuffleModeEnabled(final boolean z10) {
        K1();
        if (this.J != z10) {
            this.J = z10;
            this.f58512l.setShuffleModeEnabled(z10);
            this.f58514m.queueEvent(9, new o.a() { // from class: io.bidmachine.media3.exoplayer.a2
                @Override // io.bidmachine.media3.common.util.o.a
                public final void invoke(Object obj) {
                    ((Player.c) obj).onShuffleModeEnabledChanged(z10);
                }
            });
            E1();
            this.f58514m.flushEvents();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setShuffleOrder(io.bidmachine.media3.exoplayer.source.y0 y0Var) {
        K1();
        Assertions.checkArgument(y0Var.getLength() == this.f58520p.size());
        this.P = y0Var;
        Timeline timelineW0 = w0();
        PlaybackInfo playbackInfoO1 = o1(this.f58537x0, timelineW0, p1(timelineW0, getCurrentMediaItemIndex(), getCurrentPosition()));
        this.K++;
        this.f58512l.setShuffleOrder(y0Var);
        H1(playbackInfoO1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setSkipSilenceEnabled(final boolean z10) {
        K1();
        if (this.f58511k0 == z10) {
            return;
        }
        this.f58511k0 = z10;
        x1(1, 9, Boolean.valueOf(z10));
        this.f58514m.sendEvent(23, new o.a() { // from class: io.bidmachine.media3.exoplayer.o2
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((Player.c) obj).onSkipSilenceEnabledChanged(z10);
            }
        });
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void setTrackSelectionParameters(final TrackSelectionParameters trackSelectionParameters) {
        K1();
        if (!this.f58506i.isSetParametersSupported() || trackSelectionParameters.equals(this.f58506i.getParameters())) {
            return;
        }
        this.f58506i.setParameters(trackSelectionParameters);
        this.f58514m.sendEvent(19, new o.a() { // from class: io.bidmachine.media3.exoplayer.m2
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((Player.c) obj).onTrackSelectionParametersChanged(trackSelectionParameters);
            }
        });
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setVideoChangeFrameRateStrategy(int i10) {
        K1();
        if (this.f58499e0 == i10) {
            return;
        }
        this.f58499e0 = i10;
        x1(2, 5, Integer.valueOf(i10));
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setVideoEffects(List<Object> list) {
        K1();
        try {
            Class.forName("io.bidmachine.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(e0.a.class);
            x1(2, 13, list);
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            throw new IllegalStateException("Could not find required lib-effect dependencies.", e10);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setVideoFrameMetadataListener(io.bidmachine.media3.exoplayer.video.s sVar) {
        K1();
        this.f58515m0 = sVar;
        y0(this.A).setType(7).setPayload(sVar).send();
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setVideoScalingMode(int i10) {
        K1();
        this.f58497d0 = i10;
        x1(2, 4, Integer.valueOf(i10));
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void setVideoSurface(@Nullable Surface surface) {
        K1();
        w1();
        C1(surface);
        int i10 = surface == null ? 0 : -1;
        q1(i10, i10);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder) {
        K1();
        if (surfaceHolder == null) {
            clearVideoSurface();
            return;
        }
        w1();
        this.f58493b0 = true;
        this.Z = surfaceHolder;
        surfaceHolder.addCallback(this.f58540z);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            C1(null);
            q1(0, 0);
        } else {
            C1(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            q1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void setVideoSurfaceView(@Nullable SurfaceView surfaceView) {
        K1();
        if (surfaceView instanceof io.bidmachine.media3.exoplayer.video.r) {
            w1();
            C1(surfaceView);
            A1(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof SphericalGLSurfaceView)) {
                setVideoSurfaceHolder(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            w1();
            this.f58491a0 = (SphericalGLSurfaceView) surfaceView;
            y0(this.A).setType(10000).setPayload(this.f58491a0).send();
            this.f58491a0.addVideoSurfaceListener(this.f58540z);
            C1(this.f58491a0.getVideoSurface());
            A1(surfaceView.getHolder());
        }
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void setVideoTextureView(@Nullable TextureView textureView) {
        K1();
        if (textureView == null) {
            clearVideoSurface();
            return;
        }
        w1();
        this.f58495c0 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            Log.w("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f58540z);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            C1(null);
            q1(0, 0);
        } else {
            B1(surfaceTexture);
            q1(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void setVolume(float f10) {
        K1();
        final float fConstrainValue = Util.constrainValue(f10, 0.0f, 1.0f);
        if (this.f58509j0 == fConstrainValue) {
            return;
        }
        this.f58509j0 = fConstrainValue;
        this.f58512l.setVolume(fConstrainValue);
        this.f58514m.sendEvent(22, new o.a() { // from class: io.bidmachine.media3.exoplayer.q2
            @Override // io.bidmachine.media3.common.util.o.a
            public final void invoke(Object obj) {
                ((Player.c) obj).onVolumeChanged(fConstrainValue);
            }
        });
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setWakeMode(int i10) {
        K1();
        if (i10 == 0) {
            this.D.setEnabled(false);
            this.E.setEnabled(false);
        } else if (i10 == 1) {
            this.D.setEnabled(true);
            this.E.setEnabled(false);
        } else {
            if (i10 != 2) {
                return;
            }
            this.D.setEnabled(true);
            this.E.setEnabled(true);
        }
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void stop() {
        K1();
        D1(null);
        this.f58513l0 = new CueGroup(ImmutableList.of(), this.f58537x0.f58587s);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    @Nullable
    public ExoPlaybackException getPlayerError() {
        K1();
        return this.f58537x0.f58574f;
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void addMediaSource(int i10, io.bidmachine.media3.exoplayer.source.z zVar) {
        K1();
        addMediaSources(i10, Collections.singletonList(zVar));
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void addMediaSources(int i10, List<io.bidmachine.media3.exoplayer.source.z> list) {
        K1();
        Assertions.checkArgument(i10 >= 0);
        int iMin = Math.min(i10, this.f58520p.size());
        if (this.f58520p.isEmpty()) {
            setMediaSources(list, this.f58539y0 == -1);
        } else {
            H1(r0(this.f58537x0, iMin, list), 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void setMediaItems(List<MediaItem> list, int i10, long j10) {
        K1();
        setMediaSources(x0(list), i10, j10);
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setMediaSource(io.bidmachine.media3.exoplayer.source.z zVar, long j10) {
        K1();
        setMediaSources(Collections.singletonList(zVar), 0, j10);
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setMediaSources(List<io.bidmachine.media3.exoplayer.source.z> list, boolean z10) {
        K1();
        z1(list, -1, -9223372036854775807L, z10);
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void decreaseDeviceVolume(int i10) {
        K1();
        e5 e5Var = this.C;
        if (e5Var != null) {
            e5Var.decreaseVolume(i10);
        }
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void increaseDeviceVolume(int i10) {
        K1();
        e5 e5Var = this.C;
        if (e5Var != null) {
            e5Var.increaseVolume(i10);
        }
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void setDeviceMuted(boolean z10, int i10) {
        K1();
        e5 e5Var = this.C;
        if (e5Var != null) {
            e5Var.setMuted(z10, i10);
        }
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void setDeviceVolume(int i10, int i11) {
        K1();
        e5 e5Var = this.C;
        if (e5Var != null) {
            e5Var.setVolume(i10, i11);
        }
    }

    @Override // io.bidmachine.media3.common.e, io.bidmachine.media3.common.Player
    public void clearVideoSurface(@Nullable Surface surface) {
        K1();
        if (surface == null || surface != this.X) {
            return;
        }
        clearVideoSurface();
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setMediaSources(List<io.bidmachine.media3.exoplayer.source.z> list, int i10, long j10) {
        K1();
        z1(list, i10, j10, false);
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    public void setMediaSource(io.bidmachine.media3.exoplayer.source.z zVar, boolean z10) {
        K1();
        setMediaSources(Collections.singletonList(zVar), z10);
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    @Deprecated
    public void prepare(io.bidmachine.media3.exoplayer.source.z zVar) {
        K1();
        setMediaSource(zVar);
        prepare();
    }

    @Override // io.bidmachine.media3.exoplayer.ExoPlayer
    @Deprecated
    public void prepare(io.bidmachine.media3.exoplayer.source.z zVar, boolean z10, boolean z11) {
        K1();
        setMediaSource(zVar, z10);
        prepare();
    }
}
