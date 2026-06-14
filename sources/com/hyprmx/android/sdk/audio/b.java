package com.hyprmx.android.sdk.audio;

import com.hyprmx.android.sdk.annotation.RetainMethodSignature;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface b {
    @RetainMethodSignature
    @NotNull
    String getAudioCategory();

    @RetainMethodSignature
    boolean getIsMuted();

    @RetainMethodSignature
    double getVolume();

    @RetainMethodSignature
    void setActive(boolean z10, long j10);

    @RetainMethodSignature
    @Nullable
    String startAudioSession();
}
