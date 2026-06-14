package gadsme.support.video;

import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.Surface;
import android.view.TextureView;
import gadsme.support.video.VideoPlayer;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class MediaPlayerAdapter implements VideoPlayer {
    private VideoPlayer.CompletionListener mCompletionListener;
    private VideoPlayer.ErrorListener mErrorListener;
    private Surface mSurface;
    private SurfaceTexture mSurfaceTexture;
    private TextureView mTextureView;
    private boolean mSurfaceAssigned = false;
    private MediaPlayer mMediaPlayer = new MediaPlayer();

    @Override // gadsme.support.video.VideoPlayer
    public int getCurrentPosition() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            return mediaPlayer.getCurrentPosition();
        }
        return 0;
    }

    @Override // gadsme.support.video.VideoPlayer
    public int getDuration() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            return mediaPlayer.getDuration();
        }
        return 0;
    }

    @Override // gadsme.support.video.VideoPlayer
    public int getVideoHeight() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // gadsme.support.video.VideoPlayer
    public int getVideoWidth() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    public boolean isLooping() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        return mediaPlayer != null && mediaPlayer.isLooping();
    }

    @Override // gadsme.support.video.VideoPlayer
    public boolean isPlaying() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        return mediaPlayer != null && mediaPlayer.isPlaying();
    }

    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture) {
        this.mSurfaceTexture = surfaceTexture;
        if (this.mSurface == null) {
            this.mSurface = new Surface(surfaceTexture);
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null || this.mSurfaceAssigned) {
            return;
        }
        mediaPlayer.setSurface(this.mSurface);
        this.mSurfaceAssigned = true;
    }

    @Override // gadsme.support.video.VideoPlayer
    public void pause() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            return;
        }
        this.mMediaPlayer.pause();
    }

    @Override // gadsme.support.video.VideoPlayer
    public void play() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null || mediaPlayer.isPlaying()) {
            return;
        }
        this.mMediaPlayer.start();
    }

    @Override // gadsme.support.video.VideoPlayer
    public void prepareAsync(final VideoPlayer.PrepareListener prepareListener) {
        this.mMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: gadsme.support.video.MediaPlayerAdapter.1
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                VideoPlayer.PrepareListener prepareListener2 = prepareListener;
                if (prepareListener2 != null) {
                    prepareListener2.onPrepared();
                }
            }
        });
        this.mMediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: gadsme.support.video.MediaPlayerAdapter.2
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
                int i12 = i10 == 100 ? 1 : 2;
                String str = "MediaPlayer error: " + i10 + " / " + i11;
                VideoPlayer.PrepareListener prepareListener2 = prepareListener;
                if (prepareListener2 != null) {
                    prepareListener2.onError(str, i12);
                }
                if (MediaPlayerAdapter.this.mErrorListener != null) {
                    MediaPlayerAdapter.this.mErrorListener.onError(str, i12);
                }
                return true;
            }
        });
        this.mMediaPlayer.prepareAsync();
    }

    @Override // gadsme.support.video.VideoPlayer
    public void release() {
        Surface surface = this.mSurface;
        if (surface != null) {
            surface.release();
            this.mSurface = null;
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setSurface(null);
            this.mMediaPlayer.release();
            this.mMediaPlayer = null;
        }
        this.mSurfaceAssigned = false;
    }

    @Override // gadsme.support.video.VideoPlayer
    public void reset() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                this.mMediaPlayer.stop();
            }
            this.mMediaPlayer.reset();
            this.mSurfaceAssigned = false;
            Surface surface = this.mSurface;
            if (surface != null) {
                this.mMediaPlayer.setSurface(surface);
                this.mSurfaceAssigned = true;
            }
        }
    }

    @Override // gadsme.support.video.VideoPlayer
    public void setDataSource(String str) throws IOException {
        this.mMediaPlayer.setDataSource(str);
    }

    @Override // gadsme.support.video.VideoPlayer
    public void setLooping(boolean z10) {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(z10);
        }
    }

    @Override // gadsme.support.video.VideoPlayer
    public void setOnCompletionListener(final VideoPlayer.CompletionListener completionListener) {
        this.mCompletionListener = completionListener;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: gadsme.support.video.MediaPlayerAdapter.3
                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mediaPlayer2) {
                    VideoPlayer.CompletionListener completionListener2 = completionListener;
                    if (completionListener2 != null) {
                        completionListener2.onCompletion();
                    }
                }
            });
        }
    }

    @Override // gadsme.support.video.VideoPlayer
    public void setOnErrorListener(VideoPlayer.ErrorListener errorListener) {
        this.mErrorListener = errorListener;
    }

    @Override // gadsme.support.video.VideoPlayer
    public void setSurface(Surface surface) {
        this.mSurface = surface;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null || surface == null) {
            return;
        }
        mediaPlayer.setSurface(surface);
        this.mSurfaceAssigned = true;
    }

    @Override // gadsme.support.video.VideoPlayer
    public void setTextureView(TextureView textureView) {
        this.mTextureView = textureView;
        SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
        if (surfaceTexture != null) {
            this.mSurfaceTexture = surfaceTexture;
            Surface surface = new Surface(surfaceTexture);
            this.mSurface = surface;
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer == null || this.mSurfaceAssigned) {
                return;
            }
            mediaPlayer.setSurface(surface);
            this.mSurfaceAssigned = true;
        }
    }

    @Override // gadsme.support.video.VideoPlayer
    public void setVolume(float f10, float f11) {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f10, f11);
        }
    }

    @Override // gadsme.support.video.VideoPlayer
    public void stop() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }
}
