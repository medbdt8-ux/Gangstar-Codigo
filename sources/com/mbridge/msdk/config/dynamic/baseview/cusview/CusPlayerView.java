package com.mbridge.msdk.config.dynamic.baseview.cusview;

import android.content.Context;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.mbridge.msdk.config.dynamic.baseview.ComponentLinearLayout;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.s0;

/* JADX INFO: loaded from: classes7.dex */
public class CusPlayerView extends ComponentLinearLayout {
    public static final String TAG = "PlayerView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.mbridge.msdk.config.dynamic.baseview.video.b f41257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f41258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f41259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f41260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f41261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f41262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f41263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f41264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SurfaceHolder f41265i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected float f41266j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f41267k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f41268l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f41269m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f41270n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MediaEvents f41271o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f41272p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AudioManager f41273q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AudioManager.OnAudioFocusChangeListener f41274r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f41275s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f41276t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f41277u;

    class a implements AudioManager.OnAudioFocusChangeListener {
        a() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i10) {
            CusPlayerView.this.a(i10);
        }
    }

    private class b implements SurfaceHolder.Callback {
        private b() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            try {
                q0.c("PlayerView", "surfaceChanged");
                if (CusPlayerView.this.f41260d && !CusPlayerView.this.f41261e && !CusPlayerView.this.isComplete() && !CusPlayerView.this.f41263g && !com.mbridge.msdk.foundation.feedback.b.f42413f) {
                    if (CusPlayerView.this.f41257a.f()) {
                        q0.c("PlayerView", "surfaceChanged  start====");
                        CusPlayerView.this.resumeStart();
                    } else {
                        q0.c("PlayerView", "surfaceChanged  PLAY====");
                        CusPlayerView.this.playVideo(0);
                        CusPlayerView.this.resumeOMSDK();
                    }
                    if (CusPlayerView.this.f41263g) {
                        if (CusPlayerView.this.f41264h) {
                            CusPlayerView.this.f41257a.n();
                            CusPlayerView.this.resumeOMSDK();
                        } else {
                            CusPlayerView.this.pause();
                        }
                    }
                }
                CusPlayerView.this.f41260d = false;
            } catch (Exception e10) {
                q0.b("PlayerView", e10.getMessage());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            try {
                q0.c("PlayerView", "surfaceCreated");
                if (CusPlayerView.this.f41257a == null || surfaceHolder == null) {
                    return;
                }
                CusPlayerView.this.f41265i = surfaceHolder;
                CusPlayerView.this.f41257a.a(surfaceHolder);
            } catch (Exception e10) {
                q0.b("PlayerView", e10.getMessage());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            try {
                q0.c("PlayerView", "surfaceDestroyed ");
                CusPlayerView.this.f41260d = true;
                CusPlayerView.this.f41262f = true;
                CusPlayerView.this.f41257a.m();
                CusPlayerView.this.pauseOmsdk();
            } catch (Exception e10) {
                q0.b("PlayerView", e10.getMessage());
            }
        }

        /* synthetic */ b(CusPlayerView cusPlayerView, a aVar) {
            this();
        }
    }

    public interface c {
    }

    public CusPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41259c = false;
        this.f41260d = false;
        this.f41261e = false;
        this.f41262f = false;
        this.f41263g = false;
        this.f41264h = false;
        this.f41268l = 1;
        this.f41269m = false;
        this.f41270n = false;
        this.f41272p = "";
        this.f41275s = false;
        this.f41276t = false;
        this.f41277u = true;
        b();
    }

    public void closeSound() {
        com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
        if (bVar != null) {
            bVar.j();
        }
    }

    public void coverUnlockResume() {
        try {
            if (this.f41257a != null) {
                q0.c("PlayerView", "coverUnlockResume========");
                if (!this.f41257a.f() || this.f41262f) {
                    playVideo(0);
                } else {
                    start(true);
                }
            }
        } catch (Throwable th) {
            q0.b("PlayerView", th.getMessage());
        }
    }

    public int getCurPosition() {
        com.mbridge.msdk.config.dynamic.baseview.video.b bVar;
        try {
            bVar = this.f41257a;
        } catch (Exception e10) {
            q0.b("PlayerView", e10.getMessage());
        }
        long jC = bVar != null ? bVar.c() : 0L;
        return Math.toIntExact(jC);
    }

    public int getDuration() {
        com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
        if (bVar != null) {
            return bVar.d();
        }
        return 0;
    }

    public String getSelfTag() {
        return this.f41272p;
    }

    public MediaEvents getVideoEvents() {
        return this.f41271o;
    }

    public float getVolume() {
        com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
        if (bVar != null) {
            return bVar.e();
        }
        return 0.0f;
    }

    public void initBufferIngParam(int i10) {
        com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
        if (bVar != null) {
            bVar.b(i10);
        }
    }

    public boolean initVFPData(String str, String str2, com.mbridge.msdk.config.dynamic.baseview.video.a aVar) {
        if (TextUtils.isEmpty(str)) {
            q0.c("PlayerView", "playUrl==null");
            return false;
        }
        this.f41258b = str;
        this.f41257a.a(aVar);
        this.f41257a.c(this.f41258b);
        this.f41259c = true;
        return true;
    }

    public boolean isComplete() {
        try {
            com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
            if (bVar != null) {
                return bVar.g();
            }
            return false;
        } catch (Throwable th) {
            q0.b("PlayerView", th.getMessage(), th);
            return false;
        }
    }

    public boolean isMixWithOtherAudio() {
        return this.f41276t;
    }

    public boolean isPlayIng() {
        try {
            com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
            if (bVar != null) {
                return bVar.h();
            }
            return false;
        } catch (Throwable th) {
            q0.b("PlayerView", th.getMessage());
            return false;
        }
    }

    public boolean isPlayWithoutAudioFocus() {
        return this.f41277u;
    }

    public boolean isSilent() {
        return this.f41257a.i();
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.ComponentLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.ComponentLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f41266j = motionEvent.getRawX();
        this.f41267k = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void onPause() {
        try {
            pause();
        } catch (Exception e10) {
            q0.b("PlayerView", e10.getMessage());
        }
    }

    public void onResume() {
        try {
            if (this.f41257a != null && !this.f41260d && !isComplete() && !this.f41261e) {
                q0.c("PlayerView", "onresume========");
                if (this.f41257a.f()) {
                    resumeStart();
                } else {
                    playVideo(0);
                }
            }
        } catch (Exception e10) {
            q0.b("PlayerView", e10.getMessage());
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        try {
            if (s0.a().a("i_l_s_t_r_i", false) && i10 == 0 && !this.f41269m) {
                this.f41269m = true;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void openSound() {
        com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
        if (bVar != null) {
            bVar.t();
        }
    }

    public void pause() {
        try {
            com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
            if (bVar != null) {
                bVar.m();
            }
            pauseOmsdk();
        } catch (Exception e10) {
            q0.b("PlayerView", e10.getMessage());
        }
    }

    public void pauseOmsdk() {
        try {
            if (this.f41271o == null || this.f41270n) {
                return;
            }
            q0.a("omsdk", "play view:  pause");
            this.f41270n = true;
            this.f41271o.pause();
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    public boolean playVideo(int i10) {
        try {
            if (this.f41257a == null) {
                q0.c("PlayerView", "player init error 播放失败");
                return false;
            }
            if (!this.f41259c) {
                q0.c("PlayerView", "vfp init failed 播放失败");
                return false;
            }
            if (e()) {
                this.f41257a.t();
            } else {
                q0.d("PlayerView", "Audio focus request denied");
                if (this.f41277u) {
                    q0.c("PlayerView", "Continuing playback without audio");
                    this.f41257a.j();
                }
            }
            this.f41257a.a(i10);
            this.f41262f = false;
            return true;
        } catch (Throwable th) {
            q0.b("PlayerView", th.getMessage(), th);
            return false;
        }
    }

    public void prepare() {
        try {
            com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
            if (bVar != null) {
                bVar.o();
            }
        } catch (Exception e10) {
            q0.b("PlayerView", e10.getMessage());
        }
    }

    public void release() {
        try {
            com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
            if (bVar != null) {
                bVar.p();
            }
            if (this.f41271o != null) {
                this.f41271o = null;
            }
            a();
            if (this.f41265i != null) {
                q0.b("PlayerView", "mSurfaceHolder release");
                this.f41265i.getSurface().release();
            }
        } catch (Throwable th) {
            q0.b("PlayerView", th.getMessage());
        }
    }

    public void resumeOMSDK() {
        try {
            MediaEvents mediaEvents = this.f41271o;
            if (mediaEvents != null) {
                this.f41270n = false;
                mediaEvents.resume();
                q0.a("omsdk", "play view:  resume");
            }
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    public void resumeStart() {
        try {
            if (e()) {
                com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
                if (bVar != null) {
                    bVar.t();
                }
            } else {
                com.mbridge.msdk.config.dynamic.baseview.video.b bVar2 = this.f41257a;
                if (bVar2 != null) {
                    bVar2.j();
                }
            }
            start(true);
            resumeOMSDK();
        } catch (Exception e10) {
            q0.b("PlayerView", e10.getMessage());
        }
    }

    public void seekTo(int i10) {
        try {
            com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
            if (bVar != null) {
                bVar.a(i10);
            }
        } catch (Exception e10) {
            q0.b("PlayerView", e10.getMessage());
        }
    }

    public void seekToEndFrame() {
        com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
        if (bVar != null) {
            bVar.q();
        }
    }

    public void setIsBTVideo(boolean z10) {
        this.f41263g = z10;
    }

    public void setIsBTVideoPlaying(boolean z10) {
        this.f41264h = z10;
    }

    public void setIsCovered(boolean z10) {
        try {
            this.f41261e = z10;
            q0.b("PlayerView", "mIsCovered:" + z10);
        } catch (Exception e10) {
            q0.b("PlayerView", e10.getMessage());
        }
    }

    public void setMixWithOtherAudio(int i10) {
        this.f41276t = i10 == 1;
    }

    public void setNotifyListener(c cVar) {
    }

    public void setPlayWithoutAudioFocus(boolean z10) {
        this.f41277u = z10;
        q0.c("PlayerView", "setPlayWithoutAudioFocus: " + z10);
    }

    public void setPlaybackParams(float f10) {
        com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
        if (bVar != null) {
            bVar.a(f10);
        }
    }

    public void setRenderMap(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f41272p = SameMD5.getMD5(str);
    }

    public void setVideoEvents(MediaEvents mediaEvents) {
        this.f41271o = mediaEvents;
    }

    public void setVolume(float f10, float f11) {
        com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
        if (bVar != null) {
            bVar.a(f10, f11);
        }
    }

    public void start(boolean z10) {
        try {
            if (this.f41257a != null) {
                if (z10) {
                    if (e()) {
                        this.f41257a.t();
                    } else {
                        this.f41257a.j();
                    }
                }
                com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
                if (bVar == null || this.f41261e) {
                    return;
                }
                bVar.n();
            }
        } catch (Exception e10) {
            q0.b("PlayerView", e10.getMessage());
        }
    }

    public void stop() {
        try {
            com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
            if (bVar != null) {
                bVar.s();
            }
            if (this.f41271o != null) {
                this.f41271o = null;
            }
        } catch (Exception e10) {
            q0.b("PlayerView", e10.getMessage());
        }
    }

    private void c() {
        try {
            this.f41273q = (AudioManager) getContext().getSystemService("audio");
            this.f41274r = new a();
            q0.c("PlayerView", "AudioManager initialized");
        } catch (Exception e10) {
            q0.b("PlayerView", "Failed to initialize AudioManager: " + e10.getMessage());
        }
    }

    private void d() {
        SurfaceView surfaceView = new SurfaceView(getContext().getApplicationContext());
        SurfaceHolder holder = surfaceView.getHolder();
        this.f41265i = holder;
        holder.setKeepScreenOn(true);
        this.f41265i.addCallback(new b(this, null));
        com.mbridge.msdk.config.dynamic.baseview.video.b bVar = new com.mbridge.msdk.config.dynamic.baseview.video.b();
        this.f41257a = bVar;
        bVar.a(getContext(), this.f41265i);
        addView(surfaceView, -1, -1);
    }

    private boolean e() {
        int i10;
        try {
            if (this.f41273q == null) {
                q0.b("PlayerView", "AudioManager is null, cannot request audio focus");
                return false;
            }
            boolean z10 = true;
            if (this.f41276t) {
                q0.c("PlayerView", "Requesting audio focus with mix mode (AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK)");
                i10 = 3;
            } else {
                q0.c("PlayerView", "Requesting audio focus without mix mode (AUDIOFOCUS_GAIN)");
                i10 = 1;
            }
            if (this.f41273q.requestAudioFocus(this.f41274r, 3, i10) != 1) {
                z10 = false;
            }
            this.f41275s = z10;
            return z10;
        } catch (Exception e10) {
            q0.b("PlayerView", "Error requesting audio focus: " + e10.getMessage());
            return false;
        }
    }

    private void b() {
        try {
            d();
            c();
        } catch (Exception e10) {
            q0.b("PlayerView", e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10) {
        try {
            if (i10 == -3) {
                q0.c("PlayerView", "Audio focus lost transient can duck");
                com.mbridge.msdk.config.dynamic.baseview.video.b bVar = this.f41257a;
                if (bVar != null) {
                    bVar.a(0.3f, 0.3f);
                }
            } else if (i10 == -2) {
                q0.c("PlayerView", "Audio focus lost transient");
                this.f41275s = false;
                com.mbridge.msdk.config.dynamic.baseview.video.b bVar2 = this.f41257a;
                if (bVar2 != null && bVar2.h()) {
                    this.f41257a.m();
                }
            } else if (i10 == -1) {
                q0.c("PlayerView", "Audio focus lost");
                this.f41275s = false;
                com.mbridge.msdk.config.dynamic.baseview.video.b bVar3 = this.f41257a;
                if (bVar3 != null && bVar3.h()) {
                    this.f41257a.m();
                }
            } else {
                if (i10 != 1) {
                    return;
                }
                q0.c("PlayerView", "Audio focus gained");
                this.f41275s = true;
                com.mbridge.msdk.config.dynamic.baseview.video.b bVar4 = this.f41257a;
                if (bVar4 != null) {
                    bVar4.a(1.0f, 1.0f);
                    if (!this.f41257a.h()) {
                        this.f41257a.n();
                    }
                }
            }
        } catch (Exception e10) {
            q0.b("PlayerView", "Error handling audio focus change: " + e10.getMessage());
        }
    }

    public boolean playVideo() {
        return playVideo(0);
    }

    private void a() {
        try {
            AudioManager audioManager = this.f41273q;
            if (audioManager == null || !this.f41275s) {
                return;
            }
            int iAbandonAudioFocus = audioManager.abandonAudioFocus(this.f41274r);
            this.f41275s = false;
            q0.c("PlayerView", "Audio focus abandoned, result: " + iAbandonAudioFocus);
        } catch (Exception e10) {
            q0.b("PlayerView", "Error abandoning audio focus: " + e10.getMessage());
        }
    }
}
