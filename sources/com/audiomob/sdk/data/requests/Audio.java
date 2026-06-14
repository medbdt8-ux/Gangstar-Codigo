package com.audiomob.sdk.data.requests;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Audio {

    @SerializedName("headphones_connected")
    private final boolean headphonesConnected;

    @SerializedName(NotificationCompat.GROUP_KEY_SILENT)
    @Nullable
    private final Boolean silent;

    @SerializedName("volume")
    private final float volume;

    public Audio(@Nullable Boolean bool, float f10, boolean z10) {
        this.silent = bool;
        this.volume = f10;
        this.headphonesConnected = z10;
    }

    public static /* synthetic */ Audio copy$default(Audio audio, Boolean bool, float f10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = audio.silent;
        }
        if ((i10 & 2) != 0) {
            f10 = audio.volume;
        }
        if ((i10 & 4) != 0) {
            z10 = audio.headphonesConnected;
        }
        return audio.copy(bool, f10, z10);
    }

    @Nullable
    public final Boolean component1() {
        return this.silent;
    }

    public final float component2() {
        return this.volume;
    }

    public final boolean component3() {
        return this.headphonesConnected;
    }

    @NotNull
    public final Audio copy(@Nullable Boolean bool, float f10, boolean z10) {
        return new Audio(bool, f10, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Audio)) {
            return false;
        }
        Audio audio = (Audio) obj;
        return Intrinsics.areEqual(this.silent, audio.silent) && Float.compare(this.volume, audio.volume) == 0 && this.headphonesConnected == audio.headphonesConnected;
    }

    public final boolean getHeadphonesConnected() {
        return this.headphonesConnected;
    }

    @Nullable
    public final Boolean getSilent() {
        return this.silent;
    }

    public final float getVolume() {
        return this.volume;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        Boolean bool = this.silent;
        int iHashCode = (((bool == null ? 0 : bool.hashCode()) * 31) + Float.hashCode(this.volume)) * 31;
        boolean z10 = this.headphonesConnected;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    @NotNull
    public String toString() {
        return "Audio(silent=" + this.silent + ", volume=" + this.volume + ", headphonesConnected=" + this.headphonesConnected + ')';
    }
}
