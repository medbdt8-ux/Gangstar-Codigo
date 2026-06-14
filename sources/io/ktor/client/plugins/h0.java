package io.ktor.client.plugins;

import io.ktor.client.statement.HttpResponse;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.ktor.client.request.a f68967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f68968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HttpResponse f68969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Throwable f68970d;

    public h0(@NotNull io.ktor.client.request.a request, int i10, @Nullable HttpResponse httpResponse, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f68967a = request;
        this.f68968b = i10;
        this.f68969c = httpResponse;
        this.f68970d = th;
    }

    @Nullable
    public final Throwable getCause() {
        return this.f68970d;
    }

    @NotNull
    public final io.ktor.client.request.a getRequest() {
        return this.f68967a;
    }

    @Nullable
    public final HttpResponse getResponse() {
        return this.f68969c;
    }

    public final int getRetryCount() {
        return this.f68968b;
    }
}
