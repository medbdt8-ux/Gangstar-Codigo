package io.ktor.client.request;

import io.ktor.client.call.HttpClientCall;
import io.ktor.http.Headers;
import io.ktor.http.HttpMethod;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.Attributes;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.s;
import na.c0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface HttpRequest extends c0, s {

    public static final class DefaultImpls {
        @NotNull
        public static CoroutineContext getCoroutineContext(@NotNull HttpRequest httpRequest) {
            return httpRequest.getCall().getCoroutineContext();
        }
    }

    @NotNull
    Attributes getAttributes();

    @NotNull
    HttpClientCall getCall();

    @NotNull
    OutgoingContent getContent();

    @NotNull
    CoroutineContext getCoroutineContext();

    @Override // na.c0
    @NotNull
    /* synthetic */ Headers getHeaders();

    @NotNull
    HttpMethod getMethod();

    @NotNull
    Url getUrl();
}
