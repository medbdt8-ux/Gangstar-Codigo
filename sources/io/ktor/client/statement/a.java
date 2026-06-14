package io.ktor.client.statement;

import io.ktor.client.call.HttpClientCall;
import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import la.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends HttpResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpClientCall f69223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext f69224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HttpStatusCode f69225c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HttpProtocolVersion f69226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final GMTDate f69227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final GMTDate f69228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ByteReadChannel f69229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Headers f69230i;

    public a(@NotNull HttpClientCall call, @NotNull x responseData) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(responseData, "responseData");
        this.f69223a = call;
        this.f69224b = responseData.getCallContext();
        this.f69225c = responseData.getStatusCode();
        this.f69226e = responseData.getVersion();
        this.f69227f = responseData.getRequestTime();
        this.f69228g = responseData.getResponseTime();
        Object body = responseData.getBody();
        ByteReadChannel byteReadChannel = body instanceof ByteReadChannel ? (ByteReadChannel) body : null;
        this.f69229h = byteReadChannel == null ? ByteReadChannel.f70023a.getEmpty() : byteReadChannel;
        this.f69230i = responseData.getHeaders();
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public HttpClientCall getCall() {
        return this.f69223a;
    }

    @Override // io.ktor.client.statement.HttpResponse, kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f69224b;
    }

    @Override // io.ktor.client.statement.HttpResponse, na.c0
    @NotNull
    public Headers getHeaders() {
        return this.f69230i;
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public ByteReadChannel getRawContent() {
        return this.f69229h;
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public GMTDate getRequestTime() {
        return this.f69227f;
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public GMTDate getResponseTime() {
        return this.f69228g;
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public HttpStatusCode getStatus() {
        return this.f69225c;
    }

    @Override // io.ktor.client.statement.HttpResponse
    @NotNull
    public HttpProtocolVersion getVersion() {
        return this.f69226e;
    }
}
