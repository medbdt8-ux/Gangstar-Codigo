package io.ktor.client.request;

import io.ktor.http.ContentType;
import io.ktor.http.Cookie;
import io.ktor.http.CookieEncoding;
import io.ktor.http.CookieKt;
import io.ktor.http.HttpHeaders;
import io.ktor.util.Base64Kt;
import io.ktor.util.date.GMTDate;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import na.d0;
import na.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class UtilsKt {
    public static final void accept(@NotNull d0 d0Var, @NotNull ContentType contentType) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        d0Var.getHeaders().append(HttpHeaders.f69372a.getAccept(), contentType.toString());
    }

    public static final void basicAuth(@NotNull d0 d0Var, @NotNull String username, @NotNull String password) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        String authorization = HttpHeaders.f69372a.getAuthorization();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Basic ");
        sb2.append(Base64Kt.encodeBase64(username + ':' + password));
        header(d0Var, authorization, sb2.toString());
    }

    public static final void bearerAuth(@NotNull d0 d0Var, @NotNull String token) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(token, "token");
        header(d0Var, HttpHeaders.f69372a.getAuthorization(), "Bearer " + token);
    }

    public static final void cookie(@NotNull d0 d0Var, @NotNull String name, @NotNull String value, int i10, @Nullable GMTDate gMTDate, @Nullable String str, @Nullable String str2, boolean z10, boolean z11, @NotNull Map<String, String> extensions) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        String strRenderCookieHeader = CookieKt.renderCookieHeader(new Cookie(name, value, (CookieEncoding) null, Integer.valueOf(i10), gMTDate, str, str2, z10, z11, extensions, 4, (l) null));
        x headers = d0Var.getHeaders();
        HttpHeaders httpHeaders = HttpHeaders.f69372a;
        if (!headers.contains(httpHeaders.getCookie())) {
            d0Var.getHeaders().append(httpHeaders.getCookie(), strRenderCookieHeader);
            return;
        }
        d0Var.getHeaders().set(httpHeaders.getCookie(), d0Var.getHeaders().get(httpHeaders.getCookie()) + "; " + strRenderCookieHeader);
    }

    @NotNull
    public static final String getHost(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return aVar.getUrl().getHost();
    }

    public static final int getPort(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return aVar.getUrl().getPort();
    }

    public static final void header(@NotNull d0 d0Var, @NotNull String key, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            d0Var.getHeaders().append(key, obj.toString());
        }
    }

    public static final void parameter(@NotNull a aVar, @NotNull String key, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            aVar.getUrl().getParameters().append(key, obj.toString());
        }
    }

    public static final void setHost(@NotNull a aVar, @NotNull String value) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        aVar.getUrl().setHost(value);
    }

    public static final void setPort(@NotNull a aVar, int i10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        aVar.getUrl().setPort(i10);
    }
}
