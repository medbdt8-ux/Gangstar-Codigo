package io.ktor.client.call;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.utils.io.ByteChannelCtorKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class d extends HttpClientCall {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f68682i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f68683j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull HttpClient client, @NotNull HttpRequest request, @NotNull HttpResponse response, @NotNull byte[] responseBody) {
        super(client);
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        this.f68682i = responseBody;
        d(new e(this, request));
        e(new SavedHttpResponse(this, responseBody, response));
        UtilsKt.checkContentLength(HttpMessagePropertiesKt.contentLength(response), responseBody.length, request.getMethod());
        this.f68683j = true;
    }

    @Override // io.ktor.client.call.HttpClientCall
    protected boolean a() {
        return this.f68683j;
    }

    @Override // io.ktor.client.call.HttpClientCall
    protected Object b(jc.c cVar) {
        return ByteChannelCtorKt.ByteReadChannel$default(this.f68682i, 0, 0, 6, null);
    }
}
