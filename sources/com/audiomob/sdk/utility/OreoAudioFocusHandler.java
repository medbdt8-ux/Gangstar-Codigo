package com.audiomob.sdk.utility;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import androidx.annotation.RequiresApi;
import com.audiomob.sdk.interfaces.utility.IAudioFocusRequestBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(26)
public final class OreoAudioFocusHandler implements IAudioFocusHandler {

    @Nullable
    private AudioFocusRequest audioFocusRequest;

    @NotNull
    private final IAudioFocusRequestBuilder audioFocusRequestBuilder;

    @Nullable
    private final AudioManager audioManager;

    public OreoAudioFocusHandler(@Nullable AudioManager audioManager, @NotNull IAudioFocusRequestBuilder audioFocusRequestBuilder) {
        Intrinsics.checkNotNullParameter(audioFocusRequestBuilder, "audioFocusRequestBuilder");
        this.audioManager = audioManager;
        this.audioFocusRequestBuilder = audioFocusRequestBuilder;
    }

    @Override // com.audiomob.sdk.utility.IAudioFocusHandler
    public int abandonAudioFocus(@Nullable AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        AudioFocusRequest audioFocusRequest;
        AudioManager audioManager = this.audioManager;
        if (audioManager == null || (audioFocusRequest = this.audioFocusRequest) == null || audioFocusRequest == null) {
            return 0;
        }
        try {
            return audioManager.abandonAudioFocusRequest(audioFocusRequest);
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // com.audiomob.sdk.utility.IAudioFocusHandler
    public int requestAudioFocus(@Nullable AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, int i10, int i11) {
        if (this.audioManager != null && onAudioFocusChangeListener != null) {
            try {
                if (this.audioFocusRequest == null) {
                    this.audioFocusRequest = this.audioFocusRequestBuilder.setOnAudioFocusChangeListener(onAudioFocusChangeListener).build();
                }
                AudioManager audioManager = this.audioManager;
                AudioFocusRequest audioFocusRequest = this.audioFocusRequest;
                if (audioFocusRequest == null) {
                    return 0;
                }
                return audioManager.requestAudioFocus(audioFocusRequest);
            } catch (Exception unused) {
            }
        }
        return 0;
    }
}
