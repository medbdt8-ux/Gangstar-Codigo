package io.ktor.http;

import com.ironsource.D5;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import na.c0;
import na.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpMessagePropertiesKt {
    @NotNull
    public static final List<HeaderValue> cacheControl(@NotNull c0 c0Var) {
        List<HeaderValue> headerValue;
        Intrinsics.checkNotNullParameter(c0Var, "<this>");
        String str = c0Var.getHeaders().get(HttpHeaders.f69372a.getCacheControl());
        return (str == null || (headerValue = HttpHeaderValueParserKt.parseHeaderValue(str)) == null) ? b0.emptyList() : headerValue;
    }

    @Nullable
    public static final Charset charset(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        ContentType contentType = contentType(d0Var);
        if (contentType != null) {
            return ContentTypesKt.charset(contentType);
        }
        return null;
    }

    @Nullable
    public static final Long contentLength(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        String str = d0Var.getHeaders().get(HttpHeaders.f69372a.getContentLength());
        if (str != null) {
            return Long.valueOf(Long.parseLong(str));
        }
        return null;
    }

    public static final void contentType(@NotNull d0 d0Var, @NotNull ContentType type) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        d0Var.getHeaders().set(HttpHeaders.f69372a.getContentType(), type.toString());
    }

    @NotNull
    public static final List<Cookie> cookies(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        List<String> all = d0Var.getHeaders().getAll(HttpHeaders.f69372a.getSetCookie());
        if (all == null) {
            return b0.emptyList();
        }
        List<String> list = all;
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(CookieKt.parseServerSetCookieHeader((String) it.next()));
        }
        return arrayList;
    }

    @Nullable
    public static final String etag(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        return d0Var.getHeaders().get(HttpHeaders.f69372a.getETag());
    }

    public static final void ifNoneMatch(@NotNull d0 d0Var, @NotNull String value) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        d0Var.getHeaders().set(HttpHeaders.f69372a.getIfNoneMatch(), value);
    }

    public static final void maxAge(@NotNull d0 d0Var, int i10) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        d0Var.getHeaders().append(HttpHeaders.f69372a.getCacheControl(), "max-age=" + i10);
    }

    @NotNull
    public static final List<Cookie> setCookie(@NotNull c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "<this>");
        List all = c0Var.getHeaders().getAll(HttpHeaders.f69372a.getSetCookie());
        if (all == null) {
            return b0.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = all.iterator();
        while (it.hasNext()) {
            b0.addAll(arrayList, splitSetCookieHeader((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(CookieKt.parseServerSetCookieHeader((String) it2.next()));
        }
        return arrayList2;
    }

    @NotNull
    public static final List<String> splitSetCookieHeader(@NotNull String str) {
        int i10;
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iIndexOf$default = j.indexOf$default((CharSequence) str, ',', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return b0.listOf(str);
        }
        ArrayList arrayList = new ArrayList();
        int iIndexOf$default2 = j.indexOf$default((CharSequence) str, D5.T, iIndexOf$default, false, 4, (Object) null);
        int iIndexOf$default3 = j.indexOf$default((CharSequence) str, ';', iIndexOf$default, false, 4, (Object) null);
        int i11 = 0;
        while (i11 < str.length() && iIndexOf$default > 0) {
            if (iIndexOf$default2 < iIndexOf$default) {
                iIndexOf$default2 = j.indexOf$default((CharSequence) str, D5.T, iIndexOf$default, false, 4, (Object) null);
            }
            int iIndexOf$default4 = j.indexOf$default((CharSequence) str, ',', iIndexOf$default + 1, false, 4, (Object) null);
            while (true) {
                i10 = iIndexOf$default;
                iIndexOf$default = iIndexOf$default4;
                if (iIndexOf$default < 0 || iIndexOf$default >= iIndexOf$default2) {
                    break;
                }
                iIndexOf$default4 = j.indexOf$default((CharSequence) str, ',', iIndexOf$default + 1, false, 4, (Object) null);
            }
            if (iIndexOf$default3 < i10) {
                iIndexOf$default3 = j.indexOf$default((CharSequence) str, ';', i10, false, 4, (Object) null);
            }
            if (iIndexOf$default2 < 0) {
                String strSubstring = str.substring(i11);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                arrayList.add(strSubstring);
                return arrayList;
            }
            if (iIndexOf$default3 == -1 || iIndexOf$default3 > iIndexOf$default2) {
                String strSubstring2 = str.substring(i11, i10);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                arrayList.add(strSubstring2);
                i11 = i10 + 1;
            }
        }
        if (i11 < str.length()) {
            String strSubstring3 = str.substring(i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            arrayList.add(strSubstring3);
        }
        return arrayList;
    }

    public static final void userAgent(@NotNull d0 d0Var, @NotNull String content) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        d0Var.getHeaders().set(HttpHeaders.f69372a.getUserAgent(), content);
    }

    @Nullable
    public static final List<String> vary(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        List<String> all = d0Var.getHeaders().getAll(HttpHeaders.f69372a.getVary());
        if (all == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = all.iterator();
        while (it.hasNext()) {
            List listSplit$default = j.split$default((CharSequence) it.next(), new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList2.add(j.trim((String) it2.next()).toString());
            }
            b0.addAll(arrayList, arrayList2);
        }
        return arrayList;
    }

    @Nullable
    public static final Charset charset(@NotNull c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "<this>");
        ContentType contentType = contentType(c0Var);
        if (contentType != null) {
            return ContentTypesKt.charset(contentType);
        }
        return null;
    }

    @Nullable
    public static final Long contentLength(@NotNull c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "<this>");
        String str = c0Var.getHeaders().get(HttpHeaders.f69372a.getContentLength());
        if (str != null) {
            return Long.valueOf(Long.parseLong(str));
        }
        return null;
    }

    @Nullable
    public static final ContentType contentType(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        String str = d0Var.getHeaders().get(HttpHeaders.f69372a.getContentType());
        if (str != null) {
            return ContentType.f69273f.parse(str);
        }
        return null;
    }

    @Nullable
    public static final String etag(@NotNull c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "<this>");
        return c0Var.getHeaders().get(HttpHeaders.f69372a.getETag());
    }

    @Nullable
    public static final ContentType contentType(@NotNull c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "<this>");
        String str = c0Var.getHeaders().get(HttpHeaders.f69372a.getContentType());
        if (str != null) {
            return ContentType.f69273f.parse(str);
        }
        return null;
    }

    @Nullable
    public static final List<String> vary(@NotNull c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "<this>");
        List all = c0Var.getHeaders().getAll(HttpHeaders.f69372a.getVary());
        if (all == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = all.iterator();
        while (it.hasNext()) {
            List listSplit$default = j.split$default((CharSequence) it.next(), new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList2.add(j.trim((String) it2.next()).toString());
            }
            b0.addAll(arrayList, arrayList2);
        }
        return arrayList;
    }
}
