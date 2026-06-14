package com.audiomob.sdk.utility;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.g;
import com.audiomob.sdk.interfaces.utility.IAudioFocusRequestBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AudioFocusRequestBuilderWrapper implements IAudioFocusRequestBuilder {
    @Override // com.audiomob.sdk.interfaces.utility.IAudioFocusRequestBuilder
    @RequiresApi(26)
    @NotNull
    public AudioFocusRequest.Builder setOnAudioFocusChangeListener(@NotNull AudioManager.OnAudioFocusChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        AudioFocusRequest.Builder onAudioFocusChangeListener = g.a(2).setOnAudioFocusChangeListener(listener);
        Intrinsics.checkNotNullExpressionValue(onAudioFocusChangeListener, "setOnAudioFocusChangeListener(...)");
        return onAudioFocusChangeListener;
    }
}
