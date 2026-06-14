package com.mbridge.msdk.config.dynamic.baseview.video;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayerFactory;
import com.mbridge.msdk.playercommon.exoplayer2.PlaybackParameters;
import com.mbridge.msdk.playercommon.exoplayer2.Player;
import com.mbridge.msdk.playercommon.exoplayer2.SimpleExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.DefaultTrackSelector;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectionArray;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DefaultDataSourceFactory;

/* JADX INFO: loaded from: classes7.dex */
public class b implements Player.EventListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f41392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f41393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f41394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private SimpleExoPlayer f41395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediaSource f41396i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile com.mbridge.msdk.config.dynamic.baseview.video.a f41398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    SurfaceHolder f41399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c f41400m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f41388a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f41389b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f41390c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f41391d = 5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Handler f41397j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Runnable f41401n = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long duration;
            try {
                if (b.this.f41395h == null || !b.this.b()) {
                    return;
                }
                b bVar = b.this;
                bVar.f41392e = bVar.f41395h.getCurrentPosition();
                float f10 = b.this.f41392e % 1000;
                int iRound = Math.round(b.this.f41392e / 1000.0f);
                q0.c("ComponentVideoPlayer", "currentPosition:" + iRound + " mCurrentPosition:" + b.this.f41392e);
                if (b.this.f41395h == null || b.this.f41395h.getDuration() <= 0) {
                    duration = 0;
                } else {
                    duration = b.this.f41395h.getDuration() / 1000;
                    if (f10 > 0.0f && f10 < 500.0f) {
                        iRound++;
                    }
                }
                if (iRound >= 0 && duration > 0) {
                    long j10 = iRound;
                    if (j10 < 1 + duration && b.this.f41398k != null) {
                        b.this.f41398k.a(j10, duration);
                    }
                }
                b.this.f41388a = false;
                b.this.f41397j.postDelayed(this, 1000L);
            } catch (Exception e10) {
                q0.b("ComponentVideoPlayer", e10.getMessage());
            }
        }
    }

    private void r() {
        try {
            a();
            this.f41397j.post(this.f41401n);
        } catch (Exception e10) {
            q0.b("ComponentVideoPlayer", e10.getMessage());
        }
    }

    public float e() {
        SimpleExoPlayer simpleExoPlayer = this.f41395h;
        if (simpleExoPlayer != null) {
            return simpleExoPlayer.getVolume();
        }
        return 0.0f;
    }

    public boolean f() {
        return this.f41389b;
    }

    public boolean g() {
        return this.f41388a;
    }

    public boolean h() {
        return this.f41395h != null && b();
    }

    public boolean i() {
        return this.f41393f;
    }

    public void j() {
        SimpleExoPlayer simpleExoPlayer = this.f41395h;
        if (simpleExoPlayer == null) {
            return;
        }
        simpleExoPlayer.setVolume(0.0f);
        this.f41393f = true;
    }

    public void k() {
        try {
            this.f41388a = true;
            this.f41392e = 0L;
            if (this.f41398k != null) {
                this.f41398k.onPlayCompleted();
            }
        } catch (Exception e10) {
            q0.b("ComponentVideoPlayer", e10.getMessage());
        }
    }

    public void l() {
        try {
            this.f41389b = true;
            if (this.f41395h != null && !this.f41390c) {
                this.f41390c = true;
                if (this.f41398k != null) {
                    this.f41398k.a(this.f41395h.getDuration() / 1000);
                }
            }
            r();
        } catch (Throwable th) {
            q0.b("ComponentVideoPlayer", th.getMessage());
        }
    }

    public void m() {
        try {
            if (this.f41389b && this.f41395h != null && b()) {
                this.f41395h.setPlayWhenReady(false);
                a();
            }
        } catch (Exception e10) {
            q0.b("ComponentVideoPlayer", e10.getMessage());
        }
    }

    public void n() {
        try {
            if (this.f41389b) {
                r();
            } else {
                this.f41395h.prepare(this.f41396i);
            }
            this.f41395h.setPlayWhenReady(true);
        } catch (Exception e10) {
            q0.b("ComponentVideoPlayer", e10.getMessage());
            p();
            b("play error");
        }
    }

    public void o() {
        SimpleExoPlayer simpleExoPlayer;
        try {
            if (this.f41389b || (simpleExoPlayer = this.f41395h) == null) {
                return;
            }
            simpleExoPlayer.prepare(this.f41396i);
            this.f41389b = true;
        } catch (Exception e10) {
            q0.b("ComponentVideoPlayer", e10.getMessage());
        }
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Player.EventListener
    public void onLoadingChanged(boolean z10) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Player.EventListener
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        q0.b("ComponentVideoPlayer", "onPlaybackParametersChanged : " + playbackParameters.speed);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Player.EventListener
    public void onPlayerError(ExoPlaybackException exoPlaybackException) {
        c cVar = this.f41400m;
        if ((cVar == null || !cVar.a(exoPlaybackException)) && exoPlaybackException != null) {
            int i10 = exoPlaybackException.type;
            String message = i10 != 0 ? i10 != 1 ? i10 != 2 ? "Play error and ExoPlayer have not message." : "Play error, because have a UnexpectedException." : "Play error, because have a RendererException." : "Play error, because have a SourceException.";
            if (exoPlaybackException.getCause() != null && !TextUtils.isEmpty(exoPlaybackException.getCause().getMessage())) {
                message = exoPlaybackException.getCause().getMessage();
            }
            q0.b("ComponentVideoPlayer", "onPlayerError : " + message);
            a(message);
        }
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Player.EventListener
    public void onPlayerStateChanged(boolean z10, int i10) {
        q0.b("ComponentVideoPlayer", "onPlaybackStateChanged : " + i10);
        if (i10 == 1) {
            q0.b("ComponentVideoPlayer", "onPlaybackStateChanged : IDLE");
            return;
        }
        if (i10 == 2) {
            q0.b("ComponentVideoPlayer", "onPlaybackStateChanged : Buffering");
            return;
        }
        if (i10 == 3) {
            q0.b("ComponentVideoPlayer", "onPlaybackStateChanged : READY");
            l();
        } else {
            if (i10 != 4) {
                return;
            }
            q0.b("ComponentVideoPlayer", "onPlaybackStateChanged : Ended : PLAY ENDED");
            a();
            k();
        }
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Player.EventListener
    public void onPositionDiscontinuity(int i10) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Player.EventListener
    public void onRepeatModeChanged(int i10) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Player.EventListener
    public void onSeekProcessed() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Player.EventListener
    public void onShuffleModeEnabledChanged(boolean z10) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Player.EventListener
    public void onTimelineChanged(Timeline timeline, @Nullable Object obj, int i10) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Player.EventListener
    public void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
    }

    public void p() {
        try {
            a();
            if (this.f41395h != null) {
                s();
                this.f41395h.removeListener(this);
                this.f41395h.release();
                this.f41398k = null;
            }
            c cVar = this.f41400m;
            if (cVar != null) {
                cVar.c();
            }
        } catch (Throwable th) {
            q0.b("ComponentVideoPlayer", th.getMessage());
        }
    }

    public void q() {
        SimpleExoPlayer simpleExoPlayer = this.f41395h;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.seekTo(simpleExoPlayer.getCurrentPosition() - 500);
        }
    }

    public void s() {
        try {
            if (this.f41389b && this.f41395h != null && b()) {
                this.f41395h.stop();
                a();
            }
        } catch (Exception e10) {
            q0.b("ComponentVideoPlayer", e10.getMessage());
        }
    }

    public void t() {
        SimpleExoPlayer simpleExoPlayer = this.f41395h;
        if (simpleExoPlayer == null) {
            return;
        }
        simpleExoPlayer.setVolume(1.0f);
        this.f41393f = false;
    }

    public void b(int i10) {
        this.f41391d = i10;
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            b("play url is illegal");
            return;
        }
        try {
            this.f41395h = ExoPlayerFactory.newSimpleInstance(new DefaultRenderersFactory(this.f41394g), new DefaultTrackSelector(), new DefaultLoadControl());
            this.f41396i = new ExtractorMediaSource.Factory(new DefaultDataSourceFactory(this.f41394g, "MBridge_ExoPlayer")).createMediaSource(Uri.parse(str));
            this.f41395h.setRepeatMode(0);
            this.f41395h.prepare(this.f41396i);
            this.f41395h.addListener(this);
            SurfaceHolder surfaceHolder = this.f41399l;
            if (surfaceHolder != null) {
                a(surfaceHolder);
            }
            c cVar = new c(this.f41394g, this.f41395h);
            this.f41400m = cVar;
            cVar.a(str, this.f41398k, this.f41391d);
        } catch (Throwable unused) {
            b("Player init error");
        }
    }

    public int d() {
        SimpleExoPlayer simpleExoPlayer = this.f41395h;
        if (simpleExoPlayer != null) {
            return (int) (simpleExoPlayer.getDuration() / 1000);
        }
        return 0;
    }

    private void b(String str) {
        if (this.f41398k != null) {
            this.f41398k.onPlayError(str);
        }
    }

    public void a(Context context, SurfaceHolder surfaceHolder) {
        try {
            this.f41394g = context;
            this.f41399l = surfaceHolder;
        } catch (Throwable th) {
            q0.b("ComponentVideoPlayer", th.getMessage());
        }
    }

    public boolean b() {
        return this.f41395h.getPlaybackState() == 3 && this.f41395h.getPlayWhenReady();
    }

    public void a(SurfaceHolder surfaceHolder) {
        Player.VideoComponent videoComponent;
        try {
            SimpleExoPlayer simpleExoPlayer = this.f41395h;
            if (simpleExoPlayer == null || (videoComponent = simpleExoPlayer.getVideoComponent()) == null) {
                return;
            }
            videoComponent.setVideoSurfaceHolder(surfaceHolder);
        } catch (Throwable th) {
            q0.b("ComponentVideoPlayer", th.getMessage());
            b(th.toString());
        }
    }

    public void a(long j10) {
        try {
            if (!this.f41389b) {
                this.f41395h.prepare(this.f41396i);
            } else {
                r();
            }
            this.f41395h.seekTo(j10);
            this.f41395h.setPlayWhenReady(true);
        } catch (Exception e10) {
            q0.b("ComponentVideoPlayer", e10.getMessage());
            p();
            b("play error");
        }
    }

    public long c() {
        return this.f41392e;
    }

    public void a(int i10) {
        long j10 = i10;
        try {
            this.f41392e = j10;
            if (!this.f41389b) {
                q0.a("ComponentVideoPlayer", "seekTo return mHasPrepare false");
                return;
            }
            SimpleExoPlayer simpleExoPlayer = this.f41395h;
            if (simpleExoPlayer != null) {
                simpleExoPlayer.seekTo(j10);
            }
        } catch (Exception e10) {
            q0.b("ComponentVideoPlayer", e10.getMessage());
        }
    }

    private void a() {
        try {
            this.f41397j.removeCallbacks(this.f41401n);
        } catch (Exception e10) {
            q0.b("ComponentVideoPlayer", e10.getMessage());
        }
    }

    public void a(com.mbridge.msdk.config.dynamic.baseview.video.a aVar) {
        this.f41398k = aVar;
    }

    public boolean a(String str) {
        try {
            this.f41389b = false;
            b(str);
            return true;
        } catch (Exception e10) {
            q0.b("ComponentVideoPlayer", e10.getMessage());
            return true;
        }
    }

    public void a(float f10, float f11) {
        try {
            SimpleExoPlayer simpleExoPlayer = this.f41395h;
            if (simpleExoPlayer != null) {
                simpleExoPlayer.setVolume(f11);
            }
        } catch (Throwable th) {
            q0.b("ComponentVideoPlayer", th.getMessage());
        }
    }

    public void a(float f10) {
        try {
            if (b()) {
                this.f41395h.setPlaybackParameters(new PlaybackParameters(f10));
            } else {
                this.f41395h.setPlaybackParameters(new PlaybackParameters(f10));
                this.f41395h.stop();
            }
        } catch (Throwable th) {
            q0.b("ComponentVideoPlayer", th.getMessage());
        }
    }
}
