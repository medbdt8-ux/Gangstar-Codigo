package com.audiomob.sdk.utility;

import android.media.AudioManager;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface IAudioFocusHandler {

    public static final class DefaultImpls {
        public static /* synthetic */ int requestAudioFocus$default(IAudioFocusHandler iAudioFocusHandler, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, int i10, int i11, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestAudioFocus");
            }
            if ((i12 & 2) != 0) {
                i10 = 3;
            }
            if ((i12 & 4) != 0) {
                i11 = 2;
            }
            return iAudioFocusHandler.requestAudioFocus(onAudioFocusChangeListener, i10, i11);
        }
    }

    int abandonAudioFocus(@Nullable AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener);

    int requestAudioFocus(@Nullable AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, int i10, int i11);
}
