package com.audiomob.sdk.data.requests;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class EventDevice {

    @SerializedName(NotificationCompat.GROUP_KEY_SILENT)
    private boolean silent;

    @SerializedName("volume")
    private float volume;

    public EventDevice(boolean z10, float f10) {
        this.silent = z10;
        this.volume = f10;
    }

    public static /* synthetic */ EventDevice copy$default(EventDevice eventDevice, boolean z10, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = eventDevice.silent;
        }
        if ((i10 & 2) != 0) {
            f10 = eventDevice.volume;
        }
        return eventDevice.copy(z10, f10);
    }

    public final boolean component1() {
        return this.silent;
    }

    public final float component2() {
        return this.volume;
    }

    @NotNull
    public final EventDevice copy(boolean z10, float f10) {
        return new EventDevice(z10, f10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventDevice)) {
            return false;
        }
        EventDevice eventDevice = (EventDevice) obj;
        return this.silent == eventDevice.silent && Float.compare(this.volume, eventDevice.volume) == 0;
    }

    public final boolean getSilent() {
        return this.silent;
    }

    public final float getVolume() {
        return this.volume;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z10 = this.silent;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        return (r02 * 31) + Float.hashCode(this.volume);
    }

    public final void setSilent(boolean z10) {
        this.silent = z10;
    }

    public final void setVolume(float f10) {
        this.volume = f10;
    }

    @NotNull
    public String toString() {
        return "EventDevice(silent=" + this.silent + ", volume=" + this.volume + ')';
    }
}
