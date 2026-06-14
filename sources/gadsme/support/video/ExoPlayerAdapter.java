package gadsme.support.video;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.TextureView;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.VideoSize;
import androidx.media3.exoplayer.ExoPlayer;
import gadsme.support.video.VideoPlayer;

/* JADX INFO: loaded from: classes8.dex */
public class ExoPlayerAdapter implements VideoPlayer {
    private VideoPlayer.CompletionListener mCompletionListener;
    private Context mContext;
    private VideoPlayer.ErrorListener mErrorListener;
    private ExoPlayer mExoPlayer;
    private boolean mIsLooping = false;
    private Handler mHandler = new Handler(Looper.getMainLooper());

    public ExoPlayerAdapter(Context context) {
        this.mContext = context.getApplicationContext();
        ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(this.mContext).build();
        this.mExoPlayer = exoPlayerBuild;
        exoPlayerBuild.addListener(new Player.Listener() { // from class: gadsme.support.video.ExoPlayerAdapter.1
            @Override // androidx.media3.common.Player.Listener
            public void onPlaybackStateChanged(int i10) {
                if (i10 != 4 || ExoPlayerAdapter.this.mCompletionListener == null) {
                    return;
                }
                ExoPlayerAdapter.this.mCompletionListener.onCompletion();
            }

            @Override // androidx.media3.common.Player.Listener
            public void onPlayerError(PlaybackException playbackException) {
                String str = "ExoPlayer error: " + playbackException.getMessage();
                int i10 = playbackException.errorCode;
                int i11 = (i10 == 2001 || i10 == 2002) ? 1 : 2;
                if (ExoPlayerAdapter.this.mErrorListener != null) {
                    ExoPlayerAdapter.this.mErrorListener.onError(str, i11);
                }
            }
        });
    }

    @Override // gadsme.support.video.VideoPlayer
    public int getCurrentPosition() {
        ExoPlayer exoPlayer = this.mExoPlayer;
        if (exoPlayer != null) {
            return (int) exoPlayer.getCurrentPosition();
        }
        return 0;
    }

    @Override // gadsme.support.video.VideoPlayer
    public int getDuration() {
        ExoPlayer exoPlayer = this.mExoPlayer;
        if (exoPlayer == null) {
            return 0;
        }
        long duration = exoPlayer.getDuration();
        if (duration > 0) {
            return (int) duration;
        }
        return 0;
    }

    @Override // gadsme.support.video.VideoPlayer
    public int getVideoHeight() {
        VideoSize videoSize;
        ExoPlayer exoPlayer = this.mExoPlayer;
        if (exoPlayer == null || (videoSize = exoPlayer.getVideoSize()) == null) {
            return 0;
        }
        return videoSize.height;
    }

    @Override // gadsme.support.video.VideoPlayer
    public int getVideoWidth() {
        VideoSize videoSize;
        ExoPlayer exoPlayer = this.mExoPlayer;
        if (exoPlayer == null || (videoSize = exoPlayer.getVideoSize()) == null) {
            return 0;
        }
        return videoSize.width;
    }

    public boolean isLooping() {
        return this.mIsLooping;
    }

    @Override // gadsme.support.video.VideoPlayer
    public boolean isPlaying() {
        ExoPlayer exoPlayer = this.mExoPlayer;
        return exoPlayer != null && exoPlayer.isPlaying();
    }

    @Override // gadsme.support.video.VideoPlayer
    public void pause() {
        ExoPlayer exoPlayer = this.mExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.pause();
        }
    }

    @Override // gadsme.support.video.VideoPlayer
    public void play() {
        ExoPlayer exoPlayer = this.mExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.play();
        }
    }

    @Override // gadsme.support.video.VideoPlayer
    public void prepareAsync(final VideoPlayer.PrepareListener prepareListener) {
        ExoPlayer exoPlayer = this.mExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.addListener(new Player.Listener() { // from class: gadsme.support.video.ExoPlayerAdapter.2
                private boolean mNotified = false;

                @Override // androidx.media3.common.Player.Listener
                public void onPlaybackStateChanged(int i10) {
                    if (!this.mNotified && i10 == 3) {
                        this.mNotified = true;
                        ExoPlayerAdapter.this.mExoPlayer.removeListener(this);
                        VideoPlayer.PrepareListener prepareListener2 = prepareListener;
                        if (prepareListener2 != null) {
                            prepareListener2.onPrepared();
                        }
                    }
                }

                @Override // androidx.media3.common.Player.Listener
                public void onPlayerError(PlaybackException playbackException) {
                    if (this.mNotified) {
                        return;
                    }
                    int i10 = 1;
                    this.mNotified = true;
                    ExoPlayerAdapter.this.mExoPlayer.removeListener(this);
                    int i11 = playbackException.errorCode;
                    if (i11 != 2001 && i11 != 2002) {
                        i10 = 2;
                    }
                    VideoPlayer.PrepareListener prepareListener2 = prepareListener;
                    if (prepareListener2 != null) {
                        prepareListener2.onError("ExoPlayer prepare error: " + playbackException.getMessage(), i10);
                    }
                }
            });
            this.mExoPlayer.prepare();
        } else if (prepareListener != null) {
            prepareListener.onError("ExoPlayer not initialized", 2);
        }
    }

    @Override // gadsme.support.video.VideoPlayer
    public void release() {
        ExoPlayer exoPlayer = this.mExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.release();
            this.mExoPlayer = null;
        }
    }

    @Override // gadsme.support.video.VideoPlayer
    public void reset() {
        ExoPlayer exoPlayer = this.mExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.stop();
            this.mExoPlayer.clearMediaItems();
        }
    }

    @Override // gadsme.support.video.VideoPlayer
    public void setDataSource(String str) {
        this.mExoPlayer.setMediaItem(MediaItem.fromUri(Uri.parse(str)));
    }

    @Override // gadsme.support.video.VideoPlayer
    public void setLooping(boolean z10) {
        this.mIsLooping = z10;
        ExoPlayer exoPlayer = this.mExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.setRepeatMode(z10 ? 1 : 0);
        }
    }

    @Override // gadsme.support.video.VideoPlayer
    public void setOnCompletionListener(VideoPlayer.CompletionListener completionListener) {
        this.mCompletionListener = completionListener;
    }

    @Override // gadsme.support.video.VideoPlayer
    public void setOnErrorListener(VideoPlayer.ErrorListener errorListener) {
        this.mErrorListener = errorListener;
    }

    @Override // gadsme.support.video.VideoPlayer
    public void setSurface(Surface surface) {
        ExoPlayer exoPlayer = this.mExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.setVideoSurface(surface);
        }
    }

    @Override // gadsme.support.video.VideoPlayer
    public void setTextureView(TextureView textureView) {
        ExoPlayer exoPlayer = this.mExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.setVideoTextureView(textureView);
        }
    }

    @Override // gadsme.support.video.VideoPlayer
    public void setVolume(float f10, float f11) {
        ExoPlayer exoPlayer = this.mExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.setVolume((f10 + f11) / 2.0f);
        }
    }

    @Override // gadsme.support.video.VideoPlayer
    public void stop() {
        ExoPlayer exoPlayer = this.mExoPlayer;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
    }
}
