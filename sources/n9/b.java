package n9;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.Surface;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import l9.d;

/* JADX INFO: loaded from: classes9.dex */
public class b extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t9.a f80037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n9.c f80038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MediaPlayer f80039c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Surface f80040e;

    /* JADX INFO: renamed from: n9.b$b, reason: collision with other inner class name */
    private class C1093b implements MediaPlayer.OnVideoSizeChangedListener {
        private C1093b() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i10, int i11) {
            b.this.setVideoAspectRatio(i10 / i11);
        }
    }

    private class c implements d {
        private c() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            b.this.f80040e = new Surface(surfaceTexture);
            b bVar = b.this;
            bVar.setMediaPlayerSurface(bVar.f80040e);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            if (b.this.f80038b == null) {
                return false;
            }
            b.this.f80038b.a();
            return false;
        }

        @Override // l9.d, android.view.TextureView.SurfaceTextureListener
        public /* bridge */ /* synthetic */ void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            super.onSurfaceTextureSizeChanged(surfaceTexture, i10, i11);
        }

        @Override // l9.d, android.view.TextureView.SurfaceTextureListener
        public /* bridge */ /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            super.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    public b(Context context) {
        super(context);
        t9.a aVar = new t9.a(context);
        this.f80037a = aVar;
        aVar.setSurfaceTextureListener(new c());
        addView(aVar, new FrameLayout.LayoutParams(-1, -1, 17));
    }

    private void d() {
        Surface surface = this.f80040e;
        if (surface != null) {
            surface.release();
        }
        this.f80040e = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMediaPlayerSurface(@Nullable Surface surface) {
        try {
            MediaPlayer mediaPlayer = this.f80039c;
            if (mediaPlayer != null) {
                mediaPlayer.setSurface(surface);
            }
        } catch (Throwable unused) {
        }
    }

    public void setListener(@Nullable n9.c cVar) {
        this.f80038b = cVar;
    }

    public void setMediaPlayer(@Nullable MediaPlayer mediaPlayer) {
        this.f80039c = mediaPlayer;
        if (mediaPlayer != null) {
            setVideoAspectRatio(mediaPlayer.getVideoWidth() / mediaPlayer.getVideoHeight());
            mediaPlayer.setOnVideoSizeChangedListener(new C1093b());
        }
    }

    public void setVideoAspectRatio(float f10) {
        this.f80037a.setVideoAspectRatio(f10);
    }

    public void a() {
        setMediaPlayerSurface(null);
        d();
        this.f80039c = null;
        this.f80037a.setSurfaceTextureListener(null);
    }
}
