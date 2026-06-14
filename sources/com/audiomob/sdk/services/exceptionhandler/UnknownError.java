package com.audiomob.sdk.services.exceptionhandler;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class UnknownError extends BaseAudiomobError {
    private final int code;

    @Nullable
    private String message;

    /* JADX WARN: Multi-variable type inference failed */
    public UnknownError() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ UnknownError copy$default(UnknownError unknownError, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = unknownError.code;
        }
        if ((i11 & 2) != 0) {
            str = unknownError.message;
        }
        return unknownError.copy(i10, str);
    }

    public final int component1() {
        return this.code;
    }

    @Nullable
    public final String component2() {
        return this.message;
    }

    @NotNull
    public final UnknownError copy(int i10, @Nullable String str) {
        return new UnknownError(i10, str);
    }

    @Override // com.audiomob.sdk.services.exceptionhandler.BaseAudiomobError
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnknownError)) {
            return false;
        }
        UnknownError unknownError = (UnknownError) obj;
        return this.code == unknownError.code && Intrinsics.areEqual(this.message, unknownError.message);
    }

    @Override // com.audiomob.sdk.services.exceptionhandler.AudiomobError
    public int getCode() {
        return this.code;
    }

    @Override // java.lang.Throwable, com.audiomob.sdk.services.exceptionhandler.AudiomobError
    @Nullable
    public String getMessage() {
        return this.message;
    }

    @Override // com.audiomob.sdk.services.exceptionhandler.BaseAudiomobError
    public int hashCode() {
        int iHashCode = Integer.hashCode(this.code) * 31;
        String str = this.message;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @Override // com.audiomob.sdk.services.exceptionhandler.AudiomobError
    public void setMessage(@Nullable String str) {
        this.message = str;
    }

    @Override // com.audiomob.sdk.services.exceptionhandler.BaseAudiomobError, java.lang.Throwable
    @NotNull
    public String toString() {
        return "UnknownError(code=" + this.code + ", message=" + this.message + ')';
    }

    public /* synthetic */ UnknownError(int i10, String str, int i11, l lVar) {
        this((i11 & 1) != 0 ? 600 : i10, (i11 & 2) != 0 ? null : str);
    }

    public UnknownError(int i10, @Nullable String str) {
        this.code = i10;
        this.message = str;
    }
}
