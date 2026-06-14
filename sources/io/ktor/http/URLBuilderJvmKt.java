package io.ktor.http;

import io.ktor.http.Url;
import io.ktor.http.d;
import java.net.URI;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class URLBuilderJvmKt {
    @NotNull
    public static final String getOrigin(@NotNull d.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return "http://localhost";
    }

    @NotNull
    public static final Url invoke(@NotNull Url.a aVar, @NotNull String fullUrl) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(fullUrl, "fullUrl");
        d dVar = new d(null, null, 0, null, null, null, null, null, false, 511, null);
        URLUtilsJvmKt.takeFrom(dVar, new URI(fullUrl));
        return dVar.build();
    }
}
