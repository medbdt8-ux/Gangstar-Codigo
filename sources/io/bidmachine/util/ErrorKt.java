package io.bidmachine.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ErrorKt {
    @NotNull
    public static final e toError(@NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return new e(th);
    }
}
