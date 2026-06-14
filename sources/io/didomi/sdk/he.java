package io.didomi.sdk;

import android.text.Spanned;
import android.util.Patterns;
import androidx.core.text.HtmlCompat;
import androidx.webkit.ProxyConfig;
import com.ironsource.C3411b4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.r;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class he {
    public static final boolean a(@Nullable String str, @Nullable String str2) {
        String strReplace$default;
        String strReplace$default2;
        if (str2 == null || (strReplace$default = kotlin.text.j.replace$default(str2, "/", "\\/", false, 4, (Object) null)) == null || (strReplace$default2 = kotlin.text.j.replace$default(strReplace$default, ".", "[.]", false, 4, (Object) null)) == null) {
            return false;
        }
        String str3 = String.format("([\\s\\S]*)< *a [^>]*href *= *\\\"%s\\\".*>([\\s\\S]*)", Arrays.copyOf(new Object[]{strReplace$default2}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        Pattern patternCompile = Pattern.compile(str3, 2);
        if (str == null) {
            str = "";
        }
        return patternCompile.matcher(str).matches();
    }

    @NotNull
    public static final Spanned b(@NotNull String str, @NotNull String url) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        r rVar = r.f77944a;
        String str2 = String.format("<a href=\"%s\">%s</a>", Arrays.copyOf(new Object[]{url, str}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return n(str2);
    }

    @NotNull
    public static final String c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("(< *a [^>]*href *= *\"(?!javascript:Didomi\\.preferences\\.show\\(['\"]?vendors['\"]?\\))[^\"]*\"[^>]*>.*?)(< */ *a *>)").replace(str, "$1[§]$2");
    }

    public static final boolean d(@Nullable String str) {
        Regex regexA = fd.f65735a.a();
        if (str == null) {
            str = "";
        }
        return regexA.matches(str);
    }

    public static final boolean e(@Nullable String str) {
        Pattern pattern = Patterns.WEB_URL;
        if (str == null) {
            str = "";
        }
        return pattern.matcher(str).matches();
    }

    public static final boolean f(@Nullable String str) {
        return e(str) && str != null && kotlin.text.j.endsWith(str, ".json", true);
    }

    public static final boolean g(@Nullable String str) {
        Regex regexF = fd.f65735a.f();
        if (str == null) {
            str = "";
        }
        return regexF.matches(str);
    }

    public static final boolean h(@Nullable String str) {
        Regex regexI = fd.f65735a.i();
        if (str == null) {
            str = "";
        }
        return regexI.matches(str);
    }

    @Nullable
    public static final String i(@Nullable String str) {
        String string;
        if (str == null || (string = kotlin.text.j.trim(str).toString()) == null) {
            return null;
        }
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase != null) {
            return new Regex("\\s+").replace(lowerCase, "_");
        }
        return null;
    }

    private static final String j(String str) {
        String strJoinToString$default;
        List listSplit$default;
        if (str == null || (listSplit$default = kotlin.text.j.split$default((CharSequence) str, new String[]{"\n"}, false, 0, 6, (Object) null)) == null) {
            strJoinToString$default = null;
        } else {
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listSplit$default, 10));
            int i10 = 0;
            for (Object obj : listSplit$default) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    kotlin.collections.b0.throwIndexOverflow();
                }
                String str2 = (String) obj;
                boolean z10 = i10 < kotlin.collections.b0.getLastIndex(listSplit$default) && b((String) listSplit$default.get(i11));
                if (b(str2)) {
                    str2 = "<li-tag>" + kotlin.text.j.trim(kotlin.text.j.replace$default(str2, ProxyConfig.MATCH_ALL_SCHEMES, "", false, 4, (Object) null)).toString() + "</li-tag>";
                    if (i10 == 0 || !b((String) listSplit$default.get(i10 - 1))) {
                        str2 = "<ul-tag>" + str2;
                    }
                    if (!z10) {
                        str2 = str2 + "</ul-tag>";
                    }
                } else if (!z10) {
                    str2 = str2 + "<br />";
                }
                arrayList.add(str2);
                i10 = i11;
            }
            strJoinToString$default = kotlin.collections.b0.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
        }
        return strJoinToString$default == null ? "" : strJoinToString$default;
    }

    @NotNull
    public static final String k(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return kotlin.text.j.trim(kotlin.text.j.replace$default(str, "&amp;", C3411b4.j.f36698c, false, 4, (Object) null)).toString();
    }

    @NotNull
    public static final String l(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        fd fdVar = fd.f65735a;
        return kotlin.text.j.trim(fdVar.g().replace(fdVar.h().replace(fdVar.j().replace(fdVar.k().replace(fdVar.c().replace(fdVar.d().replace(str, "<li-tag>"), "</li-tag>"), "<ul-tag>"), "</ul-tag>"), "<ol-tag>"), "</ol-tag>")).toString();
    }

    @NotNull
    public static final String m(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strSubstring = str.substring(0, 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String upperCase = strSubstring.toUpperCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String strSubstring2 = str.substring(1, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = strSubstring2.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return upperCase + lowerCase;
    }

    @NotNull
    public static final Spanned n(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Spanned spannedFromHtml = HtmlCompat.fromHtml(kotlin.text.j.trim(str).toString(), 0);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        CharSequence charSequenceTrim = kotlin.text.j.trim(spannedFromHtml);
        Intrinsics.checkNotNull(charSequenceTrim, "null cannot be cast to non-null type android.text.Spanned");
        return (Spanned) charSequenceTrim;
    }

    @NotNull
    public static final Spanned o(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        CharSequence charSequenceTrim = kotlin.text.j.trim(HtmlCompat.fromHtml(l(str), 0, null, new j9()));
        Intrinsics.checkNotNull(charSequenceTrim, "null cannot be cast to non-null type android.text.Spanned");
        return (Spanned) charSequenceTrim;
    }

    @NotNull
    public static final Spanned p(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (new Regex("<.*?>").containsMatchIn(str)) {
            return o(str);
        }
        CharSequence charSequenceQ = q(str);
        Intrinsics.checkNotNull(charSequenceQ, "null cannot be cast to non-null type android.text.Spanned");
        return (Spanned) charSequenceQ;
    }

    @NotNull
    public static final CharSequence q(@Nullable String str) {
        return kotlin.text.j.trim(HtmlCompat.fromHtml(j(str), 0, null, new j9()));
    }

    private static final boolean b(String str) {
        return kotlin.text.j.startsWith$default(kotlin.text.j.trim(str).toString(), ProxyConfig.MATCH_ALL_SCHEMES, false, 2, (Object) null);
    }

    @NotNull
    public static final String a(@Nullable String str, @NotNull ie transformation, @NotNull Locale locale) {
        Intrinsics.checkNotNullParameter(transformation, "transformation");
        Intrinsics.checkNotNullParameter(locale, "locale");
        if (str != null && !kotlin.text.j.isBlank(str)) {
            if (transformation == ie.f66102b) {
                String upperCase = str.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                return upperCase;
            }
            if (transformation != ie.f66103c) {
                return str.toString();
            }
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        return "";
    }

    public static final long a(@Nullable String str, long j10) {
        String strSubstringBefore$default;
        if (str != null) {
            try {
                String strSubstringBefore$default2 = kotlin.text.j.substringBefore$default(str, ".", (String) null, 2, (Object) null);
                if (strSubstringBefore$default2 != null && (strSubstringBefore$default = kotlin.text.j.substringBefore$default(strSubstringBefore$default2, ",", (String) null, 2, (Object) null)) != null) {
                    return Long.parseLong(strSubstringBefore$default);
                }
            } catch (NumberFormatException unused) {
            }
        }
        return j10;
    }

    @NotNull
    public static final String a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("</?a[^>]*>").replace(str, "");
    }
}
