package com.hyprmx.android.sdk.fullscreen;

import com.hyprmx.android.sdk.annotation.RetainMethodSignature;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface l0 {
    @RetainMethodSignature
    default void loadThankYouPage(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @RetainMethodSignature
    default void loadWebTrafficPage(@NotNull String url, int i10, @Nullable String str) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @RetainMethodSignature
    default void pauseCountDownTimer() {
    }

    @RetainMethodSignature
    default void resumeCountDownTimer() {
    }

    @RetainMethodSignature
    void setBackButtonEnabled(boolean z10);

    @RetainMethodSignature
    void setForwardButtonEnabled(boolean z10);

    @RetainMethodSignature
    default void showFinishButton() {
    }

    @RetainMethodSignature
    default void showNextButton() {
    }

    @RetainMethodSignature
    default void showWebTrafficHeader(int i10) {
    }

    @RetainMethodSignature
    default void skipThankYouPage(boolean z10) {
    }

    @RetainMethodSignature
    default void startCountDownTimer(int i10) {
    }
}
