package com.hyprmx.android.sdk.initialization;

import com.hyprmx.android.sdk.annotation.RetainMethodSignature;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface e {
    @RetainMethodSignature
    void initializationFailed(@NotNull String str);

    @RetainMethodSignature
    void initializationSuccessWithPlacements(@NotNull String str, int i10);

    @RetainMethodSignature
    void initializeOMSDK(@NotNull String str, @NotNull String str2, @NotNull String str3);

    @RetainMethodSignature
    void setEnableAllLogs(boolean z10);

    @RetainMethodSignature
    void setSharingEndpoint(@NotNull String str);

    @RetainMethodSignature
    void updateJavascript(@NotNull String str, int i10, int i11);
}
