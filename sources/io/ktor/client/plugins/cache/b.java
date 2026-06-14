package io.ktor.client.plugins.cache;

import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.util.date.GMTDate;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import na.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GMTDate f68896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f68897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HttpResponse f68898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f68899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Headers f68900e;

    public b(@NotNull GMTDate expires, @NotNull Map<String, String> varyKeys, @NotNull HttpResponse response, @NotNull byte[] body) {
        Intrinsics.checkNotNullParameter(expires, "expires");
        Intrinsics.checkNotNullParameter(varyKeys, "varyKeys");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(body, "body");
        this.f68896a = expires;
        this.f68897b = varyKeys;
        this.f68898c = response;
        this.f68899d = body;
        Headers.a aVar = Headers.f69367a;
        x xVar = new x(0, 1, null);
        xVar.appendAll(response.getHeaders());
        this.f68900e = xVar.build();
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return Intrinsics.areEqual(this.f68897b, ((b) obj).f68897b);
    }

    @NotNull
    public final byte[] getBody() {
        return this.f68899d;
    }

    @NotNull
    public final GMTDate getExpires() {
        return this.f68896a;
    }

    @NotNull
    public final HttpResponse getResponse() {
        return this.f68898c;
    }

    @NotNull
    public final Headers getResponseHeaders$ktor_client_core() {
        return this.f68900e;
    }

    @NotNull
    public final Map<String, String> getVaryKeys() {
        return this.f68897b;
    }

    public int hashCode() {
        return this.f68897b.hashCode();
    }

    @NotNull
    public final HttpResponse produceResponse$ktor_client_core() {
        return new io.ktor.client.call.d(this.f68898c.getCall().getClient(), this.f68898c.getCall().getRequest(), this.f68898c, this.f68899d).getResponse();
    }
}
