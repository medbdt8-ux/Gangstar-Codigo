package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdRequestSettings {

    @SerializedName("background_mode")
    private final boolean backgroundMode;

    public AdRequestSettings(boolean z10) {
        this.backgroundMode = z10;
    }

    public static /* synthetic */ AdRequestSettings copy$default(AdRequestSettings adRequestSettings, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = adRequestSettings.backgroundMode;
        }
        return adRequestSettings.copy(z10);
    }

    public final boolean component1() {
        return this.backgroundMode;
    }

    @NotNull
    public final AdRequestSettings copy(boolean z10) {
        return new AdRequestSettings(z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AdRequestSettings) && this.backgroundMode == ((AdRequestSettings) obj).backgroundMode;
    }

    public final boolean getBackgroundMode() {
        return this.backgroundMode;
    }

    public int hashCode() {
        boolean z10 = this.backgroundMode;
        if (z10) {
            return 1;
        }
        return z10 ? 1 : 0;
    }

    @NotNull
    public String toString() {
        return "AdRequestSettings(backgroundMode=" + this.backgroundMode + ')';
    }
}
