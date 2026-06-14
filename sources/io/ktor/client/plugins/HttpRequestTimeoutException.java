package io.ktor.client.plugins;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpRequestTimeoutException extends IOException implements kotlinx.coroutines.n {

    @Nullable
    private final Long timeoutMillis;

    @NotNull
    private final String url;

    public /* synthetic */ HttpRequestTimeoutException(String str, Long l10, Throwable th, int i10, kotlin.jvm.internal.l lVar) {
        this(str, l10, (i10 & 4) != 0 ? null : th);
    }

    public HttpRequestTimeoutException(@NotNull String url, @Nullable Long l10, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(url, "url");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Request timeout has expired [url=");
        sb2.append(url);
        sb2.append(", request_timeout=");
        sb2.append(l10 == null ? "unknown" : l10);
        sb2.append(" ms]");
        super(sb2.toString(), th);
        this.url = url;
        this.timeoutMillis = l10;
    }

    @Override // kotlinx.coroutines.n
    @NotNull
    public HttpRequestTimeoutException createCopy() {
        return new HttpRequestTimeoutException(this.url, this.timeoutMillis, getCause());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HttpRequestTimeoutException(@NotNull io.ktor.client.request.a request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String strBuildString = request.getUrl().buildString();
        HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) request.getCapabilityOrNull(k0.f68977a);
        this(strBuildString, httpTimeoutConfig != null ? httpTimeoutConfig.getRequestTimeoutMillis() : null, null, 4, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HttpRequestTimeoutException(@NotNull la.u request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String string = request.getUrl().toString();
        HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) request.getCapabilityOrNull(k0.f68977a);
        this(string, httpTimeoutConfig != null ? httpTimeoutConfig.getRequestTimeoutMillis() : null, null, 4, null);
    }
}
