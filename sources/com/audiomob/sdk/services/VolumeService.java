package com.audiomob.sdk.services;

import android.media.AudioManager;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class VolumeService {

    @NotNull
    private final IAMDebug amDebug;

    @NotNull
    private final AudioManager audioManager;
    private float currentVolume;
    private final int maxVolume;

    public VolumeService(@NotNull AudioManager audioManager, @NotNull IAMDebug amDebug) {
        Intrinsics.checkNotNullParameter(audioManager, "audioManager");
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        this.audioManager = audioManager;
        this.amDebug = amDebug;
        this.maxVolume = audioManager.getStreamMaxVolume(3);
    }

    public final float getCurrentVolume() {
        float streamVolume = this.audioManager.getStreamVolume(3);
        int i10 = this.maxVolume;
        if (i10 > 0) {
            return streamVolume / i10;
        }
        return 0.0f;
    }

    public final void setMinVolume(float f10) {
        try {
            this.audioManager.setStreamVolume(3, (int) Math.ceil(f10 * this.maxVolume), 0);
        } catch (Exception unused) {
            this.amDebug.log("An error occurred while setting min device volume.");
        }
    }
}
