package com.hyprmx.android.sdk.utility;

import com.hyprmx.android.sdk.annotation.RetainMethodSignature;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface y {
    @RetainMethodSignature
    void startNativeTimer(@NotNull String str, long j10, @NotNull String str2);

    @RetainMethodSignature
    void stopTimer(@NotNull String str);

    @RetainMethodSignature
    void updateTimer(@NotNull String str, long j10);
}
