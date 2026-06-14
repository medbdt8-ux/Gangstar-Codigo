package com.audiomob.sdk.interfaces.managers;

import com.audiomob.sdk.data.callbacks.AdPlaybackStatus;
import com.audiomob.sdk.data.callbacks.AudiomobAdData;
import com.audiomob.sdk.data.callbacks.AudiomobAdEcpm;
import com.audiomob.sdk.data.callbacks.AudiomobAdSequence;
import com.audiomob.sdk.data.enums.FailureReason;
import com.audiomob.sdk.data.enums.InitializationStatus;
import com.audiomob.sdk.data.enums.PauseAdEnum;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface IAudiomobCallback {
    void onAdClicked(@NotNull String str);

    void onAdDataAvailable(@NotNull AudiomobAdData audiomobAdData);

    void onAdFailed(@NotNull String str, @NotNull FailureReason failureReason);

    void onAdPaid(@NotNull AudiomobAdEcpm audiomobAdEcpm);

    void onAdPlaybackPaused(@NotNull PauseAdEnum pauseAdEnum);

    void onAdPlaybackStatusChanged(@Nullable AudiomobAdSequence audiomobAdSequence, @NotNull AdPlaybackStatus adPlaybackStatus);

    void onSDKInitialized(@NotNull InitializationStatus initializationStatus);
}
