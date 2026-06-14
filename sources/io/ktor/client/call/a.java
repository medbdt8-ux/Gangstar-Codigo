package io.ktor.client.call;

import io.ktor.client.HttpClient;
import io.ktor.http.Headers;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends HttpClientCall {
    public /* synthetic */ a(HttpClient httpClient, HttpClientCall httpClientCall, l lVar, Headers headers, int i10, kotlin.jvm.internal.l lVar2) {
        this(httpClient, httpClientCall, lVar, (i10 & 8) != 0 ? httpClientCall.getResponse().getHeaders() : headers);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull HttpClient client, @NotNull HttpClientCall originCall, @NotNull l responseContent, @NotNull Headers responseHeaders) {
        super(client);
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(originCall, "originCall");
        Intrinsics.checkNotNullParameter(responseContent, "responseContent");
        Intrinsics.checkNotNullParameter(responseHeaders, "responseHeaders");
        d(new b(this, originCall.getRequest()));
        e(new c(this, originCall.getResponse(), responseContent, responseHeaders));
    }
}
