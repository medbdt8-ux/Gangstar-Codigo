package io.ktor.http.cio;

import io.ktor.http.cio.internals.CharArrayBuilder;
import java.io.Closeable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class k implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpHeadersMap f69577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharArrayBuilder f69578b;

    public k(@NotNull HttpHeadersMap headers, @NotNull CharArrayBuilder builder) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f69577a = headers;
        this.f69578b = builder;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        release();
    }

    @NotNull
    public final HttpHeadersMap getHeaders() {
        return this.f69577a;
    }

    public final void release() {
        this.f69578b.release();
        this.f69577a.release();
    }
}
