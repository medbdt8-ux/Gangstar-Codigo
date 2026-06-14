package io.ktor.client.call;

import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteChannelCtorKt;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class SavedHttpResponse extends HttpResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f68667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f68668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HttpStatusCode f68669c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HttpProtocolVersion f68670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final GMTDate f68671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final GMTDate f68672g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Headers f68673h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final CoroutineContext f68674i;

    public SavedHttpResponse(@NotNull d call, @NotNull byte[] body, @NotNull HttpResponse origin) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.f68667a = call;
        this.f68668b = body;
        this.f68669c = origin.getStatus();
        this.f68670e = origin.getVersion();
        this.f68671f = origin.getRequestTime();
        this.f68672g = origin.getResponseTime();
        this.f68673h = origin.getHeaders();
        this.f68674i = origin.getCoroutineContext();
    }

    public static /* synthetic */ void getRawContent$annotations() {
    }

    @Override // io.ktor.client.statement.HttpResponse, kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f68674i;
    }

    @Override // io.ktor.client.statement.HttpResponse, na.c0
    @NotNull
    public Headers getHeaders() {
        return this.f68673h;
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public ByteReadChannel getRawContent() {
        return ByteChannelCtorKt.ByteReadChannel$default(this.f68668b, 0, 0, 6, null);
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public GMTDate getRequestTime() {
        return this.f68671f;
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public GMTDate getResponseTime() {
        return this.f68672g;
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public HttpStatusCode getStatus() {
        return this.f68669c;
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public HttpProtocolVersion getVersion() {
        return this.f68670e;
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public d getCall() {
        return this.f68667a;
    }
}
