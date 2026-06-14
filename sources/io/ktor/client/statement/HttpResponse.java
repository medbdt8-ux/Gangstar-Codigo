package io.ktor.client.statement;

import io.ktor.client.call.HttpClientCall;
import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.s;
import na.c0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class HttpResponse implements c0, s {
    public static /* synthetic */ void getRawContent$annotations() {
    }

    @NotNull
    public abstract HttpClientCall getCall();

    @NotNull
    public abstract /* synthetic */ CoroutineContext getCoroutineContext();

    @Override // na.c0
    @NotNull
    public abstract /* synthetic */ Headers getHeaders();

    @NotNull
    public abstract ByteReadChannel getRawContent();

    @NotNull
    public abstract GMTDate getRequestTime();

    @NotNull
    public abstract GMTDate getResponseTime();

    @NotNull
    public abstract HttpStatusCode getStatus();

    @NotNull
    public abstract HttpProtocolVersion getVersion();

    @NotNull
    public String toString() {
        return "HttpResponse[" + HttpResponseKt.getRequest(this).getUrl() + ", " + getStatus() + ']';
    }
}
