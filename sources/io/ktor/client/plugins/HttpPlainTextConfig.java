package io.ktor.client.plugins;

import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpPlainTextConfig {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Charset f68781c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f68779a = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f68780b = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Charset f68782d = kotlin.text.c.f78271b;

    public static /* synthetic */ void register$default(HttpPlainTextConfig httpPlainTextConfig, Charset charset, Float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = null;
        }
        httpPlainTextConfig.register(charset, f10);
    }

    @NotNull
    public final Map<Charset, Float> getCharsetQuality$ktor_client_core() {
        return this.f68780b;
    }

    @NotNull
    public final Set<Charset> getCharsets$ktor_client_core() {
        return this.f68779a;
    }

    @NotNull
    public final Charset getResponseCharsetFallback() {
        return this.f68782d;
    }

    @Nullable
    public final Charset getSendCharset() {
        return this.f68781c;
    }

    public final void register(@NotNull Charset charset, @Nullable Float f10) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (f10 != null) {
            double dFloatValue = f10.floatValue();
            if (0.0d > dFloatValue || dFloatValue > 1.0d) {
                throw new IllegalStateException("Check failed.");
            }
        }
        this.f68779a.add(charset);
        if (f10 == null) {
            this.f68780b.remove(charset);
        } else {
            this.f68780b.put(charset, f10);
        }
    }

    public final void setResponseCharsetFallback(@NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "<set-?>");
        this.f68782d = charset;
    }

    public final void setSendCharset(@Nullable Charset charset) {
        this.f68781c = charset;
    }
}
