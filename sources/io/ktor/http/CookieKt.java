package io.ktor.http;

import com.ironsource.D5;
import io.ktor.http.CookieKt;
import io.ktor.util.Base64Kt;
import io.ktor.util.TextKt;
import io.ktor.util.date.GMTDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.m;
import kotlin.sequences.i;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.j;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CookieKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f69336a = s0.setOf((Object[]) new String[]{"max-age", "expires", "domain", "path", "secure", "httponly", "$x-enc"});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Regex f69337b = new Regex("(^|;)\\s*([^;=\\{\\}\\s]+)\\s*(=\\s*(\"[^\"]*\"|[^;]*))?");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f69338c = s0.setOf((Object[]) new Character[]{';', ',', '\"'});

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CookieEncoding.values().length];
            try {
                iArr[CookieEncoding.f69329a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CookieEncoding.f69330b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CookieEncoding.f69332e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CookieEncoding.f69331c.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final String d(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (h(str.charAt(i10))) {
                throw new IllegalArgumentException("Cookie name is not valid: " + str);
            }
        }
        return str;
    }

    @NotNull
    public static final String decodeCookieValue(@NotNull String encodedValue, @NotNull CookieEncoding encoding) {
        Intrinsics.checkNotNullParameter(encodedValue, "encodedValue");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        int i10 = a.$EnumSwitchMapping$0[encoding.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return (j.startsWith$default(j.trimStart(encodedValue).toString(), "\"", false, 2, (Object) null) && j.endsWith$default(j.trimEnd(encodedValue).toString(), "\"", false, 2, (Object) null)) ? j.removeSurrounding(j.trim(encodedValue).toString(), (CharSequence) "\"") : encodedValue;
        }
        if (i10 == 3) {
            return Base64Kt.decodeBase64String(encodedValue);
        }
        if (i10 == 4) {
            return CodecsKt.decodeURLQueryComponent$default(encodedValue, 0, 0, true, null, 11, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair e(MatchResult it) {
        String value;
        String value2;
        Intrinsics.checkNotNullParameter(it, "it");
        MatchGroup matchGroup = it.getGroups().get(2);
        String str = "";
        if (matchGroup == null || (value = matchGroup.getValue()) == null) {
            value = "";
        }
        MatchGroup matchGroup2 = it.getGroups().get(4);
        if (matchGroup2 != null && (value2 = matchGroup2.getValue()) != null) {
            str = value2;
        }
        return TuplesKt.to(value, str);
    }

    @NotNull
    public static final String encodeCookieValue(@NotNull String value, @NotNull CookieEncoding encoding) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        int i10 = a.$EnumSwitchMapping$0[encoding.ordinal()];
        if (i10 == 1) {
            return value;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return Base64Kt.encodeBase64(value);
            }
            if (i10 == 4) {
                return CodecsKt.encodeURLParameter(value, true);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (j.contains$default((CharSequence) value, '\"', false, 2, (Object) null)) {
            throw new IllegalArgumentException("The cookie value contains characters that cannot be encoded in DQUOTES format. Consider URL_ENCODING mode");
        }
        for (int i11 = 0; i11 < value.length(); i11++) {
            if (h(value.charAt(i11))) {
                return '\"' + value + '\"';
            }
        }
        return value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(boolean z10, Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (z10 && j.startsWith$default((String) it.getFirst(), "$", false, 2, (Object) null)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair g(Pair cookie) {
        Intrinsics.checkNotNullParameter(cookie, "cookie");
        return (j.startsWith$default((String) cookie.getSecond(), "\"", false, 2, (Object) null) && j.endsWith$default((String) cookie.getSecond(), "\"", false, 2, (Object) null)) ? Pair.copy$default(cookie, null, j.removeSurrounding((String) cookie.getSecond(), (CharSequence) "\""), 1, null) : cookie;
    }

    private static final boolean h(char c10) {
        return kotlin.text.b.isWhitespace(c10) || Intrinsics.compare((int) c10, 32) < 0 || f69338c.contains(Character.valueOf(c10));
    }

    private static final int i(String str) {
        return (int) m.coerceIn(Long.parseLong(str), 0L, 2147483647L);
    }

    @NotNull
    public static final Map<String, String> parseClientCookiesHeader(@NotNull String cookiesHeader, final boolean z10) {
        Intrinsics.checkNotNullParameter(cookiesHeader, "cookiesHeader");
        return o0.toMap(i.map(i.filter(i.map(Regex.findAll$default(f69337b, cookiesHeader, 0, 2, null), new l() { // from class: na.r
            @Override // oc.l
            public final Object invoke(Object obj) {
                return CookieKt.e((MatchResult) obj);
            }
        }), new l() { // from class: na.s
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(CookieKt.f(z10, (Pair) obj));
            }
        }), new l() { // from class: na.t
            @Override // oc.l
            public final Object invoke(Object obj) {
                return CookieKt.g((Pair) obj);
            }
        }));
    }

    public static /* synthetic */ Map parseClientCookiesHeader$default(String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return parseClientCookiesHeader(str, z10);
    }

    @NotNull
    public static final Cookie parseServerSetCookieHeader(@NotNull String cookiesHeader) {
        CookieEncoding cookieEncodingValueOf;
        Intrinsics.checkNotNullParameter(cookiesHeader, "cookiesHeader");
        Map<String, String> clientCookiesHeader = parseClientCookiesHeader(cookiesHeader, false);
        Iterator<T> it = clientCookiesHeader.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!j.startsWith$default((String) entry.getKey(), "$", false, 2, (Object) null)) {
                String str = clientCookiesHeader.get("$x-enc");
                if (str == null || (cookieEncodingValueOf = CookieEncoding.valueOf(str)) == null) {
                    cookieEncodingValueOf = CookieEncoding.f69329a;
                }
                CookieEncoding cookieEncoding = cookieEncodingValueOf;
                LinkedHashMap linkedHashMap = new LinkedHashMap(o0.mapCapacity(clientCookiesHeader.size()));
                Iterator<T> it2 = clientCookiesHeader.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    linkedHashMap.put(TextKt.toLowerCasePreservingASCIIRules((String) entry2.getKey()), entry2.getValue());
                }
                String str2 = (String) entry.getKey();
                String strDecodeCookieValue = decodeCookieValue((String) entry.getValue(), cookieEncoding);
                String str3 = (String) linkedHashMap.get("max-age");
                Integer numValueOf = str3 != null ? Integer.valueOf(i(str3)) : null;
                String str4 = (String) linkedHashMap.get("expires");
                GMTDate gMTDateFromCookieToGmtDate = str4 != null ? DateUtilsKt.fromCookieToGmtDate(str4) : null;
                String str5 = (String) linkedHashMap.get("domain");
                String str6 = (String) linkedHashMap.get("path");
                boolean zContainsKey = linkedHashMap.containsKey("secure");
                boolean zContainsKey2 = linkedHashMap.containsKey("httponly");
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, String> entry3 : clientCookiesHeader.entrySet()) {
                    String key = entry3.getKey();
                    if (!f69336a.contains(TextKt.toLowerCasePreservingASCIIRules(key)) && !Intrinsics.areEqual(key, entry.getKey())) {
                        linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                    }
                }
                return new Cookie(str2, strDecodeCookieValue, cookieEncoding, numValueOf, gMTDateFromCookieToGmtDate, str5, str6, zContainsKey, zContainsKey2, linkedHashMap2);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @NotNull
    public static final String renderCookieHeader(@NotNull Cookie cookie) {
        Intrinsics.checkNotNullParameter(cookie, "cookie");
        return cookie.getName() + D5.T + encodeCookieValue(cookie.getValue(), cookie.getEncoding());
    }

    @NotNull
    public static final String renderSetCookieHeader(@NotNull Cookie cookie) {
        Intrinsics.checkNotNullParameter(cookie, "cookie");
        return renderSetCookieHeader$default(cookie.getName(), cookie.getValue(), cookie.getEncoding(), cookie.getMaxAgeInt(), cookie.getExpires(), cookie.getDomain(), cookie.getPath(), cookie.getSecure(), cookie.getHttpOnly(), cookie.getExtensions(), false, 1024, null);
    }

    public static /* synthetic */ String renderSetCookieHeader$default(String str, String str2, CookieEncoding cookieEncoding, Integer num, GMTDate gMTDate, String str3, String str4, boolean z10, boolean z11, Map map, boolean z12, int i10, Object obj) {
        return renderSetCookieHeader(str, str2, (i10 & 4) != 0 ? CookieEncoding.f69331c : cookieEncoding, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : gMTDate, (i10 & 32) != 0 ? null : str3, (i10 & 64) == 0 ? str4 : null, (i10 & 128) != 0 ? false : z10, (i10 & 256) == 0 ? z11 : false, (i10 & 512) != 0 ? o0.emptyMap() : map, (i10 & 1024) != 0 ? true : z12);
    }

    @NotNull
    public static final String renderSetCookieHeader(@NotNull String name, @NotNull String value, @NotNull CookieEncoding encoding, @Nullable Integer num, @Nullable GMTDate gMTDate, @Nullable String str, @Nullable String str2, boolean z10, boolean z11, @NotNull Map<String, String> extensions, boolean z12) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        String str5 = d(name) + D5.T + encodeCookieValue(value.toString(), encoding);
        String str6 = "";
        String str7 = num != null ? "Max-Age" + D5.T + num : "";
        String httpDate = gMTDate != null ? DateUtilsKt.toHttpDate(gMTDate) : null;
        String str8 = httpDate == null ? "" : "Expires" + D5.T + ((Object) httpDate);
        CookieEncoding cookieEncoding = CookieEncoding.f69329a;
        String str9 = str == null ? "" : "Domain" + D5.T + encodeCookieValue(str.toString(), cookieEncoding);
        String str10 = str2 == null ? "" : "Path" + D5.T + encodeCookieValue(str2.toString(), cookieEncoding);
        if (!z10) {
            str3 = "";
        } else {
            str3 = "Secure";
        }
        if (!z11) {
            str4 = "";
        } else {
            str4 = "HttpOnly";
        }
        List listListOf = b0.listOf((Object[]) new String[]{str5, str7, str8, str9, str10, str3, str4});
        ArrayList arrayList = new ArrayList(extensions.size());
        for (Map.Entry<String, String> entry : extensions.entrySet()) {
            String strD = d(entry.getKey());
            String value2 = entry.getValue();
            if (value2 != null) {
                strD = strD + D5.T + encodeCookieValue(value2.toString(), CookieEncoding.f69329a);
            }
            arrayList.add(strD);
        }
        List listPlus = b0.plus((Collection) listListOf, (Iterable) arrayList);
        if (z12) {
            String strName = encoding.name();
            str6 = "$x-enc";
            if (strName != null) {
                str6 = "$x-enc" + D5.T + encodeCookieValue(strName.toString(), CookieEncoding.f69329a);
            }
        }
        List listPlus2 = b0.plus((Collection<? extends String>) listPlus, str6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listPlus2) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return b0.joinToString$default(arrayList2, "; ", null, null, 0, null, null, 62, null);
    }
}
