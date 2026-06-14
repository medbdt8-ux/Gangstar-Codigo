package io.ktor.client.plugins.cache.storage;

import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.Url;
import io.ktor.util.date.GMTDate;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Url f68927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpStatusCode f68928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final GMTDate f68929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final GMTDate f68930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HttpProtocolVersion f68931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final GMTDate f68932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Headers f68933g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f68934h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f68935i;

    public c(@NotNull Url url, @NotNull HttpStatusCode statusCode, @NotNull GMTDate requestTime, @NotNull GMTDate responseTime, @NotNull HttpProtocolVersion version, @NotNull GMTDate expires, @NotNull Headers headers, @NotNull Map<String, String> varyKeys, @NotNull byte[] body) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Intrinsics.checkNotNullParameter(requestTime, "requestTime");
        Intrinsics.checkNotNullParameter(responseTime, "responseTime");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(expires, "expires");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(varyKeys, "varyKeys");
        Intrinsics.checkNotNullParameter(body, "body");
        this.f68927a = url;
        this.f68928b = statusCode;
        this.f68929c = requestTime;
        this.f68930d = responseTime;
        this.f68931e = version;
        this.f68932f = expires;
        this.f68933g = headers;
        this.f68934h = varyKeys;
        this.f68935i = body;
    }

    @NotNull
    public final c copy$ktor_client_core(@NotNull Map<String, String> varyKeys, @NotNull GMTDate expires) {
        Intrinsics.checkNotNullParameter(varyKeys, "varyKeys");
        Intrinsics.checkNotNullParameter(expires, "expires");
        return new c(this.f68927a, this.f68928b, this.f68929c, this.f68930d, this.f68931e, expires, this.f68933g, varyKeys, this.f68935i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f68927a, cVar.f68927a) && Intrinsics.areEqual(this.f68934h, cVar.f68934h);
    }

    @NotNull
    public final byte[] getBody() {
        return this.f68935i;
    }

    @NotNull
    public final GMTDate getExpires() {
        return this.f68932f;
    }

    @NotNull
    public final Headers getHeaders() {
        return this.f68933g;
    }

    @NotNull
    public final GMTDate getRequestTime() {
        return this.f68929c;
    }

    @NotNull
    public final GMTDate getResponseTime() {
        return this.f68930d;
    }

    @NotNull
    public final HttpStatusCode getStatusCode() {
        return this.f68928b;
    }

    @NotNull
    public final Url getUrl() {
        return this.f68927a;
    }

    @NotNull
    public final Map<String, String> getVaryKeys() {
        return this.f68934h;
    }

    @NotNull
    public final HttpProtocolVersion getVersion() {
        return this.f68931e;
    }

    public int hashCode() {
        return (this.f68927a.hashCode() * 31) + this.f68934h.hashCode();
    }
}
