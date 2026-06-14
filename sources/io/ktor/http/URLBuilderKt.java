package io.ktor.http;

import com.facebook.internal.security.CertificateUtil;
import io.ktor.http.URLBuilderKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlin.text.j;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class URLBuilderKt {
    @NotNull
    public static final d appendEncodedPathSegments(@NotNull d dVar, @NotNull List<String> segments) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(segments, "segments");
        boolean z10 = false;
        boolean z11 = dVar.getEncodedPathSegments().size() > 1 && ((CharSequence) b0.last((List) dVar.getEncodedPathSegments())).length() == 0 && !segments.isEmpty();
        if (segments.size() > 1 && ((CharSequence) b0.first((List) segments)).length() == 0 && !dVar.getEncodedPathSegments().isEmpty()) {
            z10 = true;
        }
        dVar.setEncodedPathSegments((z11 && z10) ? b0.plus((Collection) b0.dropLast(dVar.getEncodedPathSegments(), 1), (Iterable) b0.drop(segments, 1)) : z11 ? b0.plus((Collection) b0.dropLast(dVar.getEncodedPathSegments(), 1), (Iterable) segments) : z10 ? b0.plus((Collection) dVar.getEncodedPathSegments(), (Iterable) b0.drop(segments, 1)) : b0.plus((Collection) dVar.getEncodedPathSegments(), (Iterable) segments));
        return dVar;
    }

    @NotNull
    public static final d appendPathSegments(@NotNull d dVar, @NotNull List<String> segments, boolean z10) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(segments, "segments");
        if (!z10) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = segments.iterator();
            while (it.hasNext()) {
                b0.addAll(arrayList, j.split$default((CharSequence) it.next(), new char[]{'/'}, false, 0, 6, (Object) null));
            }
            segments = arrayList;
        }
        List<String> list = segments;
        ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(CodecsKt.encodeURLPathPart((String) it2.next()));
        }
        appendEncodedPathSegments(dVar, arrayList2);
        return dVar;
    }

    public static /* synthetic */ d appendPathSegments$default(d dVar, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return appendPathSegments(dVar, (List<String>) list, z10);
    }

    private static final void b(Appendable appendable, String str, String str2) throws IOException {
        appendable.append("://");
        appendable.append(str);
        if (!j.startsWith$default((CharSequence) str2, '/', false, 2, (Object) null)) {
            appendable.append('/');
        }
        appendable.append(str2);
    }

    private static final void c(Appendable appendable, String str, String str2) throws IOException {
        appendable.append(CertificateUtil.DELIMITER);
        appendable.append(str);
        appendable.append(str2);
    }

    @NotNull
    public static final d clone(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return URLUtilsKt.takeFrom(new d(null, null, 0, null, null, null, null, null, false, 511, null), dVar);
    }

    private static final void d(Appendable appendable, String str) throws IOException {
        appendable.append(CertificateUtil.DELIMITER);
        appendable.append(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Appendable e(d dVar, Appendable appendable) throws IOException {
        appendable.append(dVar.getProtocol().getName());
        String name = dVar.getProtocol().getName();
        switch (name.hashCode()) {
            case -1081572750:
                if (name.equals("mailto")) {
                    c(appendable, getEncodedUserAndPassword(dVar), dVar.getHost());
                    return appendable;
                }
                break;
            case 114715:
                if (name.equals("tel")) {
                    d(appendable, dVar.getHost());
                    return appendable;
                }
                break;
            case 3076010:
                if (name.equals("data")) {
                    d(appendable, dVar.getHost());
                    return appendable;
                }
                break;
            case 3143036:
                if (name.equals("file")) {
                    b(appendable, dVar.getHost(), getEncodedPath(dVar));
                    return appendable;
                }
                break;
            case 92611469:
                if (name.equals("about")) {
                    d(appendable, dVar.getHost());
                    return appendable;
                }
                break;
        }
        appendable.append("://");
        appendable.append(getAuthority(dVar));
        URLUtilsKt.appendUrlFullPath(appendable, getEncodedPath(dVar), dVar.getEncodedParameters(), dVar.getTrailingQuery());
        if (dVar.getEncodedFragment().length() > 0) {
            appendable.append('#');
            appendable.append(dVar.getEncodedFragment());
        }
        return appendable;
    }

    private static final String f(List list) {
        return list.isEmpty() ? "" : list.size() == 1 ? ((CharSequence) b0.first(list)).length() == 0 ? "/" : (String) b0.first(list) : b0.joinToString$default(list, "/", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m g(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return m.f77947a;
    }

    @NotNull
    public static final String getAuthority(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getEncodedUserAndPassword(dVar));
        sb2.append(dVar.getHost());
        if (dVar.getPort() != 0 && dVar.getPort() != dVar.getProtocol().getDefaultPort()) {
            sb2.append(CertificateUtil.DELIMITER);
            sb2.append(String.valueOf(dVar.getPort()));
        }
        return sb2.toString();
    }

    @NotNull
    public static final String getEncodedPath(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return f(dVar.getEncodedPathSegments());
    }

    @NotNull
    public static final String getEncodedUserAndPassword(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        StringBuilder sb2 = new StringBuilder();
        URLUtilsKt.appendUserAndPassword(sb2, dVar.getEncodedUser(), dVar.getEncodedPassword());
        return sb2.toString();
    }

    public static final void path(@NotNull d dVar, @NotNull String... path) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        ArrayList arrayList = new ArrayList(path.length);
        for (String str : path) {
            arrayList.add(CodecsKt.encodeURLPath$default(str, false, false, 3, null));
        }
        dVar.setEncodedPathSegments(arrayList);
    }

    @NotNull
    public static final d pathComponents(@NotNull d dVar, @NotNull String... components) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(components, "components");
        return appendPathSegments$default(dVar, n.toList(components), false, 2, (Object) null);
    }

    public static final void set(@NotNull d dVar, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull l block) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (str != null) {
            dVar.setProtocol(URLProtocol.f69490a.createOrDefault(str));
        }
        if (str2 != null) {
            dVar.setHost(str2);
        }
        if (num != null) {
            dVar.setPort(num.intValue());
        }
        if (str3 != null) {
            setEncodedPath(dVar, str3);
        }
        block.invoke(dVar);
    }

    public static /* synthetic */ void set$default(d dVar, String str, String str2, Integer num, String str3, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            num = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 16) != 0) {
            lVar = new l() { // from class: na.n0
                @Override // oc.l
                public final Object invoke(Object obj2) {
                    return URLBuilderKt.g((io.ktor.http.d) obj2);
                }
            };
        }
        set(dVar, str, str2, num, str3, lVar);
    }

    public static final void setEncodedPath(@NotNull d dVar, @NotNull String value) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        dVar.setEncodedPathSegments(j.isBlank(value) ? b0.emptyList() : Intrinsics.areEqual(value, "/") ? URLParserKt.getROOT_PATH() : b0.toMutableList((Collection) j.split$default((CharSequence) value, new char[]{'/'}, false, 0, 6, (Object) null)));
    }

    public static /* synthetic */ d appendPathSegments$default(d dVar, String[] strArr, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return appendPathSegments(dVar, strArr, z10);
    }

    @NotNull
    public static final d pathComponents(@NotNull d dVar, @NotNull List<String> components) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(components, "components");
        return appendPathSegments$default(dVar, (List) components, false, 2, (Object) null);
    }

    @NotNull
    public static final d appendEncodedPathSegments(@NotNull d dVar, @NotNull String... components) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(components, "components");
        return appendEncodedPathSegments(dVar, (List<String>) n.toList(components));
    }

    @NotNull
    public static final d appendPathSegments(@NotNull d dVar, @NotNull String[] components, boolean z10) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(components, "components");
        return appendPathSegments(dVar, (List<String>) n.toList(components), z10);
    }
}
