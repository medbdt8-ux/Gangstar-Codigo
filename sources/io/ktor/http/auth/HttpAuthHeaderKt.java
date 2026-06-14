package io.ktor.http.auth;

import io.ktor.http.CookieUtilsKt;
import io.ktor.http.auth.HttpAuthHeader;
import io.ktor.http.auth.HttpAuthHeaderKt;
import io.ktor.http.parsing.ParseException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.ranges.m;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpAuthHeaderKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f69509a = s0.setOf((Object[]) new Character[]{'!', '#', '$', '%', '&', '\'', '*', '+', '-', '.', '^', '_', '`', '|', '~'});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f69510b = s0.setOf((Object[]) new Character[]{'-', '.', '_', '~', '+', '/'});

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Regex f69511c = new Regex("[a-zA-Z0-9\\-._~+/]+=*");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Regex f69512d = new Regex("\\\\.");

    private static final boolean b(char c10) {
        return ('a' <= c10 && c10 < '{') || ('A' <= c10 && c10 < '[') || CookieUtilsKt.isDigit(c10) || f69509a.contains(Character.valueOf(c10));
    }

    private static final boolean c(char c10) {
        return ('a' <= c10 && c10 < '{') || ('A' <= c10 && c10 < '[') || CookieUtilsKt.isDigit(c10) || f69510b.contains(Character.valueOf(c10));
    }

    private static final int d(String str, int i10, Map map) {
        int i11;
        int iJ = j(str, i10);
        int i12 = iJ;
        while (i12 < str.length() && b(str.charAt(i12))) {
            i12++;
        }
        String strSubstring = j.substring(str, m.until(iJ, i12));
        int iJ2 = j(str, i12);
        if (iJ2 == str.length() || str.charAt(iJ2) != '=') {
            return i10;
        }
        boolean z10 = true;
        int iJ3 = j(str, iJ2 + 1);
        if (str.charAt(iJ3) == '\"') {
            iJ3++;
            i11 = iJ3;
            boolean z11 = false;
            while (i11 < str.length() && (str.charAt(i11) != '\"' || z11)) {
                z11 = !z11 && str.charAt(i11) == '\\';
                i11++;
            }
            if (i11 == str.length()) {
                throw new ParseException("Expected closing quote'\"' in parameter", null, 2, null);
            }
        } else {
            i11 = iJ3;
            while (i11 < str.length() && str.charAt(i11) != ' ' && str.charAt(i11) != ',') {
                i11++;
            }
            z10 = false;
        }
        String strSubstring2 = j.substring(str, m.until(iJ3, i11));
        if (z10) {
            strSubstring2 = k(strSubstring2);
        }
        map.put(strSubstring, strSubstring2);
        return z10 ? i11 + 1 : i11;
    }

    private static final int e(String str, int i10, Map map) {
        while (i10 > 0 && i10 < str.length()) {
            int iD = d(str, i10, map);
            if (iD == i10) {
                return i10;
            }
            i10 = i(str, iD, ',');
        }
        return i10;
    }

    private static final int f(String str, int i10) {
        int iJ = j(str, i10);
        while (iJ < str.length() && c(str.charAt(iJ))) {
            iJ++;
        }
        while (iJ < str.length() && str.charAt(iJ) == '=') {
            iJ++;
        }
        return j(str, iJ);
    }

    private static final Integer g(List list, HttpAuthHeader httpAuthHeader, int i10, String str) {
        if (i10 != str.length() && str.charAt(i10) != ',') {
            return null;
        }
        list.add(httpAuthHeader);
        if (i10 == str.length()) {
            return -1;
        }
        if (str.charAt(i10) == ',') {
            return Integer.valueOf(i10 + 1);
        }
        throw new IllegalStateException("");
    }

    private static final int h(String str, int i10, List list) {
        Integer numG;
        int iJ = j(str, i10);
        int i11 = iJ;
        while (i11 < str.length() && b(str.charAt(i11))) {
            i11++;
        }
        String strSubstring = j.substring(str, m.until(iJ, i11));
        if (j.isBlank(strSubstring)) {
            throw new ParseException("Invalid authScheme value: it should be token, can't be blank", null, 2, null);
        }
        int iJ2 = j(str, i11);
        Integer numG2 = g(list, new HttpAuthHeader.a(strSubstring, b0.emptyList(), (HeaderValueEncoding) null, 4, (l) null), iJ2, str);
        if (numG2 != null) {
            return numG2.intValue();
        }
        int iF = f(str, iJ2);
        String string = j.trim(j.substring(str, m.until(iJ2, iF))).toString();
        if (string.length() > 0 && (numG = g(list, new HttpAuthHeader.b(strSubstring, string), iF, str)) != null) {
            return numG.intValue();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iE = e(str, iJ2, linkedHashMap);
        list.add(new HttpAuthHeader.a(strSubstring, linkedHashMap, (HeaderValueEncoding) null, 4, (l) null));
        return iE;
    }

    private static final int i(String str, int i10, char c10) {
        int iJ = j(str, i10);
        if (iJ == str.length()) {
            return -1;
        }
        if (str.charAt(iJ) == c10) {
            return j(str, iJ + 1);
        }
        throw new ParseException("Expected delimiter " + c10 + " at position " + iJ, null, 2, null);
    }

    private static final int j(String str, int i10) {
        while (i10 < str.length() && str.charAt(i10) == ' ') {
            i10++;
        }
        return i10;
    }

    private static final String k(String str) {
        return f69512d.replace(str, new oc.l() { // from class: oa.b
            @Override // oc.l
            public final Object invoke(Object obj) {
                return HttpAuthHeaderKt.l((MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence l(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return j.takeLast(it.getValue(), 1);
    }

    @Nullable
    public static final HttpAuthHeader parseAuthorizationHeader(@NotNull String headerValue) {
        Intrinsics.checkNotNullParameter(headerValue, "headerValue");
        int iJ = j(headerValue, 0);
        int i10 = iJ;
        while (i10 < headerValue.length() && b(headerValue.charAt(i10))) {
            i10++;
        }
        String strSubstring = j.substring(headerValue, m.until(iJ, i10));
        int iJ2 = j(headerValue, i10);
        if (j.isBlank(strSubstring)) {
            return null;
        }
        if (headerValue.length() == iJ2) {
            return new HttpAuthHeader.a(strSubstring, b0.emptyList(), (HeaderValueEncoding) null, 4, (l) null);
        }
        int iF = f(headerValue, iJ2);
        String string = j.trim(j.substring(headerValue, m.until(iJ2, iF))).toString();
        if (string.length() > 0 && iF == headerValue.length()) {
            return new HttpAuthHeader.b(strSubstring, string);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (e(headerValue, iJ2, linkedHashMap) != -1) {
            throw new ParseException("Function parseAuthorizationHeader can parse only one header", null, 2, null);
        }
        return new HttpAuthHeader.a(strSubstring, linkedHashMap, (HeaderValueEncoding) null, 4, (l) null);
    }

    @NotNull
    public static final List<HttpAuthHeader> parseAuthorizationHeaders(@NotNull String headerValue) {
        Intrinsics.checkNotNullParameter(headerValue, "headerValue");
        ArrayList arrayList = new ArrayList();
        int iH = 0;
        while (iH != -1) {
            iH = h(headerValue, iH, arrayList);
        }
        return arrayList;
    }
}
