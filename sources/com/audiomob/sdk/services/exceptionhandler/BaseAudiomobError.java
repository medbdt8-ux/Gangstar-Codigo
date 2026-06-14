package com.audiomob.sdk.services.exceptionhandler;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseAudiomobError extends Exception implements AudiomobError {
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AudiomobError) && getCode() == ((AudiomobError) obj).getCode();
    }

    @Override // com.audiomob.sdk.services.exceptionhandler.AudiomobError
    @NotNull
    public String getTimestamp() {
        return AudiomobErrorKt.getTimestamp(this);
    }

    public int hashCode() {
        return Integer.hashCode(getCode());
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "AudiomobError(code=" + getCode() + ", message=" + getMessage() + ", timestamp=" + getTimestamp() + ')';
    }
}
