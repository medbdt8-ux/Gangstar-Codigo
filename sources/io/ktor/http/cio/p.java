package io.ktor.http.cio;

import io.ktor.http.HttpMethod;
import io.ktor.http.cio.internals.CharArrayBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class p extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HttpMethod f69584c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CharSequence f69585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CharSequence f69586f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(@NotNull HttpMethod method, @NotNull CharSequence uri, @NotNull CharSequence version, @NotNull HttpHeadersMap headers, @NotNull CharArrayBuilder builder) {
        super(headers, builder);
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f69584c = method;
        this.f69585e = uri;
        this.f69586f = version;
    }

    @NotNull
    public final HttpMethod getMethod() {
        return this.f69584c;
    }

    @NotNull
    public final CharSequence getUri() {
        return this.f69585e;
    }

    @NotNull
    public final CharSequence getVersion() {
        return this.f69586f;
    }
}
