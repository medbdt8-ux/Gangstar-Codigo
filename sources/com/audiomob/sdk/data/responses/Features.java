package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Features {

    @SerializedName("countdown")
    @NotNull
    private final Countdown countdown;

    @SerializedName(CampaignEx.JSON_NATIVE_VIDEO_MUTE)
    @NotNull
    private final Mute mute;

    @SerializedName("playback")
    @NotNull
    private final Playback playback;

    @SerializedName("progressbar")
    @NotNull
    private final ProgressBar progressBar;

    @SerializedName("skip")
    @NotNull
    private final Skip skip;

    public Features(@NotNull ProgressBar progressBar, @NotNull Countdown countdown, @NotNull Skip skip, @NotNull Mute mute, @NotNull Playback playback) {
        Intrinsics.checkNotNullParameter(progressBar, "progressBar");
        Intrinsics.checkNotNullParameter(countdown, "countdown");
        Intrinsics.checkNotNullParameter(skip, "skip");
        Intrinsics.checkNotNullParameter(mute, "mute");
        Intrinsics.checkNotNullParameter(playback, "playback");
        this.progressBar = progressBar;
        this.countdown = countdown;
        this.skip = skip;
        this.mute = mute;
        this.playback = playback;
    }

    public static /* synthetic */ Features copy$default(Features features, ProgressBar progressBar, Countdown countdown, Skip skip, Mute mute, Playback playback, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            progressBar = features.progressBar;
        }
        if ((i10 & 2) != 0) {
            countdown = features.countdown;
        }
        Countdown countdown2 = countdown;
        if ((i10 & 4) != 0) {
            skip = features.skip;
        }
        Skip skip2 = skip;
        if ((i10 & 8) != 0) {
            mute = features.mute;
        }
        Mute mute2 = mute;
        if ((i10 & 16) != 0) {
            playback = features.playback;
        }
        return features.copy(progressBar, countdown2, skip2, mute2, playback);
    }

    @NotNull
    public final ProgressBar component1() {
        return this.progressBar;
    }

    @NotNull
    public final Countdown component2() {
        return this.countdown;
    }

    @NotNull
    public final Skip component3() {
        return this.skip;
    }

    @NotNull
    public final Mute component4() {
        return this.mute;
    }

    @NotNull
    public final Playback component5() {
        return this.playback;
    }

    @NotNull
    public final Features copy(@NotNull ProgressBar progressBar, @NotNull Countdown countdown, @NotNull Skip skip, @NotNull Mute mute, @NotNull Playback playback) {
        Intrinsics.checkNotNullParameter(progressBar, "progressBar");
        Intrinsics.checkNotNullParameter(countdown, "countdown");
        Intrinsics.checkNotNullParameter(skip, "skip");
        Intrinsics.checkNotNullParameter(mute, "mute");
        Intrinsics.checkNotNullParameter(playback, "playback");
        return new Features(progressBar, countdown, skip, mute, playback);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Features)) {
            return false;
        }
        Features features = (Features) obj;
        return Intrinsics.areEqual(this.progressBar, features.progressBar) && Intrinsics.areEqual(this.countdown, features.countdown) && Intrinsics.areEqual(this.skip, features.skip) && Intrinsics.areEqual(this.mute, features.mute) && Intrinsics.areEqual(this.playback, features.playback);
    }

    @NotNull
    public final Countdown getCountdown() {
        return this.countdown;
    }

    @NotNull
    public final Mute getMute() {
        return this.mute;
    }

    @NotNull
    public final Playback getPlayback() {
        return this.playback;
    }

    @NotNull
    public final ProgressBar getProgressBar() {
        return this.progressBar;
    }

    @NotNull
    public final Skip getSkip() {
        return this.skip;
    }

    public int hashCode() {
        return (((((((this.progressBar.hashCode() * 31) + this.countdown.hashCode()) * 31) + this.skip.hashCode()) * 31) + this.mute.hashCode()) * 31) + this.playback.hashCode();
    }

    @NotNull
    public String toString() {
        return "Features(progressBar=" + this.progressBar + ", countdown=" + this.countdown + ", skip=" + this.skip + ", mute=" + this.mute + ", playback=" + this.playback + ')';
    }
}
