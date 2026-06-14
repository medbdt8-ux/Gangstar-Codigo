package com.audiomob.sdk.interfaces.utility;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface IAudioFocusRequestBuilder {
    @NotNull
    AudioFocusRequest.Builder setOnAudioFocusChangeListener(@NotNull AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener);
}
