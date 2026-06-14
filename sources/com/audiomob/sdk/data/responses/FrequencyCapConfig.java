package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class FrequencyCapConfig {

    @SerializedName("duration")
    private final int duration;

    public FrequencyCapConfig(int i10) {
        this.duration = i10;
    }

    public static /* synthetic */ FrequencyCapConfig copy$default(FrequencyCapConfig frequencyCapConfig, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = frequencyCapConfig.duration;
        }
        return frequencyCapConfig.copy(i10);
    }

    public final int component1() {
        return this.duration;
    }

    @NotNull
    public final FrequencyCapConfig copy(int i10) {
        return new FrequencyCapConfig(i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FrequencyCapConfig) && this.duration == ((FrequencyCapConfig) obj).duration;
    }

    public final int getDuration() {
        return this.duration;
    }

    public int hashCode() {
        return Integer.hashCode(this.duration);
    }

    @NotNull
    public String toString() {
        return "FrequencyCapConfig(duration=" + this.duration + ')';
    }
}
