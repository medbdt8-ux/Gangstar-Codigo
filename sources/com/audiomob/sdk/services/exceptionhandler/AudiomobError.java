package com.audiomob.sdk.services.exceptionhandler;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface AudiomobError {
    int getCode();

    @Nullable
    String getMessage();

    @NotNull
    String getTimestamp();

    void setMessage(@Nullable String str);
}
