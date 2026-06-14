package io.ktor.client.plugins.cache;

import androidx.webkit.ProxyConfig;
import io.ktor.client.engine.UtilsKt;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.URLProtocol;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpCacheKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final vd.c f68884a = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.HttpCache");

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(URLProtocol uRLProtocol) {
        return Intrinsics.areEqual(uRLProtocol.getName(), ProxyConfig.MATCH_HTTP) || Intrinsics.areEqual(uRLProtocol.getName(), "https");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String c(OutgoingContent outgoingContent, l lVar, l lVar2, String header) {
        String string;
        Intrinsics.checkNotNullParameter(header, "header");
        HttpHeaders httpHeaders = HttpHeaders.f69372a;
        if (Intrinsics.areEqual(header, httpHeaders.getContentLength())) {
            Long contentLength = outgoingContent.getContentLength();
            if (contentLength == null || (string = contentLength.toString()) == null) {
                return "";
            }
        } else {
            if (!Intrinsics.areEqual(header, httpHeaders.getContentType())) {
                if (Intrinsics.areEqual(header, httpHeaders.getUserAgent())) {
                    String str = outgoingContent.getHeaders().get(httpHeaders.getUserAgent());
                    if (str != null) {
                        return str;
                    }
                    String str2 = (String) lVar.invoke(httpHeaders.getUserAgent());
                    return str2 == null ? UtilsKt.getKTOR_DEFAULT_USER_AGENT() : str2;
                }
                List all = outgoingContent.getHeaders().getAll(header);
                if (all == null && (all = (List) lVar2.invoke(header)) == null) {
                    all = b0.emptyList();
                }
                return b0.joinToString$default(all, ";", null, null, 0, null, null, 62, null);
            }
            ContentType contentType = outgoingContent.getContentType();
            if (contentType == null || (string = contentType.toString()) == null) {
                return "";
            }
        }
        return string;
    }

    @NotNull
    public static final vd.c getLOGGER() {
        return f68884a;
    }

    @NotNull
    public static final l mergedHeadersLookup(@NotNull final OutgoingContent content, @NotNull final l headerExtractor, @NotNull final l allHeadersExtractor) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(headerExtractor, "headerExtractor");
        Intrinsics.checkNotNullParameter(allHeadersExtractor, "allHeadersExtractor");
        return new l() { // from class: io.ktor.client.plugins.cache.d
            @Override // oc.l
            public final Object invoke(Object obj) {
                return HttpCacheKt.c(content, headerExtractor, allHeadersExtractor, (String) obj);
            }
        };
    }
}
