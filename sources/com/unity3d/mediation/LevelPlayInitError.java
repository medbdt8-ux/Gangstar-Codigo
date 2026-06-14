package com.unity3d.mediation;

import com.ironsource.C3489fe;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class LevelPlayInitError {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f53968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f53969b;

    public LevelPlayInitError(int i10, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.f53968a = i10;
        this.f53969b = errorMessage;
    }

    public final int getErrorCode() {
        return this.f53968a;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.f53969b;
    }

    @NotNull
    public String toString() {
        return "LevelPlayError(errorCode=" + this.f53968a + ", errorMessage='" + this.f53969b + "')";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LevelPlayInitError(@NotNull C3489fe sdkError) {
        this(sdkError.c(), sdkError.d());
        Intrinsics.checkNotNullParameter(sdkError, "sdkError");
    }
}
