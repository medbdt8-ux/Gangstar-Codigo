package io.ktor.client.call;

import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class c extends HttpResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpClientCall f68677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpResponse f68678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f68679c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Headers f68680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CoroutineContext f68681f;

    public /* synthetic */ c(HttpClientCall httpClientCall, HttpResponse httpResponse, l lVar, Headers headers, int i10, kotlin.jvm.internal.l lVar2) {
        this(httpClientCall, httpResponse, lVar, (i10 & 8) != 0 ? httpResponse.getHeaders() : headers);
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public HttpClientCall getCall() {
        return this.f68677a;
    }

    @Override // io.ktor.client.statement.HttpResponse, kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f68681f;
    }

    @Override // io.ktor.client.statement.HttpResponse, na.c0
    @NotNull
    public Headers getHeaders() {
        return this.f68680e;
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public ByteReadChannel getRawContent() {
        return (ByteReadChannel) this.f68679c.invoke(this.f68678b);
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public GMTDate getRequestTime() {
        return this.f68678b.getRequestTime();
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public GMTDate getResponseTime() {
        return this.f68678b.getResponseTime();
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public HttpStatusCode getStatus() {
        return this.f68678b.getStatus();
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public HttpProtocolVersion getVersion() {
        return this.f68678b.getVersion();
    }

    public c(@NotNull HttpClientCall call, @NotNull HttpResponse origin, @NotNull l content, @NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f68677a = call;
        this.f68678b = origin;
        this.f68679c = content;
        this.f68680e = headers;
        this.f68681f = origin.getCoroutineContext();
    }
}
