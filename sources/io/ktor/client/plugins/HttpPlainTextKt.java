package io.ktor.client.plugins;

import io.ktor.client.HttpClientConfig;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypesKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.utils.io.charsets.CharsetJVMKt;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpPlainTextKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final vd.c f68783a = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.HttpPlainText");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final io.ktor.client.plugins.api.b f68784b = CreatePluginUtilsKt.createClientPlugin("HttpPlainText", HttpPlainTextKt$HttpPlainText$1.f68785e, new oc.l() { // from class: io.ktor.client.plugins.q
        @Override // oc.l
        public final Object invoke(Object obj) {
            return HttpPlainTextKt.b((io.ktor.client.plugins.api.d) obj);
        }
    });

    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return kotlin.comparisons.a.compareValues(CharsetJVMKt.getName((Charset) obj), CharsetJVMKt.getName((Charset) obj2));
        }
    }

    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return kotlin.comparisons.a.compareValues((Float) ((Pair) obj2).getSecond(), (Float) ((Pair) obj).getSecond());
        }
    }

    public static final void Charsets(@NotNull HttpClientConfig<?> httpClientConfig, @NotNull oc.l block) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        httpClientConfig.install(f68784b, block);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m b(io.ktor.client.plugins.api.d createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        List<Pair> listSortedWith = kotlin.collections.b0.sortedWith(kotlin.collections.o0.toList(((HttpPlainTextConfig) createClientPlugin.getPluginConfig()).getCharsetQuality$ktor_client_core()), new b());
        Charset responseCharsetFallback = ((HttpPlainTextConfig) createClientPlugin.getPluginConfig()).getResponseCharsetFallback();
        Set<Charset> charsets$ktor_client_core = ((HttpPlainTextConfig) createClientPlugin.getPluginConfig()).getCharsets$ktor_client_core();
        ArrayList arrayList = new ArrayList();
        for (Object obj : charsets$ktor_client_core) {
            if (!((HttpPlainTextConfig) createClientPlugin.getPluginConfig()).getCharsetQuality$ktor_client_core().containsKey((Charset) obj)) {
                arrayList.add(obj);
            }
        }
        List<Charset> listSortedWith2 = kotlin.collections.b0.sortedWith(arrayList, new a());
        StringBuilder sb2 = new StringBuilder();
        for (Charset charset : listSortedWith2) {
            if (sb2.length() > 0) {
                sb2.append(",");
            }
            sb2.append(CharsetJVMKt.getName(charset));
        }
        for (Pair pair : listSortedWith) {
            Charset charset2 = (Charset) pair.component1();
            float fFloatValue = ((Number) pair.component2()).floatValue();
            if (sb2.length() > 0) {
                sb2.append(",");
            }
            double d10 = fFloatValue;
            if (0.0d > d10 || d10 > 1.0d) {
                throw new IllegalStateException("Check failed.");
            }
            sb2.append(CharsetJVMKt.getName(charset2) + ";q=" + (((double) kotlin.math.b.roundToInt(100 * fFloatValue)) / 100.0d));
        }
        if (sb2.length() == 0) {
            sb2.append(CharsetJVMKt.getName(responseCharsetFallback));
        }
        String string = sb2.toString();
        Charset sendCharset = ((HttpPlainTextConfig) createClientPlugin.getPluginConfig()).getSendCharset();
        if (sendCharset == null && (sendCharset = (Charset) kotlin.collections.b0.firstOrNull(listSortedWith2)) == null) {
            Pair pair2 = (Pair) kotlin.collections.b0.firstOrNull(listSortedWith);
            sendCharset = pair2 != null ? (Charset) pair2.getFirst() : null;
            if (sendCharset == null) {
                sendCharset = kotlin.text.c.f78271b;
            }
        }
        createClientPlugin.on(RenderRequestHook.f68828a, new HttpPlainTextKt$HttpPlainText$2$1(string, sendCharset, null));
        createClientPlugin.transformResponseBody(new HttpPlainTextKt$HttpPlainText$2$2(responseCharsetFallback, null));
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(String str, io.ktor.client.request.a aVar) {
        na.x headers = aVar.getHeaders();
        HttpHeaders httpHeaders = HttpHeaders.f69372a;
        if (headers.get(httpHeaders.getAcceptCharset()) != null) {
            return;
        }
        f68783a.trace("Adding Accept-Charset=" + str + " to " + aVar.getUrl());
        aVar.getHeaders().set(httpHeaders.getAcceptCharset(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d(Charset charset, HttpClientCall httpClientCall, Source source) {
        Charset charset2 = HttpMessagePropertiesKt.charset(httpClientCall.getResponse());
        if (charset2 != null) {
            charset = charset2;
        }
        f68783a.trace("Reading response body for " + httpClientCall.getRequest().getUrl() + " as String with charset " + charset);
        return StringsKt.readText$default(source, charset, 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OutgoingContent e(Charset charset, io.ktor.client.request.a aVar, String str, ContentType contentType) {
        Charset charset2;
        ContentType plain = contentType == null ? ContentType.e.f69317a.getPlain() : contentType;
        if (contentType != null && (charset2 = ContentTypesKt.charset(contentType)) != null) {
            charset = charset2;
        }
        f68783a.trace("Sending request body to " + aVar.getUrl() + " as text/plain with charset " + charset);
        return new io.ktor.http.content.p(str, ContentTypesKt.withCharset(plain, charset), null, 4, null);
    }

    @NotNull
    public static final io.ktor.client.plugins.api.b getHttpPlainText() {
        return f68784b;
    }
}
