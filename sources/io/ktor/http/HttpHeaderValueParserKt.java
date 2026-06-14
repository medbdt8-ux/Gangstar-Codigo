package io.ktor.http;

import androidx.webkit.ProxyConfig;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaderValueParserKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpHeaderValueParserKt {

    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return kotlin.comparisons.a.compareValues(Double.valueOf(((HeaderValue) obj2).getQuality()), Double.valueOf(((HeaderValue) obj).getQuality()));
        }
    }

    public static final class b implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f69370a;

        public b(Comparator comparator) {
            this.f69370a = comparator;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int iCompare = this.f69370a.compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            ContentType.b bVar = ContentType.f69273f;
            ContentType contentType = bVar.parse(((HeaderValue) obj).getValue());
            int i10 = Intrinsics.areEqual(contentType.getContentType(), ProxyConfig.MATCH_ALL_SCHEMES) ? 2 : 0;
            if (Intrinsics.areEqual(contentType.getContentSubtype(), ProxyConfig.MATCH_ALL_SCHEMES)) {
                i10++;
            }
            Integer numValueOf = Integer.valueOf(i10);
            ContentType contentType2 = bVar.parse(((HeaderValue) obj2).getValue());
            int i11 = Intrinsics.areEqual(contentType2.getContentType(), ProxyConfig.MATCH_ALL_SCHEMES) ? 2 : 0;
            if (Intrinsics.areEqual(contentType2.getContentSubtype(), ProxyConfig.MATCH_ALL_SCHEMES)) {
                i11++;
            }
            return kotlin.comparisons.a.compareValues(numValueOf, Integer.valueOf(i11));
        }
    }

    public static final class c implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f69371a;

        public c(Comparator comparator) {
            this.f69371a = comparator;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int iCompare = this.f69371a.compare(obj, obj2);
            return iCompare != 0 ? iCompare : kotlin.comparisons.a.compareValues(Integer.valueOf(((HeaderValue) obj2).getParams().size()), Integer.valueOf(((HeaderValue) obj).getParams().size()));
        }
    }

    public static final class d implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return kotlin.comparisons.a.compareValues(Double.valueOf(((HeaderValue) obj2).getQuality()), Double.valueOf(((HeaderValue) obj).getQuality()));
        }
    }

    private static final boolean c(String str, int i10) {
        int i11 = i10 + 1;
        while (i11 < str.length() && str.charAt(i11) == ' ') {
            i11++;
        }
        return i11 == str.length() || str.charAt(i11) == ';' || str.charAt(i11) == ',';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList d() {
        return new ArrayList();
    }

    private static final int e(String str, int i10, f fVar, boolean z10) {
        f fVarLazy = g.lazy(LazyThreadSafetyMode.f77506c, new oc.a() { // from class: na.b0
            @Override // oc.a
            public final Object invoke() {
                return HttpHeaderValueParserKt.f();
            }
        });
        Integer numValueOf = z10 ? Integer.valueOf(i10) : null;
        int iG = i10;
        while (iG <= j.getLastIndex(str)) {
            char cCharAt = str.charAt(iG);
            if (cCharAt == ',') {
                ((ArrayList) fVar.getValue()).add(new HeaderValue(k(str, i10, numValueOf != null ? numValueOf.intValue() : iG), l(fVarLazy)));
                return iG + 1;
            }
            if (cCharAt != ';') {
                iG = z10 ? g(str, iG, fVarLazy) : iG + 1;
            } else {
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(iG);
                }
                iG = g(str, iG + 1, fVarLazy);
            }
        }
        ((ArrayList) fVar.getValue()).add(new HeaderValue(k(str, i10, numValueOf != null ? numValueOf.intValue() : iG), l(fVarLazy)));
        return iG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList f() {
        return new ArrayList();
    }

    private static final int g(String str, int i10, f fVar) {
        int i11 = i10;
        while (i11 <= j.getLastIndex(str)) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == ',' || cCharAt == ';') {
                h(fVar, str, i10, i11, "");
                return i11;
            }
            if (cCharAt == '=') {
                Pair pairI = i(str, i11 + 1);
                int iIntValue = ((Number) pairI.component1()).intValue();
                h(fVar, str, i10, i11, (String) pairI.component2());
                return iIntValue;
            }
            i11++;
        }
        h(fVar, str, i10, i11, "");
        return i11;
    }

    private static final void h(f fVar, String str, int i10, int i11, String str2) {
        String strK = k(str, i10, i11);
        if (strK.length() == 0) {
            return;
        }
        ((ArrayList) fVar.getValue()).add(new HeaderValueParam(strK, str2));
    }

    private static final Pair i(String str, int i10) {
        if (str.length() == i10) {
            return TuplesKt.to(Integer.valueOf(i10), "");
        }
        if (str.charAt(i10) == '\"') {
            return j(str, i10 + 1);
        }
        int i11 = i10;
        while (i11 <= j.getLastIndex(str)) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == ',' || cCharAt == ';') {
                return TuplesKt.to(Integer.valueOf(i11), k(str, i10, i11));
            }
            i11++;
        }
        return TuplesKt.to(Integer.valueOf(i11), k(str, i10, i11));
    }

    private static final Pair j(String str, int i10) {
        StringBuilder sb2 = new StringBuilder();
        while (i10 <= j.getLastIndex(str)) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\"' && c(str, i10)) {
                return TuplesKt.to(Integer.valueOf(i10 + 1), sb2.toString());
            }
            if (cCharAt != '\\' || i10 >= j.getLastIndex(str) - 2) {
                sb2.append(cCharAt);
                i10++;
            } else {
                sb2.append(str.charAt(i10 + 1));
                i10 += 2;
            }
        }
        Integer numValueOf = Integer.valueOf(i10);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return TuplesKt.to(numValueOf, '\"' + string);
    }

    private static final String k(String str, int i10, int i11) {
        String strSubstring = str.substring(i10, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return j.trim(strSubstring).toString();
    }

    private static final List l(f fVar) {
        return fVar.isInitialized() ? (List) fVar.getValue() : b0.emptyList();
    }

    @NotNull
    public static final List<HeaderValue> parseAndSortContentTypeHeader(@Nullable String str) {
        return b0.sortedWith(parseHeaderValue(str), new c(new b(new a())));
    }

    @NotNull
    public static final List<HeaderValue> parseAndSortHeader(@Nullable String str) {
        return b0.sortedWith(parseHeaderValue(str), new d());
    }

    @NotNull
    public static final List<HeaderValue> parseHeaderValue(@Nullable String str) {
        return parseHeaderValue(str, false);
    }

    @NotNull
    public static final List<HeaderValueParam> toHeaderParamsList(@NotNull Iterable<Pair<String, String>> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(iterable, 10));
        for (Pair<String, String> pair : iterable) {
            arrayList.add(new HeaderValueParam(pair.getFirst(), pair.getSecond()));
        }
        return arrayList;
    }

    @NotNull
    public static final List<HeaderValue> parseHeaderValue(@Nullable String str, boolean z10) {
        if (str == null) {
            return b0.emptyList();
        }
        f fVarLazy = g.lazy(LazyThreadSafetyMode.f77506c, new oc.a() { // from class: na.a0
            @Override // oc.a
            public final Object invoke() {
                return HttpHeaderValueParserKt.d();
            }
        });
        int iE = 0;
        while (iE <= j.getLastIndex(str)) {
            iE = e(str, iE, fVarLazy, z10);
        }
        return l(fVarLazy);
    }
}
