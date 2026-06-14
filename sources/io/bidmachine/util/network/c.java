package io.bidmachine.util.network;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f64992a;

    public c(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.f64992a = throwable;
    }

    @NotNull
    public final Throwable getThrowable() {
        return this.f64992a;
    }

    @NotNull
    public String toString() {
        return this.f64992a.toString();
    }
}
