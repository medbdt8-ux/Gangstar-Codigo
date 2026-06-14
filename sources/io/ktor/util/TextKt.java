package io.ktor.util;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class TextKt {
    private static final char a(char c10) {
        return ('A' > c10 || c10 >= '[') ? (c10 < 0 || c10 >= 128) ? Character.toLowerCase(c10) : c10 : (char) (c10 + ' ');
    }

    private static final char b(char c10) {
        return ('a' > c10 || c10 >= '{') ? (c10 < 0 || c10 >= 128) ? Character.toLowerCase(c10) : c10 : (char) (c10 - ' ');
    }

    @NotNull
    public static final k caseInsensitive(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new k(str);
    }

    @NotNull
    public static final Pair<String, String> chomp(@NotNull String str, @NotNull String separator, @NotNull oc.a onMissingDelimiter) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(onMissingDelimiter, "onMissingDelimiter");
        int iIndexOf$default = kotlin.text.j.indexOf$default((CharSequence) str, separator, 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return (Pair) onMissingDelimiter.invoke();
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(iIndexOf$default + separator.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return TuplesKt.to(strSubstring, strSubstring2);
    }

    @NotNull
    public static final String escapeHTML(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() == 0) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\"') {
                sb2.append("&quot;");
            } else if (cCharAt == '<') {
                sb2.append("&lt;");
            } else if (cCharAt == '>') {
                sb2.append("&gt;");
            } else if (cCharAt == '&') {
                sb2.append("&amp;");
            } else if (cCharAt != '\'') {
                sb2.append(cCharAt);
            } else {
                sb2.append("&#x27;");
            }
        }
        return sb2.toString();
    }

    @NotNull
    public static final String toLowerCasePreservingASCIIRules(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            char cCharAt = str.charAt(i10);
            if (a(cCharAt) != cCharAt) {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        sb2.append((CharSequence) str, 0, i10);
        int lastIndex = kotlin.text.j.getLastIndex(str);
        if (i10 <= lastIndex) {
            while (true) {
                sb2.append(a(str.charAt(i10)));
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return sb2.toString();
    }

    @NotNull
    public static final String toUpperCasePreservingASCIIRules(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            char cCharAt = str.charAt(i10);
            if (b(cCharAt) != cCharAt) {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        sb2.append((CharSequence) str, 0, i10);
        int lastIndex = kotlin.text.j.getLastIndex(str);
        if (i10 <= lastIndex) {
            while (true) {
                sb2.append(b(str.charAt(i10)));
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        return sb2.toString();
    }
}
