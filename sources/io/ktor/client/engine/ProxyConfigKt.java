package io.ktor.client.engine;

import io.ktor.http.URLUtilsKt;
import java.net.Proxy;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ProxyConfigKt {
    @NotNull
    public static final Proxy http(@NotNull i iVar, @NotNull String urlString) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        URLUtilsKt.Url(urlString);
        throw null;
    }
}
