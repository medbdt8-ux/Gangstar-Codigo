package io.ktor.client.plugins;

import io.ktor.client.statement.HttpResponse;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.ktor.client.request.a f68964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpResponse f68965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Throwable f68966c;

    public g0(@NotNull io.ktor.client.request.a request, @Nullable HttpResponse httpResponse, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f68964a = request;
        this.f68965b = httpResponse;
        this.f68966c = th;
    }

    @Nullable
    public final Throwable getCause() {
        return this.f68966c;
    }

    @NotNull
    public final io.ktor.client.request.a getRequest() {
        return this.f68964a;
    }

    @Nullable
    public final HttpResponse getResponse() {
        return this.f68965b;
    }
}
