package com.audiomob.sdk.interfaces.managers;

import android.content.Context;
import androidx.media3.exoplayer.ExoPlayer;
import com.audiomob.sdk.data.models.InternalAudioAd;
import java.util.List;
import oc.a;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface IPlaybackManager {
    @NotNull
    List<l> getOnAdPaused();

    @NotNull
    List<p> getOnAdPlaybackCompleted();

    @NotNull
    List<l> getOnAdPlaybackStarted();

    @NotNull
    List<l> getOnAdReadyToPlay();

    @NotNull
    List<a> getOnAdResume();

    @Nullable
    ExoPlayer getPlayer();

    void muteAd();

    void playAd(@NotNull Context context, @NotNull InternalAudioAd internalAudioAd);

    void setOnAdPaused(@NotNull List<l> list);

    void setOnAdPlaybackCompleted(@NotNull List<p> list);

    void setOnAdPlaybackStarted(@NotNull List<l> list);

    void setOnAdReadyToPlay(@NotNull List<l> list);

    void setOnAdResume(@NotNull List<a> list);

    void setPlayer(@Nullable ExoPlayer exoPlayer);
}
