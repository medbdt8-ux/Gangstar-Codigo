package io.odeeo.internal.f1;

/* JADX INFO: loaded from: classes10.dex */
public interface c {
    void attachPlayerEventListener();

    void detachPlayerEventListener();

    long getCurrentPosition();

    long getDuration();

    int getPlayerState();

    float getVolume();

    boolean isMuted();

    boolean isPlaying();

    void pause(boolean z10);

    void play(boolean z10);

    void prepare(float f10);

    void refreshPlayerState();

    void release();

    void setVolume(float f10);

    void stop();
}
