package com.audiomob.sdk.services.exceptionhandler;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AudiomobErrorKt {
    @NotNull
    public static final String getTimestamp(@NotNull AudiomobError audiomobError) {
        Intrinsics.checkNotNullParameter(audiomobError, "<this>");
        return String.valueOf(System.currentTimeMillis());
    }
}
