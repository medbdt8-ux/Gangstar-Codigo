package io.ktor.http;

import com.ironsource.C3411b4;
import com.ironsource.D5;
import io.ktor.http.URLUtilsKt;
import io.ktor.util.StringValuesKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import na.h0;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class URLUtilsKt {
    @NotNull
    public static final d URLBuilder(@NotNull String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        return URLParserKt.takeFrom(new d(null, null, 0, null, null, null, null, null, false, 511, null), urlString);
    }

    @NotNull
    public static final Url Url(@NotNull String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        return URLBuilder(urlString).build();
    }

    public static final void appendUrlFullPath(@NotNull Appendable appendable, @NotNull String encodedPath, @NotNull String encodedQuery, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(appendable, "<this>");
        Intrinsics.checkNotNullParameter(encodedPath, "encodedPath");
        Intrinsics.checkNotNullParameter(encodedQuery, "encodedQuery");
        if (!j.isBlank(encodedPath) && !j.startsWith$default(encodedPath, "/", false, 2, (Object) null)) {
            appendable.append('/');
        }
        appendable.append(encodedPath);
        if (encodedQuery.length() > 0 || z10) {
            appendable.append("?");
        }
        appendable.append(encodedQuery);
    }

    public static final void appendUserAndPassword(@NotNull StringBuilder sb2, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(sb2, "<this>");
        if (str == null) {
            return;
        }
        sb2.append(str);
        if (str2 != null) {
            sb2.append(':');
            sb2.append(str2);
        }
        sb2.append("@");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence b(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = (String) it.getFirst();
        if (it.getSecond() == null) {
            return str;
        }
        return str + D5.T + String.valueOf(it.getSecond());
    }

    @NotNull
    public static final Url buildUrl(@NotNull l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        d dVar = new d(null, null, 0, null, null, null, null, null, false, 511, null);
        block.invoke(dVar);
        return dVar.build();
    }

    @NotNull
    public static final String getFullPath(@NotNull Url url) throws IOException {
        Intrinsics.checkNotNullParameter(url, "<this>");
        StringBuilder sb2 = new StringBuilder();
        appendUrlFullPath(sb2, url.getEncodedPath(), url.getEncodedQuery(), url.getTrailingQuery());
        return sb2.toString();
    }

    @NotNull
    public static final String getHostWithPort(@NotNull Url url) {
        Intrinsics.checkNotNullParameter(url, "<this>");
        return url.getHost() + ':' + url.getPort();
    }

    @NotNull
    public static final String getHostWithPortIfSpecified(@NotNull Url url) {
        Intrinsics.checkNotNullParameter(url, "<this>");
        int specifiedPort = url.getSpecifiedPort();
        return (specifiedPort == 0 || specifiedPort == url.getProtocol().getDefaultPort()) ? url.getHost() : getHostWithPort(url);
    }

    public static final boolean isAbsolutePath(@NotNull Url url) {
        Intrinsics.checkNotNullParameter(url, "<this>");
        return Intrinsics.areEqual(b0.firstOrNull((List) url.getRawSegments()), "");
    }

    public static final boolean isRelativePath(@NotNull Url url) {
        Intrinsics.checkNotNullParameter(url, "<this>");
        return !isAbsolutePath(url);
    }

    @Nullable
    public static final Url parseUrl(@NotNull String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        try {
            d dVarURLBuilder = URLBuilder(urlString);
            if (dVarURLBuilder.getHost().length() <= 0) {
                dVarURLBuilder = null;
            }
            if (dVarURLBuilder != null) {
                return dVarURLBuilder.build();
            }
            return null;
        } catch (URLParserException unused) {
            return null;
        }
    }

    @NotNull
    public static final d takeFrom(@NotNull d dVar, @NotNull d url) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        dVar.setProtocolOrNull(url.getProtocolOrNull());
        dVar.setHost(url.getHost());
        dVar.setPort(url.getPort());
        dVar.setEncodedPathSegments(url.getEncodedPathSegments());
        dVar.setEncodedUser(url.getEncodedUser());
        dVar.setEncodedPassword(url.getEncodedPassword());
        h0 h0VarParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
        StringValuesKt.appendAll(h0VarParametersBuilder$default, url.getEncodedParameters());
        dVar.setEncodedParameters(h0VarParametersBuilder$default);
        dVar.setEncodedFragment(url.getEncodedFragment());
        dVar.setTrailingQuery(url.getTrailingQuery());
        return dVar;
    }

    @NotNull
    public static final d URLBuilder(@NotNull Url url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return takeFrom(new d(null, null, 0, null, null, null, null, null, false, 511, null), url);
    }

    @NotNull
    public static final Url Url(@NotNull d builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        return takeFrom(new d(null, null, 0, null, null, null, null, null, false, 511, null), builder).build();
    }

    public static final boolean isAbsolutePath(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return Intrinsics.areEqual(b0.firstOrNull((List) dVar.getPathSegments()), "");
    }

    public static final boolean isRelativePath(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return !isAbsolutePath(dVar);
    }

    @NotNull
    public static final d URLBuilder(@NotNull d builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        return takeFrom(new d(null, null, 0, null, null, null, null, null, false, 511, null), builder);
    }

    public static final void appendUrlFullPath(@NotNull Appendable appendable, @NotNull String encodedPath, @NotNull h0 encodedQueryParameters, boolean z10) throws IOException {
        List listListOf;
        Intrinsics.checkNotNullParameter(appendable, "<this>");
        Intrinsics.checkNotNullParameter(encodedPath, "encodedPath");
        Intrinsics.checkNotNullParameter(encodedQueryParameters, "encodedQueryParameters");
        if (!j.isBlank(encodedPath) && !j.startsWith$default(encodedPath, "/", false, 2, (Object) null)) {
            appendable.append('/');
        }
        appendable.append(encodedPath);
        if (!encodedQueryParameters.isEmpty() || z10) {
            appendable.append("?");
        }
        Set<Map.Entry> setEntries = encodedQueryParameters.entries();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntries) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.isEmpty()) {
                listListOf = b0.listOf(TuplesKt.to(str, null));
            } else {
                List list2 = list;
                ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(TuplesKt.to(str, (String) it.next()));
                }
                listListOf = arrayList2;
            }
            b0.addAll(arrayList, listListOf);
        }
        b0.joinTo(arrayList, appendable, (124 & 2) != 0 ? ", " : C3411b4.j.f36698c, (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new l() { // from class: na.p0
            @Override // oc.l
            public final Object invoke(Object obj) {
                return URLUtilsKt.b((Pair) obj);
            }
        });
    }

    @NotNull
    public static final d takeFrom(@NotNull d dVar, @NotNull Url url) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        dVar.setProtocolOrNull(url.getProtocolOrNull());
        dVar.setHost(url.getHost());
        dVar.setPort(url.getPort());
        URLBuilderKt.setEncodedPath(dVar, url.getEncodedPath());
        dVar.setEncodedUser(url.getEncodedUser());
        dVar.setEncodedPassword(url.getEncodedPassword());
        h0 h0VarParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
        h0VarParametersBuilder$default.appendAll(QueryKt.parseQueryString$default(url.getEncodedQuery(), 0, 0, false, 6, null));
        dVar.setEncodedParameters(h0VarParametersBuilder$default);
        dVar.setEncodedFragment(url.getEncodedFragment());
        dVar.setTrailingQuery(url.getTrailingQuery());
        return dVar;
    }
}
