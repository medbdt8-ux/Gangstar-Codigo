package io.ktor.client.plugins.observer;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class DelegatedCallKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel d(ByteReadChannel byteReadChannel, HttpResponse replaceResponse) {
        Intrinsics.checkNotNullParameter(replaceResponse, "$this$replaceResponse");
        return byteReadChannel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel e(ByteReadChannel byteReadChannel, HttpResponse replaceResponse) {
        Intrinsics.checkNotNullParameter(replaceResponse, "$this$replaceResponse");
        return byteReadChannel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel f(oc.a aVar, HttpResponse replaceResponse) {
        Intrinsics.checkNotNullParameter(replaceResponse, "$this$replaceResponse");
        return (ByteReadChannel) aVar.invoke();
    }

    @NotNull
    public static final HttpClientCall wrap(@NotNull HttpClientCall httpClientCall, @NotNull final ByteReadChannel content, @NotNull Headers headers) {
        Intrinsics.checkNotNullParameter(httpClientCall, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return io.ktor.client.call.DelegatedCallKt.replaceResponse(httpClientCall, headers, new l() { // from class: io.ktor.client.plugins.observer.c
            @Override // oc.l
            public final Object invoke(Object obj) {
                return DelegatedCallKt.d(content, (HttpResponse) obj);
            }
        });
    }

    @NotNull
    public static final HttpClientCall wrapWithContent(@NotNull HttpClientCall httpClientCall, @NotNull final ByteReadChannel content) {
        Intrinsics.checkNotNullParameter(httpClientCall, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        return io.ktor.client.call.DelegatedCallKt.replaceResponse$default(httpClientCall, null, new l() { // from class: io.ktor.client.plugins.observer.b
            @Override // oc.l
            public final Object invoke(Object obj) {
                return DelegatedCallKt.e(content, (HttpResponse) obj);
            }
        }, 1, null);
    }

    @NotNull
    public static final HttpClientCall wrapWithContent(@NotNull HttpClientCall httpClientCall, @NotNull final oc.a block) {
        Intrinsics.checkNotNullParameter(httpClientCall, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return io.ktor.client.call.DelegatedCallKt.replaceResponse$default(httpClientCall, null, new l() { // from class: io.ktor.client.plugins.observer.a
            @Override // oc.l
            public final Object invoke(Object obj) {
                return DelegatedCallKt.f(block, (HttpResponse) obj);
            }
        }, 1, null);
    }
}
