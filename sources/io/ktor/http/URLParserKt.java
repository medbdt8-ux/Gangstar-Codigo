package io.ktor.http;

import io.ktor.http.URLParserKt;
import io.ktor.util.CharsetKt;
import java.util.Collection;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlin.text.j;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class URLParserKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f69489a = b0.listOf("");

    private static final int b(String str, int i10, int i11, char c10) {
        int i12 = 0;
        while (true) {
            int i13 = i10 + i12;
            if (i13 >= i11 || str.charAt(i13) != c10) {
                break;
            }
            i12++;
        }
        return i12;
    }

    private static final void c(d dVar, String str, int i10, int i11) {
        int i12;
        Integer numValueOf = Integer.valueOf(e(str, i10, i11));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : i11;
        String strSubstring = str.substring(i10, iIntValue);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        dVar.setHost(strSubstring);
        int i13 = iIntValue + 1;
        if (i13 < i11) {
            String strSubstring2 = str.substring(i13, i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            i12 = Integer.parseInt(strSubstring2);
        } else {
            i12 = 0;
        }
        dVar.setPort(i12);
    }

    private static final int d(String str, int i10, int i11) {
        int i12;
        int i13;
        char cCharAt = str.charAt(i10);
        if (('a' > cCharAt || cCharAt >= '{') && ('A' > cCharAt || cCharAt >= '[')) {
            i12 = i10;
            i13 = i12;
        } else {
            i12 = i10;
            i13 = -1;
        }
        while (i12 < i11) {
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 == ':') {
                if (i13 == -1) {
                    return i12 - i10;
                }
                throw new IllegalArgumentException("Illegal character in scheme at position " + i13);
            }
            if (cCharAt2 == '#' || cCharAt2 == '/' || cCharAt2 == '?') {
                break;
            }
            if (i13 == -1 && (('a' > cCharAt2 || cCharAt2 >= '{') && (('A' > cCharAt2 || cCharAt2 >= '[') && (('0' > cCharAt2 || cCharAt2 >= ':') && cCharAt2 != '.' && cCharAt2 != '+' && cCharAt2 != '-')))) {
                i13 = i12;
            }
            i12++;
        }
        return -1;
    }

    private static final int e(String str, int i10, int i11) {
        boolean z10 = false;
        while (i10 < i11) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != ':') {
                if (cCharAt == '[') {
                    z10 = true;
                } else if (cCharAt == ']') {
                    z10 = false;
                }
            } else if (!z10) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    private static final void f(d dVar, String str, int i10, int i11, int i12) {
        if (i12 == 1) {
            dVar.setHost("");
            String strSubstring = str.substring(i10, i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            URLBuilderKt.setEncodedPath(dVar, strSubstring);
            return;
        }
        if (i12 != 2) {
            if (i12 != 3) {
                throw new IllegalArgumentException("Invalid file url: " + str);
            }
            dVar.setHost("");
            StringBuilder sb2 = new StringBuilder();
            sb2.append('/');
            String strSubstring2 = str.substring(i10, i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb2.append(strSubstring2);
            URLBuilderKt.setEncodedPath(dVar, sb2.toString());
            return;
        }
        int iIndexOf$default = j.indexOf$default((CharSequence) str, '/', i10, false, 4, (Object) null);
        if (iIndexOf$default == -1 || iIndexOf$default == i11) {
            String strSubstring3 = str.substring(i10, i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            dVar.setHost(strSubstring3);
        } else {
            String strSubstring4 = str.substring(i10, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
            dVar.setHost(strSubstring4);
            String strSubstring5 = str.substring(iIndexOf$default, i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
            URLBuilderKt.setEncodedPath(dVar, strSubstring5);
        }
    }

    private static final void g(d dVar, String str, int i10, int i11) {
        if (i10 >= i11 || str.charAt(i10) != '#') {
            return;
        }
        String strSubstring = str.substring(i10 + 1, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        dVar.setEncodedFragment(strSubstring);
    }

    @NotNull
    public static final List<String> getROOT_PATH() {
        return f69489a;
    }

    private static final void h(d dVar, String str, int i10, int i11) {
        int iIndexOf$default = j.indexOf$default((CharSequence) str, "@", i10, false, 4, (Object) null);
        if (iIndexOf$default == -1) {
            throw new IllegalArgumentException("Invalid mailto url: " + str + ", it should contain '@'.");
        }
        String strSubstring = str.substring(i10, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        dVar.setUser(CodecsKt.decodeURLPart$default(strSubstring, 0, 0, null, 7, null));
        String strSubstring2 = str.substring(iIndexOf$default + 1, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        dVar.setHost(strSubstring2);
    }

    private static final int i(final d dVar, String str, int i10, int i11) {
        int i12 = i10 + 1;
        if (i12 == i11) {
            dVar.setTrailingQuery(true);
            return i11;
        }
        Integer numValueOf = Integer.valueOf(j.indexOf$default((CharSequence) str, '#', i12, false, 4, (Object) null));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            i11 = numValueOf.intValue();
        }
        String strSubstring = str.substring(i12, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        QueryKt.parseQueryString$default(strSubstring, 0, 0, false, 6, null).forEach(new p() { // from class: na.o0
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return URLParserKt.j(dVar, (String) obj, (List) obj2);
            }
        });
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m j(d dVar, String key, List values) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(values, "values");
        dVar.getEncodedParameters().appendAll(key, values);
        return m.f77947a;
    }

    @NotNull
    public static final d takeFrom(@NotNull d dVar, @NotNull String urlString) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        if (j.isBlank(urlString)) {
            return dVar;
        }
        try {
            return takeFromUnsafe(dVar, urlString);
        } catch (Throwable th) {
            throw new URLParserException(urlString, th);
        }
    }

    @NotNull
    public static final d takeFromUnsafe(@NotNull d dVar, @NotNull String urlString) {
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        int length = urlString.length();
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                i12 = -1;
                break;
            }
            if (!kotlin.text.b.isWhitespace(urlString.charAt(i12))) {
                break;
            }
            i12++;
        }
        int length2 = urlString.length() - 1;
        if (length2 >= 0) {
            while (true) {
                int i13 = length2 - 1;
                if (!kotlin.text.b.isWhitespace(urlString.charAt(length2))) {
                    i10 = length2;
                    break;
                }
                if (i13 < 0) {
                    break;
                }
                length2 = i13;
            }
            i10 = -1;
        } else {
            i10 = -1;
        }
        int i14 = i10 + 1;
        int iD = d(urlString, i12, i14);
        if (iD > 0) {
            String strSubstring = urlString.substring(i12, i12 + iD);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            dVar.setProtocol(URLProtocol.f69490a.createOrDefault(strSubstring));
            i12 += iD + 1;
        }
        if (Intrinsics.areEqual(dVar.getProtocol().getName(), "data")) {
            String strSubstring2 = urlString.substring(i12, i14);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            dVar.setHost(strSubstring2);
            return dVar;
        }
        int iB = b(urlString, i12, i14, '/');
        int iIntValue = i12 + iB;
        if (Intrinsics.areEqual(dVar.getProtocol().getName(), "file")) {
            f(dVar, urlString, iIntValue, i14, iB);
            return dVar;
        }
        if (Intrinsics.areEqual(dVar.getProtocol().getName(), "mailto")) {
            if (iB != 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            h(dVar, urlString, iIntValue, i14);
            return dVar;
        }
        if (Intrinsics.areEqual(dVar.getProtocol().getName(), "about")) {
            if (iB != 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String strSubstring3 = urlString.substring(iIntValue, i14);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            dVar.setHost(strSubstring3);
            return dVar;
        }
        if (Intrinsics.areEqual(dVar.getProtocol().getName(), "tel")) {
            if (iB != 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String strSubstring4 = urlString.substring(iIntValue, i14);
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
            dVar.setHost(strSubstring4);
            return dVar;
        }
        if (iB >= 2) {
            int i15 = iIntValue;
            while (true) {
                i11 = i15;
                Integer numValueOf = Integer.valueOf(j.indexOfAny$default((CharSequence) urlString, CharsetKt.toCharArray("@/\\?#"), i15, false, 4, (Object) null));
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : i14;
                if (iIntValue >= i14 || urlString.charAt(iIntValue) != '@') {
                    break;
                }
                int iE = e(urlString, i11, iIntValue);
                if (iE != -1) {
                    String strSubstring5 = urlString.substring(i11, iE);
                    Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                    dVar.setEncodedUser(strSubstring5);
                    String strSubstring6 = urlString.substring(iE + 1, iIntValue);
                    Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
                    dVar.setEncodedPassword(strSubstring6);
                } else {
                    String strSubstring7 = urlString.substring(i11, iIntValue);
                    Intrinsics.checkNotNullExpressionValue(strSubstring7, "substring(...)");
                    dVar.setEncodedUser(strSubstring7);
                }
                i15 = iIntValue + 1;
            }
            c(dVar, urlString, i11, iIntValue);
        }
        int i16 = iIntValue;
        if (i16 >= i14) {
            dVar.setEncodedPathSegments(urlString.charAt(i10) == '/' ? f69489a : b0.emptyList());
            return dVar;
        }
        dVar.setEncodedPathSegments(iB == 0 ? b0.dropLast(dVar.getEncodedPathSegments(), 1) : b0.emptyList());
        Integer numValueOf2 = Integer.valueOf(j.indexOfAny$default((CharSequence) urlString, CharsetKt.toCharArray("?#"), i16, false, 4, (Object) null));
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        int iIntValue2 = num != null ? num.intValue() : i14;
        if (iIntValue2 > i16) {
            String strSubstring8 = urlString.substring(i16, iIntValue2);
            Intrinsics.checkNotNullExpressionValue(strSubstring8, "substring(...)");
            dVar.setEncodedPathSegments(b0.plus((Collection) ((dVar.getEncodedPathSegments().size() == 1 && ((CharSequence) b0.first((List) dVar.getEncodedPathSegments())).length() == 0) ? b0.emptyList() : dVar.getEncodedPathSegments()), (Iterable) b0.plus((Collection) (iB == 1 ? f69489a : b0.emptyList()), (Iterable) (Intrinsics.areEqual(strSubstring8, "/") ? f69489a : j.split$default((CharSequence) strSubstring8, new char[]{'/'}, false, 0, 6, (Object) null)))));
            i16 = iIntValue2;
        }
        if (i16 < i14 && urlString.charAt(i16) == '?') {
            i16 = i(dVar, urlString, i16, i14);
        }
        g(dVar, urlString, i16, i14);
        return dVar;
    }
}
