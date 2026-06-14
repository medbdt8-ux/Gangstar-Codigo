package io.odeeo.internal.d;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.b;
import io.odeeo.internal.d.c;
import io.odeeo.internal.d.l0;
import io.odeeo.internal.d.m0;
import io.odeeo.internal.d.o;
import io.odeeo.internal.d.w0;
import io.odeeo.internal.u0.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public class u0 extends d implements o, o.a, o.f, o.e, o.d {
    public int A;
    public int B;

    @Nullable
    public io.odeeo.internal.g.e C;

    @Nullable
    public io.odeeo.internal.g.e D;
    public int E;
    public io.odeeo.internal.f.d F;
    public float G;
    public boolean H;
    public List<io.odeeo.internal.f0.a> I;

    @Nullable
    public io.odeeo.internal.t0.j J;

    @Nullable
    public io.odeeo.internal.u0.a K;
    public boolean L;
    public boolean M;

    @Nullable
    public io.odeeo.internal.s0.z N;
    public boolean O;
    public boolean P;
    public m Q;
    public io.odeeo.internal.t0.m R;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p0[] f71298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.s0.g f71299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f71300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f71301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f71302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f71303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArraySet<l0.e> f71304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.odeeo.internal.e.a f71305i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final io.odeeo.internal.d.b f71306j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final io.odeeo.internal.d.c f71307k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final w0 f71308l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a1 f71309m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b1 f71310n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f71311o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public t f71312p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public t f71313q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public AudioTrack f71314r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public Object f71315s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public Surface f71316t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public SurfaceHolder f71317u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.u0.i f71318v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f71319w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public TextureView f71320x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f71321y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f71322z;

    public final class b implements io.odeeo.internal.t0.l, io.odeeo.internal.f.g, io.odeeo.internal.f0.m, io.odeeo.internal.u.e, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, i.b, c.b, b.InterfaceC0948b, w0.b, l0.c, o.b {
        public b() {
        }

        @Override // io.odeeo.internal.d.c.b
        public void executePlayerCommand(int i10) {
            boolean playWhenReady = u0.this.getPlayWhenReady();
            u0.this.a(playWhenReady, i10, u0.b(playWhenReady, i10));
        }

        @Override // io.odeeo.internal.d.b.InterfaceC0948b
        public void onAudioBecomingNoisy() {
            u0.this.a(false, -1, 3);
        }

        @Override // io.odeeo.internal.f.g
        public void onAudioCodecError(Exception exc) {
            u0.this.f71305i.onAudioCodecError(exc);
        }

        @Override // io.odeeo.internal.f.g
        public void onAudioDecoderInitialized(String str, long j10, long j11) {
            u0.this.f71305i.onAudioDecoderInitialized(str, j10, j11);
        }

        @Override // io.odeeo.internal.f.g
        public void onAudioDecoderReleased(String str) {
            u0.this.f71305i.onAudioDecoderReleased(str);
        }

        @Override // io.odeeo.internal.f.g
        public void onAudioDisabled(io.odeeo.internal.g.e eVar) {
            u0.this.f71305i.onAudioDisabled(eVar);
            u0.this.f71313q = null;
            u0.this.D = null;
        }

        @Override // io.odeeo.internal.f.g
        public void onAudioEnabled(io.odeeo.internal.g.e eVar) {
            u0.this.D = eVar;
            u0.this.f71305i.onAudioEnabled(eVar);
        }

        @Override // io.odeeo.internal.f.g
        @Deprecated
        public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(t tVar) {
            super.onAudioInputFormatChanged(tVar);
        }

        @Override // io.odeeo.internal.f.g
        public void onAudioPositionAdvancing(long j10) {
            u0.this.f71305i.onAudioPositionAdvancing(j10);
        }

        @Override // io.odeeo.internal.f.g
        public void onAudioSinkError(Exception exc) {
            u0.this.f71305i.onAudioSinkError(exc);
        }

        @Override // io.odeeo.internal.f.g
        public void onAudioUnderrun(int i10, long j10, long j11) {
            u0.this.f71305i.onAudioUnderrun(i10, j10, j11);
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(l0.b bVar) {
            super.onAvailableCommandsChanged(bVar);
        }

        @Override // io.odeeo.internal.f0.m
        public void onCues(List<io.odeeo.internal.f0.a> list) {
            u0.this.I = list;
            Iterator it = u0.this.f71304h.iterator();
            while (it.hasNext()) {
                ((l0.e) it.next()).onCues(list);
            }
        }

        @Override // io.odeeo.internal.t0.l
        public void onDroppedFrames(int i10, long j10) {
            u0.this.f71305i.onDroppedFrames(i10, j10);
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onEvents(l0 l0Var, l0.d dVar) {
            super.onEvents(l0Var, dVar);
        }

        @Override // io.odeeo.internal.d.o.b
        public /* bridge */ /* synthetic */ void onExperimentalOffloadSchedulingEnabledChanged(boolean z10) {
            super.onExperimentalOffloadSchedulingEnabledChanged(z10);
        }

        @Override // io.odeeo.internal.d.o.b
        public void onExperimentalSleepingForOffloadChanged(boolean z10) {
            u0.this.e();
        }

        @Override // io.odeeo.internal.d.l0.c
        public void onIsLoadingChanged(boolean z10) {
            if (u0.this.N != null) {
                if (z10 && !u0.this.O) {
                    u0.this.N.add(0);
                    u0.this.O = true;
                } else {
                    if (z10 || !u0.this.O) {
                        return;
                    }
                    u0.this.N.remove(0);
                    u0.this.O = false;
                }
            }
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z10) {
            super.onIsPlayingChanged(z10);
        }

        @Override // io.odeeo.internal.d.l0.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z10) {
            super.onLoadingChanged(z10);
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j10) {
            super.onMaxSeekToPreviousPositionChanged(j10);
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onMediaItemTransition(@Nullable z zVar, int i10) {
            super.onMediaItemTransition(zVar, i10);
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onMediaMetadataChanged(a0 a0Var) {
            super.onMediaMetadataChanged(a0Var);
        }

        @Override // io.odeeo.internal.u.e
        public void onMetadata(io.odeeo.internal.u.a aVar) {
            u0.this.f71305i.onMetadata(aVar);
            u0.this.f71301e.onMetadata(aVar);
            Iterator it = u0.this.f71304h.iterator();
            while (it.hasNext()) {
                ((l0.e) it.next()).onMetadata(aVar);
            }
        }

        @Override // io.odeeo.internal.d.l0.c
        public void onPlayWhenReadyChanged(boolean z10, int i10) {
            u0.this.e();
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(k0 k0Var) {
            super.onPlaybackParametersChanged(k0Var);
        }

        @Override // io.odeeo.internal.d.l0.c
        public void onPlaybackStateChanged(int i10) {
            u0.this.e();
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
            super.onPlaybackSuppressionReasonChanged(i10);
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onPlayerError(i0 i0Var) {
            super.onPlayerError(i0Var);
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onPlayerErrorChanged(@Nullable i0 i0Var) {
            super.onPlayerErrorChanged(i0Var);
        }

        @Override // io.odeeo.internal.d.l0.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z10, int i10) {
            super.onPlayerStateChanged(z10, i10);
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(a0 a0Var) {
            super.onPlaylistMetadataChanged(a0Var);
        }

        @Override // io.odeeo.internal.d.l0.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i10) {
            super.onPositionDiscontinuity(i10);
        }

        @Override // io.odeeo.internal.t0.l
        public void onRenderedFirstFrame(Object obj, long j10) {
            u0.this.f71305i.onRenderedFirstFrame(obj, j10);
            if (u0.this.f71315s == obj) {
                Iterator it = u0.this.f71304h.iterator();
                while (it.hasNext()) {
                    ((l0.e) it.next()).onRenderedFirstFrame();
                }
            }
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i10) {
            super.onRepeatModeChanged(i10);
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j10) {
            super.onSeekBackIncrementChanged(j10);
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j10) {
            super.onSeekForwardIncrementChanged(j10);
        }

        @Override // io.odeeo.internal.d.l0.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onSeekProcessed() {
            super.onSeekProcessed();
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z10) {
            super.onShuffleModeEnabledChanged(z10);
        }

        @Override // io.odeeo.internal.f.g
        public void onSkipSilenceEnabledChanged(boolean z10) {
            if (u0.this.H == z10) {
                return;
            }
            u0.this.H = z10;
            u0.this.b();
        }

        @Override // io.odeeo.internal.d.w0.b
        public void onStreamTypeChanged(int i10) {
            m mVarB = u0.b(u0.this.f71308l);
            if (mVarB.equals(u0.this.Q)) {
                return;
            }
            u0.this.Q = mVarB;
            Iterator it = u0.this.f71304h.iterator();
            while (it.hasNext()) {
                ((l0.e) it.next()).onDeviceInfoChanged(mVarB);
            }
        }

        @Override // io.odeeo.internal.d.w0.b
        public void onStreamVolumeChanged(int i10, boolean z10) {
            Iterator it = u0.this.f71304h.iterator();
            while (it.hasNext()) {
                ((l0.e) it.next()).onDeviceVolumeChanged(i10, z10);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            u0.this.a(surfaceTexture);
            u0.this.a(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            u0.this.a((Object) null);
            u0.this.a(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            u0.this.a(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onTimelineChanged(y0 y0Var, int i10) {
            super.onTimelineChanged(y0Var, i10);
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(io.odeeo.internal.p0.j jVar) {
            super.onTrackSelectionParametersChanged(jVar);
        }

        @Override // io.odeeo.internal.d.l0.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onTracksChanged(io.odeeo.internal.c0.l0 l0Var, io.odeeo.internal.p0.h hVar) {
            super.onTracksChanged(l0Var, hVar);
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onTracksInfoChanged(z0 z0Var) {
            super.onTracksInfoChanged(z0Var);
        }

        @Override // io.odeeo.internal.t0.l
        public void onVideoCodecError(Exception exc) {
            u0.this.f71305i.onVideoCodecError(exc);
        }

        @Override // io.odeeo.internal.t0.l
        public void onVideoDecoderInitialized(String str, long j10, long j11) {
            u0.this.f71305i.onVideoDecoderInitialized(str, j10, j11);
        }

        @Override // io.odeeo.internal.t0.l
        public void onVideoDecoderReleased(String str) {
            u0.this.f71305i.onVideoDecoderReleased(str);
        }

        @Override // io.odeeo.internal.t0.l
        public void onVideoDisabled(io.odeeo.internal.g.e eVar) {
            u0.this.f71305i.onVideoDisabled(eVar);
            u0.this.f71312p = null;
            u0.this.C = null;
        }

        @Override // io.odeeo.internal.t0.l
        public void onVideoEnabled(io.odeeo.internal.g.e eVar) {
            u0.this.C = eVar;
            u0.this.f71305i.onVideoEnabled(eVar);
        }

        @Override // io.odeeo.internal.t0.l
        public void onVideoFrameProcessingOffset(long j10, int i10) {
            u0.this.f71305i.onVideoFrameProcessingOffset(j10, i10);
        }

        @Override // io.odeeo.internal.t0.l
        @Deprecated
        public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(t tVar) {
            super.onVideoInputFormatChanged(tVar);
        }

        @Override // io.odeeo.internal.t0.l
        public void onVideoSizeChanged(io.odeeo.internal.t0.m mVar) {
            u0.this.R = mVar;
            u0.this.f71305i.onVideoSizeChanged(mVar);
            Iterator it = u0.this.f71304h.iterator();
            while (it.hasNext()) {
                ((l0.e) it.next()).onVideoSizeChanged(mVar);
            }
        }

        @Override // io.odeeo.internal.u0.i.b
        public void onVideoSurfaceCreated(Surface surface) {
            u0.this.a(surface);
        }

        @Override // io.odeeo.internal.u0.i.b
        public void onVideoSurfaceDestroyed(Surface surface) {
            u0.this.a((Object) null);
        }

        @Override // io.odeeo.internal.d.c.b
        public void setVolumeMultiplier(float f10) {
            u0.this.d();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            u0.this.a(i11, i12);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (u0.this.f71319w) {
                u0.this.a(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (u0.this.f71319w) {
                u0.this.a((Object) null);
            }
            u0.this.a(0, 0);
        }

        @Override // io.odeeo.internal.f.g
        public void onAudioInputFormatChanged(t tVar, @Nullable io.odeeo.internal.g.i iVar) {
            u0.this.f71313q = tVar;
            u0.this.f71305i.onAudioInputFormatChanged(tVar, iVar);
        }

        @Override // io.odeeo.internal.d.l0.c
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(l0.f fVar, l0.f fVar2, int i10) {
            super.onPositionDiscontinuity(fVar, fVar2, i10);
        }

        @Override // io.odeeo.internal.t0.l
        public void onVideoInputFormatChanged(t tVar, @Nullable io.odeeo.internal.g.i iVar) {
            u0.this.f71312p = tVar;
            u0.this.f71305i.onVideoInputFormatChanged(tVar, iVar);
        }
    }

    public static final class c implements io.odeeo.internal.t0.j, io.odeeo.internal.u0.a, m0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public io.odeeo.internal.t0.j f71324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public io.odeeo.internal.u0.a f71325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public io.odeeo.internal.t0.j f71326c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public io.odeeo.internal.u0.a f71327e;

        public c() {
        }

        @Override // io.odeeo.internal.d.m0.b
        public void handleMessage(int i10, @Nullable Object obj) {
            if (i10 == 7) {
                this.f71324a = (io.odeeo.internal.t0.j) obj;
                return;
            }
            if (i10 == 8) {
                this.f71325b = (io.odeeo.internal.u0.a) obj;
                return;
            }
            if (i10 != 10000) {
                return;
            }
            io.odeeo.internal.u0.i iVar = (io.odeeo.internal.u0.i) obj;
            if (iVar == null) {
                this.f71326c = null;
                this.f71327e = null;
            } else {
                this.f71326c = iVar.getVideoFrameMetadataListener();
                this.f71327e = iVar.getCameraMotionListener();
            }
        }

        @Override // io.odeeo.internal.u0.a
        public void onCameraMotion(long j10, float[] fArr) {
            io.odeeo.internal.u0.a aVar = this.f71327e;
            if (aVar != null) {
                aVar.onCameraMotion(j10, fArr);
            }
            io.odeeo.internal.u0.a aVar2 = this.f71325b;
            if (aVar2 != null) {
                aVar2.onCameraMotion(j10, fArr);
            }
        }

        @Override // io.odeeo.internal.u0.a
        public void onCameraMotionReset() {
            io.odeeo.internal.u0.a aVar = this.f71327e;
            if (aVar != null) {
                aVar.onCameraMotionReset();
            }
            io.odeeo.internal.u0.a aVar2 = this.f71325b;
            if (aVar2 != null) {
                aVar2.onCameraMotionReset();
            }
        }

        @Override // io.odeeo.internal.t0.j
        public void onVideoFrameAboutToBeRendered(long j10, long j11, t tVar, @Nullable MediaFormat mediaFormat) {
            io.odeeo.internal.t0.j jVar = this.f71326c;
            if (jVar != null) {
                jVar.onVideoFrameAboutToBeRendered(j10, j11, tVar, mediaFormat);
            }
            io.odeeo.internal.t0.j jVar2 = this.f71324a;
            if (jVar2 != null) {
                jVar2.onVideoFrameAboutToBeRendered(j10, j11, tVar, mediaFormat);
            }
        }
    }

    public u0(o.c cVar) throws Throwable {
        u0 u0Var;
        io.odeeo.internal.s0.g gVar = new io.odeeo.internal.s0.g();
        this.f71299c = gVar;
        try {
            Context applicationContext = cVar.f71124a.getApplicationContext();
            this.f71300d = applicationContext;
            io.odeeo.internal.e.a aVar = cVar.f71132i.get();
            this.f71305i = aVar;
            this.N = cVar.f71134k;
            this.F = cVar.f71135l;
            this.f71321y = cVar.f71140q;
            this.f71322z = cVar.f71141r;
            this.H = cVar.f71139p;
            this.f71311o = cVar.f71148y;
            b bVar = new b();
            this.f71302f = bVar;
            c cVar2 = new c();
            this.f71303g = cVar2;
            this.f71304h = new CopyOnWriteArraySet<>();
            Handler handler = new Handler(cVar.f71133j);
            p0[] p0VarArrCreateRenderers = cVar.f71127d.get().createRenderers(handler, bVar, bVar, bVar, bVar);
            this.f71298b = p0VarArrCreateRenderers;
            this.G = 1.0f;
            if (io.odeeo.internal.s0.g0.f74881a < 21) {
                this.E = a(0);
            } else {
                this.E = io.odeeo.internal.s0.g0.generateAudioSessionIdV21(applicationContext);
            }
            this.I = Collections.emptyList();
            this.L = true;
            try {
                p pVar = new p(p0VarArrCreateRenderers, cVar.f71129f.get(), cVar.f71128e.get(), cVar.f71130g.get(), cVar.f71131h.get(), aVar, cVar.f71142s, cVar.f71143t, cVar.f71144u, cVar.f71145v, cVar.f71146w, cVar.f71147x, cVar.f71149z, cVar.f71125b, cVar.f71133j, this, new l0.b.a().addAll(21, 22, 23, 24, 25, 26, 27, 28).build());
                u0Var = this;
                try {
                    u0Var.f71301e = pVar;
                    pVar.addEventListener(bVar);
                    pVar.addAudioOffloadListener(bVar);
                    long j10 = cVar.f71126c;
                    if (j10 > 0) {
                        pVar.experimentalSetForegroundModeTimeoutMs(j10);
                    }
                    io.odeeo.internal.d.b bVar2 = new io.odeeo.internal.d.b(cVar.f71124a, handler, bVar);
                    u0Var.f71306j = bVar2;
                    bVar2.setEnabled(cVar.f71138o);
                    io.odeeo.internal.d.c cVar3 = new io.odeeo.internal.d.c(cVar.f71124a, handler, bVar);
                    u0Var.f71307k = cVar3;
                    cVar3.setAudioAttributes(cVar.f71136m ? u0Var.F : null);
                    w0 w0Var = new w0(cVar.f71124a, handler, bVar);
                    u0Var.f71308l = w0Var;
                    w0Var.setStreamType(io.odeeo.internal.s0.g0.getStreamTypeForAudioUsage(u0Var.F.f71669c));
                    a1 a1Var = new a1(cVar.f71124a);
                    u0Var.f71309m = a1Var;
                    a1Var.setEnabled(cVar.f71137n != 0);
                    b1 b1Var = new b1(cVar.f71124a);
                    u0Var.f71310n = b1Var;
                    b1Var.setEnabled(cVar.f71137n == 2);
                    u0Var.Q = b(w0Var);
                    u0Var.R = io.odeeo.internal.t0.m.f75232e;
                    u0Var.a(1, 10, Integer.valueOf(u0Var.E));
                    u0Var.a(2, 10, Integer.valueOf(u0Var.E));
                    u0Var.a(1, 3, u0Var.F);
                    u0Var.a(2, 4, Integer.valueOf(u0Var.f71321y));
                    u0Var.a(2, 5, Integer.valueOf(u0Var.f71322z));
                    u0Var.a(1, 9, Boolean.valueOf(u0Var.H));
                    u0Var.a(2, 7, cVar2);
                    u0Var.a(6, 8, cVar2);
                    gVar.open();
                } catch (Throwable th) {
                    th = th;
                    u0Var.f71299c.open();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                u0Var = this;
            }
        } catch (Throwable th3) {
            th = th3;
            u0Var = this;
        }
    }

    public static int b(boolean z10, int i10) {
        return (!z10 || i10 == 1) ? 1 : 2;
    }

    @Override // io.odeeo.internal.d.o
    public void addAnalyticsListener(io.odeeo.internal.e.b bVar) {
        io.odeeo.internal.s0.a.checkNotNull(bVar);
        this.f71305i.addListener(bVar);
    }

    @Override // io.odeeo.internal.d.o
    public void addAudioOffloadListener(o.b bVar) {
        this.f71301e.addAudioOffloadListener(bVar);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void addListener(l0.e eVar) {
        io.odeeo.internal.s0.a.checkNotNull(eVar);
        this.f71304h.add(eVar);
        addListener((l0.c) eVar);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void addMediaItems(int i10, List<z> list) {
        f();
        this.f71301e.addMediaItems(i10, list);
    }

    @Override // io.odeeo.internal.d.o
    public void addMediaSource(io.odeeo.internal.c0.t tVar) {
        f();
        this.f71301e.addMediaSource(tVar);
    }

    @Override // io.odeeo.internal.d.o
    public void addMediaSources(List<io.odeeo.internal.c0.t> list) {
        f();
        this.f71301e.addMediaSources(list);
    }

    @Override // io.odeeo.internal.d.o, io.odeeo.internal.d.o.a
    public void clearAuxEffectInfo() {
        setAuxEffectInfo(new io.odeeo.internal.f.k(0, 0.0f));
    }

    @Override // io.odeeo.internal.d.o, io.odeeo.internal.d.o.f
    public void clearCameraMotionListener(io.odeeo.internal.u0.a aVar) {
        f();
        if (this.K != aVar) {
            return;
        }
        this.f71301e.createMessage(this.f71303g).setType(8).setPayload(null).send();
    }

    @Override // io.odeeo.internal.d.o, io.odeeo.internal.d.o.f
    public void clearVideoFrameMetadataListener(io.odeeo.internal.t0.j jVar) {
        f();
        if (this.J != jVar) {
            return;
        }
        this.f71301e.createMessage(this.f71303g).setType(7).setPayload(null).send();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void clearVideoSurface() {
        f();
        c();
        a((Object) null);
        a(0, 0);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void clearVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder) {
        f();
        if (surfaceHolder == null || surfaceHolder != this.f71317u) {
            return;
        }
        clearVideoSurface();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void clearVideoSurfaceView(@Nullable SurfaceView surfaceView) {
        f();
        clearVideoSurfaceHolder(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void clearVideoTextureView(@Nullable TextureView textureView) {
        f();
        if (textureView == null || textureView != this.f71320x) {
            return;
        }
        clearVideoSurface();
    }

    @Override // io.odeeo.internal.d.o
    public m0 createMessage(m0.b bVar) {
        f();
        return this.f71301e.createMessage(bVar);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void decreaseDeviceVolume() {
        f();
        this.f71308l.decreaseVolume();
    }

    @Override // io.odeeo.internal.d.o
    public boolean experimentalIsSleepingForOffload() {
        f();
        return this.f71301e.experimentalIsSleepingForOffload();
    }

    @Override // io.odeeo.internal.d.o
    public void experimentalSetOffloadSchedulingEnabled(boolean z10) {
        f();
        this.f71301e.experimentalSetOffloadSchedulingEnabled(z10);
    }

    @Override // io.odeeo.internal.d.o
    public io.odeeo.internal.e.a getAnalyticsCollector() {
        return this.f71305i;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public Looper getApplicationLooper() {
        return this.f71301e.getApplicationLooper();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public io.odeeo.internal.f.d getAudioAttributes() {
        return this.F;
    }

    @Override // io.odeeo.internal.d.o
    @Nullable
    public o.a getAudioComponent() {
        return this;
    }

    @Override // io.odeeo.internal.d.o
    @Nullable
    public io.odeeo.internal.g.e getAudioDecoderCounters() {
        return this.D;
    }

    @Override // io.odeeo.internal.d.o
    @Nullable
    public t getAudioFormat() {
        return this.f71313q;
    }

    @Override // io.odeeo.internal.d.o, io.odeeo.internal.d.o.a
    public int getAudioSessionId() {
        return this.E;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public l0.b getAvailableCommands() {
        f();
        return this.f71301e.getAvailableCommands();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getBufferedPosition() {
        f();
        return this.f71301e.getBufferedPosition();
    }

    @Override // io.odeeo.internal.d.o
    public io.odeeo.internal.s0.d getClock() {
        return this.f71301e.getClock();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getContentBufferedPosition() {
        f();
        return this.f71301e.getContentBufferedPosition();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getContentPosition() {
        f();
        return this.f71301e.getContentPosition();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public int getCurrentAdGroupIndex() {
        f();
        return this.f71301e.getCurrentAdGroupIndex();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public int getCurrentAdIndexInAdGroup() {
        f();
        return this.f71301e.getCurrentAdIndexInAdGroup();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public List<io.odeeo.internal.f0.a> getCurrentCues() {
        f();
        return this.I;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public int getCurrentMediaItemIndex() {
        f();
        return this.f71301e.getCurrentMediaItemIndex();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public int getCurrentPeriodIndex() {
        f();
        return this.f71301e.getCurrentPeriodIndex();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getCurrentPosition() {
        f();
        return this.f71301e.getCurrentPosition();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public y0 getCurrentTimeline() {
        f();
        return this.f71301e.getCurrentTimeline();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public io.odeeo.internal.c0.l0 getCurrentTrackGroups() {
        f();
        return this.f71301e.getCurrentTrackGroups();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public io.odeeo.internal.p0.h getCurrentTrackSelections() {
        f();
        return this.f71301e.getCurrentTrackSelections();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public z0 getCurrentTracksInfo() {
        f();
        return this.f71301e.getCurrentTracksInfo();
    }

    @Override // io.odeeo.internal.d.o
    @Nullable
    public o.d getDeviceComponent() {
        return this;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public m getDeviceInfo() {
        f();
        return this.Q;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public int getDeviceVolume() {
        f();
        return this.f71308l.getVolume();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getDuration() {
        f();
        return this.f71301e.getDuration();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getMaxSeekToPreviousPosition() {
        f();
        return this.f71301e.getMaxSeekToPreviousPosition();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public a0 getMediaMetadata() {
        return this.f71301e.getMediaMetadata();
    }

    @Override // io.odeeo.internal.d.o
    public boolean getPauseAtEndOfMediaItems() {
        f();
        return this.f71301e.getPauseAtEndOfMediaItems();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public boolean getPlayWhenReady() {
        f();
        return this.f71301e.getPlayWhenReady();
    }

    @Override // io.odeeo.internal.d.o
    public Looper getPlaybackLooper() {
        return this.f71301e.getPlaybackLooper();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public k0 getPlaybackParameters() {
        f();
        return this.f71301e.getPlaybackParameters();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public int getPlaybackState() {
        f();
        return this.f71301e.getPlaybackState();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public int getPlaybackSuppressionReason() {
        f();
        return this.f71301e.getPlaybackSuppressionReason();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public a0 getPlaylistMetadata() {
        return this.f71301e.getPlaylistMetadata();
    }

    @Override // io.odeeo.internal.d.o
    public int getRendererCount() {
        f();
        return this.f71301e.getRendererCount();
    }

    @Override // io.odeeo.internal.d.o
    public int getRendererType(int i10) {
        f();
        return this.f71301e.getRendererType(i10);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public int getRepeatMode() {
        f();
        return this.f71301e.getRepeatMode();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getSeekBackIncrement() {
        f();
        return this.f71301e.getSeekBackIncrement();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getSeekForwardIncrement() {
        f();
        return this.f71301e.getSeekForwardIncrement();
    }

    @Override // io.odeeo.internal.d.o
    public t0 getSeekParameters() {
        f();
        return this.f71301e.getSeekParameters();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public boolean getShuffleModeEnabled() {
        f();
        return this.f71301e.getShuffleModeEnabled();
    }

    @Override // io.odeeo.internal.d.o, io.odeeo.internal.d.o.a
    public boolean getSkipSilenceEnabled() {
        return this.H;
    }

    @Override // io.odeeo.internal.d.o
    @Nullable
    public o.e getTextComponent() {
        return this;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public long getTotalBufferedDuration() {
        f();
        return this.f71301e.getTotalBufferedDuration();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public io.odeeo.internal.p0.j getTrackSelectionParameters() {
        f();
        return this.f71301e.getTrackSelectionParameters();
    }

    @Override // io.odeeo.internal.d.o
    @Nullable
    public io.odeeo.internal.p0.k getTrackSelector() {
        f();
        return this.f71301e.getTrackSelector();
    }

    @Override // io.odeeo.internal.d.o, io.odeeo.internal.d.o.f
    public int getVideoChangeFrameRateStrategy() {
        return this.f71322z;
    }

    @Override // io.odeeo.internal.d.o
    @Nullable
    public o.f getVideoComponent() {
        return this;
    }

    @Override // io.odeeo.internal.d.o
    @Nullable
    public io.odeeo.internal.g.e getVideoDecoderCounters() {
        return this.C;
    }

    @Override // io.odeeo.internal.d.o
    @Nullable
    public t getVideoFormat() {
        return this.f71312p;
    }

    @Override // io.odeeo.internal.d.o, io.odeeo.internal.d.o.f
    public int getVideoScalingMode() {
        return this.f71321y;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public io.odeeo.internal.t0.m getVideoSize() {
        return this.R;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public float getVolume() {
        return this.G;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void increaseDeviceVolume() {
        f();
        this.f71308l.increaseVolume();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public boolean isDeviceMuted() {
        f();
        return this.f71308l.isMuted();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public boolean isLoading() {
        f();
        return this.f71301e.isLoading();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public boolean isPlayingAd() {
        f();
        return this.f71301e.isPlayingAd();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void moveMediaItems(int i10, int i11, int i12) {
        f();
        this.f71301e.moveMediaItems(i10, i11, i12);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void prepare() {
        f();
        boolean playWhenReady = getPlayWhenReady();
        int iUpdateAudioFocus = this.f71307k.updateAudioFocus(playWhenReady, 2);
        a(playWhenReady, iUpdateAudioFocus, b(playWhenReady, iUpdateAudioFocus));
        this.f71301e.prepare();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void release() {
        AudioTrack audioTrack;
        f();
        if (io.odeeo.internal.s0.g0.f74881a < 21 && (audioTrack = this.f71314r) != null) {
            audioTrack.release();
            this.f71314r = null;
        }
        this.f71306j.setEnabled(false);
        this.f71308l.release();
        this.f71309m.setStayAwake(false);
        this.f71310n.setStayAwake(false);
        this.f71307k.release();
        this.f71301e.release();
        this.f71305i.release();
        c();
        Surface surface = this.f71316t;
        if (surface != null) {
            surface.release();
            this.f71316t = null;
        }
        if (this.O) {
            ((io.odeeo.internal.s0.z) io.odeeo.internal.s0.a.checkNotNull(this.N)).remove(0);
            this.O = false;
        }
        this.I = Collections.emptyList();
        this.P = true;
    }

    @Override // io.odeeo.internal.d.o
    public void removeAnalyticsListener(io.odeeo.internal.e.b bVar) {
        this.f71305i.removeListener(bVar);
    }

    @Override // io.odeeo.internal.d.o
    public void removeAudioOffloadListener(o.b bVar) {
        this.f71301e.removeAudioOffloadListener(bVar);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void removeListener(l0.e eVar) {
        io.odeeo.internal.s0.a.checkNotNull(eVar);
        this.f71304h.remove(eVar);
        removeListener((l0.c) eVar);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void removeMediaItems(int i10, int i11) {
        f();
        this.f71301e.removeMediaItems(i10, i11);
    }

    @Override // io.odeeo.internal.d.o
    @Deprecated
    public void retry() {
        f();
        prepare();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void seekTo(int i10, long j10) {
        f();
        this.f71305i.notifySeekStarted();
        this.f71301e.seekTo(i10, j10);
    }

    @Override // io.odeeo.internal.d.o, io.odeeo.internal.d.o.a
    public void setAudioAttributes(io.odeeo.internal.f.d dVar, boolean z10) {
        f();
        if (this.P) {
            return;
        }
        if (!io.odeeo.internal.s0.g0.areEqual(this.F, dVar)) {
            this.F = dVar;
            a(1, 3, dVar);
            this.f71308l.setStreamType(io.odeeo.internal.s0.g0.getStreamTypeForAudioUsage(dVar.f71669c));
            this.f71305i.onAudioAttributesChanged(dVar);
            Iterator<l0.e> it = this.f71304h.iterator();
            while (it.hasNext()) {
                it.next().onAudioAttributesChanged(dVar);
            }
        }
        io.odeeo.internal.d.c cVar = this.f71307k;
        if (!z10) {
            dVar = null;
        }
        cVar.setAudioAttributes(dVar);
        boolean playWhenReady = getPlayWhenReady();
        int iUpdateAudioFocus = this.f71307k.updateAudioFocus(playWhenReady, getPlaybackState());
        a(playWhenReady, iUpdateAudioFocus, b(playWhenReady, iUpdateAudioFocus));
    }

    @Override // io.odeeo.internal.d.o, io.odeeo.internal.d.o.a
    public void setAudioSessionId(int i10) {
        f();
        if (this.E == i10) {
            return;
        }
        if (i10 == 0) {
            i10 = io.odeeo.internal.s0.g0.f74881a < 21 ? a(0) : io.odeeo.internal.s0.g0.generateAudioSessionIdV21(this.f71300d);
        } else if (io.odeeo.internal.s0.g0.f74881a < 21) {
            a(i10);
        }
        this.E = i10;
        a(1, 10, Integer.valueOf(i10));
        a(2, 10, Integer.valueOf(i10));
        this.f71305i.onAudioSessionIdChanged(i10);
        Iterator<l0.e> it = this.f71304h.iterator();
        while (it.hasNext()) {
            it.next().onAudioSessionIdChanged(i10);
        }
    }

    @Override // io.odeeo.internal.d.o, io.odeeo.internal.d.o.a
    public void setAuxEffectInfo(io.odeeo.internal.f.k kVar) {
        f();
        a(1, 6, kVar);
    }

    @Override // io.odeeo.internal.d.o, io.odeeo.internal.d.o.f
    public void setCameraMotionListener(io.odeeo.internal.u0.a aVar) {
        f();
        this.K = aVar;
        this.f71301e.createMessage(this.f71303g).setType(8).setPayload(aVar).send();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setDeviceMuted(boolean z10) {
        f();
        this.f71308l.setMuted(z10);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setDeviceVolume(int i10) {
        f();
        this.f71308l.setVolume(i10);
    }

    @Override // io.odeeo.internal.d.o
    public void setForegroundMode(boolean z10) {
        f();
        this.f71301e.setForegroundMode(z10);
    }

    @Override // io.odeeo.internal.d.o
    public void setHandleAudioBecomingNoisy(boolean z10) {
        f();
        if (this.P) {
            return;
        }
        this.f71306j.setEnabled(z10);
    }

    @Override // io.odeeo.internal.d.o
    @Deprecated
    public void setHandleWakeLock(boolean z10) {
        setWakeMode(z10 ? 1 : 0);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setMediaItems(List<z> list, boolean z10) {
        f();
        this.f71301e.setMediaItems(list, z10);
    }

    @Override // io.odeeo.internal.d.o
    public void setMediaSource(io.odeeo.internal.c0.t tVar) {
        f();
        this.f71301e.setMediaSource(tVar);
    }

    @Override // io.odeeo.internal.d.o
    public void setMediaSources(List<io.odeeo.internal.c0.t> list) {
        f();
        this.f71301e.setMediaSources(list);
    }

    @Override // io.odeeo.internal.d.o
    public void setPauseAtEndOfMediaItems(boolean z10) {
        f();
        this.f71301e.setPauseAtEndOfMediaItems(z10);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setPlayWhenReady(boolean z10) {
        f();
        int iUpdateAudioFocus = this.f71307k.updateAudioFocus(z10, getPlaybackState());
        a(z10, iUpdateAudioFocus, b(z10, iUpdateAudioFocus));
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setPlaybackParameters(k0 k0Var) {
        f();
        this.f71301e.setPlaybackParameters(k0Var);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setPlaylistMetadata(a0 a0Var) {
        this.f71301e.setPlaylistMetadata(a0Var);
    }

    @Override // io.odeeo.internal.d.o
    public void setPriorityTaskManager(@Nullable io.odeeo.internal.s0.z zVar) {
        f();
        if (io.odeeo.internal.s0.g0.areEqual(this.N, zVar)) {
            return;
        }
        if (this.O) {
            ((io.odeeo.internal.s0.z) io.odeeo.internal.s0.a.checkNotNull(this.N)).remove(0);
        }
        if (zVar == null || !isLoading()) {
            this.O = false;
        } else {
            zVar.add(0);
            this.O = true;
        }
        this.N = zVar;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setRepeatMode(int i10) {
        f();
        this.f71301e.setRepeatMode(i10);
    }

    @Override // io.odeeo.internal.d.o
    public void setSeekParameters(@Nullable t0 t0Var) {
        f();
        this.f71301e.setSeekParameters(t0Var);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setShuffleModeEnabled(boolean z10) {
        f();
        this.f71301e.setShuffleModeEnabled(z10);
    }

    @Override // io.odeeo.internal.d.o
    public void setShuffleOrder(io.odeeo.internal.c0.f0 f0Var) {
        f();
        this.f71301e.setShuffleOrder(f0Var);
    }

    @Override // io.odeeo.internal.d.o, io.odeeo.internal.d.o.a
    public void setSkipSilenceEnabled(boolean z10) {
        f();
        if (this.H == z10) {
            return;
        }
        this.H = z10;
        a(1, 9, Boolean.valueOf(z10));
        b();
    }

    @Override // io.odeeo.internal.d.o
    @Deprecated
    public void setThrowsWhenUsingWrongThread(boolean z10) {
        this.L = z10;
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setTrackSelectionParameters(io.odeeo.internal.p0.j jVar) {
        f();
        this.f71301e.setTrackSelectionParameters(jVar);
    }

    @Override // io.odeeo.internal.d.o, io.odeeo.internal.d.o.f
    public void setVideoChangeFrameRateStrategy(int i10) {
        f();
        if (this.f71322z == i10) {
            return;
        }
        this.f71322z = i10;
        a(2, 5, Integer.valueOf(i10));
    }

    @Override // io.odeeo.internal.d.o, io.odeeo.internal.d.o.f
    public void setVideoFrameMetadataListener(io.odeeo.internal.t0.j jVar) {
        f();
        this.J = jVar;
        this.f71301e.createMessage(this.f71303g).setType(7).setPayload(jVar).send();
    }

    @Override // io.odeeo.internal.d.o, io.odeeo.internal.d.o.f
    public void setVideoScalingMode(int i10) {
        f();
        this.f71321y = i10;
        a(2, 4, Integer.valueOf(i10));
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setVideoSurface(@Nullable Surface surface) {
        f();
        c();
        a(surface);
        int i10 = surface == null ? 0 : -1;
        a(i10, i10);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder) {
        f();
        if (surfaceHolder == null) {
            clearVideoSurface();
            return;
        }
        c();
        this.f71319w = true;
        this.f71317u = surfaceHolder;
        surfaceHolder.addCallback(this.f71302f);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            a((Object) null);
            a(0, 0);
        } else {
            a(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            a(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setVideoSurfaceView(@Nullable SurfaceView surfaceView) {
        f();
        if (surfaceView instanceof io.odeeo.internal.t0.i) {
            c();
            a(surfaceView);
            a(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof io.odeeo.internal.u0.i)) {
                setVideoSurfaceHolder(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            c();
            this.f71318v = (io.odeeo.internal.u0.i) surfaceView;
            this.f71301e.createMessage(this.f71303g).setType(10000).setPayload(this.f71318v).send();
            this.f71318v.addVideoSurfaceListener(this.f71302f);
            a(this.f71318v.getVideoSurface());
            a(surfaceView.getHolder());
        }
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setVideoTextureView(@Nullable TextureView textureView) {
        f();
        if (textureView == null) {
            clearVideoSurface();
            return;
        }
        c();
        this.f71320x = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            io.odeeo.internal.s0.p.w("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f71302f);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            a((Object) null);
            a(0, 0);
        } else {
            a(surfaceTexture);
            a(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setVolume(float f10) {
        f();
        float fConstrainValue = io.odeeo.internal.s0.g0.constrainValue(f10, 0.0f, 1.0f);
        if (this.G == fConstrainValue) {
            return;
        }
        this.G = fConstrainValue;
        d();
        this.f71305i.onVolumeChanged(fConstrainValue);
        Iterator<l0.e> it = this.f71304h.iterator();
        while (it.hasNext()) {
            it.next().onVolumeChanged(fConstrainValue);
        }
    }

    @Override // io.odeeo.internal.d.o
    public void setWakeMode(int i10) {
        f();
        if (i10 == 0) {
            this.f71309m.setEnabled(false);
            this.f71310n.setEnabled(false);
        } else if (i10 == 1) {
            this.f71309m.setEnabled(true);
            this.f71310n.setEnabled(false);
        } else {
            if (i10 != 2) {
                return;
            }
            this.f71309m.setEnabled(true);
            this.f71310n.setEnabled(true);
        }
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void stop() {
        stop(false);
    }

    public final void c() {
        if (this.f71318v != null) {
            this.f71301e.createMessage(this.f71303g).setType(10000).setPayload(null).send();
            this.f71318v.removeVideoSurfaceListener(this.f71302f);
            this.f71318v = null;
        }
        TextureView textureView = this.f71320x;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f71302f) {
                io.odeeo.internal.s0.p.w("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f71320x.setSurfaceTextureListener(null);
            }
            this.f71320x = null;
        }
        SurfaceHolder surfaceHolder = this.f71317u;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f71302f);
            this.f71317u = null;
        }
    }

    public final void d() {
        a(1, 2, Float.valueOf(this.G * this.f71307k.getVolumeMultiplier()));
    }

    public final void e() {
        int playbackState = getPlaybackState();
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                this.f71309m.setStayAwake(getPlayWhenReady() && !experimentalIsSleepingForOffload());
                this.f71310n.setStayAwake(getPlayWhenReady());
                return;
            } else if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        this.f71309m.setStayAwake(false);
        this.f71310n.setStayAwake(false);
    }

    public final void f() {
        this.f71299c.blockUninterruptible();
        if (Thread.currentThread() != getApplicationLooper().getThread()) {
            String invariant = io.odeeo.internal.s0.g0.formatInvariant("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), getApplicationLooper().getThread().getName());
            if (this.L) {
                throw new IllegalStateException(invariant);
            }
            io.odeeo.internal.s0.p.w("SimpleExoPlayer", invariant, this.M ? null : new IllegalStateException());
            this.M = true;
        }
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    @Nullable
    public n getPlayerError() {
        f();
        return this.f71301e.getPlayerError();
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    @Deprecated
    public void stop(boolean z10) {
        f();
        this.f71307k.updateAudioFocus(getPlayWhenReady(), 1);
        this.f71301e.stop(z10);
        this.I = Collections.emptyList();
    }

    @Override // io.odeeo.internal.d.o
    public void addMediaSource(int i10, io.odeeo.internal.c0.t tVar) {
        f();
        this.f71301e.addMediaSource(i10, tVar);
    }

    @Override // io.odeeo.internal.d.o
    public void addMediaSources(int i10, List<io.odeeo.internal.c0.t> list) {
        f();
        this.f71301e.addMediaSources(i10, list);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void setMediaItems(List<z> list, int i10, long j10) {
        f();
        this.f71301e.setMediaItems(list, i10, j10);
    }

    @Override // io.odeeo.internal.d.o
    public void setMediaSource(io.odeeo.internal.c0.t tVar, boolean z10) {
        f();
        this.f71301e.setMediaSource(tVar, z10);
    }

    @Override // io.odeeo.internal.d.o
    public void setMediaSources(List<io.odeeo.internal.c0.t> list, boolean z10) {
        f();
        this.f71301e.setMediaSources(list, z10);
    }

    @Override // io.odeeo.internal.d.o
    @Deprecated
    public void addListener(l0.c cVar) {
        io.odeeo.internal.s0.a.checkNotNull(cVar);
        this.f71301e.addEventListener(cVar);
    }

    @Override // io.odeeo.internal.d.o
    @Deprecated
    public void removeListener(l0.c cVar) {
        this.f71301e.removeEventListener(cVar);
    }

    @Override // io.odeeo.internal.d.d, io.odeeo.internal.d.l0
    public void clearVideoSurface(@Nullable Surface surface) {
        f();
        if (surface == null || surface != this.f71315s) {
            return;
        }
        clearVideoSurface();
    }

    @Override // io.odeeo.internal.d.o
    public void setMediaSource(io.odeeo.internal.c0.t tVar, long j10) {
        f();
        this.f71301e.setMediaSource(tVar, j10);
    }

    @Override // io.odeeo.internal.d.o
    public void setMediaSources(List<io.odeeo.internal.c0.t> list, int i10, long j10) {
        f();
        this.f71301e.setMediaSources(list, i10, j10);
    }

    public final void b() {
        this.f71305i.onSkipSilenceEnabledChanged(this.H);
        Iterator<l0.e> it = this.f71304h.iterator();
        while (it.hasNext()) {
            it.next().onSkipSilenceEnabledChanged(this.H);
        }
    }

    @Override // io.odeeo.internal.d.o
    @Deprecated
    public void prepare(io.odeeo.internal.c0.t tVar) {
        prepare(tVar, true, true);
    }

    @Override // io.odeeo.internal.d.o
    @Deprecated
    public void prepare(io.odeeo.internal.c0.t tVar, boolean z10, boolean z11) {
        f();
        setMediaSources(Collections.singletonList(tVar), z10);
        prepare();
    }

    public static m b(w0 w0Var) {
        return new m(0, w0Var.getMinVolume(), w0Var.getMaxVolume());
    }

    public final void a(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        a(surface);
        this.f71316t = surface;
    }

    public final void a(@Nullable Object obj) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        p0[] p0VarArr = this.f71298b;
        int length = p0VarArr.length;
        int i10 = 0;
        while (true) {
            z10 = true;
            if (i10 >= length) {
                break;
            }
            p0 p0Var = p0VarArr[i10];
            if (p0Var.getTrackType() == 2) {
                arrayList.add(this.f71301e.createMessage(p0Var).setType(1).setPayload(obj).send());
            }
            i10++;
        }
        Object obj2 = this.f71315s;
        if (obj2 == null || obj2 == obj) {
            z10 = false;
        } else {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((m0) it.next()).blockUntilDelivered(this.f71311o);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
            }
            z10 = false;
            Object obj3 = this.f71315s;
            Surface surface = this.f71316t;
            if (obj3 == surface) {
                surface.release();
                this.f71316t = null;
            }
        }
        this.f71315s = obj;
        if (z10) {
            this.f71301e.stop(false, n.createForUnexpected(new s(3), 1003));
        }
    }

    public final void a(SurfaceHolder surfaceHolder) {
        this.f71319w = false;
        this.f71317u = surfaceHolder;
        surfaceHolder.addCallback(this.f71302f);
        Surface surface = this.f71317u.getSurface();
        if (surface != null && surface.isValid()) {
            Rect surfaceFrame = this.f71317u.getSurfaceFrame();
            a(surfaceFrame.width(), surfaceFrame.height());
        } else {
            a(0, 0);
        }
    }

    public final void a(int i10, int i11) {
        if (i10 == this.A && i11 == this.B) {
            return;
        }
        this.A = i10;
        this.B = i11;
        this.f71305i.onSurfaceSizeChanged(i10, i11);
        Iterator<l0.e> it = this.f71304h.iterator();
        while (it.hasNext()) {
            it.next().onSurfaceSizeChanged(i10, i11);
        }
    }

    public final void a(boolean z10, int i10, int i11) {
        int i12 = 0;
        boolean z11 = z10 && i10 != -1;
        if (z11 && i10 != 1) {
            i12 = 1;
        }
        this.f71301e.setPlayWhenReady(z11, i12, i11);
    }

    public final void a(int i10, int i11, @Nullable Object obj) {
        for (p0 p0Var : this.f71298b) {
            if (p0Var.getTrackType() == i10) {
                this.f71301e.createMessage(p0Var).setType(i11).setPayload(obj).send();
            }
        }
    }

    public final int a(int i10) {
        AudioTrack audioTrack = this.f71314r;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i10) {
            this.f71314r.release();
            this.f71314r = null;
        }
        if (this.f71314r == null) {
            this.f71314r = new AudioTrack(3, 4000, 4, 2, 2, 0, i10);
        }
        return this.f71314r.getAudioSessionId();
    }
}
