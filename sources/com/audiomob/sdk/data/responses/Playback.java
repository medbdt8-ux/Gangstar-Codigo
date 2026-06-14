package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Playback {

    @SerializedName("volume_threshold")
    private final float volumeThreshold;

    public Playback(float f10) {
        this.volumeThreshold = f10;
    }

    public static /* synthetic */ Playback copy$default(Playback playback, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = playback.volumeThreshold;
        }
        return playback.copy(f10);
    }

    public final float component1() {
        return this.volumeThreshold;
    }

    @NotNull
    public final Playback copy(float f10) {
        return new Playback(f10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Playback) && Float.compare(this.volumeThreshold, ((Playback) obj).volumeThreshold) == 0;
    }

    public final float getVolumeThreshold() {
        return this.volumeThreshold;
    }

    public int hashCode() {
        return Float.hashCode(this.volumeThreshold);
    }

    @NotNull
    public String toString() {
        return "Playback(volumeThreshold=" + this.volumeThreshold + ')';
    }
}
