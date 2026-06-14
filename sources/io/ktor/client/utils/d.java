package io.ktor.client.utils;

import io.ktor.client.statement.HttpResponse;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpResponse f69250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f69251b;

    public d(@NotNull HttpResponse response, @NotNull Throwable cause) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.f69250a = response;
        this.f69251b = cause;
    }

    @NotNull
    public final Throwable getCause() {
        return this.f69251b;
    }

    @NotNull
    public final HttpResponse getResponse() {
        return this.f69250a;
    }
}
