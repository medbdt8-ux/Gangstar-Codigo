package io.bidmachine.rendering.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ErrorKt {
    @NotNull
    public static final Error toError(@NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return Error.f64553b.create(th);
    }
}
