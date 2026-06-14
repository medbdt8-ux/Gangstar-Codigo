package io.ktor.http;

import androidx.webkit.ProxyConfig;
import com.facebook.internal.security.CertificateUtil;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import na.h0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class URLUtilsJvmKt {
    @NotNull
    public static final Url Url(@NotNull URI uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return takeFrom(new d(null, null, 0, null, null, null, null, null, false, 511, null), uri).build();
    }

    @NotNull
    public static final d takeFrom(@NotNull d dVar, @NotNull URI uri) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String scheme = uri.getScheme();
        if (scheme != null) {
            dVar.setProtocol(URLProtocol.f69490a.createOrDefault(scheme));
            dVar.setPort(dVar.getProtocol().getDefaultPort());
        }
        if (uri.getPort() > 0) {
            dVar.setPort(uri.getPort());
        } else {
            String scheme2 = uri.getScheme();
            if (Intrinsics.areEqual(scheme2, ProxyConfig.MATCH_HTTP)) {
                dVar.setPort(80);
            } else if (Intrinsics.areEqual(scheme2, "https")) {
                dVar.setPort(443);
            }
        }
        if (uri.getRawUserInfo() != null) {
            String rawUserInfo = uri.getRawUserInfo();
            Intrinsics.checkNotNullExpressionValue(rawUserInfo, "getRawUserInfo(...)");
            if (rawUserInfo.length() > 0) {
                String rawUserInfo2 = uri.getRawUserInfo();
                Intrinsics.checkNotNullExpressionValue(rawUserInfo2, "getRawUserInfo(...)");
                List listSplit$default = j.split$default((CharSequence) rawUserInfo2, new String[]{CertificateUtil.DELIMITER}, false, 0, 6, (Object) null);
                dVar.setEncodedUser((String) b0.first(listSplit$default));
                dVar.setEncodedPassword((String) b0.getOrNull(listSplit$default, 1));
            }
        }
        String host = uri.getHost();
        if (host != null) {
            dVar.setHost(host);
        }
        String rawPath = uri.getRawPath();
        Intrinsics.checkNotNullExpressionValue(rawPath, "getRawPath(...)");
        URLBuilderKt.setEncodedPath(dVar, rawPath);
        String rawQuery = uri.getRawQuery();
        if (rawQuery != null) {
            h0 h0VarParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
            h0VarParametersBuilder$default.appendAll(QueryKt.parseQueryString$default(rawQuery, 0, 0, false, 6, null));
            dVar.setEncodedParameters(h0VarParametersBuilder$default);
        }
        String query = uri.getQuery();
        if (query != null && query.length() == 0) {
            dVar.setTrailingQuery(true);
        }
        String rawFragment = uri.getRawFragment();
        if (rawFragment != null) {
            dVar.setEncodedFragment(rawFragment);
        }
        return dVar;
    }

    @NotNull
    public static final URI toURI(@NotNull Url url) {
        Intrinsics.checkNotNullParameter(url, "<this>");
        return new URI(url.toString());
    }

    @NotNull
    public static final d takeFrom(@NotNull d dVar, @NotNull URL url) throws URISyntaxException {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        String host = url.getHost();
        Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
        if (j.contains$default((CharSequence) host, '_', false, 2, (Object) null)) {
            String string = url.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return URLParserKt.takeFrom(dVar, string);
        }
        URI uri = url.toURI();
        Intrinsics.checkNotNullExpressionValue(uri, "toURI(...)");
        return takeFrom(dVar, uri);
    }
}
