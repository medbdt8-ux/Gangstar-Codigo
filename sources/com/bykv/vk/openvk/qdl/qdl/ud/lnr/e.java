package com.bykv.vk.openvk.qdl.qdl.ud.lnr;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.annotation.RequiresApi;
import com.bykv.vk.openvk.qdl.qdl.qdl.lnr;
import com.bykv.vk.openvk.qdl.qdl.ud.qdl.qdl;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
public class e extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MediaPlayer f11576i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a f11577j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private qdl f11578k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Surface f11579l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f11580m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile boolean f11581n;

    private static class a implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f11582a;

        public a(e eVar) {
            this.f11582a = new WeakReference(eVar);
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i10) {
            try {
                e eVar = (e) this.f11582a.get();
                if (eVar != null) {
                    eVar.c(i10);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            try {
                e eVar = (e) this.f11582a.get();
                if (eVar != null) {
                    eVar.a();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
            try {
                e eVar = (e) this.f11582a.get();
                if (eVar != null) {
                    return eVar.e(i10, i11);
                }
                return false;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i10, int i11) {
            try {
                e eVar = (e) this.f11582a.get();
                if (eVar != null) {
                    return eVar.g(i10, i11);
                }
                return false;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            try {
                e eVar = (e) this.f11582a.get();
                if (eVar != null) {
                    eVar.f();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            try {
                e eVar = (e) this.f11582a.get();
                if (eVar != null) {
                    eVar.b();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i10, int i11) {
            try {
                e eVar = (e) this.f11582a.get();
                if (eVar != null) {
                    eVar.d(i10, i11, 1, 1);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public e() {
        MediaPlayer mediaPlayer;
        Object obj = new Object();
        this.f11580m = obj;
        synchronized (obj) {
            mediaPlayer = new MediaPlayer();
            this.f11576i = mediaPlayer;
        }
        j(mediaPlayer);
        try {
            mediaPlayer.setAudioStreamType(3);
        } catch (Throwable unused) {
        }
        this.f11577j = new a(this);
        k();
    }

    private void h() {
        try {
            Surface surface = this.f11579l;
            if (surface != null) {
                surface.release();
                this.f11579l = null;
            }
        } catch (Throwable unused) {
        }
    }

    private void i() {
        qdl qdlVar = this.f11578k;
        if (qdlVar != null) {
            try {
                qdlVar.close();
            } catch (Throwable unused) {
            }
            this.f11578k = null;
        }
    }

    private void j(MediaPlayer mediaPlayer) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.media.MediaTimeProvider");
            Class<?> cls2 = Class.forName("android.media.SubtitleController");
            Class<?> cls3 = Class.forName("android.media.SubtitleController$Anchor");
            Object objNewInstance = cls2.getConstructor(Context.class, cls, Class.forName("android.media.SubtitleController$Listener")).newInstance(lnr.qdl(), null, null);
            Field declaredField = cls2.getDeclaredField("mHandler");
            declaredField.setAccessible(true);
            try {
                declaredField.set(objNewInstance, new Handler());
                declaredField.setAccessible(false);
                mediaPlayer.getClass().getMethod("setSubtitleAnchor", cls2, cls3).invoke(mediaPlayer, objNewInstance, null);
            } catch (Throwable unused) {
                declaredField.setAccessible(false);
            }
        } catch (Throwable unused2) {
        }
    }

    private void k() {
        this.f11576i.setOnPreparedListener(this.f11577j);
        this.f11576i.setOnBufferingUpdateListener(this.f11577j);
        this.f11576i.setOnCompletionListener(this.f11577j);
        this.f11576i.setOnSeekCompleteListener(this.f11577j);
        this.f11576i.setOnVideoSizeChangedListener(this.f11577j);
        this.f11576i.setOnErrorListener(this.f11577j);
        this.f11576i.setOnInfoListener(this.f11577j);
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public int bjy() {
        MediaPlayer mediaPlayer = this.f11576i;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public void exu() throws Throwable {
        try {
            this.f11576i.reset();
        } catch (Throwable unused) {
        }
        i();
        qdl();
        k();
    }

    protected void finalize() throws Throwable {
        super.finalize();
        h();
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public void fs() throws Throwable {
        synchronized (this.f11580m) {
            try {
                if (!this.f11581n) {
                    this.f11576i.release();
                    this.f11581n = true;
                    h();
                    i();
                    qdl();
                    k();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public void jpc() throws Throwable {
        this.f11576i.pause();
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public void lnr(boolean z10) throws Throwable {
        this.f11576i.setLooping(z10);
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public void mml(boolean z10) throws Throwable {
        MediaPlayer mediaPlayer = this.f11576i;
        if (mediaPlayer == null) {
            return;
        }
        if (z10) {
            mediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public void mo() throws Throwable {
        this.f11576i.start();
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public PlaybackParams mzz() throws IllegalStateException {
        return this.f11576i.getPlaybackParams();
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public void qdl(SurfaceHolder surfaceHolder) throws Throwable {
        synchronized (this.f11580m) {
            try {
                if (!this.f11581n && surfaceHolder != null && surfaceHolder.getSurface() != null && this.f11575h) {
                    this.f11576i.setDisplay(surfaceHolder);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public int rdp() {
        MediaPlayer mediaPlayer = this.f11576i;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public long rq() {
        try {
            return this.f11576i.getDuration();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public long to() {
        try {
            return this.f11576i.getCurrentPosition();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public void tvp() {
        MediaPlayer mediaPlayer = this.f11576i;
        if (mediaPlayer != null) {
            mediaPlayer.prepareAsync();
        }
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public void ud(boolean z10) throws Throwable {
        this.f11576i.setScreenOnWhilePlaying(z10);
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public void wd() throws Throwable {
        this.f11576i.stop();
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    @TargetApi(14)
    public void qdl(Surface surface) {
        h();
        this.f11579l = surface;
        this.f11576i.setSurface(surface);
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    @RequiresApi(api = 23)
    public void qdl(k0.b bVar) throws Throwable {
        this.f11576i.setPlaybackParams(this.f11576i.getPlaybackParams().setSpeed(bVar.qdl()));
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public void qdl(String str) throws Throwable {
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (!TextUtils.isEmpty(scheme) && scheme.equalsIgnoreCase("file")) {
            this.f11576i.setDataSource(uri.getPath());
        } else {
            this.f11576i.setDataSource(str);
        }
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public void qdl(FileDescriptor fileDescriptor) throws Throwable {
        this.f11576i.setDataSource(fileDescriptor);
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    @RequiresApi(api = 23)
    public synchronized void qdl(com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr lnrVar) {
        this.f11578k = qdl.qdl(lnr.qdl(), lnrVar);
        com.bykv.vk.openvk.qdl.qdl.ud.qdl.ud.lnr.qdl(lnrVar);
        this.f11576i.setDataSource(this.f11578k);
    }

    @Override // com.bykv.vk.openvk.qdl.qdl.ud.lnr.c, com.bykv.vk.openvk.qdl.qdl.ud.lnr.a
    public void qdl(long j10, int i10) throws Throwable {
        if (Build.VERSION.SDK_INT < 26) {
            this.f11576i.seekTo((int) j10);
            return;
        }
        if (i10 == 0) {
            this.f11576i.seekTo((int) j10, 0);
            return;
        }
        if (i10 == 1) {
            this.f11576i.seekTo((int) j10, 1);
            return;
        }
        if (i10 == 2) {
            this.f11576i.seekTo((int) j10, 2);
        } else if (i10 == 3) {
            this.f11576i.seekTo((int) j10, 3);
        } else {
            this.f11576i.seekTo((int) j10);
        }
    }
}
