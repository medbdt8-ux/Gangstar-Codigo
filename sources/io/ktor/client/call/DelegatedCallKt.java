package io.ktor.client.call;

import io.ktor.http.Headers;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class DelegatedCallKt {
    @NotNull
    public static final HttpClientCall replaceResponse(@NotNull HttpClientCall httpClientCall, @NotNull Headers headers, @NotNull l content) {
        Intrinsics.checkNotNullParameter(httpClientCall, "<this>");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(content, "content");
        return new a(httpClientCall.getClient(), httpClientCall, content, headers);
    }

    public static /* synthetic */ HttpClientCall replaceResponse$default(HttpClientCall httpClientCall, Headers headers, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            headers = httpClientCall.getResponse().getHeaders();
        }
        return replaceResponse(httpClientCall, headers, lVar);
    }
}
