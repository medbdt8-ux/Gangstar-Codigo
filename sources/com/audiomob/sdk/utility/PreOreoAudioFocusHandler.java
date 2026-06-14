package com.audiomob.sdk.utility;

import android.media.AudioManager;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class PreOreoAudioFocusHandler implements IAudioFocusHandler {

    @Nullable
    private final AudioManager audioManager;

    public PreOreoAudioFocusHandler(@Nullable AudioManager audioManager) {
        this.audioManager = audioManager;
    }

    @Override // com.audiomob.sdk.utility.IAudioFocusHandler
    public int abandonAudioFocus(@Nullable AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        AudioManager audioManager = this.audioManager;
        if (audioManager == null || onAudioFocusChangeListener == null) {
            return 0;
        }
        return audioManager.abandonAudioFocus(onAudioFocusChangeListener);
    }

    @Override // com.audiomob.sdk.utility.IAudioFocusHandler
    public int requestAudioFocus(@Nullable AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, int i10, int i11) {
        AudioManager audioManager = this.audioManager;
        if (audioManager == null || onAudioFocusChangeListener == null) {
            return 0;
        }
        return audioManager.requestAudioFocus(onAudioFocusChangeListener, i10, i11);
    }
}
