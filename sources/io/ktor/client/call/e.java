package io.ktor.client.call;

import io.ktor.client.request.HttpRequest;
import io.ktor.http.Headers;
import io.ktor.http.HttpMethod;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.Attributes;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements HttpRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ HttpRequest f68684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f68685b;

    public e(@NotNull d call, @NotNull HttpRequest origin) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.f68684a = origin;
        this.f68685b = call;
    }

    @Override // io.ktor.client.request.HttpRequest
    @NotNull
    public Attributes getAttributes() {
        return this.f68684a.getAttributes();
    }

    @Override // io.ktor.client.request.HttpRequest
    @NotNull
    public OutgoingContent getContent() {
        return this.f68684a.getContent();
    }

    @Override // io.ktor.client.request.HttpRequest, kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f68684a.getCoroutineContext();
    }

    @Override // io.ktor.client.request.HttpRequest, na.c0
    @NotNull
    public Headers getHeaders() {
        return this.f68684a.getHeaders();
    }

    @Override // io.ktor.client.request.HttpRequest
    @NotNull
    public HttpMethod getMethod() {
        return this.f68684a.getMethod();
    }

    @Override // io.ktor.client.request.HttpRequest
    @NotNull
    public Url getUrl() {
        return this.f68684a.getUrl();
    }

    @Override // io.ktor.client.request.HttpRequest
    @NotNull
    public d getCall() {
        return this.f68685b;
    }
}
