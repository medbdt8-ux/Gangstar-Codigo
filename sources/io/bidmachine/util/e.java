package io.bidmachine.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64921a;

    public e(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f64921a = message;
    }

    @NotNull
    public final String getMessage() {
        return this.f64921a;
    }

    @NotNull
    public String toString() {
        return this.f64921a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        String message = throwable.getMessage();
        this(message == null ? "Empty throwable" : message);
    }
}
