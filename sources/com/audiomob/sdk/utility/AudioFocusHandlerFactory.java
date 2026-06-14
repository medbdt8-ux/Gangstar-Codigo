package com.audiomob.sdk.utility;

import android.media.AudioManager;
import android.os.Build;
import com.audiomob.sdk.interfaces.utility.IAudioFocusRequestBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AudioFocusHandlerFactory {

    @NotNull
    public static final AudioFocusHandlerFactory INSTANCE = new AudioFocusHandlerFactory();

    private AudioFocusHandlerFactory() {
    }

    @NotNull
    public final IAudioFocusHandler createHandler(@Nullable AudioManager audioManager, @NotNull IAudioFocusRequestBuilder audioFocusRequestBuilder) {
        Intrinsics.checkNotNullParameter(audioFocusRequestBuilder, "audioFocusRequestBuilder");
        return Build.VERSION.SDK_INT >= 26 ? new OreoAudioFocusHandler(audioManager, audioFocusRequestBuilder) : new PreOreoAudioFocusHandler(audioManager);
    }
}
