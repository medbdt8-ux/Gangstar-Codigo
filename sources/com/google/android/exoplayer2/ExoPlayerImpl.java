package com.google.android.exoplayer2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.a;
import com.google.android.exoplayer2.a3;
import com.google.android.exoplayer2.analytics.MediaMetricsListener;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.b2;
import com.google.android.exoplayer2.d;
import com.google.android.exoplayer2.d3;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n3;
import com.google.android.exoplayer2.o;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.s0;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.u2;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.l;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.google.common.collect.ImmutableList;
import com.ironsource.C3411b4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
final class ExoPlayerImpl extends e implements o, o.a, o.f, o.e, o.d {
    private final com.google.android.exoplayer2.d A;
    private final n3 B;
    private final y3 C;
    private final z3 D;
    private final long E;
    private int F;
    private boolean G;
    private int H;
    private int I;
    private boolean J;
    private int K;
    private boolean L;
    private k3 M;
    private com.google.android.exoplayer2.source.s0 N;
    private boolean O;
    private a3.b P;
    private n2 Q;
    private n2 R;
    private Format S;
    private Format T;
    private AudioTrack U;
    private Object V;
    private Surface W;
    private SurfaceHolder X;
    private SphericalGLSurfaceView Y;
    private boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private TextureView f21028a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.exoplayer2.trackselection.z f21029b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f21030b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final a3.b f21031c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f21032c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c f21033d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private com.google.android.exoplayer2.util.t f21034d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f21035e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private k2.e f21036e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a3 f21037f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private k2.e f21038f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h3[] f21039g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f21040g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.exoplayer2.trackselection.y f21041h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private AudioAttributes f21042h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.i f21043i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private float f21044i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b2.f f21045j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f21046j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final b2 f21047k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private z2.f f21048k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.l f21049l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private com.google.android.exoplayer2.video.d f21050l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final CopyOnWriteArraySet f21051m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private com.google.android.exoplayer2.video.spherical.a f21052m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final s3.b f21053n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f21054n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List f21055o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f21056o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f21057p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private PriorityTaskManager f21058p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final w.a f21059q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f21060q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final i2.a f21061r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f21062r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Looper f21063s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private m f21064s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.b f21065t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private com.google.android.exoplayer2.video.r f21066t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long f21067u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private n2 f21068u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f21069v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private PlaybackInfo f21070v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.b f21071w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f21072w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final b f21073x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f21074x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final c f21075y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private long f21076y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.exoplayer2.a f21077z;

