package com.hyprmx.android.sdk.fullscreen;

import com.hyprmx.android.sdk.annotation.RetainMethodSignature;
import com.hyprmx.android.sdk.core.r0;
import com.hyprmx.android.sdk.core.s0;
import com.hyprmx.android.sdk.core.t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface a extends l0, com.hyprmx.android.sdk.core.a, com.hyprmx.android.sdk.core.c, r0, com.hyprmx.android.sdk.core.i, s0, t0 {
    @Override // com.hyprmx.android.sdk.core.c
    @RetainMethodSignature
    /* synthetic */ void captureImage();

    @RetainMethodSignature
    void closeAdExperience();

    @Override // com.hyprmx.android.sdk.core.a
    @RetainMethodSignature
    /* synthetic */ void createCalendarEvent(@NotNull String str);

    @RetainMethodSignature
    void dismissOfferCancellationDialog();

    @RetainMethodSignature
    void endOMSession();

    @Override // com.hyprmx.android.sdk.core.r0
    @RetainMethodSignature
    /* synthetic */ void hyprMXBrowserClosed();

    @Override // com.hyprmx.android.sdk.fullscreen.l0
    @RetainMethodSignature
    /* bridge */ /* synthetic */ default void loadThankYouPage(@NotNull String str) {
        super.loadThankYouPage(str);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.l0
    @RetainMethodSignature
    /* bridge */ /* synthetic */ default void loadWebTrafficPage(@NotNull String str, int i10, @Nullable String str2) {
        super.loadWebTrafficPage(str, i10, str2);
    }

    @Override // com.hyprmx.android.sdk.core.a
    @RetainMethodSignature
    /* synthetic */ void openOutsideApplication(@NotNull String str);

    @Override // com.hyprmx.android.sdk.core.a
    @RetainMethodSignature
    /* synthetic */ void openShareSheet(@NotNull String str);

    @Override // com.hyprmx.android.sdk.fullscreen.l0
    @RetainMethodSignature
    /* bridge */ /* synthetic */ default void pauseCountDownTimer() {
        super.pauseCountDownTimer();
    }

    @Override // com.hyprmx.android.sdk.core.t0
    @RetainMethodSignature
    /* synthetic */ void permissionRequest(@NotNull String str, int i10);

    @RetainMethodSignature
    void reportPowerState();

    @Override // com.hyprmx.android.sdk.fullscreen.l0
    @RetainMethodSignature
    /* bridge */ /* synthetic */ default void resumeCountDownTimer() {
        super.resumeCountDownTimer();
    }

    @Override // com.hyprmx.android.sdk.fullscreen.l0
    @RetainMethodSignature
    /* synthetic */ void setBackButtonEnabled(boolean z10);

    @RetainMethodSignature
    void setClosable(boolean z10);

    @Override // com.hyprmx.android.sdk.fullscreen.l0
    @RetainMethodSignature
    /* synthetic */ void setForwardButtonEnabled(boolean z10);

    @Override // com.hyprmx.android.sdk.core.s0
    @RetainMethodSignature
    /* synthetic */ void setOrientationProperties(boolean z10, @NotNull String str);

    @RetainMethodSignature
    void showCancelDialog(@NotNull String str, @NotNull String str2, @NotNull String str3);

    @Override // com.hyprmx.android.sdk.core.i
    @RetainMethodSignature
    /* synthetic */ void showDialog(@NotNull String str);

    @RetainMethodSignature
    void showErrorDialog(@NotNull String str);

    @Override // com.hyprmx.android.sdk.fullscreen.l0
    @RetainMethodSignature
    /* bridge */ /* synthetic */ default void showFinishButton() {
        super.showFinishButton();
    }

    @Override // com.hyprmx.android.sdk.core.r0
    @RetainMethodSignature
    /* synthetic */ void showHyprMXBrowser(@NotNull String str);

    @Override // com.hyprmx.android.sdk.fullscreen.l0
    @RetainMethodSignature
    /* bridge */ /* synthetic */ default void showNextButton() {
        super.showNextButton();
    }

    @Override // com.hyprmx.android.sdk.core.r0
    @RetainMethodSignature
    /* synthetic */ void showPlatformBrowser(@NotNull String str);

    @Override // com.hyprmx.android.sdk.core.a
    @RetainMethodSignature
    /* synthetic */ void showToast(int i10);

    @Override // com.hyprmx.android.sdk.fullscreen.l0
    @RetainMethodSignature
    /* bridge */ /* synthetic */ default void showWebTrafficHeader(int i10) {
        super.showWebTrafficHeader(i10);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.l0
    @RetainMethodSignature
    /* bridge */ /* synthetic */ default void skipThankYouPage(boolean z10) {
        super.skipThankYouPage(z10);
    }

    @Override // com.hyprmx.android.sdk.fullscreen.l0
    @RetainMethodSignature
    /* bridge */ /* synthetic */ default void startCountDownTimer(int i10) {
        super.startCountDownTimer(i10);
    }

    @RetainMethodSignature
    void startOMSession(@NotNull String str);

    @Override // com.hyprmx.android.sdk.core.a
    @RetainMethodSignature
    /* synthetic */ void storePicture(@NotNull String str);

    @Override // com.hyprmx.android.sdk.core.s0
    @RetainMethodSignature
    /* synthetic */ void useCustomClose(boolean z10);
}
