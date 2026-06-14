package io.ktor.http;

import io.ktor.http.ContentType;
import io.ktor.http.FileContentTypeKt;
import io.ktor.util.CharsetKt;
import io.ktor.util.CollectionsKt;
import io.ktor.util.TextKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.i;
import kotlin.text.j;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class FileContentTypeKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f69358a = g.lazy(new oc.a() { // from class: na.u
        @Override // oc.a
        public final Object invoke() {
            return FileContentTypeKt.d();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f f69359b = g.lazy(new oc.a() { // from class: na.v
        @Override // oc.a
        public final Object invoke() {
            return FileContentTypeKt.e();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map d() {
        Map mapCaseInsensitiveMap = CollectionsKt.caseInsensitiveMap();
        mapCaseInsensitiveMap.putAll(groupByPairs(b0.asSequence(MimesKt.getMimes())));
        return mapCaseInsensitiveMap;
    }

    @NotNull
    public static final ContentType defaultForFileExtension(@NotNull ContentType.b bVar, @NotNull String extension) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(extension, "extension");
        return selectDefault(fromFileExtension(ContentType.f69273f, extension));
    }

    @NotNull
    public static final ContentType defaultForFilePath(@NotNull ContentType.b bVar, @NotNull String path) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        return selectDefault(fromFilePath(ContentType.f69273f, path));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map e() {
        return groupByPairs(i.map(b0.asSequence(MimesKt.getMimes()), new l() { // from class: na.w
            @Override // oc.l
            public final Object invoke(Object obj) {
                return FileContentTypeKt.f((Pair) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair f(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return TuplesKt.to((ContentType) pair.component2(), (String) pair.component1());
    }

    @NotNull
    public static final List<String> fileExtensions(@NotNull ContentType contentType) {
        Intrinsics.checkNotNullParameter(contentType, "<this>");
        List<String> list = (List) h().get(contentType);
        if (list != null) {
            return list;
        }
        List<String> list2 = (List) h().get(contentType.withoutParameters());
        return list2 == null ? b0.emptyList() : list2;
    }

    @NotNull
    public static final List<ContentType> fromFileExtension(@NotNull ContentType.b bVar, @NotNull String ext) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(ext, "ext");
        for (String lowerCasePreservingASCIIRules = TextKt.toLowerCasePreservingASCIIRules(j.removePrefix(ext, (CharSequence) ".")); lowerCasePreservingASCIIRules.length() > 0; lowerCasePreservingASCIIRules = j.substringAfter(lowerCasePreservingASCIIRules, ".", "")) {
            List<ContentType> list = (List) g().get(lowerCasePreservingASCIIRules);
            if (list != null) {
                return list;
            }
        }
        return b0.emptyList();
    }

    @NotNull
    public static final List<ContentType> fromFilePath(@NotNull ContentType.b bVar, @NotNull String path) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        int iIndexOf$default = j.indexOf$default((CharSequence) path, '.', j.lastIndexOfAny$default((CharSequence) path, CharsetKt.toCharArray("/\\"), 0, false, 6, (Object) null) + 1, false, 4, (Object) null);
        if (iIndexOf$default == -1) {
            return b0.emptyList();
        }
        String strSubstring = path.substring(iIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return fromFileExtension(bVar, strSubstring);
    }

    private static final Map g() {
        return (Map) f69358a.getValue();
    }

    @NotNull
    public static final <A, B> Map<A, List<B>> groupByPairs(@NotNull kotlin.sequences.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : fVar) {
            Object first = ((Pair) obj).getFirst();
            Object arrayList = linkedHashMap.get(first);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(first, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(o0.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Pair) it.next()).getSecond());
            }
            linkedHashMap2.put(key, arrayList2);
        }
        return linkedHashMap2;
    }

    private static final Map h() {
        return (Map) f69359b.getValue();
    }

    private static final boolean i(ContentType contentType) {
        ContentType.a aVar = ContentType.a.f69277a;
        if (contentType.match(aVar.getAny())) {
            return contentType.match(aVar.getAtom()) || contentType.match(aVar.getJavaScript()) || contentType.match(aVar.getRss()) || contentType.match(aVar.getXml()) || contentType.match(aVar.getXml_Dtd());
        }
        return false;
    }

    private static final ContentType j(ContentType contentType) {
        return ContentTypesKt.charset(contentType) != null ? contentType : ContentTypesKt.withCharset(contentType, kotlin.text.c.f78271b);
    }

    @NotNull
    public static final ContentType selectDefault(@NotNull List<ContentType> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ContentType octetStream = (ContentType) b0.firstOrNull((List) list);
        if (octetStream == null) {
            octetStream = ContentType.a.f69277a.getOctetStream();
        }
        return octetStream.match(ContentType.e.f69317a.getAny()) ? j(octetStream) : octetStream.match(ContentType.c.f69301a.getSVG()) ? j(octetStream) : i(octetStream) ? j(octetStream) : octetStream;
    }

    @NotNull
    public static final ContentType toContentType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return ContentType.f69273f.parse(str);
        } catch (Throwable th) {
            throw new IllegalArgumentException("Failed to parse " + str, th);
        }
    }
}
