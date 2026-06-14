package gadsme.support.video;

import android.view.Surface;
import android.view.TextureView;

/* JADX INFO: loaded from: classes8.dex */
public interface VideoPlayer {
    public static final int GADSME_DECODING_ERROR = 2;
    public static final int GADSME_NETWORK_ERROR = 1;

    public interface CompletionListener {
        void onCompletion();
    }

    public interface ErrorListener {
        void onError(String str, int i10);
    }

    public interface PrepareListener {
        void onError(String str, int i10);

        void onPrepared();
    }

    int getCurrentPosition();

    int getDuration();

    int getVideoHeight();

    int getVideoWidth();

    boolean isPlaying();

    void pause();

    void play();

    void prepareAsync(PrepareListener prepareListener);

    void release();

    void reset();

    void setDataSource(String str);

    void setLooping(boolean z10);

    void setOnCompletionListener(CompletionListener completionListener);

    void setOnErrorListener(ErrorListener errorListener);

    void setSurface(Surface surface);

    void setTextureView(TextureView textureView);

    void setVolume(float f10, float f11);

    void stop();
}
