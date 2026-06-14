package io.ktor.http.cio;

import io.ktor.http.cio.internals.CharArrayBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class q extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence f69587c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f69588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CharSequence f69589f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(@NotNull CharSequence version, int i10, @NotNull CharSequence statusText, @NotNull HttpHeadersMap headers, @NotNull CharArrayBuilder builder) {
        super(headers, builder);
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(statusText, "statusText");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f69587c = version;
        this.f69588e = i10;
        this.f69589f = statusText;
    }

    public final int getStatus() {
        return this.f69588e;
    }

    @NotNull
    public final CharSequence getStatusText() {
        return this.f69589f;
    }

    @NotNull
    public final CharSequence getVersion() {
        return this.f69587c;
    }
}
