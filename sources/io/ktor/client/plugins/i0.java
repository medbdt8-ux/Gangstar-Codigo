package io.ktor.client.plugins;

import io.ktor.client.statement.HttpResponse;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.ktor.client.request.a f68971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpResponse f68972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Throwable f68973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f68974d;

    public i0(@NotNull io.ktor.client.request.a request, @Nullable HttpResponse httpResponse, @Nullable Throwable th, int i10) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f68971a = request;
        this.f68972b = httpResponse;
        this.f68973c = th;
        this.f68974d = i10;
    }

    @Nullable
    public final Throwable getCause() {
        return this.f68973c;
    }

    @NotNull
    public final io.ktor.client.request.a getRequest() {
        return this.f68971a;
    }

    @Nullable
    public final HttpResponse getResponse() {
        return this.f68972b;
    }

    public final int getRetryCount() {
        return this.f68974d;
    }
}
