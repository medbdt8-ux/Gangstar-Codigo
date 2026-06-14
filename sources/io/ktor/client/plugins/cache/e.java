package io.ktor.client.plugins.cache;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequest;
import io.ktor.http.Headers;
import io.ktor.http.HttpMethod;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.Attributes;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import la.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class e implements HttpRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpMethod f68904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Url f68905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Attributes f68906c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final OutgoingContent f68907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Headers f68908f;

    public e(@NotNull u data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f68904a = data.getMethod();
        this.f68905b = data.getUrl();
        this.f68906c = data.getAttributes();
        this.f68907e = data.getBody();
        this.f68908f = data.getHeaders();
    }

    @Override // io.ktor.client.request.HttpRequest
    @NotNull
    public Attributes getAttributes() {
        return this.f68906c;
    }

    @Override // io.ktor.client.request.HttpRequest
    @NotNull
    public HttpClientCall getCall() {
        throw new IllegalStateException("This request has no call");
    }

    @Override // io.ktor.client.request.HttpRequest
    @NotNull
    public OutgoingContent getContent() {
        return this.f68907e;
    }

    @Override // io.ktor.client.request.HttpRequest, kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return HttpRequest.DefaultImpls.getCoroutineContext(this);
    }

    @Override // io.ktor.client.request.HttpRequest, na.c0
    @NotNull
    public Headers getHeaders() {
        return this.f68908f;
    }

    @Override // io.ktor.client.request.HttpRequest
    @NotNull
    public HttpMethod getMethod() {
        return this.f68904a;
    }

    @Override // io.ktor.client.request.HttpRequest
    @NotNull
    public Url getUrl() {
        return this.f68905b;
    }
}
