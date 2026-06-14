package com.gameloft.android.ANMP.GloftGGHM.PackageUtils;

import android.media.AudioManager;

/* JADX INFO: loaded from: classes5.dex */
class o implements AudioManager.OnAudioFocusChangeListener {
    o() {
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i10) {
        if (i10 == -2) {
            JNIBridge.NativeAudioFocusChanged(false);
        } else if (i10 == -1) {
            JNIBridge.NativeAudioFocusChanged(false);
        } else {
            if (i10 != 1) {
                return;
            }
            JNIBridge.NativeAudioFocusChanged(true);
        }
    }
}
