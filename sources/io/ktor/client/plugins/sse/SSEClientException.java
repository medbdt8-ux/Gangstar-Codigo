package io.ktor.client.plugins.sse;

import io.ktor.client.statement.HttpResponse;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class SSEClientException extends IllegalStateException {

    @Nullable
    private final Throwable cause;

    @Nullable
    private final String message;

    @Nullable
    private final HttpResponse response;

    public SSEClientException() {
        this(null, null, null, 7, null);
    }

    @Override // java.lang.Throwable
    @Nullable
    public Throwable getCause() {
        return this.cause;
    }

    @Override // java.lang.Throwable
    @Nullable
    public String getMessage() {
        return this.message;
    }

    @Nullable
    public final HttpResponse getResponse() {
        return this.response;
    }

    public /* synthetic */ SSEClientException(HttpResponse httpResponse, Throwable th, String str, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : httpResponse, (i10 & 2) != 0 ? null : th, (i10 & 4) != 0 ? null : str);
    }

    public SSEClientException(@Nullable HttpResponse httpResponse, @Nullable Throwable th, @Nullable String str) {
        this.response = httpResponse;
        this.cause = th;
        this.message = str;
    }
}