    @RequiresApi(31)
    private static final class Api31 {
        @DoNotInline
        public static i2.u1 registerMediaMetricsListener(Context context, ExoPlayerImpl exoPlayerImpl, boolean z10) {
            MediaMetricsListener mediaMetricsListenerCreate = MediaMetricsListener.create(context);
            if (mediaMetricsListenerCreate == null) {
                Log.w("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return new i2.u1(LogSessionId.LOG_SESSION_ID_NONE);
            }
            if (z10) {
                exoPlayerImpl.addAnalyticsListener(mediaMetricsListenerCreate);
            }
            return new i2.u1(mediaMetricsListenerCreate.getLogSessionId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class b implements com.google.android.exoplayer2.video.p, com.google.android.exoplayer2.audio.m, z2.o, p2.d, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.b, d.b, a.b, n3.b, o.b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(a3.d dVar) {
            dVar.onMediaMetadataChanged(ExoPlayerImpl.this.Q);
        }

        @Override // com.google.android.exoplayer2.d.b
        public void executePlayerCommand(int i10) {
            boolean playWhenReady = ExoPlayerImpl.this.getPlayWhenReady();
            ExoPlayerImpl.this.q1(playWhenReady, i10, ExoPlayerImpl.r0(playWhenReady, i10));
        }

        @Override // com.google.android.exoplayer2.a.b
        public void onAudioBecomingNoisy() {
            ExoPlayerImpl.this.q1(false, -1, 3);
        }

        @Override // com.google.android.exoplayer2.audio.m
        public void onAudioCodecError(Exception exc) {
            ExoPlayerImpl.this.f21061r.onAudioCodecError(exc);
        }

        @Override // com.google.android.exoplayer2.audio.m
        public void onAudioDecoderInitialized(String str, long j10, long j11) {
            ExoPlayerImpl.this.f21061r.onAudioDecoderInitialized(str, j10, j11);
        }

        @Override // com.google.android.exoplayer2.audio.m
        public void onAudioDecoderReleased(String str) {
            ExoPlayerImpl.this.f21061r.onAudioDecoderReleased(str);
        }

        @Override // com.google.android.exoplayer2.audio.m
        public void onAudioDisabled(k2.e eVar) {
            ExoPlayerImpl.this.f21061r.onAudioDisabled(eVar);
            ExoPlayerImpl.this.T = null;
            ExoPlayerImpl.this.f21038f0 = null;
        }

        @Override // com.google.android.exoplayer2.audio.m
        public void onAudioEnabled(k2.e eVar) {
            ExoPlayerImpl.this.f21038f0 = eVar;
            ExoPlayerImpl.this.f21061r.onAudioEnabled(eVar);
        }

        @Override // com.google.android.exoplayer2.audio.m
        @Deprecated
        public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(Format format) {
            super.onAudioInputFormatChanged(format);
        }

        @Override // com.google.android.exoplayer2.audio.m
        public void onAudioPositionAdvancing(long j10) {
            ExoPlayerImpl.this.f21061r.onAudioPositionAdvancing(j10);
        }

        @Override // com.google.android.exoplayer2.audio.m
        public void onAudioSinkError(Exception exc) {
            ExoPlayerImpl.this.f21061r.onAudioSinkError(exc);
        }

        @Override // com.google.android.exoplayer2.audio.m
        public void onAudioUnderrun(int i10, long j10, long j11) {
            ExoPlayerImpl.this.f21061r.onAudioUnderrun(i10, j10, j11);
        }

        @Override // z2.o
        public void onCues(final List<z2.b> list) {
            ExoPlayerImpl.this.f21049l.sendEvent(27, new l.a() { // from class: com.google.android.exoplayer2.q1
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ((a3.d) obj).onCues((List<z2.b>) list);
                }
            });
        }

        @Override // com.google.android.exoplayer2.video.p
        public void onDroppedFrames(int i10, long j10) {
            ExoPlayerImpl.this.f21061r.onDroppedFrames(i10, j10);
        }

        @Override // com.google.android.exoplayer2.o.b
        public /* bridge */ /* synthetic */ void onExperimentalOffloadSchedulingEnabledChanged(boolean z10) {
            super.onExperimentalOffloadSchedulingEnabledChanged(z10);
        }

        @Override // com.google.android.exoplayer2.o.b
        public /* bridge */ /* synthetic */ void onExperimentalOffloadedPlayback(boolean z10) {
            super.onExperimentalOffloadedPlayback(z10);
        }

        @Override // com.google.android.exoplayer2.o.b
        public void onExperimentalSleepingForOffloadChanged(boolean z10) {
            ExoPlayerImpl.this.t1();
        }

        @Override // p2.d
        public void onMetadata(final Metadata metadata) {
            ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
            exoPlayerImpl.f21068u0 = exoPlayerImpl.f21068u0.buildUpon().populateFromMetadata(metadata).build();
            n2 n2VarI0 = ExoPlayerImpl.this.i0();
            if (!n2VarI0.equals(ExoPlayerImpl.this.Q)) {
                ExoPlayerImpl.this.Q = n2VarI0;
                ExoPlayerImpl.this.f21049l.queueEvent(14, new l.a() { // from class: com.google.android.exoplayer2.s1
                    @Override // com.google.android.exoplayer2.util.l.a
                    public final void invoke(Object obj) {
                        this.f23543a.k((a3.d) obj);
                    }
                });
            }
            ExoPlayerImpl.this.f21049l.queueEvent(28, new l.a() { // from class: com.google.android.exoplayer2.t1
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ((a3.d) obj).onMetadata(metadata);
                }
            });
            ExoPlayerImpl.this.f21049l.flushEvents();
        }

        @Override // com.google.android.exoplayer2.video.p
        public void onRenderedFirstFrame(Object obj, long j10) {
            ExoPlayerImpl.this.f21061r.onRenderedFirstFrame(obj, j10);
            if (ExoPlayerImpl.this.V == obj) {
                ExoPlayerImpl.this.f21049l.sendEvent(26, new l.a() { // from class: com.google.android.exoplayer2.u1
                    @Override // com.google.android.exoplayer2.util.l.a
                    public final void invoke(Object obj2) {
                        ((a3.d) obj2).onRenderedFirstFrame();
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.audio.m
        public void onSkipSilenceEnabledChanged(final boolean z10) {
            if (ExoPlayerImpl.this.f21046j0 == z10) {
                return;
            }
            ExoPlayerImpl.this.f21046j0 = z10;
            ExoPlayerImpl.this.f21049l.sendEvent(23, new l.a() { // from class: com.google.android.exoplayer2.w1
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ((a3.d) obj).onSkipSilenceEnabledChanged(z10);
                }
            });
        }

        @Override // com.google.android.exoplayer2.n3.b
        public void onStreamTypeChanged(int i10) {
            final m mVarJ0 = ExoPlayerImpl.j0(ExoPlayerImpl.this.B);
            if (mVarJ0.equals(ExoPlayerImpl.this.f21064s0)) {
                return;
            }
            ExoPlayerImpl.this.f21064s0 = mVarJ0;
            ExoPlayerImpl.this.f21049l.sendEvent(29, new l.a() { // from class: com.google.android.exoplayer2.x1
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ((a3.d) obj).onDeviceInfoChanged(mVarJ0);
                }
            });
        }

        @Override // com.google.android.exoplayer2.n3.b
        public void onStreamVolumeChanged(final int i10, final boolean z10) {
            ExoPlayerImpl.this.f21049l.sendEvent(30, new l.a() { // from class: com.google.android.exoplayer2.v1
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ((a3.d) obj).onDeviceVolumeChanged(i10, z10);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            ExoPlayerImpl.this.m1(surfaceTexture);
            ExoPlayerImpl.this.c1(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            ExoPlayerImpl.this.n1(null);
            ExoPlayerImpl.this.c1(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            ExoPlayerImpl.this.c1(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // com.google.android.exoplayer2.video.p
        public void onVideoCodecError(Exception exc) {
            ExoPlayerImpl.this.f21061r.onVideoCodecError(exc);
        }

        @Override // com.google.android.exoplayer2.video.p
        public void onVideoDecoderInitialized(String str, long j10, long j11) {
            ExoPlayerImpl.this.f21061r.onVideoDecoderInitialized(str, j10, j11);
        }

        @Override // com.google.android.exoplayer2.video.p
        public void onVideoDecoderReleased(String str) {
            ExoPlayerImpl.this.f21061r.onVideoDecoderReleased(str);
        }

        @Override // com.google.android.exoplayer2.video.p
        public void onVideoDisabled(k2.e eVar) {
            ExoPlayerImpl.this.f21061r.onVideoDisabled(eVar);
            ExoPlayerImpl.this.S = null;
            ExoPlayerImpl.this.f21036e0 = null;
        }

        @Override // com.google.android.exoplayer2.video.p
        public void onVideoEnabled(k2.e eVar) {
            ExoPlayerImpl.this.f21036e0 = eVar;
            ExoPlayerImpl.this.f21061r.onVideoEnabled(eVar);
        }

        @Override // com.google.android.exoplayer2.video.p
        public void onVideoFrameProcessingOffset(long j10, int i10) {
            ExoPlayerImpl.this.f21061r.onVideoFrameProcessingOffset(j10, i10);
        }

        @Override // com.google.android.exoplayer2.video.p
        @Deprecated
        public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(Format format) {
            super.onVideoInputFormatChanged(format);
        }

        @Override // com.google.android.exoplayer2.video.p
        public void onVideoSizeChanged(final com.google.android.exoplayer2.video.r rVar) {
            ExoPlayerImpl.this.f21066t0 = rVar;
            ExoPlayerImpl.this.f21049l.sendEvent(25, new l.a() { // from class: com.google.android.exoplayer2.y1
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ((a3.d) obj).onVideoSizeChanged(rVar);
                }
            });
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.b
        public void onVideoSurfaceCreated(Surface surface) {
            ExoPlayerImpl.this.n1(surface);
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.b
        public void onVideoSurfaceDestroyed(Surface surface) {
            ExoPlayerImpl.this.n1(null);
        }

        @Override // com.google.android.exoplayer2.d.b
        public void setVolumeMultiplier(float f10) {
            ExoPlayerImpl.this.j1();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            ExoPlayerImpl.this.c1(i11, i12);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (ExoPlayerImpl.this.Z) {
                ExoPlayerImpl.this.n1(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (ExoPlayerImpl.this.Z) {
                ExoPlayerImpl.this.n1(null);
            }
            ExoPlayerImpl.this.c1(0, 0);
        }

        @Override // com.google.android.exoplayer2.audio.m
        public void onAudioInputFormatChanged(Format format, @Nullable k2.g gVar) {
            ExoPlayerImpl.this.T = format;
            ExoPlayerImpl.this.f21061r.onAudioInputFormatChanged(format, gVar);
        }

        @Override // z2.o
        public void onCues(final z2.f fVar) {
            ExoPlayerImpl.this.f21048k0 = fVar;
            ExoPlayerImpl.this.f21049l.sendEvent(27, new l.a() { // from class: com.google.android.exoplayer2.r1
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ((a3.d) obj).onCues(fVar);
                }
            });
        }

        @Override // com.google.android.exoplayer2.video.p
        public void onVideoInputFormatChanged(Format format, @Nullable k2.g gVar) {
            ExoPlayerImpl.this.S = format;
            ExoPlayerImpl.this.f21061r.onVideoInputFormatChanged(format, gVar);
        }
    }

    private static final class c implements com.google.android.exoplayer2.video.d, com.google.android.exoplayer2.video.spherical.a, d3.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.android.exoplayer2.video.d f21079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.google.android.exoplayer2.video.spherical.a f21080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.android.exoplayer2.video.d f21081c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private com.google.android.exoplayer2.video.spherical.a f21082e;

        private c() {
        }

        @Override // com.google.android.exoplayer2.d3.b
        public void handleMessage(int i10, @Nullable Object obj) {
            if (i10 == 7) {
                this.f21079a = (com.google.android.exoplayer2.video.d) obj;
                return;
            }
            if (i10 == 8) {
                this.f21080b = (com.google.android.exoplayer2.video.spherical.a) obj;
                return;
            }
            if (i10 != 10000) {
                return;
            }
            SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
            if (sphericalGLSurfaceView == null) {
                this.f21081c = null;
                this.f21082e = null;
            } else {
                this.f21081c = sphericalGLSurfaceView.getVideoFrameMetadataListener();
                this.f21082e = sphericalGLSurfaceView.getCameraMotionListener();
            }
        }

        @Override // com.google.android.exoplayer2.video.spherical.a
        public void onCameraMotion(long j10, float[] fArr) {
            com.google.android.exoplayer2.video.spherical.a aVar = this.f21082e;
            if (aVar != null) {
                aVar.onCameraMotion(j10, fArr);
            }
            com.google.android.exoplayer2.video.spherical.a aVar2 = this.f21080b;
            if (aVar2 != null) {
                aVar2.onCameraMotion(j10, fArr);
            }
        }

        @Override // com.google.android.exoplayer2.video.spherical.a
        public void onCameraMotionReset() {
            com.google.android.exoplayer2.video.spherical.a aVar = this.f21082e;
            if (aVar != null) {
                aVar.onCameraMotionReset();
            }
            com.google.android.exoplayer2.video.spherical.a aVar2 = this.f21080b;
            if (aVar2 != null) {
                aVar2.onCameraMotionReset();
            }
        }

        @Override // com.google.android.exoplayer2.video.d
        public void onVideoFrameAboutToBeRendered(long j10, long j11, Format format, @Nullable MediaFormat mediaFormat) {
            com.google.android.exoplayer2.video.d dVar = this.f21081c;
            if (dVar != null) {
                dVar.onVideoFrameAboutToBeRendered(j10, j11, format, mediaFormat);
            }
            com.google.android.exoplayer2.video.d dVar2 = this.f21079a;
            if (dVar2 != null) {
                dVar2.onVideoFrameAboutToBeRendered(j10, j11, format, mediaFormat);
            }
        }
    }

    private static final class d implements s2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f21083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private s3 f21084b;

        public d(Object obj, s3 s3Var) {
            this.f21083a = obj;
            this.f21084b = s3Var;
        }

        @Override // com.google.android.exoplayer2.s2
        public s3 getTimeline() {
            return this.f21084b;
        }

        @Override // com.google.android.exoplayer2.s2
        public Object getUid() {
            return this.f21083a;
        }
    }

    static {
        ExoPlayerLibraryInfo.registerModule("goog.exo.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public ExoPlayerImpl(o.c cVar, @Nullable a3 a3Var) {
        com.google.android.exoplayer2.util.c cVar2 = new com.google.android.exoplayer2.util.c();
        this.f21033d = cVar2;
        try {
            Log.i("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.18.2] [" + Util.f25291e + C3411b4.j.f36702e);
            Context applicationContext = cVar.f23323a.getApplicationContext();
            this.f21035e = applicationContext;
            i2.a aVar = (i2.a) cVar.f23331i.apply(cVar.f23324b);
            this.f21061r = aVar;
            this.f21058p0 = cVar.f23333k;
            this.f21042h0 = cVar.f23334l;
            this.f21030b0 = cVar.f23339q;
            this.f21032c0 = cVar.f23340r;
            this.f21046j0 = cVar.f23338p;
            this.E = cVar.f23347y;
            b bVar = new b();
            this.f21073x = bVar;
            c cVar3 = new c();
            this.f21075y = cVar3;
            Handler handler = new Handler(cVar.f23332j);
            h3[] h3VarArrCreateRenderers = ((j3) cVar.f23326d.get()).createRenderers(handler, bVar, bVar, bVar, bVar);
            this.f21039g = h3VarArrCreateRenderers;
            Assertions.checkState(h3VarArrCreateRenderers.length > 0);
            com.google.android.exoplayer2.trackselection.y yVar = (com.google.android.exoplayer2.trackselection.y) cVar.f23328f.get();
            this.f21041h = yVar;
            this.f21059q = (w.a) cVar.f23327e.get();
            com.google.android.exoplayer2.upstream.b bVar2 = (com.google.android.exoplayer2.upstream.b) cVar.f23330h.get();
            this.f21065t = bVar2;
            this.f21057p = cVar.f23341s;
            this.M = cVar.f23342t;
            this.f21067u = cVar.f23343u;
            this.f21069v = cVar.f23344v;
            this.O = cVar.f23348z;
            Looper looper = cVar.f23332j;
            this.f21063s = looper;
            com.google.android.exoplayer2.util.b bVar3 = cVar.f23324b;
            this.f21071w = bVar3;
            a3 a3Var2 = a3Var == null ? this : a3Var;
            this.f21037f = a3Var2;
            this.f21049l = new com.google.android.exoplayer2.util.l(looper, bVar3, new l.b() { // from class: com.google.android.exoplayer2.b1
                @Override // com.google.android.exoplayer2.util.l.b
                public final void invoke(Object obj, com.google.android.exoplayer2.util.h hVar) {
                    this.f21686a.z0((a3.d) obj, hVar);
                }
            });
            this.f21051m = new CopyOnWriteArraySet();
            this.f21055o = new ArrayList();
            this.N = new s0.a(0);
            com.google.android.exoplayer2.trackselection.z zVar = new com.google.android.exoplayer2.trackselection.z(new i3[h3VarArrCreateRenderers.length], new com.google.android.exoplayer2.trackselection.q[h3VarArrCreateRenderers.length], x3.f25635b, null);
            this.f21029b = zVar;
            this.f21053n = new s3.b();
            a3.b bVarBuild = new a3.b.a().addAll(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 22, 23, 24, 25, 26, 27, 28).addIf(29, yVar.isSetParametersSupported()).build();
            this.f21031c = bVarBuild;
            this.P = new a3.b.a().addAll(bVarBuild).add(4).add(10).build();
            this.f21043i = bVar3.createHandler(looper, null);
            b2.f fVar = new b2.f() { // from class: com.google.android.exoplayer2.c1
                @Override // com.google.android.exoplayer2.b2.f
                public final void onPlaybackInfoUpdate(b2.e eVar) {
                    this.f21741a.B0(eVar);
                }
            };
            this.f21045j = fVar;
            this.f21070v0 = PlaybackInfo.createDummy(zVar);
            aVar.setPlayer(a3Var2, looper);
            int i10 = Util.f25287a;
            b2 b2Var = new b2(h3VarArrCreateRenderers, yVar, zVar, (h2) cVar.f23329g.get(), bVar2, this.F, this.G, aVar, this.M, cVar.f23345w, cVar.f23346x, this.O, looper, bVar3, fVar, i10 < 31 ? new i2.u1() : Api31.registerMediaMetricsListener(applicationContext, this, cVar.A));
            this.f21047k = b2Var;
            this.f21044i0 = 1.0f;
            this.F = 0;
            n2 n2Var = n2.H;
            this.Q = n2Var;
            this.R = n2Var;
            this.f21068u0 = n2Var;
            this.f21072w0 = -1;
            if (i10 < 21) {
                this.f21040g0 = w0(0);
            } else {
                this.f21040g0 = Util.generateAudioSessionIdV21(applicationContext);
            }
            this.f21048k0 = z2.f.f83496c;
            this.f21054n0 = true;
            addListener(aVar);
            bVar2.addEventListener(new Handler(looper), aVar);
            addAudioOffloadListener(bVar);
            long j10 = cVar.f23325c;
            if (j10 > 0) {
                b2Var.experimentalSetForegroundModeTimeoutMs(j10);
            }
            com.google.android.exoplayer2.a aVar2 = new com.google.android.exoplayer2.a(cVar.f23323a, handler, bVar);
            this.f21077z = aVar2;
            aVar2.setEnabled(cVar.f23337o);
            com.google.android.exoplayer2.d dVar = new com.google.android.exoplayer2.d(cVar.f23323a, handler, bVar);
            this.A = dVar;
            dVar.setAudioAttributes(cVar.f23335m ? this.f21042h0 : null);
            n3 n3Var = new n3(cVar.f23323a, handler, bVar);
            this.B = n3Var;
            n3Var.setStreamType(Util.getStreamTypeForAudioUsage(this.f21042h0.f21429c));
            y3 y3Var = new y3(cVar.f23323a);
            this.C = y3Var;
            y3Var.setEnabled(cVar.f23336n != 0);
            z3 z3Var = new z3(cVar.f23323a);
            this.D = z3Var;
            z3Var.setEnabled(cVar.f23336n == 2);
            this.f21064s0 = j0(n3Var);
            this.f21066t0 = com.google.android.exoplayer2.video.r.f25531f;
            this.f21034d0 = com.google.android.exoplayer2.util.t.f25364c;
            yVar.setAudioAttributes(this.f21042h0);
            i1(1, 10, Integer.valueOf(this.f21040g0));
            i1(2, 10, Integer.valueOf(this.f21040g0));
            i1(1, 3, this.f21042h0);
            i1(2, 4, Integer.valueOf(this.f21030b0));
            i1(2, 5, Integer.valueOf(this.f21032c0));
            i1(1, 9, Boolean.valueOf(this.f21046j0));
            i1(2, 7, cVar3);
            i1(6, 8, cVar3);
            cVar2.open();
        } catch (Throwable th) {
            this.f21033d.open();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B0(final b2.e eVar) {
        this.f21043i.post(new Runnable() { // from class: com.google.android.exoplayer2.g1
            @Override // java.lang.Runnable
            public final void run() {
                this.f22915a.A0(eVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C0(a3.d dVar) {
        dVar.onPlayerError(ExoPlaybackException.createForUnexpected(new ExoTimeoutException(1), 1003));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F0(a3.d dVar) {
        dVar.onPlaylistMetadataChanged(this.R);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0(a3.d dVar) {
        dVar.onAvailableCommandsChanged(this.P);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void M0(PlaybackInfo playbackInfo, int i10, a3.d dVar) {
        dVar.onTimelineChanged(playbackInfo.f21255a, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void N0(int i10, a3.e eVar, a3.e eVar2, a3.d dVar) {
        dVar.onPositionDiscontinuity(i10);
        dVar.onPositionDiscontinuity(eVar, eVar2, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P0(PlaybackInfo playbackInfo, a3.d dVar) {
        dVar.onPlayerErrorChanged(playbackInfo.f21260f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Q0(PlaybackInfo playbackInfo, a3.d dVar) {
        dVar.onPlayerError(playbackInfo.f21260f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void R0(PlaybackInfo playbackInfo, a3.d dVar) {
        dVar.onTracksChanged(playbackInfo.f21263i.f24404d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void T0(PlaybackInfo playbackInfo, a3.d dVar) {
        dVar.onLoadingChanged(playbackInfo.f21261g);
        dVar.onIsLoadingChanged(playbackInfo.f21261g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void U0(PlaybackInfo playbackInfo, a3.d dVar) {
        dVar.onPlayerStateChanged(playbackInfo.f21266l, playbackInfo.f21259e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void V0(PlaybackInfo playbackInfo, a3.d dVar) {
        dVar.onPlaybackStateChanged(playbackInfo.f21259e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void W0(PlaybackInfo playbackInfo, int i10, a3.d dVar) {
        dVar.onPlayWhenReadyChanged(playbackInfo.f21266l, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X0(PlaybackInfo playbackInfo, a3.d dVar) {
        dVar.onPlaybackSuppressionReasonChanged(playbackInfo.f21267m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Y0(PlaybackInfo playbackInfo, a3.d dVar) {
        dVar.onIsPlayingChanged(x0(playbackInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Z0(PlaybackInfo playbackInfo, a3.d dVar) {
        dVar.onPlaybackParametersChanged(playbackInfo.f21268n);
    }

    private PlaybackInfo a1(PlaybackInfo playbackInfo, s3 s3Var, Pair pair) {
        Assertions.checkArgument(s3Var.isEmpty() || pair != null);
        s3 s3Var2 = playbackInfo.f21255a;
        PlaybackInfo playbackInfoCopyWithTimeline = playbackInfo.copyWithTimeline(s3Var);
        if (s3Var.isEmpty()) {
            w.b dummyPeriodForEmptyTimeline = PlaybackInfo.getDummyPeriodForEmptyTimeline();
            long jMsToUs = Util.msToUs(this.f21076y0);
            PlaybackInfo playbackInfoCopyWithLoadingMediaPeriodId = playbackInfoCopyWithTimeline.copyWithNewPosition(dummyPeriodForEmptyTimeline, jMsToUs, jMsToUs, jMsToUs, 0L, com.google.android.exoplayer2.source.b1.f23696e, this.f21029b, ImmutableList.of()).copyWithLoadingMediaPeriodId(dummyPeriodForEmptyTimeline);
            playbackInfoCopyWithLoadingMediaPeriodId.f21270p = playbackInfoCopyWithLoadingMediaPeriodId.f21272r;
            return playbackInfoCopyWithLoadingMediaPeriodId;
        }
        Object obj = playbackInfoCopyWithTimeline.f21256b.f23924a;
        boolean zEquals = obj.equals(((Pair) Util.castNonNull(pair)).first);
        w.b bVar = !zEquals ? new w.b(pair.first) : playbackInfoCopyWithTimeline.f21256b;
        long jLongValue = ((Long) pair.second).longValue();
        long jMsToUs2 = Util.msToUs(getContentPosition());
        if (!s3Var2.isEmpty()) {
            jMsToUs2 -= s3Var2.getPeriodByUid(obj, this.f21053n).getPositionInWindowUs();
        }
        if (!zEquals || jLongValue < jMsToUs2) {
            Assertions.checkState(!bVar.isAd());
            PlaybackInfo playbackInfoCopyWithLoadingMediaPeriodId2 = playbackInfoCopyWithTimeline.copyWithNewPosition(bVar, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? com.google.android.exoplayer2.source.b1.f23696e : playbackInfoCopyWithTimeline.f21262h, !zEquals ? this.f21029b : playbackInfoCopyWithTimeline.f21263i, !zEquals ? ImmutableList.of() : playbackInfoCopyWithTimeline.f21264j).copyWithLoadingMediaPeriodId(bVar);
            playbackInfoCopyWithLoadingMediaPeriodId2.f21270p = jLongValue;
            return playbackInfoCopyWithLoadingMediaPeriodId2;
        }
        if (jLongValue == jMsToUs2) {
            int indexOfPeriod = s3Var.getIndexOfPeriod(playbackInfoCopyWithTimeline.f21265k.f23924a);
            if (indexOfPeriod == -1 || s3Var.getPeriod(indexOfPeriod, this.f21053n).f23549c != s3Var.getPeriodByUid(bVar.f23924a, this.f21053n).f23549c) {
                s3Var.getPeriodByUid(bVar.f23924a, this.f21053n);
                long adDurationUs = bVar.isAd() ? this.f21053n.getAdDurationUs(bVar.f23925b, bVar.f23926c) : this.f21053n.f23550e;
                playbackInfoCopyWithTimeline = playbackInfoCopyWithTimeline.copyWithNewPosition(bVar, playbackInfoCopyWithTimeline.f21272r, playbackInfoCopyWithTimeline.f21272r, playbackInfoCopyWithTimeline.f21258d, adDurationUs - playbackInfoCopyWithTimeline.f21272r, playbackInfoCopyWithTimeline.f21262h, playbackInfoCopyWithTimeline.f21263i, playbackInfoCopyWithTimeline.f21264j).copyWithLoadingMediaPeriodId(bVar);
                playbackInfoCopyWithTimeline.f21270p = adDurationUs;
            }
        } else {
            Assertions.checkState(!bVar.isAd());
            long jMax = Math.max(0L, playbackInfoCopyWithTimeline.f21271q - (jLongValue - jMsToUs2));
            long j10 = playbackInfoCopyWithTimeline.f21270p;
            if (playbackInfoCopyWithTimeline.f21265k.equals(playbackInfoCopyWithTimeline.f21256b)) {
                j10 = jLongValue + jMax;
            }
            playbackInfoCopyWithTimeline = playbackInfoCopyWithTimeline.copyWithNewPosition(bVar, jLongValue, jLongValue, jLongValue, jMax, playbackInfoCopyWithTimeline.f21262h, playbackInfoCopyWithTimeline.f21263i, playbackInfoCopyWithTimeline.f21264j);
            playbackInfoCopyWithTimeline.f21270p = j10;
        }
        return playbackInfoCopyWithTimeline;
    }

    private Pair b1(s3 s3Var, int i10, long j10) {
        if (s3Var.isEmpty()) {
            this.f21072w0 = i10;
            if (j10 == -9223372036854775807L) {
                j10 = 0;
            }
            this.f21076y0 = j10;
            this.f21074x0 = 0;
            return null;
        }
        if (i10 == -1 || i10 >= s3Var.getWindowCount()) {
            i10 = s3Var.getFirstWindowIndex(this.G);
            j10 = s3Var.getWindow(i10, this.f21930a).getDefaultPositionMs();
        }
        return s3Var.getPeriodPositionUs(this.f21930a, this.f21053n, i10, Util.msToUs(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c1(final int i10, final int i11) {
        if (i10 == this.f21034d0.getWidth() && i11 == this.f21034d0.getHeight()) {
            return;
        }
        this.f21034d0 = new com.google.android.exoplayer2.util.t(i10, i11);
        this.f21049l.sendEvent(24, new l.a() { // from class: com.google.android.exoplayer2.f1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((a3.d) obj).onSurfaceSizeChanged(i10, i11);
            }
        });
    }

    private long d1(s3 s3Var, w.b bVar, long j10) {
        s3Var.getPeriodByUid(bVar.f23924a, this.f21053n);
        return j10 + this.f21053n.getPositionInWindowUs();
    }

    private PlaybackInfo e1(int i10, int i11) {
        Assertions.checkArgument(i10 >= 0 && i11 >= i10 && i11 <= this.f21055o.size());
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        s3 currentTimeline = getCurrentTimeline();
        int size = this.f21055o.size();
        this.H++;
        f1(i10, i11);
        s3 s3VarK0 = k0();
        PlaybackInfo playbackInfoA1 = a1(this.f21070v0, s3VarK0, q0(currentTimeline, s3VarK0));
        int i12 = playbackInfoA1.f21259e;
        if (i12 != 1 && i12 != 4 && i10 < i11 && i11 == size && currentMediaItemIndex >= playbackInfoA1.f21255a.getWindowCount()) {
            playbackInfoA1 = playbackInfoA1.copyWithPlaybackState(4);
        }
        this.f21047k.removeMediaSources(i10, i11, this.N);
        return playbackInfoA1;
    }

    private void f1(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            this.f21055o.remove(i12);
        }
        this.N = this.N.cloneAndRemove(i10, i11);
    }

    private void g1() {
        if (this.Y != null) {
            m0(this.f21075y).setType(10000).setPayload(null).send();
            this.Y.removeVideoSurfaceListener(this.f21073x);
            this.Y = null;
        }
        TextureView textureView = this.f21028a0;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f21073x) {
                Log.w("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f21028a0.setSurfaceTextureListener(null);
            }
            this.f21028a0 = null;
        }
        SurfaceHolder surfaceHolder = this.X;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f21073x);
            this.X = null;
        }
    }

    private List h0(int i10, List list) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            u2.c cVar = new u2.c((com.google.android.exoplayer2.source.w) list.get(i11), this.f21057p);
            arrayList.add(cVar);
            this.f21055o.add(i11 + i10, new d(cVar.f24428b, cVar.f24427a.getTimeline()));
        }
        this.N = this.N.cloneAndInsert(i10, arrayList.size());
        return arrayList;
    }

    private void h1(int i10, long j10, boolean z10) {
        this.f21061r.notifySeekStarted();
        s3 s3Var = this.f21070v0.f21255a;
        if (i10 < 0 || (!s3Var.isEmpty() && i10 >= s3Var.getWindowCount())) {
            throw new IllegalSeekPositionException(s3Var, i10, j10);
        }
        this.H++;
        if (isPlayingAd()) {
            Log.w("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            b2.e eVar = new b2.e(this.f21070v0);
            eVar.incrementPendingOperationAcks(1);
            this.f21045j.onPlaybackInfoUpdate(eVar);
            return;
        }
        int i11 = getPlaybackState() != 1 ? 2 : 1;
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        PlaybackInfo playbackInfoA1 = a1(this.f21070v0.copyWithPlaybackState(i11), s3Var, b1(s3Var, i10, j10));
        this.f21047k.seekTo(s3Var, i10, Util.msToUs(j10));
        r1(playbackInfoA1, 0, 1, true, true, 1, o0(playbackInfoA1), currentMediaItemIndex, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public n2 i0() {
        s3 currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return this.f21068u0;
        }
        return this.f21068u0.buildUpon().populate(currentTimeline.getWindow(getCurrentMediaItemIndex(), this.f21930a).f23564c.f21144f).build();
    }

    private void i1(int i10, int i11, Object obj) {
        for (h3 h3Var : this.f21039g) {
            if (h3Var.getTrackType() == i10) {
                m0(h3Var).setType(i11).setPayload(obj).send();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static m j0(n3 n3Var) {
        return new m(0, n3Var.getMinVolume(), n3Var.getMaxVolume());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j1() {
        i1(1, 2, Float.valueOf(this.f21044i0 * this.A.getVolumeMultiplier()));
    }

    private s3 k0() {
        return new e3(this.f21055o, this.N);
    }

    private void k1(List list, int i10, long j10, boolean z10) {
        int firstWindowIndex;
        long j11;
        int iP0 = p0();
        long currentPosition = getCurrentPosition();
        this.H++;
        if (!this.f21055o.isEmpty()) {
            f1(0, this.f21055o.size());
        }
        List<u2.c> listH0 = h0(0, list);
        s3 s3VarK0 = k0();
        if (!s3VarK0.isEmpty() && i10 >= s3VarK0.getWindowCount()) {
            throw new IllegalSeekPositionException(s3VarK0, i10, j10);
        }
        if (z10) {
            j11 = -9223372036854775807L;
            firstWindowIndex = s3VarK0.getFirstWindowIndex(this.G);
        } else if (i10 == -1) {
            firstWindowIndex = iP0;
            j11 = currentPosition;
        } else {
            firstWindowIndex = i10;
            j11 = j10;
        }
        PlaybackInfo playbackInfoA1 = a1(this.f21070v0, s3VarK0, b1(s3VarK0, firstWindowIndex, j11));
        int i11 = playbackInfoA1.f21259e;
        if (firstWindowIndex != -1 && i11 != 1) {
            i11 = (s3VarK0.isEmpty() || firstWindowIndex >= s3VarK0.getWindowCount()) ? 4 : 2;
        }
        PlaybackInfo playbackInfoCopyWithPlaybackState = playbackInfoA1.copyWithPlaybackState(i11);
        this.f21047k.setMediaSources(listH0, firstWindowIndex, Util.msToUs(j11), this.N);
        r1(playbackInfoCopyWithPlaybackState, 0, 1, false, (this.f21070v0.f21256b.f23924a.equals(playbackInfoCopyWithPlaybackState.f21256b.f23924a) || this.f21070v0.f21255a.isEmpty()) ? false : true, 4, o0(playbackInfoCopyWithPlaybackState), -1, false);
    }

    private List l0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            arrayList.add(this.f21059q.createMediaSource((MediaItem) list.get(i10)));
        }
        return arrayList;
    }

    private void l1(SurfaceHolder surfaceHolder) {
        this.Z = false;
        this.X = surfaceHolder;
        surfaceHolder.addCallback(this.f21073x);
        Surface surface = this.X.getSurface();
        if (surface == null || !surface.isValid()) {
            c1(0, 0);
        } else {
            Rect surfaceFrame = this.X.getSurfaceFrame();
            c1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    private d3 m0(d3.b bVar) {
        int iP0 = p0();
        b2 b2Var = this.f21047k;
        s3 s3Var = this.f21070v0.f21255a;
        if (iP0 == -1) {
            iP0 = 0;
        }
        return new d3(b2Var, bVar, s3Var, iP0, this.f21071w, b2Var.getPlaybackLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m1(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        n1(surface);
        this.W = surface;
    }

    private Pair n0(PlaybackInfo playbackInfo, PlaybackInfo playbackInfo2, boolean z10, int i10, boolean z11, boolean z12) {
        s3 s3Var = playbackInfo2.f21255a;
        s3 s3Var2 = playbackInfo.f21255a;
        if (s3Var2.isEmpty() && s3Var.isEmpty()) {
            return new Pair(Boolean.FALSE, -1);
        }
        int i11 = 3;
        if (s3Var2.isEmpty() != s3Var.isEmpty()) {
            return new Pair(Boolean.TRUE, 3);
        }
        if (s3Var.getWindow(s3Var.getPeriodByUid(playbackInfo2.f21256b.f23924a, this.f21053n).f23549c, this.f21930a).f23562a.equals(s3Var2.getWindow(s3Var2.getPeriodByUid(playbackInfo.f21256b.f23924a, this.f21053n).f23549c, this.f21930a).f23562a)) {
            return (z10 && i10 == 0 && playbackInfo2.f21256b.f23927d < playbackInfo.f21256b.f23927d) ? new Pair(Boolean.TRUE, 0) : (z10 && i10 == 1 && z12) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void n1(Object obj) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        h3[] h3VarArr = this.f21039g;
        int length = h3VarArr.length;
        int i10 = 0;
        while (true) {
            z10 = true;
            if (i10 >= length) {
                break;
            }
            h3 h3Var = h3VarArr[i10];
            if (h3Var.getTrackType() == 2) {
                arrayList.add(m0(h3Var).setType(1).setPayload(obj).send());
            }
            i10++;
        }
        Object obj2 = this.V;
        if (obj2 == null || obj2 == obj) {
            z10 = false;
        } else {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((d3) it.next()).blockUntilDelivered(this.E);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
            }
            z10 = false;
            Object obj3 = this.V;
            Surface surface = this.W;
            if (obj3 == surface) {
                surface.release();
                this.W = null;
            }
        }
        this.V = obj;
        if (z10) {
            o1(false, ExoPlaybackException.createForUnexpected(new ExoTimeoutException(3), 1003));
        }
    }

    private long o0(PlaybackInfo playbackInfo) {
        return playbackInfo.f21255a.isEmpty() ? Util.msToUs(this.f21076y0) : playbackInfo.f21256b.isAd() ? playbackInfo.f21272r : d1(playbackInfo.f21255a, playbackInfo.f21256b, playbackInfo.f21272r);
    }

    private void o1(boolean z10, ExoPlaybackException exoPlaybackException) {
        PlaybackInfo playbackInfoCopyWithLoadingMediaPeriodId;
        if (z10) {
            playbackInfoCopyWithLoadingMediaPeriodId = e1(0, this.f21055o.size()).copyWithPlaybackError(null);
        } else {
            PlaybackInfo playbackInfo = this.f21070v0;
            playbackInfoCopyWithLoadingMediaPeriodId = playbackInfo.copyWithLoadingMediaPeriodId(playbackInfo.f21256b);
            playbackInfoCopyWithLoadingMediaPeriodId.f21270p = playbackInfoCopyWithLoadingMediaPeriodId.f21272r;
            playbackInfoCopyWithLoadingMediaPeriodId.f21271q = 0L;
        }
        PlaybackInfo playbackInfoCopyWithPlaybackState = playbackInfoCopyWithLoadingMediaPeriodId.copyWithPlaybackState(1);
        if (exoPlaybackException != null) {
            playbackInfoCopyWithPlaybackState = playbackInfoCopyWithPlaybackState.copyWithPlaybackError(exoPlaybackException);
        }
        PlaybackInfo playbackInfo2 = playbackInfoCopyWithPlaybackState;
        this.H++;
        this.f21047k.stop();
        r1(playbackInfo2, 0, 1, false, playbackInfo2.f21255a.isEmpty() && !this.f21070v0.f21255a.isEmpty(), 4, o0(playbackInfo2), -1, false);
    }

    private int p0() {
        if (this.f21070v0.f21255a.isEmpty()) {
            return this.f21072w0;
        }
        PlaybackInfo playbackInfo = this.f21070v0;
        return playbackInfo.f21255a.getPeriodByUid(playbackInfo.f21256b.f23924a, this.f21053n).f23549c;
    }

    private void p1() {
        a3.b bVar = this.P;
        a3.b availableCommands = Util.getAvailableCommands(this.f21037f, this.f21031c);
        this.P = availableCommands;
        if (availableCommands.equals(bVar)) {
            return;
        }
        this.f21049l.queueEvent(13, new l.a() { // from class: com.google.android.exoplayer2.h1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                this.f22945a.L0((a3.d) obj);
            }
        });
    }

    private Pair q0(s3 s3Var, s3 s3Var2) {
        long contentPosition = getContentPosition();
        if (s3Var.isEmpty() || s3Var2.isEmpty()) {
            boolean z10 = !s3Var.isEmpty() && s3Var2.isEmpty();
            int iP0 = z10 ? -1 : p0();
            if (z10) {
                contentPosition = -9223372036854775807L;
            }
            return b1(s3Var2, iP0, contentPosition);
        }
        Pair<Object, Long> periodPositionUs = s3Var.getPeriodPositionUs(this.f21930a, this.f21053n, getCurrentMediaItemIndex(), Util.msToUs(contentPosition));
        Object obj = ((Pair) Util.castNonNull(periodPositionUs)).first;
        if (s3Var2.getIndexOfPeriod(obj) != -1) {
            return periodPositionUs;
        }
        Object objL0 = b2.l0(this.f21930a, this.f21053n, this.F, this.G, obj, s3Var, s3Var2);
        if (objL0 == null) {
            return b1(s3Var2, -1, -9223372036854775807L);
        }
        s3Var2.getPeriodByUid(objL0, this.f21053n);
        int i10 = this.f21053n.f23549c;
        return b1(s3Var2, i10, s3Var2.getWindow(i10, this.f21930a).getDefaultPositionMs());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q1(boolean z10, int i10, int i11) {
        int i12 = 0;
        boolean z11 = z10 && i10 != -1;
        if (z11 && i10 != 1) {
            i12 = 1;
        }
        PlaybackInfo playbackInfo = this.f21070v0;
        if (playbackInfo.f21266l == z11 && playbackInfo.f21267m == i12) {
            return;
        }
        this.H++;
        PlaybackInfo playbackInfoCopyWithPlayWhenReady = playbackInfo.copyWithPlayWhenReady(z11, i12);
        this.f21047k.setPlayWhenReady(z11, i12);
        r1(playbackInfoCopyWithPlayWhenReady, 0, i11, false, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int r0(boolean z10, int i10) {
        return (!z10 || i10 == 1) ? 1 : 2;
    }

    private void r1(final PlaybackInfo playbackInfo, final int i10, final int i11, boolean z10, boolean z11, final int i12, long j10, int i13, boolean z12) {
        PlaybackInfo playbackInfo2 = this.f21070v0;
        this.f21070v0 = playbackInfo;
        boolean zEquals = playbackInfo2.f21255a.equals(playbackInfo.f21255a);
        Pair pairN0 = n0(playbackInfo, playbackInfo2, z11, i12, !zEquals, z12);
        boolean zBooleanValue = ((Boolean) pairN0.first).booleanValue();
        final int iIntValue = ((Integer) pairN0.second).intValue();
        n2 n2VarI0 = this.Q;
        if (zBooleanValue) {
            mediaItem = playbackInfo.f21255a.isEmpty() ? null : playbackInfo.f21255a.getWindow(playbackInfo.f21255a.getPeriodByUid(playbackInfo.f21256b.f23924a, this.f21053n).f23549c, this.f21930a).f23564c;
            this.f21068u0 = n2.H;
        }
        if (zBooleanValue || !playbackInfo2.f21264j.equals(playbackInfo.f21264j)) {
            this.f21068u0 = this.f21068u0.buildUpon().populateFromMetadata(playbackInfo.f21264j).build();
            n2VarI0 = i0();
        }
        boolean zEquals2 = n2VarI0.equals(this.Q);
        this.Q = n2VarI0;
        boolean z13 = playbackInfo2.f21266l != playbackInfo.f21266l;
        boolean z14 = playbackInfo2.f21259e != playbackInfo.f21259e;
        if (z14 || z13) {
            t1();
        }
        boolean z15 = playbackInfo2.f21261g;
        boolean z16 = playbackInfo.f21261g;
        boolean z17 = z15 != z16;
        if (z17) {
            s1(z16);
        }
        if (!zEquals) {
            this.f21049l.queueEvent(0, new l.a() { // from class: com.google.android.exoplayer2.l1
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.M0(playbackInfo, i10, (a3.d) obj);
                }
            });
        }
        if (z11) {
            final a3.e eVarT0 = t0(i12, playbackInfo2, i13);
            final a3.e eVarS0 = s0(j10);
            this.f21049l.queueEvent(11, new l.a() { // from class: com.google.android.exoplayer2.p0
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.N0(i12, eVarT0, eVarS0, (a3.d) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f21049l.queueEvent(1, new l.a() { // from class: com.google.android.exoplayer2.q0
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ((a3.d) obj).onMediaItemTransition(mediaItem, iIntValue);
                }
            });
        }
        if (playbackInfo2.f21260f != playbackInfo.f21260f) {
            this.f21049l.queueEvent(10, new l.a() { // from class: com.google.android.exoplayer2.r0
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.P0(playbackInfo, (a3.d) obj);
                }
            });
            if (playbackInfo.f21260f != null) {
                this.f21049l.queueEvent(10, new l.a() { // from class: com.google.android.exoplayer2.s0
                    @Override // com.google.android.exoplayer2.util.l.a
                    public final void invoke(Object obj) {
                        ExoPlayerImpl.Q0(playbackInfo, (a3.d) obj);
                    }
                });
            }
        }
        com.google.android.exoplayer2.trackselection.z zVar = playbackInfo2.f21263i;
        com.google.android.exoplayer2.trackselection.z zVar2 = playbackInfo.f21263i;
        if (zVar != zVar2) {
            this.f21041h.onSelectionActivated(zVar2.f24405e);
            this.f21049l.queueEvent(2, new l.a() { // from class: com.google.android.exoplayer2.t0
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.R0(playbackInfo, (a3.d) obj);
                }
            });
        }
        if (!zEquals2) {
            final n2 n2Var = this.Q;
            this.f21049l.queueEvent(14, new l.a() { // from class: com.google.android.exoplayer2.u0
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ((a3.d) obj).onMediaMetadataChanged(n2Var);
                }
            });
        }
        if (z17) {
            this.f21049l.queueEvent(3, new l.a() { // from class: com.google.android.exoplayer2.v0
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.T0(playbackInfo, (a3.d) obj);
                }
            });
        }
        if (z14 || z13) {
            this.f21049l.queueEvent(-1, new l.a() { // from class: com.google.android.exoplayer2.w0
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.U0(playbackInfo, (a3.d) obj);
                }
            });
        }
        if (z14) {
            this.f21049l.queueEvent(4, new l.a() { // from class: com.google.android.exoplayer2.x0
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.V0(playbackInfo, (a3.d) obj);
                }
            });
        }
        if (z13) {
            this.f21049l.queueEvent(5, new l.a() { // from class: com.google.android.exoplayer2.m1
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.W0(playbackInfo, i11, (a3.d) obj);
                }
            });
        }
        if (playbackInfo2.f21267m != playbackInfo.f21267m) {
            this.f21049l.queueEvent(6, new l.a() { // from class: com.google.android.exoplayer2.n1
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.X0(playbackInfo, (a3.d) obj);
                }
            });
        }
        if (x0(playbackInfo2) != x0(playbackInfo)) {
            this.f21049l.queueEvent(7, new l.a() { // from class: com.google.android.exoplayer2.o1
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.Y0(playbackInfo, (a3.d) obj);
                }
            });
        }
        if (!playbackInfo2.f21268n.equals(playbackInfo.f21268n)) {
            this.f21049l.queueEvent(12, new l.a() { // from class: com.google.android.exoplayer2.p1
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.Z0(playbackInfo, (a3.d) obj);
                }
            });
        }
        if (z10) {
            this.f21049l.queueEvent(-1, new l.a() { // from class: com.google.android.exoplayer2.o0
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ((a3.d) obj).onSeekProcessed();
                }
            });
        }
        p1();
        this.f21049l.flushEvents();
        if (playbackInfo2.f21269o != playbackInfo.f21269o) {
            Iterator it = this.f21051m.iterator();
            while (it.hasNext()) {
                ((o.b) it.next()).onExperimentalSleepingForOffloadChanged(playbackInfo.f21269o);
            }
        }
    }

    private a3.e s0(long j10) {
        MediaItem mediaItem;
        Object obj;
        int indexOfPeriod;
        Object obj2;
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        if (this.f21070v0.f21255a.isEmpty()) {
            mediaItem = null;
            obj = null;
            indexOfPeriod = -1;
            obj2 = null;
        } else {
            PlaybackInfo playbackInfo = this.f21070v0;
            Object obj3 = playbackInfo.f21256b.f23924a;
            playbackInfo.f21255a.getPeriodByUid(obj3, this.f21053n);
            indexOfPeriod = this.f21070v0.f21255a.getIndexOfPeriod(obj3);
            obj = obj3;
            obj2 = this.f21070v0.f21255a.getWindow(currentMediaItemIndex, this.f21930a).f23562a;
            mediaItem = this.f21930a.f23564c;
        }
        long jUsToMs = Util.usToMs(j10);
        long jUsToMs2 = this.f21070v0.f21256b.isAd() ? Util.usToMs(u0(this.f21070v0)) : jUsToMs;
        w.b bVar = this.f21070v0.f21256b;
        return new a3.e(obj2, currentMediaItemIndex, mediaItem, obj, indexOfPeriod, jUsToMs, jUsToMs2, bVar.f23925b, bVar.f23926c);
    }

    private void s1(boolean z10) {
        PriorityTaskManager priorityTaskManager = this.f21058p0;
        if (priorityTaskManager != null) {
            if (z10 && !this.f21060q0) {
                priorityTaskManager.add(0);
                this.f21060q0 = true;
            } else {
                if (z10 || !this.f21060q0) {
                    return;
                }
                priorityTaskManager.remove(0);
                this.f21060q0 = false;
            }
        }
    }

    private a3.e t0(int i10, PlaybackInfo playbackInfo, int i11) {
        int i12;
        Object obj;
        MediaItem mediaItem;
        Object obj2;
        int i13;
        long jU0;
        long jU02;
        s3.b bVar = new s3.b();
        if (playbackInfo.f21255a.isEmpty()) {
            i12 = i11;
            obj = null;
            mediaItem = null;
            obj2 = null;
            i13 = -1;
        } else {
            Object obj3 = playbackInfo.f21256b.f23924a;
            playbackInfo.f21255a.getPeriodByUid(obj3, bVar);
            int i14 = bVar.f23549c;
            int indexOfPeriod = playbackInfo.f21255a.getIndexOfPeriod(obj3);
            Object obj4 = playbackInfo.f21255a.getWindow(i14, this.f21930a).f23562a;
            mediaItem = this.f21930a.f23564c;
            obj2 = obj3;
            i13 = indexOfPeriod;
            obj = obj4;
            i12 = i14;
        }
        if (i10 == 0) {
            if (playbackInfo.f21256b.isAd()) {
                w.b bVar2 = playbackInfo.f21256b;
                jU0 = bVar.getAdDurationUs(bVar2.f23925b, bVar2.f23926c);
                jU02 = u0(playbackInfo);
            } else {
                jU0 = playbackInfo.f21256b.f23928e != -1 ? u0(this.f21070v0) : bVar.f23551f + bVar.f23550e;
                jU02 = jU0;
            }
        } else if (playbackInfo.f21256b.isAd()) {
            jU0 = playbackInfo.f21272r;
            jU02 = u0(playbackInfo);
        } else {
            jU0 = bVar.f23551f + playbackInfo.f21272r;
            jU02 = jU0;
        }
        long jUsToMs = Util.usToMs(jU0);
        long jUsToMs2 = Util.usToMs(jU02);
        w.b bVar3 = playbackInfo.f21256b;
        return new a3.e(obj, i12, mediaItem, obj2, i13, jUsToMs, jUsToMs2, bVar3.f23925b, bVar3.f23926c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t1() {
        int playbackState = getPlaybackState();
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                this.C.setStayAwake(getPlayWhenReady() && !experimentalIsSleepingForOffload());
                this.D.setStayAwake(getPlayWhenReady());
                return;
            } else if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        this.C.setStayAwake(false);
        this.D.setStayAwake(false);
    }

    private static long u0(PlaybackInfo playbackInfo) {
        s3.d dVar = new s3.d();
        s3.b bVar = new s3.b();
        playbackInfo.f21255a.getPeriodByUid(playbackInfo.f21256b.f23924a, bVar);
        return playbackInfo.f21257c == -9223372036854775807L ? playbackInfo.f21255a.getWindow(bVar.f23549c, dVar).getDefaultPositionUs() : bVar.getPositionInWindowUs() + playbackInfo.f21257c;
    }

    private void u1() {
        this.f21033d.blockUninterruptible();
        if (Thread.currentThread() != getApplicationLooper().getThread()) {
            String invariant = Util.formatInvariant("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), getApplicationLooper().getThread().getName());
            if (this.f21054n0) {
                throw new IllegalStateException(invariant);
            }
            Log.w("ExoPlayerImpl", invariant, this.f21056o0 ? null : new IllegalStateException());
            this.f21056o0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public void A0(b2.e eVar) {
        long j10;
        boolean z10;
        long jD1;
        int i10 = this.H - eVar.f21727c;
        this.H = i10;
        boolean z11 = true;
        if (eVar.f21728d) {
            this.I = eVar.f21729e;
            this.J = true;
        }
        if (eVar.f21730f) {
            this.K = eVar.f21731g;
        }
        if (i10 == 0) {
            s3 s3Var = eVar.f21726b.f21255a;
            if (!this.f21070v0.f21255a.isEmpty() && s3Var.isEmpty()) {
                this.f21072w0 = -1;
                this.f21076y0 = 0L;
                this.f21074x0 = 0;
            }
            if (!s3Var.isEmpty()) {
                List listO = ((e3) s3Var).o();
                Assertions.checkState(listO.size() == this.f21055o.size());
                for (int i11 = 0; i11 < listO.size(); i11++) {
                    ((d) this.f21055o.get(i11)).f21084b = (s3) listO.get(i11);
                }
            }
            if (this.J) {
                if (eVar.f21726b.f21256b.equals(this.f21070v0.f21256b) && eVar.f21726b.f21258d == this.f21070v0.f21272r) {
                    z11 = false;
                }
                if (z11) {
                    if (s3Var.isEmpty() || eVar.f21726b.f21256b.isAd()) {
                        jD1 = eVar.f21726b.f21258d;
                    } else {
                        PlaybackInfo playbackInfo = eVar.f21726b;
                        jD1 = d1(s3Var, playbackInfo.f21256b, playbackInfo.f21258d);
                    }
                    j10 = jD1;
                } else {
                    j10 = -9223372036854775807L;
                }
                z10 = z11;
            } else {
                j10 = -9223372036854775807L;
                z10 = false;
            }
            this.J = false;
            r1(eVar.f21726b, 1, this.K, false, z10, this.I, j10, -1, false);
        }
    }

    private int w0(int i10) {
        AudioTrack audioTrack = this.U;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i10) {
            this.U.release();
            this.U = null;
        }
        if (this.U == null) {
            this.U = new AudioTrack(3, 4000, 4, 2, 2, 0, i10);
        }
        return this.U.getAudioSessionId();
    }

    private static boolean x0(PlaybackInfo playbackInfo) {
        return playbackInfo.f21259e == 3 && playbackInfo.f21266l && playbackInfo.f21267m == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z0(a3.d dVar, com.google.android.exoplayer2.util.h hVar) {
        dVar.onEvents(this.f21037f, new a3.c(hVar));
    }

    @Override // com.google.android.exoplayer2.o
    public void addAnalyticsListener(com.google.android.exoplayer2.analytics.a aVar) {
        this.f21061r.addListener((com.google.android.exoplayer2.analytics.a) Assertions.checkNotNull(aVar));
    }

    @Override // com.google.android.exoplayer2.o
    public void addAudioOffloadListener(o.b bVar) {
        this.f21051m.add(bVar);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void addListener(a3.d dVar) {
        this.f21049l.add((a3.d) Assertions.checkNotNull(dVar));
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void addMediaItems(int i10, List<MediaItem> list) {
        u1();
        addMediaSources(Math.min(i10, this.f21055o.size()), l0(list));
    }

    @Override // com.google.android.exoplayer2.o
    public void addMediaSource(com.google.android.exoplayer2.source.w wVar) {
        u1();
        addMediaSources(Collections.singletonList(wVar));
    }

    @Override // com.google.android.exoplayer2.o
    public void addMediaSources(List<com.google.android.exoplayer2.source.w> list) {
        u1();
        addMediaSources(this.f21055o.size(), list);
    }

    @Override // com.google.android.exoplayer2.e
    protected void b() {
        u1();
        h1(getCurrentMediaItemIndex(), -9223372036854775807L, true);
    }

    @Override // com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.a
    public void clearAuxEffectInfo() {
        u1();
        setAuxEffectInfo(new com.google.android.exoplayer2.audio.p(0, 0.0f));
    }

    @Override // com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public void clearCameraMotionListener(com.google.android.exoplayer2.video.spherical.a aVar) {
        u1();
        if (this.f21052m0 != aVar) {
            return;
        }
        m0(this.f21075y).setType(8).setPayload(null).send();
    }

    @Override // com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public void clearVideoFrameMetadataListener(com.google.android.exoplayer2.video.d dVar) {
        u1();
        if (this.f21050l0 != dVar) {
            return;
        }
        m0(this.f21075y).setType(7).setPayload(null).send();
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public void clearVideoSurface() {
        u1();
        g1();
        n1(null);
        c1(0, 0);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public void clearVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder) {
        u1();
        if (surfaceHolder == null || surfaceHolder != this.X) {
            return;
        }
        clearVideoSurface();
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public void clearVideoSurfaceView(@Nullable SurfaceView surfaceView) {
        u1();
        clearVideoSurfaceHolder(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public void clearVideoTextureView(@Nullable TextureView textureView) {
        u1();
        if (textureView == null || textureView != this.f21028a0) {
            return;
        }
        clearVideoSurface();
    }

    @Override // com.google.android.exoplayer2.o
    public d3 createMessage(d3.b bVar) {
        u1();
        return m0(bVar);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.d
    public void decreaseDeviceVolume() {
        u1();
        this.B.decreaseVolume();
    }

    @Override // com.google.android.exoplayer2.o
    public boolean experimentalIsSleepingForOffload() {
        u1();
        return this.f21070v0.f21269o;
    }

    @Override // com.google.android.exoplayer2.o
    public void experimentalSetOffloadSchedulingEnabled(boolean z10) {
        u1();
        this.f21047k.experimentalSetOffloadSchedulingEnabled(z10);
        Iterator it = this.f21051m.iterator();
        while (it.hasNext()) {
            ((o.b) it.next()).onExperimentalOffloadSchedulingEnabledChanged(z10);
        }
    }

    @Override // com.google.android.exoplayer2.o
    public i2.a getAnalyticsCollector() {
        u1();
        return this.f21061r;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public Looper getApplicationLooper() {
        return this.f21063s;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.a
    public AudioAttributes getAudioAttributes() {
        u1();
        return this.f21042h0;
    }

    @Override // com.google.android.exoplayer2.o
    @Deprecated
    public o.a getAudioComponent() {
        u1();
        return this;
    }

    @Override // com.google.android.exoplayer2.o
    @Nullable
    public k2.e getAudioDecoderCounters() {
        u1();
        return this.f21038f0;
    }

    @Override // com.google.android.exoplayer2.o
    @Nullable
    public Format getAudioFormat() {
        u1();
        return this.T;
    }

    @Override // com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.a
    public int getAudioSessionId() {
        u1();
        return this.f21040g0;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public a3.b getAvailableCommands() {
        u1();
        return this.P;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public long getBufferedPosition() {
        u1();
        if (!isPlayingAd()) {
            return getContentBufferedPosition();
        }
        PlaybackInfo playbackInfo = this.f21070v0;
        return playbackInfo.f21265k.equals(playbackInfo.f21256b) ? Util.usToMs(this.f21070v0.f21270p) : getDuration();
    }

    @Override // com.google.android.exoplayer2.o
    public com.google.android.exoplayer2.util.b getClock() {
        return this.f21071w;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public long getContentBufferedPosition() {
        u1();
        if (this.f21070v0.f21255a.isEmpty()) {
            return this.f21076y0;
        }
        PlaybackInfo playbackInfo = this.f21070v0;
        if (playbackInfo.f21265k.f23927d != playbackInfo.f21256b.f23927d) {
            return playbackInfo.f21255a.getWindow(getCurrentMediaItemIndex(), this.f21930a).getDurationMs();
        }
        long j10 = playbackInfo.f21270p;
        if (this.f21070v0.f21265k.isAd()) {
            PlaybackInfo playbackInfo2 = this.f21070v0;
            s3.b periodByUid = playbackInfo2.f21255a.getPeriodByUid(playbackInfo2.f21265k.f23924a, this.f21053n);
            long adGroupTimeUs = periodByUid.getAdGroupTimeUs(this.f21070v0.f21265k.f23925b);
            j10 = adGroupTimeUs == Long.MIN_VALUE ? periodByUid.f23550e : adGroupTimeUs;
        }
        PlaybackInfo playbackInfo3 = this.f21070v0;
        return Util.usToMs(d1(playbackInfo3.f21255a, playbackInfo3.f21265k, j10));
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public long getContentPosition() {
        u1();
        if (!isPlayingAd()) {
            return getCurrentPosition();
        }
        PlaybackInfo playbackInfo = this.f21070v0;
        playbackInfo.f21255a.getPeriodByUid(playbackInfo.f21256b.f23924a, this.f21053n);
        PlaybackInfo playbackInfo2 = this.f21070v0;
        return playbackInfo2.f21257c == -9223372036854775807L ? playbackInfo2.f21255a.getWindow(getCurrentMediaItemIndex(), this.f21930a).getDefaultPositionMs() : this.f21053n.getPositionInWindowMs() + Util.usToMs(this.f21070v0.f21257c);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public int getCurrentAdGroupIndex() {
        u1();
        if (isPlayingAd()) {
            return this.f21070v0.f21256b.f23925b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public int getCurrentAdIndexInAdGroup() {
        u1();
        if (isPlayingAd()) {
            return this.f21070v0.f21256b.f23926c;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.e
    public z2.f getCurrentCues() {
        u1();
        return this.f21048k0;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public int getCurrentMediaItemIndex() {
        u1();
        int iP0 = p0();
        if (iP0 == -1) {
            return 0;
        }
        return iP0;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public int getCurrentPeriodIndex() {
        u1();
        if (this.f21070v0.f21255a.isEmpty()) {
            return this.f21074x0;
        }
        PlaybackInfo playbackInfo = this.f21070v0;
        return playbackInfo.f21255a.getIndexOfPeriod(playbackInfo.f21256b.f23924a);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public long getCurrentPosition() {
        u1();
        return Util.usToMs(o0(this.f21070v0));
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public s3 getCurrentTimeline() {
        u1();
        return this.f21070v0.f21255a;
    }

    @Override // com.google.android.exoplayer2.o
    public com.google.android.exoplayer2.source.b1 getCurrentTrackGroups() {
        u1();
        return this.f21070v0.f21262h;
    }

    @Override // com.google.android.exoplayer2.o
    public com.google.android.exoplayer2.trackselection.u getCurrentTrackSelections() {
        u1();
        return new com.google.android.exoplayer2.trackselection.u(this.f21070v0.f21263i.f24403c);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public x3 getCurrentTracks() {
        u1();
        return this.f21070v0.f21263i.f24404d;
    }

    @Override // com.google.android.exoplayer2.o
    @Deprecated
    public o.d getDeviceComponent() {
        u1();
        return this;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.d
    public m getDeviceInfo() {
        u1();
        return this.f21064s0;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.d
    public int getDeviceVolume() {
        u1();
        return this.B.getVolume();
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public long getDuration() {
        u1();
        if (!isPlayingAd()) {
            return getContentDuration();
        }
        PlaybackInfo playbackInfo = this.f21070v0;
        w.b bVar = playbackInfo.f21256b;
        playbackInfo.f21255a.getPeriodByUid(bVar.f23924a, this.f21053n);
        return Util.usToMs(this.f21053n.getAdDurationUs(bVar.f23925b, bVar.f23926c));
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public long getMaxSeekToPreviousPosition() {
        u1();
        return androidx.media3.common.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public n2 getMediaMetadata() {
        u1();
        return this.Q;
    }

    @Override // com.google.android.exoplayer2.o
    public boolean getPauseAtEndOfMediaItems() {
        u1();
        return this.O;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public boolean getPlayWhenReady() {
        u1();
        return this.f21070v0.f21266l;
    }

    @Override // com.google.android.exoplayer2.o
    public Looper getPlaybackLooper() {
        return this.f21047k.getPlaybackLooper();
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public z2 getPlaybackParameters() {
        u1();
        return this.f21070v0.f21268n;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public int getPlaybackState() {
        u1();
        return this.f21070v0.f21259e;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public int getPlaybackSuppressionReason() {
        u1();
        return this.f21070v0.f21267m;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public n2 getPlaylistMetadata() {
        u1();
        return this.R;
    }

    @Override // com.google.android.exoplayer2.o
    public h3 getRenderer(int i10) {
        u1();
        return this.f21039g[i10];
    }

    @Override // com.google.android.exoplayer2.o
    public int getRendererCount() {
        u1();
        return this.f21039g.length;
    }

    @Override // com.google.android.exoplayer2.o
    public int getRendererType(int i10) {
        u1();
        return this.f21039g[i10].getTrackType();
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public int getRepeatMode() {
        u1();
        return this.F;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public long getSeekBackIncrement() {
        u1();
        return this.f21067u;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public long getSeekForwardIncrement() {
        u1();
        return this.f21069v;
    }

    @Override // com.google.android.exoplayer2.o
    public k3 getSeekParameters() {
        u1();
        return this.M;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public boolean getShuffleModeEnabled() {
        u1();
        return this.G;
    }

    @Override // com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.a
    public boolean getSkipSilenceEnabled() {
        u1();
        return this.f21046j0;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public com.google.android.exoplayer2.util.t getSurfaceSize() {
        u1();
        return this.f21034d0;
    }

    @Override // com.google.android.exoplayer2.o
    @Deprecated
    public o.e getTextComponent() {
        u1();
        return this;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public long getTotalBufferedDuration() {
        u1();
        return Util.usToMs(this.f21070v0.f21271q);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public TrackSelectionParameters getTrackSelectionParameters() {
        u1();
        return this.f21041h.getParameters();
    }

    @Override // com.google.android.exoplayer2.o
    public com.google.android.exoplayer2.trackselection.y getTrackSelector() {
        u1();
        return this.f21041h;
    }

    @Override // com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public int getVideoChangeFrameRateStrategy() {
        u1();
        return this.f21032c0;
    }

    @Override // com.google.android.exoplayer2.o
    @Deprecated
    public o.f getVideoComponent() {
        u1();
        return this;
    }

    @Override // com.google.android.exoplayer2.o
    @Nullable
    public k2.e getVideoDecoderCounters() {
        u1();
        return this.f21036e0;
    }

    @Override // com.google.android.exoplayer2.o
    @Nullable
    public Format getVideoFormat() {
        u1();
        return this.S;
    }

    @Override // com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public int getVideoScalingMode() {
        u1();
        return this.f21030b0;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public com.google.android.exoplayer2.video.r getVideoSize() {
        u1();
        return this.f21066t0;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.a
    public float getVolume() {
        u1();
        return this.f21044i0;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.d
    public void increaseDeviceVolume() {
        u1();
        this.B.increaseVolume();
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.d
    public boolean isDeviceMuted() {
        u1();
        return this.B.isMuted();
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public boolean isLoading() {
        u1();
        return this.f21070v0.f21261g;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public boolean isPlayingAd() {
        u1();
        return this.f21070v0.f21256b.isAd();
    }

    @Override // com.google.android.exoplayer2.o
    public boolean isTunnelingEnabled() {
        u1();
        for (i3 i3Var : this.f21070v0.f21263i.f24402b) {
            if (i3Var.f22959a) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void moveMediaItems(int i10, int i11, int i12) {
        u1();
        Assertions.checkArgument(i10 >= 0 && i10 <= i11 && i11 <= this.f21055o.size() && i12 >= 0);
        s3 currentTimeline = getCurrentTimeline();
        this.H++;
        int iMin = Math.min(i12, this.f21055o.size() - (i11 - i10));
        Util.moveItems(this.f21055o, i10, i11, iMin);
        s3 s3VarK0 = k0();
        PlaybackInfo playbackInfoA1 = a1(this.f21070v0, s3VarK0, q0(currentTimeline, s3VarK0));
        this.f21047k.moveMediaSources(i10, i11, iMin, this.N);
        r1(playbackInfoA1, 0, 1, false, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void prepare() {
        u1();
        boolean playWhenReady = getPlayWhenReady();
        int iUpdateAudioFocus = this.A.updateAudioFocus(playWhenReady, 2);
        q1(playWhenReady, iUpdateAudioFocus, r0(playWhenReady, iUpdateAudioFocus));
        PlaybackInfo playbackInfo = this.f21070v0;
        if (playbackInfo.f21259e != 1) {
            return;
        }
        PlaybackInfo playbackInfoCopyWithPlaybackError = playbackInfo.copyWithPlaybackError(null);
        PlaybackInfo playbackInfoCopyWithPlaybackState = playbackInfoCopyWithPlaybackError.copyWithPlaybackState(playbackInfoCopyWithPlaybackError.f21255a.isEmpty() ? 4 : 2);
        this.H++;
        this.f21047k.prepare();
        r1(playbackInfoCopyWithPlaybackState, 1, 1, false, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void release() {
        AudioTrack audioTrack;
        Log.i("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.18.2] [" + Util.f25291e + "] [" + ExoPlayerLibraryInfo.registeredModules() + C3411b4.j.f36702e);
        u1();
        if (Util.f25287a < 21 && (audioTrack = this.U) != null) {
            audioTrack.release();
            this.U = null;
        }
        this.f21077z.setEnabled(false);
        this.B.release();
        this.C.setStayAwake(false);
        this.D.setStayAwake(false);
        this.A.release();
        if (!this.f21047k.release()) {
            this.f21049l.sendEvent(10, new l.a() { // from class: com.google.android.exoplayer2.i1
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ExoPlayerImpl.C0((a3.d) obj);
                }
            });
        }
        this.f21049l.release();
        this.f21043i.removeCallbacksAndMessages(null);
        this.f21065t.removeEventListener(this.f21061r);
        PlaybackInfo playbackInfoCopyWithPlaybackState = this.f21070v0.copyWithPlaybackState(1);
        this.f21070v0 = playbackInfoCopyWithPlaybackState;
        PlaybackInfo playbackInfoCopyWithLoadingMediaPeriodId = playbackInfoCopyWithPlaybackState.copyWithLoadingMediaPeriodId(playbackInfoCopyWithPlaybackState.f21256b);
        this.f21070v0 = playbackInfoCopyWithLoadingMediaPeriodId;
        playbackInfoCopyWithLoadingMediaPeriodId.f21270p = playbackInfoCopyWithLoadingMediaPeriodId.f21272r;
        this.f21070v0.f21271q = 0L;
        this.f21061r.release();
        this.f21041h.release();
        g1();
        Surface surface = this.W;
        if (surface != null) {
            surface.release();
            this.W = null;
        }
        if (this.f21060q0) {
            ((PriorityTaskManager) Assertions.checkNotNull(this.f21058p0)).remove(0);
            this.f21060q0 = false;
        }
        this.f21048k0 = z2.f.f83496c;
        this.f21062r0 = true;
    }

    @Override // com.google.android.exoplayer2.o
    public void removeAnalyticsListener(com.google.android.exoplayer2.analytics.a aVar) {
        this.f21061r.removeListener((com.google.android.exoplayer2.analytics.a) Assertions.checkNotNull(aVar));
    }

    @Override // com.google.android.exoplayer2.o
    public void removeAudioOffloadListener(o.b bVar) {
        this.f21051m.remove(bVar);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void removeListener(a3.d dVar) {
        Assertions.checkNotNull(dVar);
        this.f21049l.remove(dVar);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void removeMediaItems(int i10, int i11) {
        u1();
        PlaybackInfo playbackInfoE1 = e1(i10, Math.min(i11, this.f21055o.size()));
        r1(playbackInfoE1, 0, 1, false, !playbackInfoE1.f21256b.f23924a.equals(this.f21070v0.f21256b.f23924a), 4, o0(playbackInfoE1), -1, false);
    }

    @Override // com.google.android.exoplayer2.o
    @Deprecated
    public void retry() {
        u1();
        prepare();
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void seekTo(int i10, long j10) {
        u1();
        h1(i10, j10, false);
    }

    @Override // com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.a
    public void setAudioAttributes(final AudioAttributes audioAttributes, boolean z10) {
        u1();
        if (this.f21062r0) {
            return;
        }
        if (!Util.areEqual(this.f21042h0, audioAttributes)) {
            this.f21042h0 = audioAttributes;
            i1(1, 3, audioAttributes);
            this.B.setStreamType(Util.getStreamTypeForAudioUsage(audioAttributes.f21429c));
            this.f21049l.queueEvent(20, new l.a() { // from class: com.google.android.exoplayer2.y0
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ((a3.d) obj).onAudioAttributesChanged(audioAttributes);
                }
            });
        }
        this.A.setAudioAttributes(z10 ? audioAttributes : null);
        this.f21041h.setAudioAttributes(audioAttributes);
        boolean playWhenReady = getPlayWhenReady();
        int iUpdateAudioFocus = this.A.updateAudioFocus(playWhenReady, getPlaybackState());
        q1(playWhenReady, iUpdateAudioFocus, r0(playWhenReady, iUpdateAudioFocus));
        this.f21049l.flushEvents();
    }

    @Override // com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.a
    public void setAudioSessionId(final int i10) {
        u1();
        if (this.f21040g0 == i10) {
            return;
        }
        if (i10 == 0) {
            i10 = Util.f25287a < 21 ? w0(0) : Util.generateAudioSessionIdV21(this.f21035e);
        } else if (Util.f25287a < 21) {
            w0(i10);
        }
        this.f21040g0 = i10;
        i1(1, 10, Integer.valueOf(i10));
        i1(2, 10, Integer.valueOf(i10));
        this.f21049l.sendEvent(21, new l.a() { // from class: com.google.android.exoplayer2.e1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((a3.d) obj).onAudioSessionIdChanged(i10);
            }
        });
    }

    @Override // com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.a
    public void setAuxEffectInfo(com.google.android.exoplayer2.audio.p pVar) {
        u1();
        i1(1, 6, pVar);
    }

    @Override // com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public void setCameraMotionListener(com.google.android.exoplayer2.video.spherical.a aVar) {
        u1();
        this.f21052m0 = aVar;
        m0(this.f21075y).setType(8).setPayload(aVar).send();
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.d
    public void setDeviceMuted(boolean z10) {
        u1();
        this.B.setMuted(z10);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.d
    public void setDeviceVolume(int i10) {
        u1();
        this.B.setVolume(i10);
    }

    @Override // com.google.android.exoplayer2.o
    public void setForegroundMode(boolean z10) {
        u1();
        if (this.L != z10) {
            this.L = z10;
            if (this.f21047k.setForegroundMode(z10)) {
                return;
            }
            o1(false, ExoPlaybackException.createForUnexpected(new ExoTimeoutException(2), 1003));
        }
    }

    @Override // com.google.android.exoplayer2.o
    public void setHandleAudioBecomingNoisy(boolean z10) {
        u1();
        if (this.f21062r0) {
            return;
        }
        this.f21077z.setEnabled(z10);
    }

    @Override // com.google.android.exoplayer2.o
    public void setHandleWakeLock(boolean z10) {
        u1();
        setWakeMode(z10 ? 1 : 0);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void setMediaItems(List<MediaItem> list, boolean z10) {
        u1();
        setMediaSources(l0(list), z10);
    }

    @Override // com.google.android.exoplayer2.o
    public void setMediaSource(com.google.android.exoplayer2.source.w wVar) {
        u1();
        setMediaSources(Collections.singletonList(wVar));
    }

    @Override // com.google.android.exoplayer2.o
    public void setMediaSources(List<com.google.android.exoplayer2.source.w> list) {
        u1();
        setMediaSources(list, true);
    }

    @Override // com.google.android.exoplayer2.o
    public void setPauseAtEndOfMediaItems(boolean z10) {
        u1();
        if (this.O == z10) {
            return;
        }
        this.O = z10;
        this.f21047k.setPauseAtEndOfWindow(z10);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void setPlayWhenReady(boolean z10) {
        u1();
        int iUpdateAudioFocus = this.A.updateAudioFocus(z10, getPlaybackState());
        q1(z10, iUpdateAudioFocus, r0(z10, iUpdateAudioFocus));
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void setPlaybackParameters(z2 z2Var) {
        u1();
        if (z2Var == null) {
            z2Var = z2.f25654e;
        }
        if (this.f21070v0.f21268n.equals(z2Var)) {
            return;
        }
        PlaybackInfo playbackInfoCopyWithPlaybackParameters = this.f21070v0.copyWithPlaybackParameters(z2Var);
        this.H++;
        this.f21047k.setPlaybackParameters(z2Var);
        r1(playbackInfoCopyWithPlaybackParameters, 0, 1, false, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void setPlaylistMetadata(n2 n2Var) {
        u1();
        Assertions.checkNotNull(n2Var);
        if (n2Var.equals(this.R)) {
            return;
        }
        this.R = n2Var;
        this.f21049l.sendEvent(15, new l.a() { // from class: com.google.android.exoplayer2.a1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                this.f21280a.F0((a3.d) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.o
    @RequiresApi(23)
    public void setPreferredAudioDevice(@Nullable AudioDeviceInfo audioDeviceInfo) {
        u1();
        i1(1, 12, audioDeviceInfo);
    }

    @Override // com.google.android.exoplayer2.o
    public void setPriorityTaskManager(@Nullable PriorityTaskManager priorityTaskManager) {
        u1();
        if (Util.areEqual(this.f21058p0, priorityTaskManager)) {
            return;
        }
        if (this.f21060q0) {
            ((PriorityTaskManager) Assertions.checkNotNull(this.f21058p0)).remove(0);
        }
        if (priorityTaskManager == null || !isLoading()) {
            this.f21060q0 = false;
        } else {
            priorityTaskManager.add(0);
            this.f21060q0 = true;
        }
        this.f21058p0 = priorityTaskManager;
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void setRepeatMode(final int i10) {
        u1();
        if (this.F != i10) {
            this.F = i10;
            this.f21047k.setRepeatMode(i10);
            this.f21049l.queueEvent(8, new l.a() { // from class: com.google.android.exoplayer2.d1
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ((a3.d) obj).onRepeatModeChanged(i10);
                }
            });
            p1();
            this.f21049l.flushEvents();
        }
    }

    @Override // com.google.android.exoplayer2.o
    public void setSeekParameters(@Nullable k3 k3Var) {
        u1();
        if (k3Var == null) {
            k3Var = k3.f22983g;
        }
        if (this.M.equals(k3Var)) {
            return;
        }
        this.M = k3Var;
        this.f21047k.setSeekParameters(k3Var);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void setShuffleModeEnabled(final boolean z10) {
        u1();
        if (this.G != z10) {
            this.G = z10;
            this.f21047k.setShuffleModeEnabled(z10);
            this.f21049l.queueEvent(9, new l.a() { // from class: com.google.android.exoplayer2.n0
                @Override // com.google.android.exoplayer2.util.l.a
                public final void invoke(Object obj) {
                    ((a3.d) obj).onShuffleModeEnabledChanged(z10);
                }
            });
            p1();
            this.f21049l.flushEvents();
        }
    }

    @Override // com.google.android.exoplayer2.o
    public void setShuffleOrder(com.google.android.exoplayer2.source.s0 s0Var) {
        u1();
        this.N = s0Var;
        s3 s3VarK0 = k0();
        PlaybackInfo playbackInfoA1 = a1(this.f21070v0, s3VarK0, b1(s3VarK0, getCurrentMediaItemIndex(), getCurrentPosition()));
        this.H++;
        this.f21047k.setShuffleOrder(s0Var);
        r1(playbackInfoA1, 0, 1, false, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.a
    public void setSkipSilenceEnabled(final boolean z10) {
        u1();
        if (this.f21046j0 == z10) {
            return;
        }
        this.f21046j0 = z10;
        i1(1, 9, Boolean.valueOf(z10));
        this.f21049l.sendEvent(23, new l.a() { // from class: com.google.android.exoplayer2.j1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((a3.d) obj).onSkipSilenceEnabledChanged(z10);
            }
        });
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void setTrackSelectionParameters(final TrackSelectionParameters trackSelectionParameters) {
        u1();
        if (!this.f21041h.isSetParametersSupported() || trackSelectionParameters.equals(this.f21041h.getParameters())) {
            return;
        }
        this.f21041h.setParameters(trackSelectionParameters);
        this.f21049l.sendEvent(19, new l.a() { // from class: com.google.android.exoplayer2.k1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((a3.d) obj).onTrackSelectionParametersChanged(trackSelectionParameters);
            }
        });
    }

    @Override // com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public void setVideoChangeFrameRateStrategy(int i10) {
        u1();
        if (this.f21032c0 == i10) {
            return;
        }
        this.f21032c0 = i10;
        i1(2, 5, Integer.valueOf(i10));
    }

    @Override // com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public void setVideoFrameMetadataListener(com.google.android.exoplayer2.video.d dVar) {
        u1();
        this.f21050l0 = dVar;
        m0(this.f21075y).setType(7).setPayload(dVar).send();
    }

    @Override // com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public void setVideoScalingMode(int i10) {
        u1();
        this.f21030b0 = i10;
        i1(2, 4, Integer.valueOf(i10));
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public void setVideoSurface(@Nullable Surface surface) {
        u1();
        g1();
        n1(surface);
        int i10 = surface == null ? 0 : -1;
        c1(i10, i10);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder) {
        u1();
        if (surfaceHolder == null) {
            clearVideoSurface();
            return;
        }
        g1();
        this.Z = true;
        this.X = surfaceHolder;
        surfaceHolder.addCallback(this.f21073x);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            n1(null);
            c1(0, 0);
        } else {
            n1(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            c1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public void setVideoSurfaceView(@Nullable SurfaceView surfaceView) {
        u1();
        if (surfaceView instanceof com.google.android.exoplayer2.video.c) {
            g1();
            n1(surfaceView);
            l1(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof SphericalGLSurfaceView)) {
                setVideoSurfaceHolder(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            g1();
            this.Y = (SphericalGLSurfaceView) surfaceView;
            m0(this.f21075y).setType(10000).setPayload(this.Y).send();
            this.Y.addVideoSurfaceListener(this.f21073x);
            n1(this.Y.getVideoSurface());
            l1(surfaceView.getHolder());
        }
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public void setVideoTextureView(@Nullable TextureView textureView) {
        u1();
        if (textureView == null) {
            clearVideoSurface();
            return;
        }
        g1();
        this.f21028a0 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            Log.w("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f21073x);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            n1(null);
            c1(0, 0);
        } else {
            m1(surfaceTexture);
            c1(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.a
    public void setVolume(float f10) {
        u1();
        final float fConstrainValue = Util.constrainValue(f10, 0.0f, 1.0f);
        if (this.f21044i0 == fConstrainValue) {
            return;
        }
        this.f21044i0 = fConstrainValue;
        j1();
        this.f21049l.sendEvent(22, new l.a() { // from class: com.google.android.exoplayer2.z0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((a3.d) obj).onVolumeChanged(fConstrainValue);
            }
        });
    }

    @Override // com.google.android.exoplayer2.o
    public void setWakeMode(int i10) {
        u1();
        if (i10 == 0) {
            this.C.setEnabled(false);
            this.D.setEnabled(false);
        } else if (i10 == 1) {
            this.C.setEnabled(true);
            this.D.setEnabled(false);
        } else {
            if (i10 != 2) {
                return;
            }
            this.C.setEnabled(true);
            this.D.setEnabled(true);
        }
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void stop() {
        u1();
        stop(false);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    @Nullable
    public ExoPlaybackException getPlayerError() {
        u1();
        return this.f21070v0.f21260f;
    }

    @Override // com.google.android.exoplayer2.o
    public void addMediaSource(int i10, com.google.android.exoplayer2.source.w wVar) {
        u1();
        addMediaSources(i10, Collections.singletonList(wVar));
    }

    @Override // com.google.android.exoplayer2.o
    public void addMediaSources(int i10, List<com.google.android.exoplayer2.source.w> list) {
        u1();
        Assertions.checkArgument(i10 >= 0);
        s3 currentTimeline = getCurrentTimeline();
        this.H++;
        List<u2.c> listH0 = h0(i10, list);
        s3 s3VarK0 = k0();
        PlaybackInfo playbackInfoA1 = a1(this.f21070v0, s3VarK0, q0(currentTimeline, s3VarK0));
        this.f21047k.addMediaSources(i10, listH0, this.N);
        r1(playbackInfoA1, 0, 1, false, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void setMediaItems(List<MediaItem> list, int i10, long j10) {
        u1();
        setMediaSources(l0(list), i10, j10);
    }

    @Override // com.google.android.exoplayer2.o
    public void setMediaSource(com.google.android.exoplayer2.source.w wVar, long j10) {
        u1();
        setMediaSources(Collections.singletonList(wVar), 0, j10);
    }

    @Override // com.google.android.exoplayer2.o
    public void setMediaSources(List<com.google.android.exoplayer2.source.w> list, boolean z10) {
        u1();
        k1(list, -1, -9223372036854775807L, z10);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o
    public void stop(boolean z10) {
        u1();
        this.A.updateAudioFocus(getPlayWhenReady(), 1);
        o1(z10, null);
        this.f21048k0 = new z2.f(ImmutableList.of(), this.f21070v0.f21272r);
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.a3, com.google.android.exoplayer2.o, com.google.android.exoplayer2.o.f
    public void clearVideoSurface(@Nullable Surface surface) {
        u1();
        if (surface == null || surface != this.V) {
            return;
        }
        clearVideoSurface();
    }

    @Override // com.google.android.exoplayer2.o
    public void setMediaSources(List<com.google.android.exoplayer2.source.w> list, int i10, long j10) {
        u1();
        k1(list, i10, j10, false);
    }

    @Override // com.google.android.exoplayer2.o
    public void setMediaSource(com.google.android.exoplayer2.source.w wVar, boolean z10) {
        u1();
        setMediaSources(Collections.singletonList(wVar), z10);
    }

    @Override // com.google.android.exoplayer2.o
    @Deprecated
    public void prepare(com.google.android.exoplayer2.source.w wVar) {
        u1();
        setMediaSource(wVar);
        prepare();
    }

    @Override // com.google.android.exoplayer2.o
    @Deprecated
    public void prepare(com.google.android.exoplayer2.source.w wVar, boolean z10, boolean z11) {
        u1();
        setMediaSource(wVar, z10);
        prepare();
    }
}
