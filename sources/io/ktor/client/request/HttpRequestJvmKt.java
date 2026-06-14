package io.ktor.client.request;

import io.ktor.client.request.a;
import io.ktor.http.URLUtilsJvmKt;
import io.ktor.http.d;
import java.net.URL;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpRequestJvmKt {
    @NotNull
    public static final a invoke(@NotNull a.C0933a c0933a, @NotNull URL url) {
        Intrinsics.checkNotNullParameter(c0933a, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        a aVar = new a();
        url(aVar, url);
        return aVar;
    }

    @NotNull
    public static final d url(@NotNull a aVar, @NotNull URL url) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        return URLUtilsJvmKt.takeFrom(aVar.getUrl(), url);
    }
}
